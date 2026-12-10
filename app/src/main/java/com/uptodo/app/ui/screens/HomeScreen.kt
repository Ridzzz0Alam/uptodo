package com.uptodo.app.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import com.uptodo.app.R
import com.uptodo.app.data.TaskWithDetails
import com.uptodo.app.data.UserState
import com.uptodo.app.ui.components.Avatar
import com.uptodo.app.ui.components.DropdownChip
import com.uptodo.app.ui.components.ProgressRing
import com.uptodo.app.ui.components.SectionTitle
import com.uptodo.app.ui.components.TaskCard
import com.uptodo.app.ui.components.UpIcon
import com.uptodo.app.ui.components.UpTextField
import com.uptodo.app.ui.components.plainClickable
import com.uptodo.app.ui.components.toLocalDate
import com.uptodo.app.ui.theme.UpColors
import com.uptodo.app.ui.theme.UpDimens
import com.uptodo.app.ui.theme.UpType
import kotlinx.coroutines.launch
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.temporal.TemporalAdjusters

enum class PendingFilter(val label: String) { Today("Today"), Tomorrow("Tomorrow"), Week("This Week"), All("All"), Overdue("Overdue") }
enum class DoneFilter(val label: String) { Today("Completed Today"), All("Completed") }
enum class SortMode(val key: String, val label: String) { Time("time", "Sort by time"), Priority("priority", "Sort by priority"), Name("name", "Sort by name") }

fun List<TaskWithDetails>.sortedBy(mode: SortMode): List<TaskWithDetails> = when (mode) {
    SortMode.Time -> sortedWith(compareBy(nullsLast()) { it.task.dueAt })
    SortMode.Priority -> sortedWith(compareBy<TaskWithDetails, Int?>(nullsLast()) { it.task.priority }.thenBy(nullsLast()) { it.task.dueAt })
    SortMode.Name -> sortedBy { it.task.title.lowercase() }
}

private fun TaskWithDetails.matchesPending(f: PendingFilter, today: LocalDate): Boolean {
    val d = task.dueAt?.toLocalDate()
    return when (f) {
        PendingFilter.Today -> d == null || d <= today
        PendingFilter.Tomorrow -> d == today.plusDays(1)
        PendingFilter.Week -> d == null || d <= today.with(TemporalAdjusters.nextOrSame(DayOfWeek.SATURDAY))
        PendingFilter.All -> true
        PendingFilter.Overdue -> task.dueAt != null && task.dueAt < System.currentTimeMillis()
    }
}

/** Home: greeting, today's progress card, search, pending and completed task lists. */
@Composable
fun HomeScreen(
    user: UserState,
    tasks: List<TaskWithDetails>?,
    onToggle: (TaskWithDetails) -> Unit,
    onOpen: (Long) -> Unit,
    onSort: (SortMode) -> Unit,
    onProfile: () -> Unit,
    contentPadding: PaddingValues,
) {
    var query by rememberSaveable { mutableStateOf("") }
    var pendingFilter by rememberSaveable { mutableStateOf(PendingFilter.Today) }
    var doneFilter by rememberSaveable { mutableStateOf(DoneFilter.Today) }
    var sortMenu by remember { mutableStateOf(false) }
    var pendingMenu by remember { mutableStateOf(false) }
    var doneMenu by remember { mutableStateOf(false) }
    val sort = SortMode.entries.firstOrNull { it.key == user.sort } ?: SortMode.Time
    val today = LocalDate.now()
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    Column(Modifier.fillMaxSize()) {
        // Header: avatar, greeting and name, sort menu.
        Row(
            Modifier.fillMaxWidth().padding(horizontal = UpDimens.ScreenX).padding(top = 16.dp, bottom = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Avatar(user.avatarPath, user.avatarVersion, user.displayName, 46.dp, Modifier.plainClickable(onClick = onProfile))
            Spacer(Modifier.width(16.dp))
            Column(Modifier.weight(1f)) {
                Text("Hello!", style = UpType.body)
                Text(user.displayName.ifBlank { "there" }, style = UpType.title, maxLines = 1)
            }
            Box {
                Box(
                    Modifier.size(40.dp).clip(CircleShape).clickable { sortMenu = true }.semantics { contentDescription = "Sort tasks" },
                    contentAlignment = Alignment.Center,
                ) { UpIcon(R.drawable.ic_outline_sort) }
                val primaryFg = UpColors.OnPrimarySoft
                DropdownMenu(sortMenu, onDismissRequest = { sortMenu = false }, containerColor = UpColors.Surface) {
                    SortMode.entries.forEach { m ->
                        DropdownMenuItem(
                            text = { Text(m.label, style = UpType.body, color = if (m == sort) primaryFg else UpColors.Text) },
                            onClick = { onSort(m); sortMenu = false },
                        )
                    }
                }
            }
        }

        if (tasks == null) return@Column
        if (tasks.isEmpty()) {
            EmptyState(Modifier.weight(1f).padding(contentPadding))
            return@Column
        }

        val q = query.trim().lowercase()
        val visible = if (q.isEmpty()) tasks else tasks.filter { q in it.task.title.lowercase() || q in it.task.description.lowercase() }
        val pending = visible.filter { !it.task.completed && it.matchesPending(pendingFilter, today) }.sortedBy(sort)
        val done = visible.filter { it.task.completed && (doneFilter == DoneFilter.All || it.task.completedAt?.toLocalDate() == today) }
            .sortedByDescending { it.task.completedAt }

        // Today's progress: tasks due today (or overdue) plus those completed today.
        val todayTasks = tasks.filter {
            val due = it.task.dueAt?.toLocalDate()
            if (it.task.completed) it.task.completedAt?.toLocalDate() == today || due == today else due == null || due <= today
        }
        val todayDone = todayTasks.count { it.task.completed }

        LazyColumn(
            Modifier.fillMaxSize(),
            state = listState,
            contentPadding = PaddingValues(start = UpDimens.ScreenX, end = UpDimens.ScreenX, top = 8.dp, bottom = contentPadding.calculateBottomPadding() + 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item {
                ProgressHeroCard(todayDone, todayTasks.size) {
                    pendingFilter = PendingFilter.Today
                    query = ""
                    scope.launch { listState.animateScrollToItem(2) }
                }
            }
            item {
                UpTextField(
                    query, { query = it }, "Search for your task...",
                    leadingIcon = R.drawable.ic_outline_search_normal,
                    clearable = true,
                    imeAction = androidx.compose.ui.text.input.ImeAction.Search,
                )
            }
            item {
                SectionTitle("Tasks", pending.size, Modifier.padding(top = 8.dp)) {
                    Box {
                        val primaryFg = UpColors.OnPrimarySoft
                        DropdownChip(pendingFilter.label, { pendingMenu = true })
                        DropdownMenu(pendingMenu, { pendingMenu = false }, containerColor = UpColors.Surface) {
                            PendingFilter.entries.forEach { f ->
                                DropdownMenuItem(
                                    text = { Text(f.label, style = UpType.body, color = if (f == pendingFilter) primaryFg else UpColors.Text) },
                                    onClick = { pendingFilter = f; pendingMenu = false },
                                )
                            }
                        }
                    }
                }
            }
            if (pending.isEmpty()) {
                val others = visible.count { !it.task.completed }
                item {
                    when {
                        q.isNotEmpty() && others == 0 -> Text("No matching tasks.", style = UpType.bodySm, color = UpColors.TextMuted)
                        others > 0 -> Text(
                            "Nothing ${pendingFilter.label.lowercase()}. Show all $others pending task${if (others == 1) "" else "s"}",
                            style = UpType.bodySm, color = UpColors.OnPrimarySoft,
                            modifier = Modifier.plainClickable { pendingFilter = PendingFilter.All },
                        )
                        else -> Text("Nothing to do here. Tap + to add a task.", style = UpType.bodySm, color = UpColors.TextMuted)
                    }
                }
            }
            items(pending, key = { it.task.id }) { t ->
                TaskCard(t, onToggle = { onToggle(t) }, onClick = { onOpen(t.task.id) }, modifier = Modifier.animateItem())
            }
            item {
                SectionTitle("Completed", done.size, Modifier.padding(top = 8.dp)) {
                    Box {
                        val primaryFg = UpColors.OnPrimarySoft
                        DropdownChip(if (doneFilter == DoneFilter.Today) "Today" else "All", { doneMenu = true })
                        DropdownMenu(doneMenu, { doneMenu = false }, containerColor = UpColors.Surface) {
                            DoneFilter.entries.forEach { f ->
                                DropdownMenuItem(
                                    text = { Text(f.label, style = UpType.body, color = if (f == doneFilter) primaryFg else UpColors.Text) },
                                    onClick = { doneFilter = f; doneMenu = false },
                                )
                            }
                        }
                    }
                }
            }
            if (done.isEmpty()) {
                item { Text("No completed tasks yet.", style = UpType.bodySm, color = UpColors.TextMuted) }
            }
            items(done, key = { it.task.id }) { t ->
                TaskCard(t, onToggle = { onToggle(t) }, onClick = { onOpen(t.task.id) }, modifier = Modifier.animateItem())
            }
        }
    }
}

/** The kit's purple hero card: a message about today, "View Task" and a progress ring. */
@Composable
private fun ProgressHeroCard(done: Int, total: Int, onView: () -> Unit) {
    val primary = MaterialTheme.colorScheme.primary
    val progress = if (total == 0) 0f else done.toFloat() / total
    val message = when {
        total == 0 -> "No tasks for today.\nEnjoy your day!"
        done == total -> "All of today’s tasks\nare done!"
        progress >= 0.5f -> "Today’s tasks are\nalmost done!"
        else -> {
            val left = total - done
            "$left of $total task${if (total == 1) "" else "s"}\nleft for today"
        }
    }
    val shape = RoundedCornerShape(24.dp)
    Row(
        Modifier
            .fillMaxWidth()
            .dropShadow(shape, Shadow(radius = 20.dp, color = primary.copy(alpha = 0.25f), offset = DpOffset(0.dp, 8.dp), spread = (-4).dp))
            .clip(shape)
            .background(primary)
            .padding(horizontal = 22.dp, vertical = 22.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(Modifier.weight(1f)) {
            Text(message, style = UpType.body, color = Color.White)
            Spacer(Modifier.height(20.dp))
            Box(
                Modifier.clip(RoundedCornerShape(12.dp)).background(UpColors.PrimaryPale).clickable(onClick = onView)
                    .padding(horizontal = 20.dp, vertical = 10.dp),
            ) { Text("View Task", style = UpType.label, color = primary) }
        }
        Spacer(Modifier.width(12.dp))
        ProgressRing(
            progress, color = UpColors.PrimaryPale, size = 76.dp, stroke = 7.dp,
            track = Color.White.copy(alpha = 0.22f),
            label = if (total == 0) "–" else "${(progress * 100).toInt()}%",
            labelColor = Color.White, labelStyle = UpType.body,
        )
    }
}

@Composable
private fun EmptyState(modifier: Modifier) {
    Column(
        modifier.fillMaxWidth().padding(horizontal = UpDimens.ScreenX),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Image(painterResource(R.drawable.img_kit_onboarding), null, Modifier.height(260.dp))
        Spacer(Modifier.height(16.dp))
        Text("What do you want to do today?", style = UpType.title, textAlign = TextAlign.Center)
        Spacer(Modifier.height(8.dp))
        Text("Tap + to add your tasks", style = UpType.body, color = UpColors.TextMuted, textAlign = TextAlign.Center)
    }
}

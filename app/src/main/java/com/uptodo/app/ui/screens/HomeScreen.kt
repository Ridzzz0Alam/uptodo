package com.uptodo.app.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.uptodo.app.R
import com.uptodo.app.data.TaskWithDetails
import com.uptodo.app.data.UserState
import com.uptodo.app.ui.components.Avatar
import com.uptodo.app.ui.components.DropdownChip
import com.uptodo.app.ui.components.PageTitle
import com.uptodo.app.ui.components.TaskCard
import com.uptodo.app.ui.components.UpIcon
import com.uptodo.app.ui.components.UpTextField
import com.uptodo.app.ui.components.plainClickable
import com.uptodo.app.ui.components.toLocalDate
import com.uptodo.app.ui.theme.UpColors
import com.uptodo.app.ui.theme.UpType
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

/** 15 & 22 Home ("Index"): search, pending and completed task lists, or the empty state. */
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

    Column(Modifier.fillMaxSize().background(UpColors.Bg)) {
        Box(Modifier.fillMaxWidth().padding(horizontal = 24.dp).padding(top = 13.dp, bottom = 15.dp), contentAlignment = Alignment.Center) {
            PageTitle("Index")
            Box(Modifier.align(Alignment.CenterStart)) {
                Box(Modifier.size(42.dp).clip(CircleShape).plainClickable { sortMenu = true }, contentAlignment = Alignment.Center) {
                    UpIcon(R.drawable.ic_outline_sort)
                }
                DropdownMenu(sortMenu, onDismissRequest = { sortMenu = false }, containerColor = UpColors.Surface) {
                    SortMode.entries.forEach { m ->
                        DropdownMenuItem(
                            text = { Text(m.label, style = UpType.body, color = if (m == sort) androidx.compose.material3.MaterialTheme.colorScheme.primary else UpColors.Text) },
                            onClick = { onSort(m); sortMenu = false },
                        )
                    }
                }
            }
            Avatar(user.avatarPath, user.avatarVersion, user.displayName, 42.dp, Modifier.align(Alignment.CenterEnd).plainClickable(onClick = onProfile))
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

        LazyColumn(
            Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 24.dp, end = 24.dp, bottom = contentPadding.calculateBottomPadding() + 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item {
                UpTextField(query, { query = it }, "Search for your task...", leadingIcon = R.drawable.ic_outline_search_normal, imeAction = androidx.compose.ui.text.input.ImeAction.Search)
            }
            item {
                Box(Modifier.padding(top = 4.dp)) {
                    DropdownChip(pendingFilter.label, { pendingMenu = true })
                    DropdownMenu(pendingMenu, { pendingMenu = false }, containerColor = UpColors.Surface) {
                        PendingFilter.entries.forEach { f ->
                            DropdownMenuItem(text = { Text(f.label, style = UpType.body) }, onClick = { pendingFilter = f; pendingMenu = false })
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
                            style = UpType.bodySm, color = androidx.compose.material3.MaterialTheme.colorScheme.primary,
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
                Box(Modifier.padding(top = 4.dp)) {
                    DropdownChip(doneFilter.label, { doneMenu = true })
                    DropdownMenu(doneMenu, { doneMenu = false }, containerColor = UpColors.Surface) {
                        DoneFilter.entries.forEach { f ->
                            DropdownMenuItem(text = { Text(f.label, style = UpType.body) }, onClick = { doneFilter = f; doneMenu = false })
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

@Composable
private fun EmptyState(modifier: Modifier) {
    Column(modifier.fillMaxWidth().padding(horizontal = 24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
        Image(painterResource(R.drawable.img_empty_state_home), null, Modifier.size(227.dp))
        Spacer(Modifier.height(10.dp))
        Text("What do you want to do today?", style = UpType.header, textAlign = TextAlign.Center)
        Spacer(Modifier.height(10.dp))
        Text("Tap + to add your tasks", style = UpType.body, textAlign = TextAlign.Center)
    }
}

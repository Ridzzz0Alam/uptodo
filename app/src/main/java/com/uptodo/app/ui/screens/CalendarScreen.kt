package com.uptodo.app.ui.screens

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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import com.uptodo.app.R
import com.uptodo.app.data.TaskWithDetails
import com.uptodo.app.ui.components.CalendarDialog
import com.uptodo.app.ui.components.FilterPill
import com.uptodo.app.ui.components.ShapeCard
import com.uptodo.app.ui.components.TaskCard
import com.uptodo.app.ui.components.UpIcon
import com.uptodo.app.ui.components.toLocalDate
import com.uptodo.app.ui.components.upCard
import com.uptodo.app.ui.theme.UpColors
import com.uptodo.app.ui.theme.UpDimens
import com.uptodo.app.ui.theme.UpType
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.time.temporal.ChronoUnit
import java.util.Locale

private const val DAYS_BACK = 365L
private const val DAYS_TOTAL = 365 * 2 + 1
private val monthYear = DateTimeFormatter.ofPattern("MMMM yyyy", Locale.ENGLISH)

private enum class DayFilter(val label: String) { All("All"), Todo("To do"), Done("Completed") }

/** Calendar (the kit's Today's Tasks): month header, date strip, filter pills, the day's tasks. */
@Composable
fun CalendarScreen(
    tasks: List<TaskWithDetails>,
    selected: LocalDate,
    onSelect: (LocalDate) -> Unit,
    onToggle: (TaskWithDetails) -> Unit,
    onOpen: (Long) -> Unit,
    contentPadding: PaddingValues,
) {
    var filter by rememberSaveable { mutableStateOf(DayFilter.All) }
    var pickMonth by remember { mutableStateOf(false) }
    val today = LocalDate.now()
    val origin = remember { today.minusDays(DAYS_BACK) }
    val stripState = rememberLazyListState(initialFirstVisibleItemIndex = (ChronoUnit.DAYS.between(origin, selected) - 2).toInt().coerceAtLeast(0))
    val daysWithTasks = remember(tasks) { tasks.filter { !it.task.completed }.mapNotNull { it.task.dueAt?.toLocalDate() }.toSet() }

    LaunchedEffect(selected) {
        val idx = ChronoUnit.DAYS.between(origin, selected).toInt()
        val visible = stripState.layoutInfo.visibleItemsInfo
        if (visible.none { it.index == idx } || idx <= (visible.firstOrNull()?.index ?: 0) || idx >= (visible.lastOrNull()?.index ?: 0)) {
            stripState.animateScrollToItem((idx - 2).coerceAtLeast(0))
        }
    }

    Column(Modifier.fillMaxSize()) {
        // Header: previous week, month (tap for the month picker), next week.
        Row(
            Modifier.fillMaxWidth().height(56.dp).padding(horizontal = UpDimens.ScreenX - 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            HeaderArrow(R.drawable.ic_outline_arrow_left, "Previous week") { onSelect(selected.minusWeeks(1)) }
            Column(Modifier.weight(1f).clip(ShapeCard).clickable { pickMonth = true }, horizontalAlignment = Alignment.CenterHorizontally) {
                Text(if (selected == today) "Today’s Tasks" else selected.format(monthYear), style = UpType.header)
                if (selected == today) Text(selected.format(monthYear), style = UpType.caption, color = UpColors.TextMuted)
            }
            HeaderArrow(R.drawable.ic_outline_arrow_right, "Next week") { onSelect(selected.plusWeeks(1)) }
        }
        LazyRow(
            state = stripState,
            contentPadding = PaddingValues(horizontal = UpDimens.ScreenX, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(DAYS_TOTAL) { i ->
                val day = origin.plusDays(i.toLong())
                DateChip(day, day == selected, day == today, day in daysWithTasks) { onSelect(day) }
            }
        }
        LazyRow(
            contentPadding = PaddingValues(horizontal = UpDimens.ScreenX),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.padding(top = 8.dp),
        ) {
            items(DayFilter.entries) { f -> FilterPill(f.label, f == filter, { filter = f }) }
            if (selected != today) {
                item { FilterPill("Today", false, { onSelect(today) }) }
            }
        }

        val dayTasks = tasks.filter { t ->
            t.task.dueAt?.toLocalDate() == selected && when (filter) {
                DayFilter.All -> true
                DayFilter.Todo -> !t.task.completed
                DayFilter.Done -> t.task.completed
            }
        }.sortedWith(compareBy({ it.task.completed }, { it.task.dueAt }))
        LazyColumn(
            Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = UpDimens.ScreenX, end = UpDimens.ScreenX, top = 20.dp, bottom = contentPadding.calculateBottomPadding() + 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            if (dayTasks.isEmpty()) {
                item {
                    Text(
                        when (filter) {
                            DayFilter.Done -> "No completed tasks on this day."
                            else -> "No tasks on this day. Tap + to add one."
                        },
                        style = UpType.bodySm, color = UpColors.TextMuted, modifier = Modifier.padding(top = 8.dp),
                    )
                }
            }
            items(dayTasks, key = { it.task.id }) { t ->
                TaskCard(t, onToggle = { onToggle(t) }, onClick = { onOpen(t.task.id) }, modifier = Modifier.animateItem())
            }
        }
    }

    if (pickMonth) {
        CalendarDialog(selected, "Go", onDismiss = { pickMonth = false }) { onSelect(it); pickMonth = false }
    }
}

@Composable
private fun HeaderArrow(icon: Int, label: String, onClick: () -> Unit) {
    Box(
        Modifier.size(40.dp).clip(CircleShape).clickable(onClick = onClick).semantics { contentDescription = label },
        contentAlignment = Alignment.Center,
    ) { UpIcon(icon, size = 20.dp) }
}

/** The kit's 64×84 date chip: month, big day number, weekday. Selected: solid purple. */
@Composable
private fun DateChip(day: LocalDate, selected: Boolean, isToday: Boolean, hasTasks: Boolean, onClick: () -> Unit) {
    val primary = MaterialTheme.colorScheme.primary
    val primaryFg = UpColors.OnPrimarySoft
    val fg = if (selected) Color.White else UpColors.Text
    Column(
        Modifier
            .width(64.dp)
            .height(84.dp)
            .let {
                if (selected) it.dropShadow(ShapeCard, Shadow(radius = 14.dp, color = primary.copy(alpha = 0.3f), offset = DpOffset(0.dp, 6.dp), spread = (-4).dp))
                    .clip(ShapeCard).background(primary)
                else it.upCard()
            }
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(day.month.getDisplayName(TextStyle.SHORT, Locale.ENGLISH), style = UpType.caption, color = fg)
        Text("${day.dayOfMonth}", style = UpType.title, color = if (isToday && !selected) primaryFg else fg)
        Text(day.dayOfWeek.getDisplayName(TextStyle.SHORT, Locale.ENGLISH), style = UpType.caption, color = fg)
        Spacer(Modifier.height(3.dp))
        Box(
            Modifier.size(4.dp).clip(CircleShape)
                .background(if (hasTasks) (if (selected) Color.White else primaryFg) else Color.Transparent),
        )
    }
}

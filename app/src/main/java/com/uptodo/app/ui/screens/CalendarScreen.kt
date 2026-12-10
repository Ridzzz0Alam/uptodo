package com.uptodo.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.uptodo.app.data.TaskWithDetails
import com.uptodo.app.ui.components.CalendarDialog
import com.uptodo.app.ui.components.MonthHeader
import com.uptodo.app.ui.components.PageTitle
import com.uptodo.app.ui.components.Shape4
import com.uptodo.app.ui.components.TaskCard
import com.uptodo.app.ui.components.isWeekend
import com.uptodo.app.ui.components.short
import com.uptodo.app.ui.components.toLocalDate
import com.uptodo.app.ui.theme.UpColors
import com.uptodo.app.ui.theme.UpType
import java.time.LocalDate
import java.time.YearMonth
import java.time.temporal.ChronoUnit

private const val DAYS_BACK = 365L
private const val DAYS_TOTAL = 365 * 2 + 1

/** 36–37 Calendar: week strip, Today / Completed toggle, tasks of the selected day. */
@Composable
fun CalendarScreen(
    tasks: List<TaskWithDetails>,
    selected: LocalDate,
    onSelect: (LocalDate) -> Unit,
    onToggle: (TaskWithDetails) -> Unit,
    onOpen: (Long) -> Unit,
    contentPadding: PaddingValues,
) {
    var showCompleted by rememberSaveable { mutableStateOf(false) }
    var pickMonth by remember { mutableStateOf(false) }
    val today = LocalDate.now()
    val origin = remember { today.minusDays(DAYS_BACK) }
    val stripState = rememberLazyListState(initialFirstVisibleItemIndex = (ChronoUnit.DAYS.between(origin, selected) - 3).toInt().coerceAtLeast(0))
    val daysWithTasks = remember(tasks) { tasks.filter { !it.task.completed }.mapNotNull { it.task.dueAt?.toLocalDate() }.toSet() }

    LaunchedEffect(selected) {
        val idx = ChronoUnit.DAYS.between(origin, selected).toInt()
        val visible = stripState.layoutInfo.visibleItemsInfo
        if (visible.none { it.index == idx } || idx <= (visible.firstOrNull()?.index ?: 0) || idx >= (visible.lastOrNull()?.index ?: 0)) {
            stripState.animateScrollToItem((idx - 3).coerceAtLeast(0))
        }
    }

    Column(Modifier.fillMaxSize().background(UpColors.Bg)) {
        PageTitle("Calendar", Modifier.padding(top = 13.dp, bottom = 16.dp))
        Column(Modifier.fillMaxWidth().background(UpColors.Surface).padding(bottom = 7.dp)) {
            MonthHeader(
                YearMonth.from(selected),
                onPrev = { onSelect(selected.minusWeeks(1)) },
                onNext = { onSelect(selected.plusWeeks(1)) },
                onTitleClick = { pickMonth = true },
                modifier = Modifier.padding(horizontal = 8.dp),
            )
            LazyRow(
                state = stripState,
                contentPadding = PaddingValues(horizontal = 18.dp),
                horizontalArrangement = Arrangement.spacedBy(11.dp),
                modifier = Modifier.padding(top = 6.dp),
            ) {
                items(DAYS_TOTAL) { i ->
                    val day = origin.plusDays(i.toLong())
                    DayCell(day, day == selected, day in daysWithTasks) { onSelect(day) }
                }
            }
        }

        val dayTasks = tasks.filter { it.task.dueAt?.toLocalDate() == selected && it.task.completed == showCompleted }
            .sortedBy { it.task.dueAt }
        LazyColumn(
            Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 24.dp, end = 24.dp, top = 20.dp, bottom = contentPadding.calculateBottomPadding() + 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item {
                Row(
                    Modifier.fillMaxWidth().clip(Shape4).background(UpColors.Surface3).padding(horizontal = 10.dp, vertical = 15.dp),
                    horizontalArrangement = Arrangement.spacedBy(31.dp),
                ) {
                    ToggleButton(if (selected == today) "Today" else "Pending", !showCompleted, Modifier.weight(1f)) { showCompleted = false }
                    ToggleButton("Completed", showCompleted, Modifier.weight(1f)) { showCompleted = true }
                }
            }
            if (dayTasks.isEmpty()) {
                item {
                    Text(
                        if (showCompleted) "No completed tasks on this day." else "No tasks on this day. Tap + to add one.",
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
private fun DayCell(day: LocalDate, selected: Boolean, hasTasks: Boolean, onClick: () -> Unit) {
    Column(
        Modifier
            .width(39.dp)
            .height(48.dp)
            .clip(Shape4)
            .background(if (selected) MaterialTheme.colorScheme.primary else UpColors.Surface2)
            .clickable(onClick = onClick)
            .padding(top = 3.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            day.dayOfWeek.short(),
            style = UpType.caption.copy(fontWeight = FontWeight.Bold),
            color = when {
                selected -> Color.White
                day.dayOfWeek.isWeekend() -> UpColors.Error
                else -> UpColors.Text
            },
        )
        Text("${day.dayOfMonth}", style = UpType.bodySm.copy(fontWeight = FontWeight.Bold), color = if (selected) Color.White else UpColors.Text)
        if (hasTasks && !selected) {
            Spacer(Modifier.height(1.dp))
            Box(Modifier.size(4.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primary))
        }
    }
}

@Composable
private fun ToggleButton(text: String, selected: Boolean, modifier: Modifier, onClick: () -> Unit) {
    Box(
        modifier
            .height(49.dp)
            .clip(Shape4)
            .let { if (selected) it.background(MaterialTheme.colorScheme.primary) else it.border(2.dp, UpColors.Border, Shape4) }
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) { Text(text, style = UpType.body, color = Color.White) }
}

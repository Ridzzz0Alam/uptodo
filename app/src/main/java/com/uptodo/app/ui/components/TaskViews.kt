package com.uptodo.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsBottomHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import com.uptodo.app.R
import com.uptodo.app.data.TaskWithDetails
import com.uptodo.app.data.CategoryEntity
import com.uptodo.app.ui.TaskDraft
import com.uptodo.app.ui.theme.UpColors
import com.uptodo.app.ui.theme.UpDimens
import com.uptodo.app.ui.theme.UpType
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

private val timeFmt = DateTimeFormatter.ofPattern("HH:mm", Locale.ENGLISH)
private val dateFmt = DateTimeFormatter.ofPattern("MMM d", Locale.ENGLISH)
private val dateYearFmt = DateTimeFormatter.ofPattern("MMM d, yyyy", Locale.ENGLISH)

/** "Today At 16:45", "Tomorrow At 09:00", "Feb 10 At 08:15". */
fun formatDue(millis: Long?): String {
    if (millis == null) return "No date"
    val dt = Instant.ofEpochMilli(millis).atZone(ZoneId.systemDefault()).toLocalDateTime()
    val today = LocalDate.now()
    val day = when (dt.toLocalDate()) {
        today -> "Today"
        today.plusDays(1) -> "Tomorrow"
        today.minusDays(1) -> "Yesterday"
        else -> if (dt.year == today.year) dt.format(dateFmt) else dt.format(dateYearFmt)
    }
    return "$day At ${dt.format(timeFmt)}"
}

fun Long.toLocalDate(): LocalDate = Instant.ofEpochMilli(this).atZone(ZoneId.systemDefault()).toLocalDate()

/** 22dp ring in the app colour; filled with a white check when done. */
@Composable
fun CheckCircle(checked: Boolean, modifier: Modifier = Modifier, onClick: (() -> Unit)? = null) {
    val primary = MaterialTheme.colorScheme.primary
    Box(
        modifier
            .size(36.dp)
            .clip(CircleShape)
            .let { if (onClick != null) it.clickable(onClick = onClick) else it }
            .semantics { contentDescription = if (checked) "Completed" else "Not completed" },
        contentAlignment = Alignment.Center,
    ) {
        Box(
            Modifier
                .size(22.dp)
                .clip(CircleShape)
                .background(if (checked) primary else Color.Transparent)
                .border(1.6.dp, if (checked) primary else primary.copy(alpha = 0.45f), CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            if (checked) UpIcon(R.drawable.ic_check, tint = Color.White, size = 14.dp)
        }
    }
}

/** Priority pill: flag and number on a light purple tint. */
@Composable
fun PriorityChip(priority: Int, modifier: Modifier = Modifier) {
    val primary = UpColors.OnPrimarySoft
    Row(
        modifier.clip(ShapePill).background(UpColors.PrimarySoft).padding(horizontal = 6.dp, vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(3.dp),
    ) {
        UpIcon(R.drawable.ic_outline_flag, size = 11.dp, tint = primary)
        Text("$priority", style = UpType.micro, color = primary)
    }
}

/** Status of a task as shown on its pill. */
@Composable
fun TaskStatusPill(item: TaskWithDetails, modifier: Modifier = Modifier) {
    val t = item.task
    when {
        t.completed -> StatusPill("Done", UpColors.Done, modifier)
        t.dueAt != null && t.dueAt < System.currentTimeMillis() -> StatusPill("Overdue", UpColors.InProgress, modifier)
        else -> StatusPill("To-do", UpColors.Todo, modifier)
    }
}

/**
 * The kit's task card: category name and icon tile on top, task title, then the time
 * (clock, light purple) and pills for priority and status. The ring on the left completes it.
 */
@Composable
fun TaskCard(item: TaskWithDetails, onToggle: () -> Unit, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val t = item.task
    val category = item.category
    Row(
        modifier
            .fillMaxWidth()
            .upCard()
            .clickable(onClick = onClick)
            .padding(start = 6.dp, end = 16.dp, top = 14.dp, bottom = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        CheckCircle(t.completed, onClick = onToggle)
        Spacer(Modifier.width(6.dp))
        Column(Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    category?.name ?: "No category", style = UpType.caption, color = UpColors.TextMuted,
                    maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f),
                )
                if (category != null) {
                    IconTile(CategoryIcons.res(category.icon), Color(category.iconColor), size = 24.dp, background = Color(category.color))
                }
            }
            Spacer(Modifier.height(4.dp))
            Text(
                t.title, style = UpType.body,
                color = if (t.completed) UpColors.TextMuted else UpColors.Text,
                textDecoration = if (t.completed) TextDecoration.LineThrough else null,
                maxLines = 2, overflow = TextOverflow.Ellipsis,
            )
            Spacer(Modifier.height(10.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                UpIcon(R.drawable.ic_kit_time, tint = UpColors.TimeAccent, size = 14.dp)
                Spacer(Modifier.width(5.dp))
                Text(
                    formatDue(t.dueAt), style = UpType.caption, color = UpColors.TimeAccent,
                    maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f),
                )
                if (item.subtasks.isNotEmpty()) {
                    val doneSub = item.subtasks.count { it.done }
                    Row(
                        Modifier.padding(start = 6.dp).clip(ShapePill).background(UpColors.Surface2).padding(horizontal = 6.dp, vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(3.dp),
                    ) {
                        UpIcon(R.drawable.ic_outline_hierarchy, size = 11.dp, tint = UpColors.TextMuted)
                        Text("$doneSub/${item.subtasks.size}", style = UpType.micro, color = UpColors.TextMuted)
                    }
                }
                t.priority?.let { PriorityChip(it, Modifier.padding(start = 6.dp)) }
                TaskStatusPill(item, Modifier.padding(start = 6.dp))
            }
        }
    }
}

enum class Tab(val label: String, val icon: Int, val selectedIcon: Int) {
    Index("Home", R.drawable.ic_nav_home, R.drawable.ic_nav_home_active),
    Calendar("Calendar", R.drawable.ic_nav_calendar, R.drawable.ic_nav_calendar_active),
    Focus("Focus", R.drawable.ic_nav_focus, R.drawable.ic_nav_focus_active),
    Profile("Profile", R.drawable.ic_nav_profile, R.drawable.ic_nav_profile_active),
}

/** Height of the bottom bar above the system navigation bar, including the raised "+" button. */
val BottomNavHeight = 84.dp

/**
 * The kit's bottom bar: a light purple bar with four purple icons (solid when active, two-tone
 * otherwise) and a raised purple "+" button with a purple glow in the middle.
 */
@Composable
fun BottomNav(current: Tab, onSelect: (Tab) -> Unit, onAdd: () -> Unit, modifier: Modifier = Modifier) {
    val primary = MaterialTheme.colorScheme.primary
    Box(modifier.fillMaxWidth()) {
        Column(
            Modifier
                .fillMaxWidth()
                .padding(top = 28.dp)
                .clip(RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp))
                .background(UpColors.PrimarySoft),
        ) {
            Row(Modifier.fillMaxWidth().height(56.dp), verticalAlignment = Alignment.CenterVertically) {
                NavItem(Tab.Index, current, onSelect, Modifier.weight(1f))
                NavItem(Tab.Calendar, current, onSelect, Modifier.weight(1f))
                Spacer(Modifier.weight(1f))
                NavItem(Tab.Focus, current, onSelect, Modifier.weight(1f))
                NavItem(Tab.Profile, current, onSelect, Modifier.weight(1f))
            }
            Spacer(Modifier.windowInsetsBottomHeight(WindowInsets.navigationBars))
        }
        Box(
            Modifier
                .align(Alignment.TopCenter)
                .padding(top = 2.dp)
                .size(52.dp)
                .dropShadow(CircleShape, Shadow(radius = 18.dp, color = primary.copy(alpha = 0.49f), offset = DpOffset(2.dp, 10.dp)))
                .clip(CircleShape)
                .background(primary)
                .clickable(onClick = onAdd)
                .semantics { contentDescription = "Add task" },
            contentAlignment = Alignment.Center,
        ) { UpIcon(R.drawable.ic_kit_add, tint = Color.White, size = 28.dp) }
    }
}

@Composable
private fun NavItem(tab: Tab, current: Tab, onSelect: (Tab) -> Unit, modifier: Modifier) {
    val selected = tab == current
    val fg = UpColors.OnPrimarySoft
    Column(
        modifier
            .clip(RoundedCornerShape(12.dp))
            .plainClickable { onSelect(tab) }
            .semantics { contentDescription = tab.label }
            .padding(vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        UpIcon(
            if (selected) tab.selectedIcon else tab.icon,
            tint = fg,
            modifier = if (selected) Modifier.dropShadow(CircleShape, Shadow(radius = 8.dp, color = fg.copy(alpha = 0.25f), offset = DpOffset(0.dp, 5.dp))) else Modifier,
        )
        Spacer(Modifier.height(3.dp))
        Box(Modifier.size(width = 14.dp, height = 3.dp).clip(CircleShape).background(if (selected) fg else Color.Transparent))
    }
}

/**
 * The Add Task bottom sheet over a dimmed screen. Its icons open the date/time, category and
 * priority modals; the send button saves the task.
 */
@Composable
fun AddTaskSheet(
    draft: TaskDraft,
    categories: List<CategoryEntity>,
    onChange: ((TaskDraft) -> TaskDraft) -> Unit,
    onDismiss: () -> Unit,
    onSave: () -> Unit,
    onCreateCategory: () -> Unit,
    onDeleteCategory: (CategoryEntity) -> Unit,
) {
    var modal by remember { mutableStateOf<String?>(null) }
    val titleFocus = remember { FocusRequester() }
    val keyboard = LocalSoftwareKeyboardController.current
    val primary = MaterialTheme.colorScheme.primary
    LaunchedEffect(Unit) { titleFocus.requestFocus() }
    androidx.activity.compose.BackHandler(onBack = onDismiss)

    Box(Modifier.fillMaxSize()) {
        Box(Modifier.fillMaxSize().background(UpColors.Scrim).plainClickable(onClick = onDismiss))
        Column(
            Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .clip(RoundedCornerShape(topStart = UpDimens.SheetRadius, topEnd = UpDimens.SheetRadius))
                .background(UpColors.Surface)
                .plainClickable { }
                .navigationBarsPadding()
                .imePadding()
                .padding(horizontal = UpDimens.ScreenX)
                .padding(top = 12.dp, bottom = 16.dp),
        ) {
            Box(Modifier.align(Alignment.CenterHorizontally).size(width = 40.dp, height = 4.dp).clip(CircleShape).background(UpColors.Border))
            Spacer(Modifier.height(16.dp))
            Text("Add Task", style = UpType.title)
            Spacer(Modifier.height(16.dp))
            UpTextField(
                draft.title, { v -> onChange { it.copy(title = v) } }, "Task title",
                textStyle = UpType.bodyLg, background = Color.Transparent, height = 52.dp,
                focusRequester = titleFocus,
            )
            Spacer(Modifier.height(10.dp))
            UpTextField(
                draft.description, { v -> onChange { it.copy(description = v) } }, "Description",
                background = Color.Transparent, height = 52.dp, maxHeight = 140.dp, singleLine = false,
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                imeAction = ImeAction.Default,
            )
            Spacer(Modifier.height(16.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                SheetAction(R.drawable.ic_outline_timer, "Set date and time", active = draft.dueAt != null) { keyboard?.hide(); modal = "time" }
                Spacer(Modifier.width(8.dp))
                SheetAction(R.drawable.ic_outline_tag, "Choose category", active = draft.categoryId != null) { keyboard?.hide(); modal = "category" }
                Spacer(Modifier.width(8.dp))
                SheetAction(R.drawable.ic_outline_flag, "Set priority", active = draft.priority != null) { keyboard?.hide(); modal = "priority" }
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    val parts = listOfNotNull(
                        draft.dueAt?.let { formatDue(it) },
                        categories.firstOrNull { it.id == draft.categoryId }?.name,
                        draft.priority?.let { "P$it" },
                    )
                    if (parts.isNotEmpty()) {
                        Text(parts.joinToString(" · "), style = UpType.caption, color = UpColors.TextMuted, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    }
                }
                val canSave = draft.title.isNotBlank()
                Box(
                    Modifier
                        .size(44.dp)
                        .clip(ShapeCard)
                        .background(if (canSave) primary else primary.copy(alpha = 0.35f))
                        .clickable(enabled = canSave, onClick = onSave)
                        .semantics { contentDescription = "Save task" },
                    contentAlignment = Alignment.Center,
                ) { UpIcon(R.drawable.ic_outline_send, tint = Color.White, size = 22.dp) }
            }
        }
    }

    when (modal) {
        "time" -> DateTimeFlow(
            draft.dueAt,
            onDismiss = { modal = null },
            onPicked = { v -> onChange { it.copy(dueAt = v) }; modal = null },
            onClear = { onChange { it.copy(dueAt = null) }; modal = null },
        )
        "category" -> CategoryDialog(
            categories, draft.categoryId,
            onDismiss = { modal = null },
            onSave = { id -> onChange { it.copy(categoryId = id) }; modal = null },
            onCreateNew = { modal = null; onCreateCategory() },
            onDelete = onDeleteCategory,
        )
        "priority" -> PriorityDialog(draft.priority, onDismiss = { modal = null }, onSave = { p -> onChange { it.copy(priority = p) }; modal = null })
    }
}

@Composable
private fun SheetAction(icon: Int, label: String, active: Boolean, onClick: () -> Unit) {
    val primary = MaterialTheme.colorScheme.primary
    Box(
        Modifier
            .size(44.dp)
            .clip(ShapeCard)
            .background(if (active) primary else UpColors.PrimarySoft)
            .clickable(onClick = onClick)
            .semantics { contentDescription = label },
        contentAlignment = Alignment.Center,
    ) {
        UpIcon(icon, tint = if (active) Color.White else UpColors.OnPrimarySoft, size = 22.dp)
    }
}

package com.uptodo.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.uptodo.app.R
import com.uptodo.app.data.CategoryEntity
import com.uptodo.app.data.TaskWithDetails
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

/** 16dp ring; filled with a check when done. */
@Composable
fun CheckCircle(checked: Boolean, modifier: Modifier = Modifier, onClick: (() -> Unit)? = null) {
    val primary = MaterialTheme.colorScheme.primary
    Box(
        modifier
            .size(32.dp)
            .clip(CircleShape)
            .let { if (onClick != null) it.clickable(onClick = onClick) else it },
        contentAlignment = Alignment.Center,
    ) {
        Box(
            Modifier
                .size(16.dp)
                .clip(CircleShape)
                .background(if (checked) primary else UpColors.Surface)
                .border(1.5.dp, if (checked) primary else UpColors.Text, CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            if (checked) Box(Modifier.size(6.dp).clip(CircleShape).background(Color.White))
        }
    }
}

@Composable
fun CategoryChip(category: CategoryEntity, modifier: Modifier = Modifier) {
    Row(
        modifier.height(29.dp).clip(Shape4).background(Color(category.color)).padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp),
    ) {
        UpIcon(CategoryIcons.res(category.icon), tint = Color(category.iconColor), size = 14.dp)
        Text(category.name, style = UpType.caption, color = Color.White, maxLines = 1)
    }
}

@Composable
fun PriorityChip(priority: Int, modifier: Modifier = Modifier) {
    Row(
        modifier.height(29.dp).clip(Shape4).border(1.dp, MaterialTheme.colorScheme.primary, Shape4).padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp),
    ) {
        UpIcon(R.drawable.ic_outline_flag, size = 14.dp)
        Text("$priority", style = UpType.caption, color = Color(0xFFE8E8E8))
    }
}

/** 72dp task card: check ring, title, time, category chip and priority flag. */
@Composable
fun TaskCard(item: TaskWithDetails, onToggle: () -> Unit, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val t = item.task
    Row(
        modifier
            .fillMaxWidth()
            .heightIn(min = 72.dp)
            .clip(Shape4)
            .background(UpColors.Surface)
            .clickable(onClick = onClick)
            .padding(start = 2.dp, end = 10.dp, top = 12.dp, bottom = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        CheckCircle(t.completed, onClick = onToggle)
        Spacer(Modifier.width(4.dp))
        Column(Modifier.weight(1f)) {
            Text(
                t.title, style = UpType.body,
                color = if (t.completed) UpColors.TextMuted else UpColors.Text,
                textDecoration = if (t.completed) TextDecoration.LineThrough else null,
                maxLines = 1, overflow = TextOverflow.Ellipsis,
            )
            Spacer(Modifier.height(4.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    formatDue(t.dueAt), style = UpType.bodySm, color = UpColors.TextMuted,
                    maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f),
                )
                item.category?.let { CategoryChip(it, Modifier.padding(start = 6.dp)) }
                t.priority?.let { PriorityChip(it, Modifier.padding(start = 12.dp)) }
            }
        }
    }
}

enum class Tab(val label: String, val icon: Int, val selectedIcon: Int) {
    Index("Index", R.drawable.ic_outline_home_2, R.drawable.ic_bold_home_2),
    Calendar("Calendar", R.drawable.ic_outline_calendar, R.drawable.ic_bold_calendar),
    Focus("Focus", R.drawable.ic_outline_clock, R.drawable.ic_bold_clock),
    Profile("Profile", R.drawable.ic_outline_user, R.drawable.ic_outline_user),
}

/** Bottom bar: 4 tabs with the 64dp "+" button overlapping its top edge. */
@Composable
fun BottomNav(current: Tab, onSelect: (Tab) -> Unit, onAdd: () -> Unit, modifier: Modifier = Modifier) {
    Box(modifier.fillMaxWidth()) {
        Column(Modifier.fillMaxWidth().padding(top = 32.dp).background(UpColors.Surface)) {
            Row(Modifier.fillMaxWidth().height(68.dp).padding(top = 8.dp), verticalAlignment = Alignment.Top) {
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
                .size(64.dp)
                .shadow(8.dp, CircleShape)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primary)
                .clickable(onClick = onAdd),
            contentAlignment = Alignment.Center,
        ) { UpIcon(R.drawable.ic_outline_add, tint = Color.White, size = 32.dp) }
    }
}

@Composable
private fun NavItem(tab: Tab, current: Tab, onSelect: (Tab) -> Unit, modifier: Modifier) {
    val selected = tab == current
    val color = if (selected) Color.White else Color.White.copy(alpha = 0.6f)
    Column(
        modifier.clip(RoundedCornerShape(8.dp)).plainClickable { onSelect(tab) }.padding(vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        UpIcon(if (selected) tab.selectedIcon else tab.icon, tint = color)
        Spacer(Modifier.height(8.dp))
        Text(tab.label, style = UpType.caption, color = color)
    }
}

/**
 * The Add Task bottom sheet over a dimmed screen. Its icons open the date/time, category and
 * priority modals; the send icon saves the task.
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
                .padding(horizontal = 24.dp)
                .padding(top = 25.dp, bottom = 17.dp),
        ) {
            Text("Add Task", style = UpType.title)
            Spacer(Modifier.height(14.dp))
            UpTextField(
                draft.title, { v -> onChange { it.copy(title = v) } }, "Task title",
                textStyle = UpType.bodyLg, background = Color.Transparent, height = 43.dp,
                contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 16.dp),
                focusRequester = titleFocus,
            )
            Spacer(Modifier.height(13.dp))
            UpTextField(
                draft.description, { v -> onChange { it.copy(description = v) } }, "Description",
                textStyle = UpType.bodyLg, background = Color.Transparent, height = null, singleLine = false,
                contentPadding = androidx.compose.foundation.layout.PaddingValues(vertical = 4.dp),
                imeAction = ImeAction.Default, bordered = false,
            )
            Spacer(Modifier.height(18.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                SheetAction(R.drawable.ic_outline_timer, active = draft.dueAt != null) { keyboard?.hide(); modal = "time" }
                Spacer(Modifier.width(8.dp))
                SheetAction(R.drawable.ic_outline_tag, active = draft.categoryId != null) { keyboard?.hide(); modal = "category" }
                Spacer(Modifier.width(8.dp))
                SheetAction(R.drawable.ic_outline_flag, active = draft.priority != null) { keyboard?.hide(); modal = "priority" }
                Spacer(Modifier.width(8.dp))
                Column(Modifier.weight(1f)) {
                    val parts = listOfNotNull(
                        draft.dueAt?.let { formatDue(it) },
                        categories.firstOrNull { it.id == draft.categoryId }?.name,
                        draft.priority?.let { "P$it" },
                    )
                    if (parts.isNotEmpty()) {
                        Text(parts.joinToString(" · "), style = UpType.caption, color = UpColors.TextMuted, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                }
                val canSave = draft.title.isNotBlank()
                Box(
                    Modifier.size(40.dp).clip(Shape4).clickable(enabled = canSave, onClick = onSave),
                    contentAlignment = Alignment.Center,
                ) {
                    UpIcon(
                        R.drawable.ic_outline_send,
                        tint = if (canSave) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.primary.copy(alpha = 0.4f),
                    )
                }
            }
        }
    }

    when (modal) {
        "time" -> DateTimeFlow(draft.dueAt, onDismiss = { modal = null }, onPicked = { v -> onChange { it.copy(dueAt = v) }; modal = null })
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
private fun SheetAction(icon: Int, active: Boolean, onClick: () -> Unit) {
    Box(Modifier.size(40.dp).clip(Shape4).clickable(onClick = onClick), contentAlignment = Alignment.Center) {
        UpIcon(icon, tint = if (active) MaterialTheme.colorScheme.primary else UpColors.Text)
    }
}

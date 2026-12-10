package com.uptodo.app.ui.screens

import android.widget.Toast
import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.uptodo.app.R
import com.uptodo.app.data.CategoryEntity
import com.uptodo.app.data.SubTaskEntity
import com.uptodo.app.data.TaskEntity
import com.uptodo.app.data.TaskWithDetails
import com.uptodo.app.ui.components.CategoryDialog
import com.uptodo.app.ui.components.CategoryIcons
import com.uptodo.app.ui.components.CheckCircle
import com.uptodo.app.ui.components.ConfirmDialog
import com.uptodo.app.ui.components.DateTimeFlow
import com.uptodo.app.ui.components.IconTile
import com.uptodo.app.ui.components.PrimaryButton
import com.uptodo.app.ui.components.PriorityDialog
import com.uptodo.app.ui.components.SectionTitle
import com.uptodo.app.ui.components.SquareIconButton
import com.uptodo.app.ui.components.TaskStatusPill
import com.uptodo.app.ui.components.TextInputDialog
import com.uptodo.app.ui.components.TopBar
import com.uptodo.app.ui.components.UpDialog
import com.uptodo.app.ui.components.UpIcon
import com.uptodo.app.ui.components.UpTextField
import com.uptodo.app.ui.components.ValuePill
import com.uptodo.app.ui.components.formatDue
import com.uptodo.app.ui.components.upCard
import com.uptodo.app.ui.theme.UpColors
import com.uptodo.app.ui.theme.UpDimens
import com.uptodo.app.ui.theme.UpType

/**
 * Task screen. Changes are collected in a draft and saved with "Save Changes";
 * sub-tasks are saved right away.
 */
@Composable
fun TaskDetailScreen(
    details: TaskWithDetails?,
    categories: List<CategoryEntity>,
    createdCategory: Long?,
    onConsumeCreatedCategory: () -> Unit,
    onClose: () -> Unit,
    onSave: (TaskEntity) -> Unit,
    onDelete: () -> Unit,
    onDuplicate: () -> Unit,
    onAddSubTask: (String) -> Unit,
    onUpdateSubTask: (SubTaskEntity) -> Unit,
    onDeleteSubTask: (Long) -> Unit,
    onCreateCategory: () -> Unit,
    onDeleteCategory: (CategoryEntity) -> Unit,
) {
    if (details == null) {
        Box(Modifier.fillMaxSize())
        return
    }
    val context = LocalContext.current
    val primary = MaterialTheme.colorScheme.primary
    var draft by remember(details.task.id) { mutableStateOf(details.task) }
    var modal by remember { mutableStateOf<String?>(null) }
    // Completion can also change from elsewhere (e.g. the list); keep it in sync.
    LaunchedEffect(details.task.completed) { draft = draft.copy(completed = details.task.completed, completedAt = details.task.completedAt) }
    LaunchedEffect(createdCategory) {
        if (createdCategory != null) {
            draft = draft.copy(categoryId = createdCategory)
            onConsumeCreatedCategory()
        }
    }
    val category = categories.firstOrNull { it.id == draft.categoryId }
    val changed = draft != details.task
    val tryClose = { if (changed) modal = "discard" else onClose() }
    BackHandler(enabled = changed) { modal = "discard" }

    Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()) {
        TopBar("Task Details", onBack = tryClose) {
            SquareIconButton(R.drawable.ic_outline_repeat, {
                onDuplicate()
                Toast.makeText(context, "Task duplicated", Toast.LENGTH_SHORT).show()
            }, Modifier.semantics { contentDescription = "Duplicate task" })
        }
        Column(
            Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = UpDimens.ScreenX),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Spacer(Modifier.height(4.dp))
            // Title card: completion ring, title, description, edit.
            Row(Modifier.fillMaxWidth().upCard().padding(start = 6.dp, end = 6.dp, top = 12.dp, bottom = 16.dp), verticalAlignment = Alignment.Top) {
                CheckCircle(draft.completed) {
                    val done = !draft.completed
                    draft = draft.copy(completed = done, completedAt = if (done) System.currentTimeMillis() else null)
                }
                Spacer(Modifier.width(6.dp))
                Column(Modifier.weight(1f).padding(top = 6.dp)) {
                    Text(
                        draft.title, style = UpType.title,
                        textDecoration = if (draft.completed) TextDecoration.LineThrough else null,
                    )
                    if (draft.description.isNotBlank()) {
                        Spacer(Modifier.height(8.dp))
                        Text(draft.description, style = UpType.body, color = UpColors.TextMuted)
                    }
                    Spacer(Modifier.height(12.dp))
                    TaskStatusPill(details.copy(task = draft))
                }
                Box(
                    Modifier.size(40.dp).clip(CircleShape).clickable { modal = "title" }.semantics { contentDescription = "Edit title" },
                    contentAlignment = Alignment.Center,
                ) { UpIcon(R.drawable.ic_outline_edit_2, tint = UpColors.OnPrimarySoft, size = 20.dp) }
            }

            FieldRow(R.drawable.ic_kit_time, primary, "Task Time", formatDue(draft.dueAt)) { modal = "time" }
            if (category != null) {
                FieldRow(CategoryIcons.res(category.icon), Color(category.iconColor), "Task Category", category.name, tileBg = Color(category.color)) { modal = "category" }
            } else {
                FieldRow(R.drawable.ic_outline_tag, primary, "Task Category", "None") { modal = "category" }
            }
            FieldRow(R.drawable.ic_outline_flag, primary, "Task Priority", draft.priority?.let { "Priority $it" } ?: "Default") { modal = "priority" }

            SectionTitle("Sub-tasks", details.subtasks.size, Modifier.padding(top = 8.dp)) {
                ValuePill(onClick = { modal = "subtask" }) {
                    UpIcon(R.drawable.ic_kit_add, tint = UpColors.OnPrimarySoft, size = 16.dp)
                    Text("Add", style = UpType.label, color = UpColors.OnPrimarySoft)
                }
            }
            if (details.subtasks.isEmpty()) {
                Text("Break this task into smaller steps.", style = UpType.bodySm, color = UpColors.TextMuted)
            } else {
                Column(Modifier.fillMaxWidth().upCard().padding(vertical = 4.dp)) {
                    details.subtasks.forEach { s ->
                        Row(
                            Modifier.fillMaxWidth().heightIn(min = 48.dp).clickable { onUpdateSubTask(s.copy(done = !s.done)) }.padding(start = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            CheckCircle(s.done)
                            Spacer(Modifier.width(4.dp))
                            Text(
                                s.title, style = UpType.body, modifier = Modifier.weight(1f),
                                color = if (s.done) UpColors.TextMuted else UpColors.Text,
                                textDecoration = if (s.done) TextDecoration.LineThrough else null,
                            )
                            Box(
                                Modifier.size(44.dp).clip(CircleShape).clickable { onDeleteSubTask(s.id) }.semantics { contentDescription = "Delete sub-task" },
                                contentAlignment = Alignment.Center,
                            ) { UpIcon(R.drawable.ic_close, tint = UpColors.TextMuted, size = 18.dp) }
                        }
                    }
                }
            }

            Row(
                Modifier.fillMaxWidth().upCard().clickable { modal = "delete" }.padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                IconTile(R.drawable.ic_outline_trash, UpColors.Error)
                Spacer(Modifier.width(12.dp))
                Text("Delete Task", style = UpType.body, color = UpColors.Error)
            }
            Spacer(Modifier.height(8.dp))
        }
        PrimaryButton(
            "Save Changes",
            onClick = { onSave(draft); onClose() },
            enabled = changed,
            modifier = Modifier.fillMaxWidth().padding(horizontal = UpDimens.ScreenX, vertical = 16.dp),
        )
    }

    when (modal) {
        "title" -> EditTitleDialog(draft, onDismiss = { modal = null }) { t, d ->
            draft = draft.copy(title = t, description = d); modal = null
        }
        "time" -> DateTimeFlow(
            draft.dueAt,
            onDismiss = { modal = null },
            onPicked = { draft = draft.copy(dueAt = it); modal = null },
            finalText = "Edit",
            onClear = { draft = draft.copy(dueAt = null); modal = null },
        )
        "category" -> CategoryDialog(
            categories, draft.categoryId,
            onDismiss = { modal = null },
            onSave = { draft = draft.copy(categoryId = it); modal = null },
            onCreateNew = { modal = null; onCreateCategory() },
            onDelete = onDeleteCategory,
            confirmText = "Edit",
        )
        "priority" -> PriorityDialog(draft.priority, onDismiss = { modal = null }, onSave = { draft = draft.copy(priority = it); modal = null }, confirmText = "Edit", title = "Edit Task Priority")
        "subtask" -> TextInputDialog("Add Sub-task", "", "Sub-task title", "Add", onDismiss = { modal = null }) {
            onAddSubTask(it); modal = null
        }
        "delete" -> ConfirmDialog(
            "Delete Task", "Are you sure you want to delete this task?\nTask title: ${draft.title}", "Delete",
            onDismiss = { modal = null },
            onConfirm = { modal = null; onDelete() },
        )
        "discard" -> ConfirmDialog(
            "Discard changes?", "You have unsaved changes to this task.", "Discard",
            cancelText = "Keep editing",
            onDismiss = { modal = null },
            onConfirm = { modal = null; onClose() },
        )
    }
}

/** The kit's select field: icon tile, small label, value and a chevron. */
@Composable
private fun FieldRow(icon: Int, accent: Color, label: String, value: String, tileBg: Color? = null, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().heightIn(min = 63.dp).upCard().clickable(onClick = onClick).padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconTile(icon, accent, size = 28.dp, background = tileBg)
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(label, style = UpType.micro, color = UpColors.TextMuted)
            Spacer(Modifier.height(2.dp))
            Text(value, style = UpType.body.copy(fontSize = 15.sp))
        }
        UpIcon(R.drawable.ic_kit_arrow_down, size = 20.dp)
    }
}

/** "Edit Task title" modal: title field plus description. */
@Composable
private fun EditTitleDialog(task: TaskEntity, onDismiss: () -> Unit, onSave: (String, String) -> Unit) {
    var title by remember { mutableStateOf(task.title) }
    var description by remember { mutableStateOf(task.description) }
    UpDialog("Edit Task title", onDismiss, "Edit", onConfirm = { onSave(title.trim(), description.trim()) }, confirmEnabled = title.isNotBlank()) {
        Column(Modifier.padding(horizontal = 6.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            UpTextField(title, { title = it }, "Task title", background = Color.Transparent)
            UpTextField(description, { description = it }, "Description", background = Color.Transparent, maxHeight = 160.dp, singleLine = false,
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp))
        }
    }
}

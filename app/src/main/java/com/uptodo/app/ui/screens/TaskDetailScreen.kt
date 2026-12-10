package com.uptodo.app.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import com.uptodo.app.ui.components.PrimaryButton
import com.uptodo.app.ui.components.PriorityDialog
import com.uptodo.app.ui.components.Shape4
import com.uptodo.app.ui.components.SquareIconButton
import com.uptodo.app.ui.components.TextInputDialog
import com.uptodo.app.ui.components.UpDialog
import com.uptodo.app.ui.components.UpIcon
import com.uptodo.app.ui.components.UpTextField
import com.uptodo.app.ui.components.ValuePill
import com.uptodo.app.ui.components.formatDue
import com.uptodo.app.ui.theme.UpColors
import com.uptodo.app.ui.theme.UpType

/**
 * 28–35 Task screen. Changes are collected in a draft and saved with "Edit Task";
 * sub-tasks and completion are saved right away.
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
        Box(Modifier.fillMaxSize().background(UpColors.Bg))
        return
    }
    val context = LocalContext.current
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

    Column(Modifier.fillMaxSize().background(UpColors.Bg).statusBarsPadding().navigationBarsPadding()) {
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 24.dp)) {
            Spacer(Modifier.height(11.dp))
            Row(Modifier.fillMaxWidth()) {
                SquareIconButton(R.drawable.ic_close, onClose)
                Spacer(Modifier.weight(1f))
                SquareIconButton(R.drawable.ic_outline_repeat, {
                    onDuplicate()
                    Toast.makeText(context, "Task duplicated", Toast.LENGTH_SHORT).show()
                })
            }
            Spacer(Modifier.height(13.dp))
            Row(verticalAlignment = Alignment.Top) {
                CheckCircle(draft.completed, Modifier.padding(top = 0.dp)) {
                    val done = !draft.completed
                    draft = draft.copy(completed = done, completedAt = if (done) System.currentTimeMillis() else null)
                }
                Spacer(Modifier.width(5.dp))
                Column(Modifier.weight(1f).padding(top = 5.dp)) {
                    Text(
                        draft.title, style = UpType.header.copy(lineHeight = 26.sp),
                        textDecoration = if (draft.completed) TextDecoration.LineThrough else null,
                    )
                    if (draft.description.isNotBlank()) {
                        Spacer(Modifier.height(15.dp))
                        Text(draft.description, style = UpType.body, color = UpColors.TextMuted)
                    }
                }
                Box(Modifier.size(48.dp).clip(Shape4).clickable { modal = "title" }, contentAlignment = Alignment.Center) {
                    UpIcon(R.drawable.ic_outline_edit_2)
                }
            }
            Spacer(Modifier.height(38.dp))
            DetailRow(R.drawable.ic_outline_timer, "Task Time :") {
                ValuePill(onClick = { modal = "time" }) { Text(formatDue(draft.dueAt), style = UpType.caption) }
            }
            DetailRow(R.drawable.ic_outline_tag, "Task Category :") {
                ValuePill(onClick = { modal = "category" }) {
                    if (category != null) {
                        UpIcon(CategoryIcons.res(category.icon), tint = Color(category.color), size = 24.dp)
                        Text(category.name, style = UpType.caption)
                    } else {
                        Text("None", style = UpType.caption)
                    }
                }
            }
            DetailRow(R.drawable.ic_outline_flag, "Task Priority :") {
                ValuePill(onClick = { modal = "priority" }) { Text(draft.priority?.toString() ?: "Default", style = UpType.caption) }
            }
            DetailRow(R.drawable.ic_outline_hierarchy, "Sub - Task") {
                ValuePill(onClick = { modal = "subtask" }) { Text("Add Sub - Task", style = UpType.caption) }
            }
            details.subtasks.forEach { s ->
                Row(
                    Modifier.fillMaxWidth().padding(start = 20.dp).clip(Shape4).clickable { onUpdateSubTask(s.copy(done = !s.done)) },
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    CheckCircle(s.done)
                    Text(
                        s.title, style = UpType.body, modifier = Modifier.weight(1f),
                        color = if (s.done) UpColors.TextMuted else UpColors.Text,
                        textDecoration = if (s.done) TextDecoration.LineThrough else null,
                    )
                    Box(Modifier.size(40.dp).clip(Shape4).clickable { onDeleteSubTask(s.id) }, contentAlignment = Alignment.Center) {
                        UpIcon(R.drawable.ic_close, tint = UpColors.TextMuted, size = 18.dp)
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
            Row(
                Modifier.clip(Shape4).clickable { modal = "delete" }.padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                UpIcon(R.drawable.ic_outline_trash, tint = UpColors.Error)
                Spacer(Modifier.width(11.dp))
                Text("Delete Task", style = UpType.body, color = UpColors.Error)
            }
            Spacer(Modifier.height(24.dp))
        }
        PrimaryButton(
            "Edit Task",
            onClick = { onSave(draft); onClose() },
            enabled = changed,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 16.dp),
        )
    }

    when (modal) {
        "title" -> EditTitleDialog(draft, onDismiss = { modal = null }) { t, d ->
            draft = draft.copy(title = t, description = d); modal = null
        }
        "time" -> DateTimeFlow(draft.dueAt, onDismiss = { modal = null }, onPicked = { draft = draft.copy(dueAt = it); modal = null }, finalText = "Edit")
        "category" -> CategoryDialog(
            categories, draft.categoryId,
            onDismiss = { modal = null },
            onSave = { draft = draft.copy(categoryId = it); modal = null },
            onCreateNew = { modal = null; onCreateCategory() },
            onDelete = onDeleteCategory,
            confirmText = "Edit",
        )
        "priority" -> PriorityDialog(draft.priority, onDismiss = { modal = null }, onSave = { draft = draft.copy(priority = it); modal = null }, confirmText = "Edit", title = "Edit Task Priority")
        "subtask" -> TextInputDialog("Add Sub - Task", "", "Sub-task title", "Add", onDismiss = { modal = null }) {
            onAddSubTask(it); modal = null
        }
        "delete" -> ConfirmDialog(
            "Delete Task", "Are You sure you want to delete this task?\nTask title : ${draft.title}", "Delete",
            onDismiss = { modal = null },
            onConfirm = { modal = null; onDelete() },
        )
    }
}

@Composable
private fun DetailRow(icon: Int, label: String, value: @Composable () -> Unit) {
    Row(Modifier.fillMaxWidth().padding(bottom = 30.dp), verticalAlignment = Alignment.CenterVertically) {
        UpIcon(icon)
        Spacer(Modifier.width(8.dp))
        Text(label, style = UpType.body, modifier = Modifier.weight(1f))
        value()
    }
}

/** "Edit Task title" modal: title field plus description. */
@Composable
private fun EditTitleDialog(task: TaskEntity, onDismiss: () -> Unit, onSave: (String, String) -> Unit) {
    var title by remember { mutableStateOf(task.title) }
    var description by remember { mutableStateOf(task.description) }
    UpDialog("Edit Task title", onDismiss, "Edit", onConfirm = { onSave(title.trim(), description.trim()) }, confirmEnabled = title.isNotBlank()) {
        Column(Modifier.padding(horizontal = 6.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            UpTextField(title, { title = it }, "Task title", background = Color.Transparent, height = 40.dp,
                contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 16.dp))
            UpTextField(description, { description = it }, "Description", background = Color.Transparent, height = null, singleLine = false,
                textStyle = UpType.body, contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 16.dp, vertical = 8.dp))
        }
    }
}

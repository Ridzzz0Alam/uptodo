package com.uptodo.app.data

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.provider.CalendarContract
import androidx.core.content.ContextCompat
import com.uptodo.app.notifications.Reminders
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class TaskRepository(
    private val context: Context,
    private val db: AppDatabase,
) {
    private val tasks = db.tasks()
    private val categories = db.categories()

    val allTasks: Flow<List<TaskWithDetails>> = tasks.observeAll()
    val allCategories: Flow<List<CategoryEntity>> = categories.observeAll()

    fun observeTask(id: Long): Flow<TaskWithDetails?> = tasks.observe(id)

    suspend fun getTask(id: Long): TaskEntity? = tasks.get(id)

    suspend fun addTask(task: TaskEntity, subtasks: List<String> = emptyList()): Long {
        val id = tasks.insert(task)
        subtasks.forEach { tasks.insertSubTask(SubTaskEntity(taskId = id, title = it)) }
        Reminders.sync(context, task.copy(id = id))
        return id
    }

    suspend fun updateTask(task: TaskEntity) {
        tasks.update(task)
        Reminders.sync(context, task)
    }

    suspend fun setCompleted(task: TaskEntity, completed: Boolean) {
        updateTask(task.copy(completed = completed, completedAt = if (completed) System.currentTimeMillis() else null))
    }

    suspend fun deleteTask(id: Long) {
        tasks.delete(id)
        Reminders.cancel(context, id)
    }

    suspend fun duplicateTask(details: TaskWithDetails): Long =
        addTask(
            details.task.copy(id = 0, completed = false, completedAt = null, createdAt = System.currentTimeMillis(), externalId = null),
            details.subtasks.map { it.title },
        )

    suspend fun addSubTask(taskId: Long, title: String) = tasks.insertSubTask(SubTaskEntity(taskId = taskId, title = title))
    suspend fun updateSubTask(subTask: SubTaskEntity) = tasks.updateSubTask(subTask)
    suspend fun deleteSubTask(id: Long) = tasks.deleteSubTask(id)

    suspend fun addCategory(name: String, icon: String, color: Long, iconColor: Long): Long =
        categories.insert(CategoryEntity(name = name, icon = icon, color = color, iconColor = iconColor, position = categories.maxPosition() + 1))

    suspend fun deleteCategory(category: CategoryEntity) = categories.delete(category)

    /** Re-arms reminders for every future task, e.g. after a reboot. */
    suspend fun rescheduleAll() {
        tasks.upcoming(System.currentTimeMillis()).forEach { Reminders.sync(context, it) }
    }

    /**
     * Imports events of the next 30 days from the calendars on this device (this includes the user's
     * Google Calendar when it is synced to the phone). Returns the number of new tasks.
     */
    suspend fun importFromDeviceCalendar(): Int = withContext(Dispatchers.IO) {
        if (ContextCompat.checkSelfPermission(context, Manifest.permission.READ_CALENDAR) != PackageManager.PERMISSION_GRANTED) {
            return@withContext 0
        }
        val now = System.currentTimeMillis()
        val end = now + 30L * 24 * 60 * 60 * 1000
        val uri = CalendarContract.Instances.CONTENT_URI.buildUpon().let {
            android.content.ContentUris.appendId(it, now)
            android.content.ContentUris.appendId(it, end)
            it.build()
        }
        val projection = arrayOf(
            CalendarContract.Instances.EVENT_ID,
            CalendarContract.Instances.TITLE,
            CalendarContract.Instances.DESCRIPTION,
            CalendarContract.Instances.BEGIN,
        )
        val existing = tasks.externalIds().toHashSet()
        var added = 0
        context.contentResolver.query(uri, projection, null, null, CalendarContract.Instances.BEGIN)?.use { c ->
            while (c.moveToNext()) {
                val externalId = "cal:${c.getLong(0)}:${c.getLong(3)}"
                if (externalId in existing) continue
                val title = c.getString(1)?.takeIf { it.isNotBlank() } ?: continue
                addTask(
                    TaskEntity(
                        title = title,
                        description = c.getString(2).orEmpty().take(500),
                        dueAt = c.getLong(3),
                        externalId = externalId,
                    ),
                )
                existing += externalId
                added++
            }
        }
        added
    }
}

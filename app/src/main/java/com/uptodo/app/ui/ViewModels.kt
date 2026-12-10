package com.uptodo.app.ui

import android.app.Application
import android.app.NotificationManager
import android.graphics.Bitmap
import android.graphics.ImageDecoder
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.uptodo.app.UpTodoApp
import com.uptodo.app.data.CategoryEntity
import com.uptodo.app.data.FocusSessionEntity
import com.uptodo.app.data.SubTaskEntity
import com.uptodo.app.data.TaskEntity
import com.uptodo.app.data.TaskWithDetails
import com.uptodo.app.data.UserState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.time.LocalDate
import java.time.ZoneId

private val Application.container get() = (this as UpTodoApp).container

class SessionViewModel(app: Application) : AndroidViewModel(app) {
    private val prefs = app.container.prefs

    val user: StateFlow<UserState> = prefs.state.stateIn(viewModelScope, SharingStarted.Eagerly, UserState())

    fun finishOnboarding() = viewModelScope.launch { prefs.setOnboardingDone() }
    fun register(username: String, password: String) = viewModelScope.launch { prefs.register(username.trim(), password) }
    suspend fun login(username: String, password: String): String? = prefs.login(username, password)
    fun loginWithBiometrics() = viewModelScope.launch { prefs.loginWithBiometrics() }
    fun logout() = viewModelScope.launch { prefs.logout() }
    fun setDisplayName(name: String) = viewModelScope.launch { prefs.setDisplayName(name.trim()) }
    suspend fun changePassword(old: String, new: String): String? = prefs.changePassword(old, new)
    fun setPrimaryColor(argb: Long) = viewModelScope.launch { prefs.setPrimaryColor(argb) }
    fun setFont(name: String) = viewModelScope.launch { prefs.setFont(name) }
    fun setThemeMode(name: String) = viewModelScope.launch { prefs.setThemeMode(name) }
    fun setSort(sort: String) = viewModelScope.launch { prefs.setSort(sort) }

    /** Copies the picked picture into app storage, scaled down, and makes it the avatar. */
    fun setAvatarFromUri(uri: Uri) = viewModelScope.launch {
        val app = getApplication<Application>()
        val ok = withContext(Dispatchers.IO) {
            runCatching {
                val src = ImageDecoder.createSource(app.contentResolver, uri)
                val bmp = ImageDecoder.decodeBitmap(src) { decoder, info, _ ->
                    val max = maxOf(info.size.width, info.size.height)
                    if (max > 512) decoder.setTargetSampleSize(max / 512)
                    decoder.allocator = ImageDecoder.ALLOCATOR_SOFTWARE
                }
                File(app.filesDir, "avatar.jpg").outputStream().use { bmp.compress(Bitmap.CompressFormat.JPEG, 90, it) }
            }.isSuccess
        }
        if (ok) prefs.setAvatar(File(app.filesDir, "avatar.jpg").absolutePath)
    }
}

/** Draft of the Add Task sheet. Kept in the ViewModel so it survives a trip to "Create new category". */
data class TaskDraft(
    val title: String = "",
    val description: String = "",
    val dueAt: Long? = null,
    val categoryId: Long? = null,
    val priority: Int? = null,
)

class TasksViewModel(app: Application) : AndroidViewModel(app) {
    private val repo = app.container.repository

    val tasks: StateFlow<List<TaskWithDetails>?> = repo.allTasks.stateIn(viewModelScope, SharingStarted.Eagerly, null)
    val categories: StateFlow<List<CategoryEntity>> = repo.allCategories.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    private val _draft = MutableStateFlow<TaskDraft?>(null)
    /** Non-null while the Add Task sheet is open. */
    val draft: StateFlow<TaskDraft?> = _draft.asStateFlow()

    /** Set after "Create new category" so the screen that asked for it can select it. */
    private val _createdCategory = MutableStateFlow<Long?>(null)
    val createdCategory: StateFlow<Long?> = _createdCategory.asStateFlow()

    fun openAddTask(date: LocalDate? = null) {
        val due = date?.takeIf { it != LocalDate.now() }?.atTime(9, 0)?.atZone(ZoneId.systemDefault())?.toInstant()?.toEpochMilli()
        _draft.value = TaskDraft(dueAt = due)
    }

    fun updateDraft(block: (TaskDraft) -> TaskDraft) = _draft.update { it?.let(block) }
    fun closeAddTask() { _draft.value = null }

    fun saveDraft() {
        val d = _draft.value ?: return
        if (d.title.isBlank()) return
        _draft.value = null
        viewModelScope.launch {
            repo.addTask(
                TaskEntity(
                    title = d.title.trim(),
                    description = d.description.trim(),
                    dueAt = d.dueAt,
                    categoryId = d.categoryId,
                    priority = d.priority,
                ),
            )
        }
    }

    fun setCompleted(task: TaskEntity, completed: Boolean) = viewModelScope.launch { repo.setCompleted(task, completed) }
    fun updateTask(task: TaskEntity) = viewModelScope.launch { repo.updateTask(task) }
    fun deleteTask(id: Long) = viewModelScope.launch { repo.deleteTask(id) }
    fun duplicateTask(details: TaskWithDetails) = viewModelScope.launch { repo.duplicateTask(details) }
    fun addSubTask(taskId: Long, title: String) = viewModelScope.launch { repo.addSubTask(taskId, title.trim()) }
    fun updateSubTask(subTask: SubTaskEntity) = viewModelScope.launch { repo.updateSubTask(subTask) }
    fun deleteSubTask(id: Long) = viewModelScope.launch { repo.deleteSubTask(id) }
    fun deleteCategory(category: CategoryEntity) = viewModelScope.launch { repo.deleteCategory(category) }

    fun createCategory(name: String, icon: String, color: Long, iconColor: Long) = viewModelScope.launch {
        val id = repo.addCategory(name.trim(), icon, color, iconColor)
        if (_draft.value != null) {
            // Asked for by the Add Task sheet.
            _draft.update { it?.copy(categoryId = id) }
        } else {
            // Asked for by the task screen, which picks it up from here.
            _createdCategory.value = id
        }
    }

    fun consumeCreatedCategory() { _createdCategory.value = null }

    suspend fun importFromCalendar(): Int = repo.importFromDeviceCalendar()
}

class FocusViewModel(app: Application) : AndroidViewModel(app) {
    private val prefs = app.container.prefs
    private val focusDao = app.container.database.focus()

    /** Sessions of the last 14 days, enough for "This Week" and "Last Week". */
    val sessions: StateFlow<List<FocusSessionEntity>> = focusDao
        .observeSince(LocalDate.now().minusDays(14).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli())
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    private val notificationManager get() = getApplication<Application>().getSystemService(NotificationManager::class.java)

    fun canSilenceNotifications(): Boolean = notificationManager.isNotificationPolicyAccessGranted

    fun start() = viewModelScope.launch {
        prefs.setFocusStartedAt(System.currentTimeMillis())
        if (canSilenceNotifications()) {
            prefs.setDndPreviousFilter(notificationManager.currentInterruptionFilter)
            notificationManager.setInterruptionFilter(NotificationManager.INTERRUPTION_FILTER_PRIORITY)
        }
    }

    fun stop(startedAt: Long) = viewModelScope.launch {
        val now = System.currentTimeMillis()
        if (now - startedAt >= 1000) focusDao.insert(FocusSessionEntity(startedAt = startedAt, endedAt = now))
        prefs.setFocusStartedAt(null)
        val previous = prefs.dndPreviousFilter()
        if (previous != null && canSilenceNotifications()) {
            notificationManager.setInterruptionFilter(previous)
        }
        prefs.setDndPreviousFilter(null)
    }
}

package com.uptodo.app

import android.app.Application
import com.uptodo.app.data.AppDatabase
import com.uptodo.app.data.TaskRepository
import com.uptodo.app.data.UserPrefs
import com.uptodo.app.notifications.Reminders
import com.uptodo.app.widget.TasksWidget
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.launch

class AppContainer(app: Application) {
    val database = AppDatabase.build(app)
    val prefs = UserPrefs(app)
    val repository = TaskRepository(app, database)
}

class UpTodoApp : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
        Reminders.createChannel(this)
        keepWidgetsUpdated()
    }

    /** Redraws the home screen widgets whenever tasks or the settings they show change. */
    private fun keepWidgetsUpdated() {
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
        scope.launch {
            combine(container.repository.allTasks, container.prefs.state) { tasks, user ->
                listOf(tasks, user.loggedIn, user.primaryColor)
            }
                .distinctUntilChanged()
                .drop(1)
                .collect { runCatching { TasksWidget.refresh(this@UpTodoApp) } }
        }
    }
}

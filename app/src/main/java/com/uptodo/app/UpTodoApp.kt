package com.uptodo.app

import android.app.Application
import com.uptodo.app.data.AppDatabase
import com.uptodo.app.data.TaskRepository
import com.uptodo.app.data.UserPrefs
import com.uptodo.app.notifications.Reminders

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
    }
}

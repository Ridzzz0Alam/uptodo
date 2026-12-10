package com.uptodo.app.widget

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.ColorFilter
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.Image
import androidx.glance.ImageProvider
import androidx.glance.action.ActionParameters
import androidx.glance.action.actionParametersOf
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.action.ActionCallback
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.appwidget.action.actionStartActivity
import androidx.glance.appwidget.appWidgetBackground
import androidx.glance.appwidget.cornerRadius
import androidx.glance.appwidget.lazy.LazyColumn
import androidx.glance.appwidget.lazy.items
import androidx.glance.appwidget.provideContent
import androidx.glance.appwidget.updateAll
import androidx.glance.background
import androidx.glance.color.ColorProvider
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.size
import androidx.glance.layout.width
import androidx.glance.semantics.contentDescription
import androidx.glance.semantics.semantics
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import com.uptodo.app.MainActivity
import com.uptodo.app.R
import com.uptodo.app.UpTodoApp
import com.uptodo.app.data.TaskWithDetails
import com.uptodo.app.data.UserState
import com.uptodo.app.notifications.Reminders
import com.uptodo.app.ui.theme.DarkPalette
import com.uptodo.app.ui.theme.LightPalette
import com.uptodo.app.ui.theme.UpColors
import com.uptodo.app.ui.theme.UpPalette
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

/** Extra on MainActivity's intent: open the Add Task sheet. */
const val EXTRA_ADD_TASK = "com.uptodo.app.ADD_TASK"

private val taskIdKey = ActionParameters.Key<Long>("task_id")
private val timeFmt = DateTimeFormatter.ofPattern("HH:mm", Locale.ENGLISH)
private val dayFmt = DateTimeFormatter.ofPattern("MMM d", Locale.ENGLISH)

/**
 * Home screen widget: today's pending tasks (overdue and undated ones too, like Home's "Today"
 * filter). The ring completes a task, the row opens it, "+" opens Add Task.
 */
class TasksWidget : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val container = (context.applicationContext as UpTodoApp).container
        provideContent {
            val user by container.prefs.state.collectAsState(initial = UserState())
            val tasks by container.repository.allTasks.collectAsState(initial = null)
            WidgetContent(context, user, tasks)
        }
    }

    companion object {
        /** Redraws every placed widget, e.g. after tasks change. */
        suspend fun refresh(context: Context) = TasksWidget().updateAll(context)
    }
}

class TasksWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = TasksWidget()
}

/** Marks a task completed from the widget. */
class CompleteTaskAction : ActionCallback {
    override suspend fun onAction(context: Context, glanceId: GlanceId, parameters: ActionParameters) {
        val id = parameters[taskIdKey] ?: return
        val repo = (context.applicationContext as UpTodoApp).container.repository
        repo.getTask(id)?.let { repo.setCompleted(it, true) }
        TasksWidget.refresh(context)
    }
}

/**
 * Colours for the widget: the app's colour on its light palette when the phone is in light mode and
 * its dark palette in dark mode. Widgets follow the phone's theme (not the app's Theme setting) because
 * the launcher draws them, and some launchers recolour light widgets in dark mode anyway.
 */
private class WidgetColors(user: UserState) {
    private val primaryColor = user.primaryColor?.let { Color(it) } ?: UpColors.DefaultPrimary

    private fun pick(f: (UpPalette) -> Color): ColorProvider = ColorProvider(day = f(LightPalette), night = f(DarkPalette))

    val bg = pick { it.bg }
    val card = pick { if (it.isDark) it.surface else it.surface2 }
    val text = pick { it.text }
    val muted = pick { it.textMuted }
    val primary = ColorProvider(primaryColor)
    val time = pick { lerp(primaryColor, if (it.isDark) Color.White else it.surface, if (it.isDark) 0.35f else 0.3f) }
    val soft = pick { lerp(it.surface, primaryColor, if (it.isDark) 0.22f else 0.11f) }
    val error = ColorProvider(UpColors.Error)
    val white = ColorProvider(Color.White)
}

private fun openAppIntent(context: Context): Intent =
    Intent(context, MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)

private fun TaskWithDetails.isForToday(today: LocalDate, zone: ZoneId): Boolean {
    if (task.completed) return false
    val due = task.dueAt ?: return true
    return !Instant.ofEpochMilli(due).atZone(zone).toLocalDate().isAfter(today)
}

@Composable
private fun WidgetContent(context: Context, user: UserState, tasks: List<TaskWithDetails>?) {
    val c = WidgetColors(user)
    val zone = ZoneId.systemDefault()
    val today = LocalDate.now()
    val todays = tasks.orEmpty().filter { it.isForToday(today, zone) }
        .sortedWith(compareBy(nullsLast()) { it.task.dueAt })

    Column(
        GlanceModifier.fillMaxSize().appWidgetBackground().cornerRadius(24.dp).background(c.bg).padding(14.dp),
    ) {
        // Header: title and count (opens the app), "+" (opens Add Task).
        Row(GlanceModifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Column(GlanceModifier.defaultWeight().clickable(actionStartActivity(openAppIntent(context)))) {
                Text("Today", style = TextStyle(color = c.text, fontSize = 18.sp, fontWeight = FontWeight.Bold))
                val sub = when {
                    !user.loaded || tasks == null -> ""
                    !user.loggedIn -> "UpTodo"
                    todays.isEmpty() -> "All done"
                    else -> "${todays.size} task${if (todays.size == 1) "" else "s"} left"
                }
                Text(sub, style = TextStyle(color = c.muted, fontSize = 12.sp))
            }
            if (user.loggedIn) {
                Box(
                    GlanceModifier.size(40.dp).cornerRadius(14.dp).background(c.primary)
                        .clickable(actionStartActivity(openAppIntent(context).putExtra(EXTRA_ADD_TASK, true).setData(Uri.parse("uptodo://add"))))
                        .semantics { contentDescription = "Add task" },
                    contentAlignment = Alignment.Center,
                ) {
                    Image(ImageProvider(R.drawable.ic_kit_add), contentDescription = null, colorFilter = ColorFilter.tint(c.white), modifier = GlanceModifier.size(22.dp))
                }
            }
        }
        Spacer(GlanceModifier.height(10.dp))

        when {
            !user.loaded || tasks == null -> Unit
            !user.loggedIn -> Message("Log in to UpTodo to see your tasks.", c, context)
            todays.isEmpty() -> Message("Nothing left for today. Tap + to add a task.", c, context)
            else -> LazyColumn(GlanceModifier.fillMaxSize()) {
                items(todays, itemId = { it.task.id }) { t ->
                    Column {
                        TaskRow(context, t, c, today, zone)
                        Spacer(GlanceModifier.height(6.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun Message(text: String, c: WidgetColors, context: Context) {
    Box(
        GlanceModifier.fillMaxSize().cornerRadius(16.dp).background(c.card).padding(12.dp)
            .clickable(actionStartActivity(openAppIntent(context))),
        contentAlignment = Alignment.Center,
    ) { Text(text, style = TextStyle(color = c.muted, fontSize = 13.sp)) }
}

@Composable
private fun TaskRow(context: Context, item: TaskWithDetails, c: WidgetColors, today: LocalDate, zone: ZoneId) {
    val t = item.task
    val due = t.dueAt?.let { Instant.ofEpochMilli(it).atZone(zone) }
    val overdue = t.dueAt != null && t.dueAt < System.currentTimeMillis()
    val whenText = when {
        due == null -> null
        due.toLocalDate() == today -> due.format(timeFmt)
        else -> "${due.format(dayFmt)} · ${due.format(timeFmt)}"
    }
    val open = openAppIntent(context).putExtra(Reminders.EXTRA_TASK_ID, t.id).setData(Uri.parse("uptodo://task/${t.id}"))

    Row(
        GlanceModifier.fillMaxWidth().cornerRadius(16.dp).background(c.card).padding(start = 4.dp, end = 12.dp, top = 8.dp, bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            GlanceModifier.size(36.dp)
                .clickable(actionRunCallback<CompleteTaskAction>(actionParametersOf(taskIdKey to t.id)))
                .semantics { contentDescription = "Complete ${t.title}" },
            contentAlignment = Alignment.Center,
        ) {
            Image(ImageProvider(R.drawable.ic_widget_ring), contentDescription = null, colorFilter = ColorFilter.tint(c.primary), modifier = GlanceModifier.size(22.dp))
        }
        Spacer(GlanceModifier.width(4.dp))
        Column(GlanceModifier.defaultWeight().clickable(actionStartActivity(open))) {
            Text(t.title, style = TextStyle(color = c.text, fontSize = 14.sp, fontWeight = FontWeight.Medium), maxLines = 1)
            val meta = listOfNotNull(
                if (overdue) "Overdue" else null,
                whenText,
                item.category?.name,
            ).joinToString(" · ")
            if (meta.isNotEmpty()) {
                Text(meta, style = TextStyle(color = if (overdue) c.error else c.time, fontSize = 11.sp), maxLines = 1)
            }
        }
        t.priority?.let { p ->
            Spacer(GlanceModifier.width(6.dp))
            Box(GlanceModifier.cornerRadius(7.dp).background(c.soft).padding(horizontal = 6.dp, vertical = 2.dp)) {
                Text("P$p", style = TextStyle(color = c.primary, fontSize = 10.sp, fontWeight = FontWeight.Medium))
            }
        }
    }
}

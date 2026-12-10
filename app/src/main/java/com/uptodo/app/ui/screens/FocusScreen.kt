package com.uptodo.app.ui.screens

import android.app.AppOpsManager
import android.app.usage.UsageStatsManager
import android.content.Context
import android.content.Intent
import android.graphics.drawable.Drawable
import android.net.Uri
import android.os.Process
import android.provider.Settings
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.Canvas
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.drawable.toBitmap
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import com.uptodo.app.R
import com.uptodo.app.data.FocusSessionEntity
import com.uptodo.app.ui.components.ConfirmDialog
import com.uptodo.app.ui.components.DropdownChip
import com.uptodo.app.ui.components.PrimaryButton
import com.uptodo.app.ui.components.ShapeCard
import com.uptodo.app.ui.components.ShapePill
import com.uptodo.app.ui.components.SectionTitle
import com.uptodo.app.ui.components.TopBar
import com.uptodo.app.ui.components.upCard
import com.uptodo.app.ui.theme.UpDimens
import androidx.compose.foundation.shape.CircleShape
import com.uptodo.app.ui.components.UpIcon
import com.uptodo.app.ui.components.short
import com.uptodo.app.ui.theme.UpColors
import com.uptodo.app.ui.theme.UpType
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.ZoneId
import java.time.temporal.TemporalAdjusters
import kotlin.math.ceil

private fun formatDuration(ms: Long): String {
    val totalMin = ms / 60000
    val h = totalMin / 60
    val m = totalMin % 60
    return when {
        h == 0L -> "${m}m"
        m == 0L -> "${h}h"
        else -> "${h}h ${m}m"
    }
}

/** 44–45 Focus Mode: timer ring, weekly overview and today's app usage. */
@Composable
fun FocusScreen(
    focusStartedAt: Long?,
    sessions: List<FocusSessionEntity>,
    canSilence: () -> Boolean,
    onStart: () -> Unit,
    onStop: (Long) -> Unit,
    contentPadding: PaddingValues,
) {
    val context = LocalContext.current
    var now by remember { mutableLongStateOf(System.currentTimeMillis()) }
    var askDnd by remember { mutableStateOf(false) }
    LaunchedEffect(focusStartedAt) {
        while (focusStartedAt != null) {
            now = System.currentTimeMillis()
            delay(250)
        }
    }
    val elapsed = if (focusStartedAt != null) (now - focusStartedAt).coerceAtLeast(0) else 0L
    val secs = elapsed / 1000
    val timerText = if (secs >= 3600) "%d:%02d:%02d".format(secs / 3600, secs / 60 % 60, secs % 60) else "%02d:%02d".format(secs / 60, secs % 60)

    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState())
            .padding(bottom = contentPadding.calculateBottomPadding() + 16.dp),
    ) {
        TopBar("Focus Mode", onBack = null)
        Spacer(Modifier.height(20.dp))
        Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            val primary = MaterialTheme.colorScheme.primary
            val track = UpColors.TimerTrack
            Box(Modifier.size(240.dp).upCard(CircleShape))
            // The ring fills once per hour of focus.
            val progress = (elapsed % 3_600_000L) / 3_600_000f
            Canvas(Modifier.size(200.dp)) {
                val stroke = 14.dp.toPx()
                val inset = stroke / 2
                val arcSize = androidx.compose.ui.geometry.Size(size.width - stroke, size.height - stroke)
                val topLeft = androidx.compose.ui.geometry.Offset(inset, inset)
                drawArc(track, 0f, 360f, false, topLeft, arcSize, style = Stroke(stroke))
                if (focusStartedAt != null) {
                    drawArc(primary, -90f, 360f * progress, false, topLeft, arcSize, style = Stroke(stroke, cap = StrokeCap.Round))
                }
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(timerText, style = UpType.timer)
                Text(if (focusStartedAt == null) "Ready" else "Focusing", style = UpType.caption, color = UpColors.TextMuted)
            }
        }
        Spacer(Modifier.height(24.dp))
        Text(
            "While your focus mode is on, all of your notifications will be off",
            style = UpType.body.copy(lineHeight = 20.sp), color = UpColors.TextMuted, textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 40.dp),
        )
        Spacer(Modifier.height(24.dp))
        Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            if (focusStartedAt == null) {
                PrimaryButton("Start Focusing", { if (canSilence()) onStart() else askDnd = true }, Modifier.width(220.dp))
            } else {
                PrimaryButton("Stop Focusing", { onStop(focusStartedAt) }, Modifier.width(220.dp))
            }
        }
        Spacer(Modifier.height(36.dp))
        WeeklyOverview(sessions, focusStartedAt, now)
        Spacer(Modifier.height(30.dp))
        AppUsage()
    }

    if (askDnd) {
        ConfirmDialog(
            "Silence notifications",
            "To turn notifications off while you focus, allow UpTodo to change Do Not Disturb. You can also start without it.",
            "Allow",
            onDismiss = { askDnd = false },
            cancelText = "Start anyway",
            onCancel = { askDnd = false; onStart() },
            onConfirm = {
                askDnd = false
                context.startActivity(Intent(Settings.ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS))
            },
        )
    }
}

@Composable
private fun WeeklyOverview(sessions: List<FocusSessionEntity>, runningSince: Long?, now: Long) {
    var lastWeek by remember { mutableStateOf(false) }
    var menu by remember { mutableStateOf(false) }
    val zone = ZoneId.systemDefault()
    val weekStart = LocalDate.now().with(TemporalAdjusters.previousOrSame(DayOfWeek.SUNDAY)).minusWeeks(if (lastWeek) 1 else 0)
    val days = (0..6).map { weekStart.plusDays(it.toLong()) }
    val all = sessions + listOfNotNull(runningSince?.let { FocusSessionEntity(startedAt = it, endedAt = now) })
    val totals = days.map { d ->
        val from = d.atStartOfDay(zone).toInstant().toEpochMilli()
        val to = d.plusDays(1).atStartOfDay(zone).toInstant().toEpochMilli()
        all.sumOf { s -> (minOf(s.endedAt, to) - maxOf(s.startedAt, from)).coerceAtLeast(0) }
    }
    val maxHours = ceil((totals.maxOrNull() ?: 0L) / 3_600_000.0).toInt().coerceIn(6, 24)
    val today = LocalDate.now()
    val primary = MaterialTheme.colorScheme.primary

    Column(Modifier.padding(horizontal = UpDimens.ScreenX).upCard().padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Overview", style = UpType.title, modifier = Modifier.weight(1f))
            Box {
                DropdownChip(if (lastWeek) "Last Week" else "This Week", { menu = true })
                DropdownMenu(menu, { menu = false }, containerColor = UpColors.Surface) {
                    DropdownMenuItem(text = { Text("This Week", style = UpType.body) }, onClick = { lastWeek = false; menu = false })
                    DropdownMenuItem(text = { Text("Last Week", style = UpType.body) }, onClick = { lastWeek = true; menu = false })
                }
            }
        }
        Spacer(Modifier.height(20.dp))
        val barAreaHeight = 172.dp
        val labelHeight = 18.dp
        val primaryFg = UpColors.OnPrimarySoft
        Row(Modifier.fillMaxWidth()) {
            Column(
                Modifier.padding(top = labelHeight).height(barAreaHeight),
                verticalArrangement = Arrangement.SpaceBetween,
            ) {
                (maxHours downTo 1).forEach { Text("${it}h", style = UpType.caption, color = UpColors.TextMuted) }
                Spacer(Modifier.height(1.dp))
            }
            Spacer(Modifier.width(8.dp))
            Row(Modifier.weight(1f).height(barAreaHeight + labelHeight), verticalAlignment = Alignment.Bottom) {
                days.forEachIndexed { i, d ->
                    val fraction = (totals[i] / (maxHours * 3_600_000f)).coerceIn(0f, 1f)
                    Column(
                        Modifier.weight(1f).fillMaxHeight(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Bottom,
                    ) {
                        Box(Modifier.height(labelHeight), contentAlignment = Alignment.BottomCenter) {
                            if (totals[i] >= 60_000) {
                                Text(
                                    formatDuration(totals[i]),
                                    style = UpType.caption.copy(fontSize = 9.sp, lineHeight = 12.sp),
                                    color = if (d == today) primaryFg else UpColors.TextMuted,
                                    maxLines = 1,
                                    softWrap = false,
                                )
                            }
                        }
                        Box(Modifier.height(barAreaHeight), contentAlignment = Alignment.BottomCenter) {
                            Box(
                                Modifier.width(22.dp).fillMaxHeight(fraction).clip(ShapePill)
                                    .background(if (d == today) primary else UpColors.ChartBar),
                            )
                        }
                    }
                }
            }
        }
        Box(Modifier.padding(start = 24.dp).fillMaxWidth().height(1.dp).background(UpColors.Border))
        Spacer(Modifier.height(6.dp))
        Row(Modifier.fillMaxWidth().padding(start = 24.dp)) {
            days.forEach { d ->
                Text(
                    d.dayOfWeek.short(), style = UpType.caption, color = if (d == today) primaryFg else UpColors.TextMuted,
                    textAlign = TextAlign.Center, modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

private data class AppUsageItem(val packageName: String, val label: String, val icon: Drawable?, val ms: Long)

private fun hasUsageAccess(context: Context): Boolean {
    val ops = context.getSystemService(AppOpsManager::class.java)
    return ops.unsafeCheckOpNoThrow(AppOpsManager.OPSTR_GET_USAGE_STATS, Process.myUid(), context.packageName) == AppOpsManager.MODE_ALLOWED
}

private fun loadUsage(context: Context): List<AppUsageItem> {
    val usm = context.getSystemService(UsageStatsManager::class.java)
    val start = LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()
    val pm = context.packageManager
    return usm.queryAndAggregateUsageStats(start, System.currentTimeMillis()).values
        .filter { it.totalTimeInForeground > 60_000 && it.packageName != context.packageName }
        .filter { pm.getLaunchIntentForPackage(it.packageName) != null }
        .sortedByDescending { it.totalTimeInForeground }
        .take(5)
        .mapNotNull { s ->
            runCatching {
                val info = pm.getApplicationInfo(s.packageName, 0)
                AppUsageItem(s.packageName, pm.getApplicationLabel(info).toString(), pm.getApplicationIcon(info), s.totalTimeInForeground)
            }.getOrNull()
        }
}

@Composable
private fun AppUsage() {
    val context = LocalContext.current
    var granted by remember { mutableStateOf(hasUsageAccess(context)) }
    val lifecycle = LocalLifecycleOwner.current.lifecycle
    var refresh by remember { mutableLongStateOf(0L) }
    DisposableEffect(lifecycle) {
        val obs = LifecycleEventObserver { _, e ->
            if (e == Lifecycle.Event.ON_RESUME) { granted = hasUsageAccess(context); refresh = System.currentTimeMillis() }
        }
        lifecycle.addObserver(obs)
        onDispose { lifecycle.removeObserver(obs) }
    }
    val items by produceState(emptyList<AppUsageItem>(), granted, refresh) {
        value = if (granted) withContext(Dispatchers.IO) { runCatching { loadUsage(context) }.getOrDefault(emptyList()) } else emptyList()
    }

    Column(Modifier.padding(horizontal = UpDimens.ScreenX), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        SectionTitle("Applications", items.size.takeIf { granted && it > 0 })
        if (!granted) {
            Column(Modifier.fillMaxWidth().upCard().padding(16.dp)) {
                Text("See how long you spend in other apps today.", style = UpType.body, color = UpColors.TextMuted)
                Spacer(Modifier.height(12.dp))
                PrimaryButton("Allow usage access", { context.startActivity(Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS)) }, Modifier.fillMaxWidth())
            }
        } else if (items.isEmpty()) {
            Text("No app usage recorded today.", style = UpType.bodySm, color = UpColors.TextMuted)
        }
        items.forEach { app ->
            Row(
                Modifier.fillMaxWidth().height(64.dp).upCard().padding(start = 14.dp, end = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                val bmp = remember(app.packageName) { app.icon?.toBitmap(84, 84)?.asImageBitmap() }
                if (bmp != null) Image(bmp, null, Modifier.size(28.dp).clip(androidx.compose.foundation.shape.RoundedCornerShape(6.dp)))
                Spacer(Modifier.width(11.dp))
                Column(Modifier.weight(1f)) {
                    Text(app.label, style = UpType.body, maxLines = 1)
                    Text("You spent ${formatDuration(app.ms)} on ${app.label} today", style = UpType.caption, color = UpColors.TextMuted, maxLines = 1)
                }
                Box(Modifier.width(1.dp).height(36.dp).background(UpColors.Border))
                Box(
                    Modifier.size(40.dp).clip(ShapeCard).clickable {
                        context.startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.parse("package:${app.packageName}")))
                    },
                    contentAlignment = Alignment.Center,
                ) { UpIcon(R.drawable.ic_outline_info_circle, tint = UpColors.OnPrimarySoft) }
            }
        }
    }
}

package com.uptodo.app.ui.screens

import android.Manifest
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.window.DialogWindowProvider
import androidx.core.content.FileProvider
import com.uptodo.app.R
import com.uptodo.app.data.UserState
import com.uptodo.app.ui.components.Avatar
import com.uptodo.app.ui.components.ChoiceDialog
import com.uptodo.app.ui.components.IconTile
import com.uptodo.app.ui.components.ShapeCard
import com.uptodo.app.ui.components.TextInputDialog
import com.uptodo.app.ui.components.TopBar
import com.uptodo.app.ui.components.UpDialog
import com.uptodo.app.ui.components.UpIcon
import com.uptodo.app.ui.components.UpTextField
import com.uptodo.app.ui.components.upCard
import com.uptodo.app.ui.theme.AppFont
import com.uptodo.app.ui.theme.ThemeMode
import com.uptodo.app.ui.theme.UpColors
import com.uptodo.app.ui.theme.UpDimens
import com.uptodo.app.ui.theme.UpType
import kotlinx.coroutines.launch
import java.io.File

@Composable
private fun SectionLabel(text: String) {
    Text(text, style = UpType.bodySm, color = UpColors.TextMuted, modifier = Modifier.padding(top = 20.dp, bottom = 10.dp, start = 4.dp))
}

/** A white card holding a group of settings rows. */
@Composable
fun SettingsGroup(content: @Composable () -> Unit) {
    Column(Modifier.fillMaxWidth().upCard().padding(vertical = 4.dp)) { content() }
}

/** Hairline divider between rows inside [SettingsGroup]. */
@Composable
fun SettingsDivider() {
    Box(Modifier.fillMaxWidth().padding(start = 62.dp, end = 14.dp).height(1.dp).background(UpColors.Border.copy(alpha = 0.55f)))
}

/** Settings list row: icon tile, label, optional trailing content, chevron. */
@Composable
fun SettingsRow(
    icon: Int,
    label: String,
    onClick: () -> Unit,
    color: Color = UpColors.Text,
    chevron: Boolean = true,
    value: String? = null,
    trailing: (@Composable () -> Unit)? = null,
) {
    val accent = if (color == UpColors.Text) MaterialTheme.colorScheme.primary else color
    Row(
        Modifier.fillMaxWidth().height(58.dp).clickable(onClick = onClick).padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconTile(icon, accent)
        Spacer(Modifier.width(14.dp))
        Text(label, style = UpType.body, color = color, modifier = Modifier.weight(1f))
        if (value != null) Text(value, style = UpType.bodySm, color = UpColors.TextMuted, modifier = Modifier.padding(end = 6.dp))
        if (trailing != null) {
            trailing()
            Spacer(Modifier.width(8.dp))
        }
        if (chevron) UpIcon(R.drawable.ic_outline_arrow_right, tint = UpColors.TextMuted, size = 18.dp)
    }
}

/** 46–49 Profile. */
@Composable
fun ProfileScreen(
    user: UserState,
    tasksLeft: Int,
    tasksDone: Int,
    onAppSettings: () -> Unit,
    onChangeName: (String) -> Unit,
    onChangePassword: suspend (String, String) -> String?,
    onAvatarPicked: (Uri) -> Unit,
    onAbout: () -> Unit,
    onFaq: () -> Unit,
    onLogout: () -> Unit,
    contentPadding: PaddingValues,
) {
    val context = LocalContext.current
    var modal by remember { mutableStateOf<String?>(null) }

    val gallery = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri -> uri?.let(onAvatarPicked) }
    val documents = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri -> uri?.let(onAvatarPicked) }
    var cameraUri by rememberSaveable { mutableStateOf<Uri?>(null) }
    val camera = rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { ok -> if (ok) cameraUri?.let(onAvatarPicked) }

    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState())
            .padding(bottom = contentPadding.calculateBottomPadding() + 16.dp),
    ) {
        TopBar("Profile", onBack = null)
        Column(Modifier.padding(horizontal = UpDimens.ScreenX)) {
            Spacer(Modifier.height(12.dp))
            Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Box {
                    Avatar(user.avatarPath, user.avatarVersion, user.displayName, 88.dp, Modifier.clip(CircleShape).clickable { modal = "image" })
                    Box(
                        Modifier.align(Alignment.BottomEnd).size(28.dp).clip(CircleShape).background(UpColors.Surface).padding(3.dp)
                            .clip(CircleShape).background(MaterialTheme.colorScheme.primary).clickable { modal = "image" },
                        contentAlignment = Alignment.Center,
                    ) { UpIcon(R.drawable.ic_outline_camera, tint = Color.White, size = 13.dp) }
                }
                Spacer(Modifier.height(12.dp))
                Text(user.displayName, style = UpType.title)
            }
            Spacer(Modifier.height(20.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                StatBox(tasksLeft, if (tasksLeft == 1) "Task left" else "Tasks left", UpColors.Todo, R.drawable.ic_kit_document, Modifier.weight(1f))
                StatBox(tasksDone, if (tasksDone == 1) "Task done" else "Tasks done", MaterialTheme.colorScheme.primary, R.drawable.ic_check, Modifier.weight(1f))
            }
            SectionLabel("Settings")
            SettingsGroup {
                SettingsRow(R.drawable.ic_outline_setting_2, "App Settings", onAppSettings)
            }
            SectionLabel("Account")
            SettingsGroup {
                SettingsRow(R.drawable.ic_outline_user, "Change account name", { modal = "name" })
                SettingsDivider()
                SettingsRow(R.drawable.ic_outline_key, "Change account password", { modal = "password" })
                SettingsDivider()
                SettingsRow(R.drawable.ic_outline_camera, "Change account image", { modal = "image" })
            }
            SectionLabel("UpTodo")
            SettingsGroup {
                SettingsRow(R.drawable.ic_outline_menu, "About Us", onAbout)
                SettingsDivider()
                SettingsRow(R.drawable.ic_outline_info_circle, "FAQ", onFaq)
                SettingsDivider()
                SettingsRow(R.drawable.ic_outline_flash, "Help & Feedback", {
                    val send = Intent(Intent.ACTION_SEND).setType("text/plain")
                        .putExtra(Intent.EXTRA_SUBJECT, "UpTodo feedback")
                    context.startActivity(Intent.createChooser(send, "Send feedback"))
                })
                SettingsDivider()
                SettingsRow(R.drawable.ic_outline_like, "Support Us", {
                    val share = Intent(Intent.ACTION_SEND).setType("text/plain")
                        .putExtra(Intent.EXTRA_TEXT, "I'm organising my day with UpTodo, a simple to-do app.")
                    context.startActivity(Intent.createChooser(share, "Share UpTodo"))
                })
            }
            Spacer(Modifier.height(20.dp))
            SettingsGroup {
                SettingsRow(R.drawable.ic_outline_logout, "Log out", onLogout, color = UpColors.Error, chevron = false)
            }
        }
    }

    when (modal) {
        "name" -> TextInputDialog("Change account name", user.displayName, "Your name", "Edit", onDismiss = { modal = null }) {
            onChangeName(it); modal = null
        }
        "password" -> ChangePasswordDialog(onDismiss = { modal = null }, onSave = onChangePassword)
        "image" -> ImageSourceSheet(
            onDismiss = { modal = null },
            onCamera = {
                modal = null
                val dir = File(context.cacheDir, "camera").apply { mkdirs() }
                val file = File(dir, "avatar_${System.currentTimeMillis()}.jpg")
                val uri = FileProvider.getUriForFile(context, "${context.packageName}.files", file)
                cameraUri = uri
                runCatching { camera.launch(uri) }.onFailure { Toast.makeText(context, "No camera app found", Toast.LENGTH_SHORT).show() }
            },
            onGallery = { modal = null; gallery.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) },
            onDrive = { modal = null; documents.launch(arrayOf("image/*")) },
        )
    }
}

@Composable
private fun StatBox(count: Int, label: String, accent: Color, icon: Int, modifier: Modifier) {
    Row(modifier.upCard().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
        IconTile(icon, accent)
        Spacer(Modifier.width(12.dp))
        Column {
            Text("$count", style = UpType.title)
            Text(label, style = UpType.caption, color = UpColors.TextMuted)
        }
    }
}

@Composable
private fun ChangePasswordDialog(onDismiss: () -> Unit, onSave: suspend (String, String) -> String?) {
    var old by remember { mutableStateOf("") }
    var new by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    UpDialog("Change account Password", onDismiss, "Edit", confirmEnabled = old.isNotEmpty() && new.isNotEmpty(), onConfirm = {
        if (new.length < 6) { error = "New password must be at least 6 characters."; return@UpDialog }
        scope.launch {
            error = onSave(old, new)
            if (error == null) {
                Toast.makeText(context, "Password changed", Toast.LENGTH_SHORT).show()
                onDismiss()
            }
        }
    }) {
        Column(Modifier.padding(horizontal = 6.dp)) {
            Text("Enter old password", style = UpType.bodySm, color = UpColors.TextMuted)
            Spacer(Modifier.height(8.dp))
            UpTextField(old, { old = it; error = null }, "Old password", password = true, background = Color.Transparent)
            Spacer(Modifier.height(16.dp))
            Text("Enter new password", style = UpType.bodySm, color = UpColors.TextMuted)
            Spacer(Modifier.height(8.dp))
            UpTextField(new, { new = it; error = null }, "New password", password = true, background = Color.Transparent)
            error?.let { Text(it, style = UpType.bodySm, color = UpColors.Error, modifier = Modifier.padding(top = 8.dp)) }
        }
    }
}

/** "Change account Image" action sheet from the bottom. */
@Composable
private fun ImageSourceSheet(onDismiss: () -> Unit, onCamera: () -> Unit, onGallery: () -> Unit, onDrive: () -> Unit) {
    Dialog(onDismissRequest = onDismiss, properties = DialogProperties(usePlatformDefaultWidth = false)) {
        val view = LocalView.current
        val dim = if (UpColors.IsDark) 0.74f else 0.45f
        SideEffect { (view.parent as? DialogWindowProvider)?.window?.setDimAmount(dim) }
        val primary = MaterialTheme.colorScheme.primary
        Box(Modifier.fillMaxSize().clickable(interactionSource = null, indication = null, onClick = onDismiss), contentAlignment = Alignment.BottomCenter) {
            Column(
                Modifier.fillMaxWidth().clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)).background(UpColors.Surface)
                    .clickable(interactionSource = null, indication = null) {}
                    .navigationBarsPadding().padding(horizontal = 22.dp).padding(top = 12.dp, bottom = 20.dp),
            ) {
                Box(Modifier.align(Alignment.CenterHorizontally).size(width = 40.dp, height = 4.dp).clip(CircleShape).background(UpColors.Border))
                Spacer(Modifier.height(14.dp))
                Text("Change account image", style = UpType.title, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp))
                Box(Modifier.fillMaxWidth().height(1.dp).background(UpColors.Border))
                Spacer(Modifier.height(8.dp))
                listOf(
                    Triple(R.drawable.ic_outline_camera, "Take picture", onCamera),
                    Triple(R.drawable.ic_kit_document, "Import from gallery", onGallery),
                    Triple(R.drawable.ic_outline_import, "Import from Google Drive", onDrive),
                ).forEach { (icon, label, action) ->
                    Row(
                        Modifier.fillMaxWidth().clip(ShapeCard).clickable(onClick = action).padding(horizontal = 6.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        IconTile(icon, primary)
                        Spacer(Modifier.width(14.dp))
                        Text(label, style = UpType.body)
                    }
                }
            }
        }
    }
}

/** 50 Settings. */
@Composable
fun SettingsScreen(
    user: UserState,
    onBack: () -> Unit,
    onPrimaryColor: (Long) -> Unit,
    onFont: (AppFont) -> Unit,
    onThemeMode: (ThemeMode) -> Unit,
    onImportCalendar: suspend () -> Int,
) {
    val themeMode = ThemeMode.entries.firstOrNull { it.name == user.themeMode } ?: ThemeMode.Light
    val font = AppFont.entries.firstOrNull { it.name == user.font } ?: AppFont.Lexend
    val primary = MaterialTheme.colorScheme.primary
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var modal by remember { mutableStateOf<String?>(null) }
    val runImport: () -> Unit = {
        scope.launch {
            val n = onImportCalendar()
            Toast.makeText(context, if (n == 0) "No new events to import" else "Imported $n event${if (n == 1) "" else "s"} as tasks", Toast.LENGTH_LONG).show()
        }
    }
    val calendarPermission = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) runImport() else Toast.makeText(context, "Calendar permission is needed to import events", Toast.LENGTH_LONG).show()
    }

    Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()) {
        TopBar("Settings", onBack)
        Column(Modifier.verticalScroll(rememberScrollState()).padding(horizontal = UpDimens.ScreenX).padding(bottom = 32.dp)) {
            SectionLabel("Appearance")
            SettingsGroup {
                SettingsRow(R.drawable.ic_theme, "Theme", { modal = "theme" }, value = themeMode.label)
                SettingsDivider()
                SettingsRow(
                    R.drawable.ic_outline_brush, "Change app color", { modal = "color" },
                    trailing = { Box(Modifier.size(20.dp).clip(CircleShape).background(primary).border(1.5.dp, UpColors.Border, CircleShape)) },
                )
                SettingsDivider()
                SettingsRow(R.drawable.ic_outline_text, "Change app typography", { modal = "font" }, value = font.label.substringBefore(" ("))
                SettingsDivider()
                SettingsRow(R.drawable.ic_outline_language_square, "Change app language", { modal = "language" }, value = "English")
            }
            SectionLabel("Widget")
            SettingsGroup {
                SettingsRow(R.drawable.ic_outline_home_2, "Add widget to home screen", {
                    val manager = android.appwidget.AppWidgetManager.getInstance(context)
                    val provider = android.content.ComponentName(context, com.uptodo.app.widget.TasksWidgetReceiver::class.java)
                    if (manager.isRequestPinAppWidgetSupported) {
                        manager.requestPinAppWidget(provider, null, null)
                    } else {
                        Toast.makeText(context, "Long-press your home screen, tap Widgets and pick UpTodo.", Toast.LENGTH_LONG).show()
                    }
                })
            }
            SectionLabel("Import")
            SettingsGroup {
                SettingsRow(R.drawable.ic_outline_import, "Import from Google calendar", { calendarPermission.launch(Manifest.permission.READ_CALENDAR) })
            }
        }
    }

    when (modal) {
        "color" -> {
            var chosen by remember { mutableStateOf(primary) }
            UpDialog("Change app color", { modal = null }, "Save", onConfirm = { onPrimaryColor(chosen.toArgb().toLong() and 0xFFFFFFFFL); modal = null }) {
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    UpColors.PrimaryChoices.chunked(4).forEach { row ->
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                            row.forEach { c ->
                                val isSel = c.toArgb() == chosen.toArgb()
                                Box(
                                    Modifier.size(48.dp).clip(CircleShape).background(c)
                                        .border(if (isSel) 2.5.dp else 1.dp, if (isSel) UpColors.Text else UpColors.Border.copy(alpha = 0.4f), CircleShape)
                                        .clickable { chosen = c },
                                    contentAlignment = Alignment.Center,
                                ) {
                                    if (isSel) UpIcon(R.drawable.ic_check, tint = Color.White)
                                }
                            }
                        }
                    }
                }
            }
        }
        "theme" -> {
            val modes = ThemeMode.entries
            ChoiceDialog("Theme", modes.map { it.label }, modes.indexOf(themeMode), { modal = null }) { onThemeMode(modes[it]); modal = null }
        }
        "font" -> {
            val fonts = AppFont.entries
            val selected = fonts.indexOf(font)
            ChoiceDialog("Change app typography", fonts.map { it.label }, selected, { modal = null }) { onFont(fonts[it]); modal = null }
        }
        "language" -> UpDialog("Change app language", { modal = null }, confirmText = null, cancelText = "Close") {
            Text("English", style = UpType.body, modifier = Modifier.padding(horizontal = 8.dp))
            Spacer(Modifier.height(8.dp))
            Text("UpTodo is only available in English for now.", style = UpType.bodySm, color = UpColors.TextMuted, modifier = Modifier.padding(horizontal = 8.dp))
        }
    }
}

/** About US and FAQ pages. */
@Composable
fun InfoScreen(kind: String, onBack: () -> Unit) {
    val (title, entries) = if (kind == "faq") {
        "FAQ" to listOf(
            "How do I add a task?" to "Tap the + button at the bottom. Type a title, then use the timer, tag and flag icons to set a time, category and priority, and tap send.",
            "How do I complete a task?" to "Tap the circle on the left of a task card. Completed tasks move to the Completed list.",
            "Will I get reminders?" to "Yes. When a task has a time, UpTodo notifies you at that time.",
            "How do I make a new category?" to "In the category picker, tap Create New. Long-press a category to delete it.",
            "What does Focus Mode do?" to "It times your focus sessions and turns on Do Not Disturb while it runs, if you allow it. Your focus time shows in the weekly overview.",
            "Where is my data stored?" to "Everything stays on this phone. UpTodo has no server.",
        )
    } else {
        "About Us" to listOf(
            "UpTodo" to "A simple to-do list to manage your tasks, build a daily routine and stay focused. Choose a light or dark look in Settings.",
            "Version" to "1.0",
        )
    }
    Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding()) {
        TopBar(title, onBack)
        Column(
            Modifier.verticalScroll(rememberScrollState()).padding(horizontal = UpDimens.ScreenX, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            entries.forEach { (q, a) ->
                Column(Modifier.fillMaxWidth().upCard().padding(16.dp)) {
                    Text(q, style = UpType.label)
                    Spacer(Modifier.height(6.dp))
                    Text(a, style = UpType.body.copy(lineHeight = 20.sp), color = UpColors.TextMuted)
                }
            }
        }
    }
}

package com.uptodo.app

import android.Manifest
import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.uptodo.app.notifications.Reminders
import com.uptodo.app.ui.FocusViewModel
import com.uptodo.app.ui.SessionViewModel
import com.uptodo.app.ui.TasksViewModel
import com.uptodo.app.ui.components.AddTaskSheet
import com.uptodo.app.ui.components.BottomNav
import com.uptodo.app.ui.components.BottomNavHeight
import com.uptodo.app.ui.components.upBackground
import com.uptodo.app.ui.theme.ThemeMode
import com.uptodo.app.ui.theme.isDarkMode
import com.uptodo.app.widget.EXTRA_ADD_TASK
import com.uptodo.app.ui.components.Tab
import com.uptodo.app.ui.screens.CalendarScreen
import com.uptodo.app.ui.screens.CreateCategoryScreen
import com.uptodo.app.ui.screens.FocusScreen
import com.uptodo.app.ui.screens.HomeScreen
import com.uptodo.app.ui.screens.InfoScreen
import com.uptodo.app.ui.screens.IntroScreen
import com.uptodo.app.ui.screens.LoginScreen
import com.uptodo.app.ui.screens.OnboardingScreen
import com.uptodo.app.ui.screens.ProfileScreen
import com.uptodo.app.ui.screens.RegisterScreen
import com.uptodo.app.ui.screens.SettingsScreen
import com.uptodo.app.ui.screens.StartScreen
import com.uptodo.app.ui.screens.TaskDetailScreen
import com.uptodo.app.ui.screens.iconColorFor
import com.uptodo.app.ui.theme.AppFont
import com.uptodo.app.ui.theme.UpColors
import com.uptodo.app.ui.theme.UpTodoTheme
import kotlinx.coroutines.flow.MutableStateFlow
import java.time.LocalDate

class MainActivity : FragmentActivity() {
    /** Task to open, from a reminder notification. */
    private val pendingTaskId = MutableStateFlow<Long?>(null)
    /** Set when the widget's "+" opened the app: show the Add Task sheet. */
    private val pendingAddTask = MutableStateFlow(false)

    override fun onCreate(savedInstanceState: Bundle?) {
        val splash = installSplashScreen()
        super.onCreate(savedInstanceState)
        val transparent = android.graphics.Color.TRANSPARENT
        val defaultStyle = SystemBarStyle.light(transparent, transparent)
        enableEdgeToEdge(statusBarStyle = defaultStyle, navigationBarStyle = defaultStyle)
        handleIntent(intent)
        setContent {
            val session: SessionViewModel = viewModel()
            val user by session.user.collectAsStateWithLifecycle()
            splash.setKeepOnScreenCondition { !user.loaded }
            val dark = isDarkMode(ThemeMode.entries.firstOrNull { it.name == user.themeMode } ?: ThemeMode.Light)
            LaunchedEffect(dark) {
                val t = android.graphics.Color.TRANSPARENT
                val style = if (dark) SystemBarStyle.dark(t) else SystemBarStyle.light(t, t)
                enableEdgeToEdge(statusBarStyle = style, navigationBarStyle = style)
            }
            UpTodoTheme(
                primary = user.primaryColor?.let { Color(it) } ?: UpColors.DefaultPrimary,
                font = AppFont.entries.firstOrNull { it.name == user.font } ?: AppFont.Lexend,
                dark = dark,
            ) {
                if (user.loaded) {
                    val openTask by pendingTaskId.collectAsStateWithLifecycle()
                    val openAdd by pendingAddTask.collectAsStateWithLifecycle()
                    AppNavigation(
                        session, openTask, onTaskOpened = { pendingTaskId.value = null },
                        openAdd = openAdd, onAddOpened = { pendingAddTask.value = false },
                    )
                } else {
                    Box(Modifier.fillMaxSize().upBackground())
                }
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        handleIntent(intent)
    }

    private fun handleIntent(intent: Intent?) {
        val id = intent?.getLongExtra(Reminders.EXTRA_TASK_ID, -1) ?: -1
        if (id >= 0) pendingTaskId.value = id
        if (intent?.getBooleanExtra(EXTRA_ADD_TASK, false) == true) pendingAddTask.value = true
    }
}

private object Routes {
    const val INTRO = "intro"
    const val ONBOARDING = "onboarding"
    const val START = "start"
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val MAIN = "main"
    const val TASK = "task/{id}"
    const val NEW_CATEGORY = "category/new"
    const val SETTINGS = "settings"
    const val INFO = "info/{kind}"
    fun task(id: Long) = "task/$id"
    fun info(kind: String) = "info/$kind"
}

private fun NavHostController.goClearing(route: String) = navigate(route) {
    popUpTo(0) { inclusive = true }
    launchSingleTop = true
}

@Composable
private fun AppNavigation(
    session: SessionViewModel,
    openTask: Long?,
    onTaskOpened: () -> Unit,
    openAdd: Boolean,
    onAddOpened: () -> Unit,
) {
    val nav = rememberNavController()
    val user by session.user.collectAsStateWithLifecycle()
    val tasksVm: TasksViewModel = viewModel()
    val focusVm: FocusViewModel = viewModel()

    // Leave the auth flow once logged in; return to the start screen after logging out.
    LaunchedEffect(user.loggedIn) {
        val current = nav.currentDestination?.route ?: return@LaunchedEffect
        if (user.loggedIn && current in setOf(Routes.LOGIN, Routes.REGISTER, Routes.START)) nav.goClearing(Routes.MAIN)
        if (!user.loggedIn && current !in setOf(Routes.INTRO, Routes.ONBOARDING, Routes.START, Routes.LOGIN, Routes.REGISTER)) nav.goClearing(Routes.START)
    }
    val backStackEntry by nav.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    LaunchedEffect(openTask, user.loggedIn, currentRoute) {
        if (openTask != null && user.loggedIn && currentRoute != null && currentRoute != Routes.INTRO) {
            nav.navigate(Routes.task(openTask))
            onTaskOpened()
        }
    }
    // The widget's "+": go back to the tabs and open the Add Task sheet.
    LaunchedEffect(openAdd, user.loggedIn, currentRoute) {
        if (openAdd && user.loggedIn && currentRoute != null && currentRoute != Routes.INTRO) {
            if (currentRoute != Routes.MAIN) nav.popBackStack(Routes.MAIN, inclusive = false)
            tasksVm.openAddTask()
            onAddOpened()
        }
    }

    NavHost(
        nav, startDestination = Routes.INTRO,
        modifier = Modifier.fillMaxSize().upBackground(),
        enterTransition = { fadeIn() }, exitTransition = { fadeOut() },
        popEnterTransition = { fadeIn() }, popExitTransition = { fadeOut() },
    ) {
        composable(Routes.INTRO) {
            IntroScreen {
                nav.goClearing(
                    when {
                        user.loggedIn -> Routes.MAIN
                        !user.onboardingDone -> Routes.ONBOARDING
                        else -> Routes.START
                    },
                )
            }
        }
        composable(Routes.ONBOARDING) {
            OnboardingScreen { session.finishOnboarding(); nav.goClearing(Routes.START) }
        }
        composable(Routes.START) {
            StartScreen(onLogin = { nav.navigate(Routes.LOGIN) }, onRegister = { nav.navigate(Routes.REGISTER) })
        }
        composable(Routes.LOGIN) {
            LoginScreen(
                hasAccount = user.hasAccount,
                onBack = { nav.popBackStack() },
                onLogin = { u, p -> session.login(u, p) },
                onBiometricLogin = { session.loginWithBiometrics() },
                onRegister = { nav.navigate(Routes.REGISTER) { popUpTo(Routes.START) } },
            )
        }
        composable(Routes.REGISTER) {
            RegisterScreen(
                hasAccount = user.hasAccount,
                onBack = { nav.popBackStack() },
                onRegister = { u, p -> session.register(u, p) },
                onLogin = { nav.navigate(Routes.LOGIN) { popUpTo(Routes.START) } },
            )
        }
        composable(Routes.MAIN) {
            MainShell(nav, session, tasksVm, focusVm)
        }
        composable(Routes.TASK, arguments = listOf(navArgument("id") { type = NavType.LongType })) { entry ->
            val id = entry.arguments?.getLong("id") ?: return@composable
            val details by tasksVm.tasks.collectAsStateWithLifecycle()
            val categories by tasksVm.categories.collectAsStateWithLifecycle()
            val created by tasksVm.createdCategory.collectAsStateWithLifecycle()
            val item = details?.firstOrNull { it.task.id == id }
            LaunchedEffect(details, item) {
                // The task was deleted (or never existed): leave the screen.
                if (details != null && item == null) nav.popBackStack()
            }
            TaskDetailScreen(
                details = item,
                categories = categories,
                createdCategory = created,
                onConsumeCreatedCategory = tasksVm::consumeCreatedCategory,
                onClose = { nav.popBackStack() },
                onSave = tasksVm::updateTask,
                onDelete = { tasksVm.deleteTask(id) },
                onDuplicate = { item?.let(tasksVm::duplicateTask) },
                onAddSubTask = { tasksVm.addSubTask(id, it) },
                onUpdateSubTask = tasksVm::updateSubTask,
                onDeleteSubTask = tasksVm::deleteSubTask,
                onCreateCategory = { nav.navigate(Routes.NEW_CATEGORY) },
                onDeleteCategory = tasksVm::deleteCategory,
            )
        }
        composable(Routes.NEW_CATEGORY) {
            CreateCategoryScreen(
                onCancel = { nav.popBackStack() },
                onCreate = { name, icon, color ->
                    tasksVm.createCategory(name, icon, color.toArgb().toLong() and 0xFFFFFFFFL, iconColorFor(color).toArgb().toLong() and 0xFFFFFFFFL)
                    nav.popBackStack()
                },
            )
        }
        composable(Routes.SETTINGS) {
            SettingsScreen(
                user = user,
                onBack = { nav.popBackStack() },
                onPrimaryColor = session::setPrimaryColor,
                onFont = { session.setFont(it.name) },
                onThemeMode = { session.setThemeMode(it.name) },
                onImportCalendar = tasksVm::importFromCalendar,
            )
        }
        composable(Routes.INFO, arguments = listOf(navArgument("kind") { type = NavType.StringType })) { entry ->
            InfoScreen(entry.arguments?.getString("kind").orEmpty(), onBack = { nav.popBackStack() })
        }
    }
}

/** The four tabs, bottom bar and the Add Task sheet. */
@Composable
private fun MainShell(nav: NavHostController, session: SessionViewModel, tasksVm: TasksViewModel, focusVm: FocusViewModel) {
    val user by session.user.collectAsStateWithLifecycle()
    val tasks by tasksVm.tasks.collectAsStateWithLifecycle()
    val categories by tasksVm.categories.collectAsStateWithLifecycle()
    val draft by tasksVm.draft.collectAsStateWithLifecycle()
    val sessions by focusVm.sessions.collectAsStateWithLifecycle()
    var tab by rememberSaveable { mutableStateOf(Tab.Index) }
    var calendarDay by rememberSaveable { mutableStateOf(LocalDate.now()) }
    val context = androidx.compose.ui.platform.LocalContext.current

    val notificationPermission = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { }
    LaunchedEffect(Unit) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != android.content.pm.PackageManager.PERMISSION_GRANTED
        ) notificationPermission.launch(Manifest.permission.POST_NOTIFICATIONS)
    }

    // Reminders need exact alarms; Android 12 asks the user for this in Settings.
    var exactAlarmAsked by rememberSaveable { mutableStateOf(false) }
    val needsExactAlarm = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S &&
        !context.getSystemService(android.app.AlarmManager::class.java).canScheduleExactAlarms()
    val hasUpcoming = tasks.orEmpty().any { !it.task.completed && (it.task.dueAt ?: 0) > System.currentTimeMillis() }
    if (needsExactAlarm && hasUpcoming && !exactAlarmAsked) {
        com.uptodo.app.ui.components.ConfirmDialog(
            title = "Allow reminders",
            message = "To remind you exactly when a task is due, allow UpTodo to set alarms and reminders.",
            confirmText = "Allow",
            cancelText = "Not now",
            onDismiss = { exactAlarmAsked = true },
            onConfirm = {
                exactAlarmAsked = true
                context.startActivity(
                    Intent(android.provider.Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM, android.net.Uri.parse("package:${context.packageName}")),
                )
            },
        )
    }

    val navBarBottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
    val bottomPadding = PaddingValues(bottom = BottomNavHeight + navBarBottom + 16.dp)
    Box(Modifier.fillMaxSize()) {
        Box(Modifier.fillMaxSize().statusBarsPadding()) {
            val list = tasks
            when (tab) {
                Tab.Index -> HomeScreen(
                    user = user,
                    tasks = list,
                    onToggle = { tasksVm.setCompleted(it.task, !it.task.completed) },
                    onOpen = { nav.navigate(Routes.task(it)) },
                    onSort = { session.setSort(it.key) },
                    onProfile = { tab = Tab.Profile },
                    contentPadding = bottomPadding,
                )
                Tab.Calendar -> CalendarScreen(
                    tasks = list.orEmpty(),
                    selected = calendarDay,
                    onSelect = { calendarDay = it },
                    onToggle = { tasksVm.setCompleted(it.task, !it.task.completed) },
                    onOpen = { nav.navigate(Routes.task(it)) },
                    contentPadding = bottomPadding,
                )
                Tab.Focus -> FocusScreen(
                    focusStartedAt = user.focusStartedAt,
                    sessions = sessions,
                    canSilence = focusVm::canSilenceNotifications,
                    onStart = { focusVm.start() },
                    onStop = { focusVm.stop(it) },
                    contentPadding = bottomPadding,
                )
                Tab.Profile -> ProfileScreen(
                    user = user,
                    tasksLeft = list.orEmpty().count { !it.task.completed },
                    tasksDone = list.orEmpty().count { it.task.completed },
                    onAppSettings = { nav.navigate(Routes.SETTINGS) },
                    onChangeName = session::setDisplayName,
                    onChangePassword = session::changePassword,
                    onAvatarPicked = { session.setAvatarFromUri(it) },
                    onAbout = { nav.navigate(Routes.info("about")) },
                    onFaq = { nav.navigate(Routes.info("faq")) },
                    onLogout = { session.logout() },
                    contentPadding = bottomPadding,
                )
            }
        }
        BottomNav(
            current = tab,
            onSelect = { tab = it },
            onAdd = { tasksVm.openAddTask(if (tab == Tab.Calendar) calendarDay else null) },
            modifier = Modifier.align(Alignment.BottomCenter),
        )
        draft?.let { d ->
            AddTaskSheet(
                draft = d,
                categories = categories,
                onChange = tasksVm::updateDraft,
                onDismiss = tasksVm::closeAddTask,
                onSave = tasksVm::saveDraft,
                onCreateCategory = { nav.navigate(Routes.NEW_CATEGORY) },
                onDeleteCategory = tasksVm::deleteCategory,
            )
        }
    }
}

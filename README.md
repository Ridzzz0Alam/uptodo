<div align="center">

# UpTodo

**A to-do and focus app for Android, built with Kotlin and Jetpack Compose.**

Plan your day, break tasks into sub-tasks, get reminded on time, focus without notifications,
and check off today's tasks from your home screen.

![Kotlin](https://img.shields.io/badge/Kotlin-2.4-7F52FF?logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?logo=jetpackcompose&logoColor=white)
![Android](https://img.shields.io/badge/Android-10%2B%20(API%2029)-34A853?logo=android&logoColor=white)
![Room](https://img.shields.io/badge/Room-2.8-2563EB)
![Glance](https://img.shields.io/badge/Glance-widget-2563EB)

<img src="docs/screenshots/banner.png" alt="UpTodo screens in light and dark mode" width="100%" />

</div>

---

## Contents

- [Overview](#overview)
- [Features](#features)
- [Screenshots](#screenshots)
- [Tech stack](#tech-stack)
- [Architecture](#architecture)
- [Data model](#data-model)
- [How it works](#how-it-works)
- [Project structure](#project-structure)
- [Getting started](#getting-started)
- [Permissions](#permissions)
- [Design](#design)
- [Limitations and roadmap](#limitations-and-roadmap)
- [Author](#author)

## Overview

UpTodo is a single-module Android app written entirely in Kotlin with Jetpack Compose. It keeps
everything on the device: tasks, categories and focus sessions live in a Room database, and the
account, theme and other settings live in DataStore. There is no backend and no network access.

Highlights:

- **Tasks with depth:** due date and time, category, priority 1–10, description and sub-tasks.
- **On-time reminders:** exact alarms that survive a reboot.
- **Focus mode:** a session timer that switches on Do Not Disturb, a weekly chart and per-app screen time.
- **Home screen widget:** today's tasks, with complete, open and add actions, built with Jetpack Glance.
- **Theming:** light and dark themes, a choice of accent colour and five typefaces.
- **Local account:** salted PBKDF2 password hashing and optional fingerprint login.

## Features

### Tasks
- Add a task from a bottom sheet with a title, description, date and time, category and priority.
- Sub-tasks with progress (`2/3`) shown on the task card.
- Task details: edit every field, tick sub-tasks, **duplicate** or **delete** a task.
- Priority **1–10 or None**; a date can be cleared with **Clear date**.
- Status pills: **To-do**, **Done** and **Overdue**.

### Organising
- **Home:** a progress card for today, search with a clear button, and two lists:
  - **Tasks**, filtered by Today, Tomorrow, This Week, All or Overdue
  - **Completed**, filtered by Completed Today or Completed
- **Sort** by time, priority or name.
- **Calendar:** a week strip with dots on days that have tasks, a month picker, a **Today** shortcut,
  and filters for All, To do and Completed.
- **Categories:** ten built-in ones (Grocery, Work, Sport, Design, University, Social, Music, Health,
  Movie, Home), plus your own with any icon and colour.
- **Import** events for the next 30 days from the phone's calendar, such as Google Calendar,
  without creating duplicates.

### Reminders
- A notification at each task's time. It uses `AlarmManager` exact alarms when the user allows them,
  and falls back to inexact ones otherwise.
- Reminders are rescheduled after a reboot and kept in sync whenever a task is edited, completed or deleted.
- Tapping a notification opens that task.

### Focus mode
- Start and stop a focus session. While it runs, the phone goes into **Do Not Disturb**
  (priority only), and the previous setting is restored when the session ends.
- A **weekly overview** chart shows focus time per day.
- **Applications:** today's screen time per app, read from `UsageStatsManager` once usage access is granted.

### Home screen widget
- A **"Today's tasks"** widget showing pending tasks that are due today, overdue or have no date.
- Tap the ring to **complete** a task, tap a row to **open** it, or tap **+** to go straight to **Add Task**.
- It updates live whenever data changes and follows the phone's light or dark mode.
- Add it from **Settings → Widget** (pin request) or from the launcher's widget list.

### Personalisation and account
- **Theme:** Light, Dark or Same as phone.
- **Accent colour:** blue by default, or pick another one.
- **Typeface:** Lexend Deca (default), Lato, system sans-serif, serif or monospace.
- **Profile:** a photo from the camera, gallery or files, or your initials; change your name or password.
- **Local account:** register and log in on the device; fingerprint login through `BiometricPrompt`.

## Screenshots

> These screenshots use a demo account with sample data, taken from the app running on a OnePlus 7 (Android 12).

### Getting started

| Onboarding | Welcome | Register | Empty state |
|:---:|:---:|:---:|:---:|
| <img src="docs/screenshots/onboarding.png" width="200" /> | <img src="docs/screenshots/welcome.png" width="200" /> | <img src="docs/screenshots/register.png" width="200" /> | <img src="docs/screenshots/home-empty.png" width="200" /> |

### Planning the day

| Home | Calendar | Task details | Add task |
|:---:|:---:|:---:|:---:|
| <img src="docs/screenshots/home.png" width="200" /> | <img src="docs/screenshots/calendar.png" width="200" /> | <img src="docs/screenshots/task-details.png" width="200" /> | <img src="docs/screenshots/add-task.png" width="200" /> |

| Choose category | Priority | Date picker | Focus mode |
|:---:|:---:|:---:|:---:|
| <img src="docs/screenshots/choose-category.png" width="200" /> | <img src="docs/screenshots/priority.png" width="200" /> | <img src="docs/screenshots/date-picker.png" width="200" /> | <img src="docs/screenshots/focus.png" width="200" /> |

| Focus overview | Profile | Settings | Widget |
|:---:|:---:|:---:|:---:|
| <img src="docs/screenshots/focus-overview.png" width="200" /> | <img src="docs/screenshots/profile.png" width="200" /> | <img src="docs/screenshots/settings.png" width="200" /> | <img src="docs/screenshots/widget.png" width="220" /> |

### Dark theme

| Splash | Home | Calendar | Task details |
|:---:|:---:|:---:|:---:|
| <img src="docs/screenshots/dark-splash.png" width="200" /> | <img src="docs/screenshots/dark-home.png" width="200" /> | <img src="docs/screenshots/dark-calendar.png" width="200" /> | <img src="docs/screenshots/dark-task-details.png" width="200" /> |

| Focus | Profile | Settings | Choose category |
|:---:|:---:|:---:|:---:|
| <img src="docs/screenshots/dark-focus.png" width="200" /> | <img src="docs/screenshots/dark-profile.png" width="200" /> | <img src="docs/screenshots/dark-settings.png" width="200" /> | <img src="docs/screenshots/dark-choose-category.png" width="200" /> |

## Tech stack

| Area | Library / tool | Version |
|---|---|---|
| Language | Kotlin (AGP built-in Kotlin support) | 2.4.21 |
| UI | Jetpack Compose (BOM), Material 3, Foundation | 2026.11.01 |
| Navigation | Navigation Compose | 2.10.2 |
| State | ViewModel, Lifecycle, Kotlin Coroutines and `StateFlow` | 2.11.1 |
| Database | Room, with KSP code generation and exported schemas | 2.8.5 |
| Settings | DataStore Preferences | 1.3.0 |
| Widget | Jetpack Glance (`glance-appwidget`) | 1.2.0 |
| Login | AndroidX Biometric | 1.4.0 |
| Splash | AndroidX Core SplashScreen | 1.2.0 |
| Build | Gradle (Kotlin DSL, version catalog), Android Gradle Plugin | 9.9 / 9.5.3 |
| Platform | `minSdk 29`, `targetSdk 37`, `compileSdk 37` | |

## Architecture

The app uses a layered design with a single source of truth: the UI observes `Flow`s from the
repository and DataStore, so every screen and the widget update as soon as data changes.

```mermaid
flowchart TB
    subgraph UI["UI · Jetpack Compose"]
        direction LR
        MA["MainActivity<br/>NavHost + tab shell"] --> Screens["Screens<br/>Home · Calendar · Focus · Profile<br/>Task details · Settings · Auth"]
        Screens --> Comp["Components<br/>+ UpTodoTheme"]
    end

    subgraph VM["State · ViewModels"]
        direction LR
        SVM["SessionViewModel<br/>account · theme · settings"]
        TVM["TasksViewModel<br/>tasks · categories · draft"]
        FVM["FocusViewModel<br/>focus sessions · DND"]
    end

    subgraph Data["Data · single source of truth"]
        direction LR
        Prefs[("DataStore<br/>UserPrefs")]
        Repo["TaskRepository"] --> Room[("Room<br/>uptodo.db")]
    end

    subgraph Sys["Android system services"]
        direction LR
        Alarm["AlarmManager<br/>reminders"]
        Cal["CalendarContract<br/>import"]
        NM["NotificationManager<br/>Do Not Disturb"]
        Widget["TasksWidget<br/>Jetpack Glance"]
    end

    UI -->|"user actions · collects StateFlow"| VM
    VM -->|"suspend calls · observes Flow"| Data
    Data -->|"reminders · calendar · DND · widget refresh"| Sys
```

Screens send user actions to the ViewModels and collect their `StateFlow`s. The ViewModels call the
repository and DataStore and expose their `Flow`s as state. The data layer talks to the system: it
keeps reminders in `AlarmManager` in sync, imports from `CalendarContract`, and refreshes the Glance
widget through `UpTodoApp`, which watches for data changes. The widget writes back through the same
repository when a task is completed from the home screen.

`UpTodoApp` holds a small manual dependency container (`AppContainer`: database, prefs and
repository) instead of a DI framework, which keeps the single-module app simple.

### Navigation

```mermaid
flowchart TB
    Intro(["Intro / splash"]) -->|first launch| Onboarding --> Start
    Intro -->|logged out| Start
    Start --> Login & Register
    Login -->|password or fingerprint| Main
    Register --> Main
    Intro -->|logged in| Main

    subgraph Main["Main · bottom navigation"]
        direction LR
        Home ~~~ Calendar ~~~ Focus ~~~ Profile
    end

    Main -->|tap a task| TaskDetails["Task details"]
    Main -->|"+ button"| AddTask["Add Task sheet"]
    AddTask --> NewCategory["New category"]
    Main -->|Profile| Settings & Info["About / FAQ"]

    Notification(["Reminder notification"]) -.-> TaskDetails
    WidgetRow(["Widget: task row"]) -.-> TaskDetails
    WidgetPlus(["Widget: + button"]) -.-> AddTask
```

## Data model

```mermaid
erDiagram
    CATEGORIES ||--o{ TASKS : "groups (SET NULL on delete)"
    TASKS ||--o{ SUBTASKS : "has (CASCADE on delete)"

    CATEGORIES {
        long id PK
        string name
        string icon "key into the icon set"
        long color "tile ARGB"
        long iconColor "icon ARGB"
        int position
    }
    TASKS {
        long id PK
        string title
        string description
        long dueAt "epoch ms, nullable"
        long categoryId FK
        int priority "1-10, nullable"
        boolean completed
        long completedAt
        long createdAt
        string externalId "calendar event id, unique"
    }
    SUBTASKS {
        long id PK
        long taskId FK
        string title
        boolean done
    }
    FOCUS_SESSIONS {
        long id PK
        long startedAt
        long endedAt
    }
```

The default categories are seeded when the database is created. The Room schema is exported to
`app/schemas/` so future migrations can be checked against it.

## How it works

### Adding a task

```mermaid
sequenceDiagram
    actor U as User
    participant S as Add Task sheet
    participant VM as TasksViewModel
    participant R as TaskRepository
    participant DB as Room
    participant A as AlarmManager
    participant W as Widget

    U->>S: title, date, category, priority
    S->>VM: saveDraft()
    VM->>R: addTask(task, subtasks)
    R->>DB: insert task + sub-tasks
    R->>A: Reminders.sync(task) — exact alarm at dueAt
    DB-->>VM: allTasks Flow emits
    VM-->>S: Home / Calendar recompose
    DB-->>W: UpTodoApp sees the change → TasksWidget.updateAll()
    Note over A: At dueAt, ReminderReceiver posts a notification<br/>that opens the task
```

### Completing a task from the widget

```mermaid
sequenceDiagram
    actor U as User
    participant W as TasksWidget (Glance)
    participant C as CompleteTaskAction
    participant R as TaskRepository
    participant DB as Room

    U->>W: tap the ring
    W->>C: actionRunCallback(task_id)
    C->>R: getTask(id) → setCompleted(true)
    R->>DB: update task, cancel its reminder
    C->>W: refresh
    DB-->>W: the task leaves the list, count updates
```

### Focus session

```mermaid
stateDiagram-v2
    [*] --> Ready
    Ready --> Focusing: Start Focusing<br/>save current DND filter,<br/>switch to priority-only
    Focusing --> Ready: Stop<br/>restore DND filter,<br/>save session to Room
    Focusing --> Focusing: app restarted<br/>(start time kept in DataStore)
```

### Account security
- Passwords are never stored. The app keeps a random salt and a **PBKDF2-HMAC-SHA256** hash
  (120,000 iterations, 256-bit key), and hashing runs off the main thread.
- Fingerprint login uses `BiometricPrompt` and only unlocks the existing local account.
- A profile photo is taken with the camera (through a `FileProvider`), picked from the gallery or picked from files.
  It is downscaled to at most 512 px and saved in app-private storage.

## Project structure

```
app/src/main/java/com/uptodo/app/
├── MainActivity.kt            # NavHost, tab shell, intents from notifications and the widget
├── UpTodoApp.kt               # Application + AppContainer, keeps the widget up to date
├── data/
│   ├── Database.kt            # Room entities, DAOs, AppDatabase (seeds categories)
│   ├── TaskRepository.kt      # tasks, sub-tasks, categories, calendar import, reminder sync
│   └── UserPrefs.kt           # DataStore: account (PBKDF2), theme, accent, font, focus state
├── notifications/
│   └── Reminders.kt           # exact alarms, notification channel, reminder and boot receivers
├── ui/
│   ├── ViewModels.kt          # Session, Tasks and Focus ViewModels
│   ├── theme/Theme.kt         # UpColors, UpType, UpDimens, light/dark palettes
│   ├── components/            # Basics, TaskViews (cards, nav, Add Task sheet), Dialogs
│   └── screens/               # Auth, Home, Calendar, Focus, TaskDetail, Profile/Settings, CreateCategory
└── widget/
    └── TasksWidget.kt         # Glance widget, receiver and complete action
```

## Getting started

### Requirements
- Android Studio with **AGP 9.5** support, or the Gradle wrapper (Gradle 9.9) on the command line
- JDK 17 or newer (the project targets Java 17)
- An Android 10+ (API 29) device or emulator

### Build and run

```bash
git clone git@github.com:Ridzzz0Alam/uptodo.git
cd uptodo

# Debug build
./gradlew :app:assembleDebug

# Install on a connected device (USB or wireless debugging)
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

Or open the project in Android Studio and press **Run**.

## Permissions

| Permission | Why |
|---|---|
| `POST_NOTIFICATIONS` | Task reminders (Android 13+) |
| `SCHEDULE_EXACT_ALARM` / `USE_EXACT_ALARM` | Reminders at the exact minute |
| `RECEIVE_BOOT_COMPLETED` | Reschedule reminders after a reboot |
| `USE_BIOMETRIC` | Fingerprint login |
| `READ_CALENDAR` | Import events from the phone's calendar (asked only when you import) |
| `ACCESS_NOTIFICATION_POLICY` | Turn on Do Not Disturb during focus sessions |
| `PACKAGE_USAGE_STATS` | Per-app screen time on the Focus screen (granted by the user in system settings) |
| `QUERY_ALL_PACKAGES` | Show app names and icons in that screen-time list |

The calendar, Do Not Disturb and usage-access permissions are requested only when you use the feature that needs them.

## Design

The UI combines two Figma Community kits:

- **Task management & to-do list app (Figma Community)**: the visual style, including
  light surfaces, soft shadows, colour glows and the Lexend Deca type.
- **UpTodo – Todo list app UI Kit (Figma Community)**: the feature set and the screens
  the first kit doesn't have (task details, focus, profile and settings, categories, dialogs).

Deliberate changes from the kits:

- The accent colour is blue `#2563EB` instead of the kit's purple. Tints are derived from the accent,
  so any accent colour the user picks still looks right.
- A full **dark theme** was added, alongside the default light theme.
- Screens the kits don't cover (the widget, the settings sections and the empty states) were built from
  the same components.

Fonts: Lexend Deca and Lato, both under the SIL Open Font License (see `third_party/`).

## Limitations and roadmap

- [ ] Accounts are local to the device: there's no cloud sync or backup yet.
- [ ] Google and Apple sign-in buttons are placeholders; they need a backend.
- [ ] The app is in English only, and there are no string translations yet.
- [ ] Recurring tasks
- [ ] Unit and UI tests (Room DAO tests, Compose UI tests)
- [ ] Release build with R8 and baseline profiles

## Author

**Ridzzz0Alam** · [GitHub](https://github.com/Ridzzz0Alam)

If you have feedback or ideas, feel free to open an issue.

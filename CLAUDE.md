# UpTodo (Android, Kotlin)

To-do app. Single `:app` module, Jetpack Compose. Features come from the UpTodo kit (design/uptodo-ui/),
the look from the task-management kit (task-management-ui/task-ui/).

## UI
Match the look to task-management-ui/task-ui/. Read task-management-ui/task-ui/CLAUDE.md first.
Deliberate differences from that kit:
- Primary colour is blue `#2563EB` (the kit is purple). Derive tints from the app colour (`UpColors.PrimarySoft`,
  `tint()`, `onTint()`); don't hard-code purple.
- Light theme is the default, plus a dark theme; Settings > Theme picks Light / Dark / Same as phone.
For screens the new kit lacks (task detail, focus, profile, settings…), keep UpTodo's features and build them from the new kit's elements.

## Build and run
- `./gradlew :app:assembleDebug` → `app/build/outputs/apk/debug/app-debug.apk`
- Install on the test phone (wireless debugging): `adb install -r app/build/outputs/apk/debug/app-debug.apk`
- Toolchain: AGP 9.5 (built-in Kotlin, no kotlin-android plugin), Kotlin 2.4, KSP 2.3, Gradle 9.9, compileSdk/targetSdk 37, minSdk 29.

## Layout
- `data/` – Room (`Database.kt`: categories, tasks, subtasks, focus sessions; default categories seeded on create),
  DataStore prefs (`UserPrefs.kt`: local account with PBKDF2 password hash, theme colour, font, focus state),
  `TaskRepository.kt` (also keeps reminders in sync, imports device calendar events).
- `notifications/Reminders.kt` – AlarmManager reminders at a task's time, boot re-scheduling.
- `ui/theme/Theme.kt` – tokens (`UpColors`, `UpType`, `UpDimens`); `LightPalette`/`DarkPalette`. Primary colour, font and theme are user settings.
- `ui/components/` – reusable pieces (`upBackground`, `upCard`, buttons, fields, `TopBar`, pills, `IconTile`, `ProgressRing`, modal `UpDialog`, priority/category/calendar/time dialogs, task card, bottom nav, Add Task sheet).
- `ui/screens/` – one file per section; `MainActivity.kt` holds navigation and the tab shell (also opens a task or the Add Task sheet from reminder/widget intents).
- `widget/TasksWidget.kt` – Glance home screen widget (today's tasks); `UpTodoApp` refreshes it when data changes.

## Assets
- `ic_nav_*`, `ic_kit_*`: from `task-management-ui/task-ui/assets/icons` (two-tone "bulk" icons keep per-path alpha).
- Other `ic_*`: Vuesax icons from `design/uptodo-ui/assets/icons`. The UpTodo kit's `outline-add.svg` is the rotated "×"; it is `ic_close`.
- Category icons `res/drawable/cat_*.xml` were extracted from `design/uptodo-ui/screens/23-…/screen.svg`.
- `img_kit_onboarding.png`: the new kit's 3D parts composed on a transparent background (its element PNG has a baked-in white background).
- Fonts: Lexend Deca Regular/SemiBold (default) and Lato in `res/font`.
- The kit's avatar photos are not used: the avatar shows initials until the user picks a photo.

## Not implemented (need a backend or external setup)
- Google/Apple sign-in buttons show a message; accounts are local to the device.
- App language: English only.

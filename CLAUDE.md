# UpTodo (Android, Kotlin)

To-do app built from the UpTodo Figma UI kit. Single `:app` module, Jetpack Compose, dark theme only.

## UI
Match all UI to the reference in design/uptodo-ui/. Read design/uptodo-ui/CLAUDE.md first.

## Build and run
- `./gradlew :app:assembleDebug` → `app/build/outputs/apk/debug/app-debug.apk`
- Install on the test phone (wireless debugging): `adb install -r app/build/outputs/apk/debug/app-debug.apk`
- Toolchain: AGP 9.5 (built-in Kotlin, no kotlin-android plugin), Kotlin 2.4, KSP 2.3, Gradle 9.9, compileSdk/targetSdk 37, minSdk 29.

## Layout
- `data/` – Room (`Database.kt`: categories, tasks, subtasks, focus sessions; default categories seeded on create),
  DataStore prefs (`UserPrefs.kt`: local account with PBKDF2 password hash, theme colour, font, focus state),
  `TaskRepository.kt` (also keeps reminders in sync, imports device calendar events).
- `notifications/Reminders.kt` – AlarmManager reminders at a task's time, boot re-scheduling.
- `ui/theme/Theme.kt` – tokens from `design/uptodo-ui/tokens` (`UpColors`, `UpType`, `UpDimens`). Primary colour and font are user settings.
- `ui/components/` – reusable pieces from `design/uptodo-ui/elements` (buttons, fields, modal `UpDialog`, priority/category/calendar/time dialogs, task card, bottom nav, Add Task sheet).
- `ui/screens/` – one file per section; `MainActivity.kt` holds navigation and the tab shell.

## Assets
- Vuesax icons: `res/drawable/ic_*.xml`, converted from `design/uptodo-ui/assets/icons`. The kit's `outline-add.svg` is the rotated "×"; it is `ic_close`, and `ic_outline_add` is the "+".
- Category icons `res/drawable/cat_*.xml` were extracted from `screens/23-…/screen.svg`.
- Illustrations are the kit's 3x PNGs in `drawable-xxhdpi`. Lato regular/bold in `res/font`.
- The kit's avatar photos are not used: the avatar shows initials until the user picks a photo.

## Not implemented (need a backend or external setup)
- Google/Apple sign-in buttons show a message; accounts are local to the device.
- App language: English only.

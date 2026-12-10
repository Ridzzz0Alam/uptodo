# UpTodo — Progress

Last updated: 2026-12-10

## Status
The whole app from the design kit (`design/uptodo-ui/`, 50 screens) is built and running on the test phone
(OnePlus 7, Android 12, wireless debugging). Debug build only; no release signing yet.

## Later on 2026-12-10
- [x] Blue launcher icon (white check on `@color/primary`), blue splash icon background
- [x] Polish pass: priority "None", "Clear date" in the date picker, clearable search, Calendar defaults to All
      with a "Today" pill, settings dividers, reworked focus chart (checked on the phone)
- [x] README.md for the portfolio: features, 23 screenshots (`docs/screenshots/`, taken from a demo account),
      tech stack, 6 Mermaid diagrams (architecture, navigation, data model, two flows, focus states)

## Home screen widget (2026-12-10)
- [x] `widget/TasksWidget.kt` (Jetpack Glance 1.2): "Today" with count, today's pending tasks (overdue and undated too),
      ring completes a task, row opens it, "+" opens the Add Task sheet; hidden behind a message when logged out
- [x] Follows the phone's light/dark mode with the app's colour (OxygenOS recolours light widgets in dark mode anyway)
- [x] Refreshed whenever tasks/login/colour change (`UpTodoApp.keepWidgetsUpdated`) and every 30 min
- [x] Settings > Widget > "Add widget to home screen" (pin request); picker preview layout `layout/widget_preview.xml`
- Tested on the phone: shows tasks, live update on add, "+" opens Add Task, row opens task, ring completes
- Not tested: widget in light mode (phone is in dark mode), logged-out state, midnight rollover

## Reskin (2026-12-10, merged into `main`)
The UI now follows the task-management kit (`task-management-ui/task-ui/`) instead of the UpTodo kit,
with every UpTodo feature kept. Changes from the kit, at the user's request:
- Primary colour is blue `#2563EB`, not the kit's purple; all tints are derived from the app colour.
- Light theme (the kit) is the default; a matching dark theme is kept. Settings > Theme: Light / Dark / Same as phone.

Done:
- [x] Tokens: palettes for light/dark, Lexend Deca (static Regular/SemiBold made from the Google Fonts variable font), kit type scale, radii, shadows
- [x] Blurred colour-blob background, white cards with soft shadows, buttons with a coloured glow
- [x] Kit icons converted (`ic_nav_*`, `ic_kit_*`); transparent onboarding illustration composed from the kit's 3D parts (`img_kit_onboarding`)
- [x] Onboarding = kit "Let's Start"; Start, Login, Register restyled (labelled field cards)
- [x] Home: greeting header, today's progress card, search, Tasks/Completed sections with count badges and filters, sort
- [x] Task card: category + icon tile, title, time, priority pill, status pill (To-do / Overdue / Done), completion ring
- [x] Calendar = kit Today's Tasks: 64×84 date chips, All / To do / Completed pills, month picker
- [x] Task screen built from kit field rows; Add Task sheet, dialogs, Focus, Profile, Settings, About/FAQ, New Category restyled
- [x] Bottom nav: tinted bar, two-tone/solid icons, raised "+" with glow

Checked on the phone (light and dark): Home, Calendar, Focus, Profile, Settings, Task screen, Add Task sheet,
priority/category/calendar dialogs; Onboarding, Start and Login via a temporary copy with its own data.
Not checked on the phone: Register, New Category, change-password and image dialogs, About/FAQ.

## Done (first build, UpTodo kit)

### Setup
- [x] Design kit moved to `design/uptodo-ui/`; root `CLAUDE.md` points to it
- [x] Android project: AGP 9.5.3, Kotlin 2.4.21, KSP 2.3.15, Gradle 9.9.1, compileSdk/targetSdk 37, minSdk 29
- [x] Theme from design tokens (colours, Lato font, type scale, radii, spacing)
- [x] 33 Vuesax icons + 11 category icons converted to vector drawables; illustrations, brand logos, launcher icon

### Screens (design ids in brackets)
- [x] Splash/intro (01), onboarding pager (02–04), start screen (05)
- [x] Login (06–08) with error messages, fingerprint login via system prompt (09–10)
- [x] Register (11–14) with validation; replacing an existing local account asks first
- [x] Home / Index (15, 22): search, pending filter (Today/Tomorrow/This Week/All/Overdue), completed filter, sort menu, empty state
- [x] Add Task sheet (16–21): title, description, date → time wheels, category grid, priority grid, send
- [x] Categories (23–27): choose, create (name, icon library, colour), long-press to delete
- [x] Task screen (28–35): edit title/description, time, category, priority, sub-tasks, delete, duplicate ("repeat" icon), Edit Task saves
- [x] Calendar (36–43): week strip with task dots, month picker, Today/Completed toggle, add task for selected day
- [x] Focus Mode (44–45): count-up timer ring, Do Not Disturb while focusing (if allowed), weekly chart, today's app usage (if allowed)
- [x] Profile (46–49): stats, change name/password/photo (camera, gallery, Google Drive picker), About, FAQ, feedback, share, log out
- [x] Settings (50): app colour, app font, language (English only), import from device/Google calendar

### Behaviour
- [x] Room database (categories, tasks, sub-tasks, focus sessions), 10 default categories seeded
- [x] Local account in DataStore, PBKDF2 password hash
- [x] Task reminders via AlarmManager + notification; tapping opens the task; re-scheduled after reboot
- [x] Prompt to allow exact alarms (Android 12 needs the user to turn it on)

## Tested on the phone
Onboarding, register, wrong/correct login, log out, add task with time/category/priority, create category,
sub-tasks, complete task, calendar, focus timer, profile, settings colour dialog.

## Not yet tested on the phone
- A reminder notification actually firing
- Camera / gallery / Drive photo picker
- Calendar import
- Usage access and Do Not Disturb permission flows
- Fingerprint prompt itself

## Known gaps / decisions
- Google/Apple sign-in buttons only show a message (needs Google Cloud OAuth setup and a backend)
- Fingerprint uses Android's system prompt, not the design's custom sheet (required to read fingerprints)
- Avatar shows initials until a photo is picked (kit sample photos not used)
- App language is English only; strings are hard-coded in Kotlin, not in `strings.xml`
- Text fields use Compose's older value-based `BasicTextField` (deprecation warnings only)
- Git: github.com/Ridzzz0Alam/uptodo (`main`)

## Next ideas
- Fix the stale comment in `UserPrefs.kt` (~line 40): says "salted SHA-256", code uses PBKDF2
- Check the splash screen and the widget in light mode on the phone
- Test the untested flows above on the phone
- Move strings to `strings.xml` (needed for translations)
- Release build with signing
- Unit tests for filters, date formatting and repository

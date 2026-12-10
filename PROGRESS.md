# UpTodo — Progress

Last updated: 2026-12-09

## Status
The whole app from the design kit (`design/uptodo-ui/`, 50 screens) is built and running on the test phone
(OnePlus 7, Android 12, wireless debugging). Debug build only; no release signing yet.

## Done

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
- Not a git repository yet

## Next ideas
- Test the untested flows above on the phone
- Move strings to `strings.xml` (needed for translations)
- Release build with signing
- Unit tests for filters, date formatting and repository

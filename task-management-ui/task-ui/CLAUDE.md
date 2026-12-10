# UI reference: Task management & to-do list app (from Figma)

This folder is the design source of truth for the app's UI. It was extracted from the Figma file
"Task management & to-do list app (Community)". When you build or change a screen, match it to the
reference here instead of inventing the design.

## How to use this folder

1. **Screens.** `SCREENS.md` lists the 4 designed screens: Onboarding, Home, Today's Tasks and
   Add Project. Each `screens/<id>/` has `screen.png` (2x), `screen.svg`, `spec.md` and `spec.json`.
2. **Exact values.** `spec.md` lists every layer with absolute x/y, size, fill colour (with the Figma
   style name where there is one), radius, shadow/blur, font family/weight/size and the literal text.
3. **Tokens.** Use `tokens/tokens.css` (or `tokens.json`) for every colour, font, radius and shadow.
   Never hard-code a value that has a token.
4. **Reusable pieces.** The Figma file has no components besides icons; everything on the screens is
   loose shapes. `elements/README.md` lists 26 pieces cut out of the screens: buttons, header, hero
   card, project card, task-group row, task cards per status, date strip and chips, filter pills,
   form fields, bottom nav. Build each as one reusable component (with props for its variants: status,
   category colour, active tab…) and compose the screens from them.
5. **Icons and images.** Icons: `assets/icons/*.svg` (Vuesax + Iconly). The onboarding 3D
   illustration is made of separate PNGs in `assets/images/` (girl-with-laptop-3d, stopwatch, desk
   calendar, notifications, pie chart, vase, coffee cup) plus decorative dots. It is simpler to use
   `elements/onboarding-illustration.png` as one image. The avatar and the grocery-shop logo are also there.

## Design rules (from the file)

- Font: **Lexend Deca** (Google Fonts). Regular 400 for body, SemiBold 600 for titles and buttons.
  Sizes: 24 (onboarding title), 19 (screen/section titles, names, button labels, big date numbers),
  14 (card titles, values, body), 11 (subtitles, counts, times), 9 (field labels, status pills).
  The file's typography board says "Manrope", but every screen uses Lexend Deca. Follow the screens.
- Primary purple `#5f33e1`; light purple tints `#eee9ff` / `#ede8ff` for chips, pills, the bottom
  bar and secondary buttons. Text `#24252c`, secondary text `#6e6a7c`.
- **Background:** white with large, very blurred colour blobs (purple, blue, green, yellow, orange;
  blur 100–150px, the whole group at 80% opacity). This gives the soft pastel glow behind all
  screens. Recreate it with a few absolutely positioned circles with `filter: blur(…)`, or use a
  static background image exported from `screen.png`.
- Cards and fields: white, radius 15, shadow `0 4px 32px rgba(0,0,0,.04)`, 16px inner padding,
  16px between cards. Content width 331 (22px screen margins).
- Primary button: 52px tall, full width, purple, white 19px semibold label, with a purple glow
  under it (a blurred purple ellipse). The onboarding button has a trailing arrow icon.
- Status pills: Done (purple on `#ede8ff`), In Progress (`#ff7d53` on `#ffe9e1`),
  To-do (`#0087ff` on `#e3f2ff`), 9px text, radius 7.
- Task-group categories each have a tint + accent colour (office pink, personal purple, study
  orange, yellow), used for the icon tile, the progress ring and the in-progress card.
- Bottom nav: 56px light-purple bar with 4 icons (Home, Calendar, Documents, Team) and a raised 44px
  purple "+" button in the middle with a purple shadow. The active icon is solid purple; the others
  are two-tone ("bulk") purple.
- Horizontal scrollers: In Progress cards (Home), date strip and filter pills (Today's Tasks) run
  past the right edge on purpose.

## Caveats

- Only 4 screens are designed. Other screens (calendar, documents, team, task detail, edit) aren't
  in the file. Build them from the same elements and tokens.
- There is no iOS status bar in the designs; leave safe-area space at the top.
- The text in the design has typos ("challange", "Star Date", "Secondery" style name). Fix them in UI text.
- Positions in `spec.md` are absolute design pixels. Use them to check spacing, but build with
  flex/stack layouts.

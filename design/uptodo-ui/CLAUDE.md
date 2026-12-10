# UI reference: UpTodo (from Figma)

This folder is the design source of truth for the app's UI. It was extracted from the Figma file
"UpTodo – Todo list app UI Kit (Community)". When you build or change any screen, match it to the
reference here instead of inventing the design.

## How to use this folder

1. **Find the screen.** `SCREENS.md` lists all 50 screens by section, with the text that appears on each.
   Several screens are states of the same page (e.g. `16-…task-title`, `17-…task-description` are the
   Add Task sheet over the Home screen at different steps), so build one page plus its states.
2. **Look at it.** Open `screens/<id>/screen.png` (rendered at 2x) to see the target.
3. **Get exact values from the spec.** `screens/<id>/spec.md` is the full layer tree with absolute
   position (x, y), size, background/text colour (with the colour-style name), border, corner radius,
   auto-layout (flex direction, gap, padding), font family/weight/size/line-height and the literal text.
   `spec.json` has the same data as JSON.
4. **Use tokens, not raw hex.** Map the values to `tokens/tokens.css` (or `tokens/tokens.json`).
   Create the theme from these tokens once, then reference them everywhere.
5. **Reuse elements.** `elements/README.md` lists the repeated UI pieces (buttons, text fields, task card,
   chips, bottom nav, modals, calendar strip, timer, chart, settings row…) as standalone PNG/SVG.
   Build each as a reusable component and compose screens from them.
6. **Icons and images.** Icons: `assets/icons/*.svg` (Vuesax, `currentColor`). Avatar photos:
   `assets/images/`. Illustrations (onboarding, empty state, fingerprint, app logo):
   `assets/illustrations/` as SVG and PNG.
   App-specific brand icons (Google, Apple, Instagram…) are in `components/`.

## Design rules (summarised from the file)

- Dark theme only. Screen background `#121212`; cards, sheets, modals and bottom nav `#363636`;
  tiles inside modals `#272727`; inputs `#1d1d1d` with a 0.8px `#979797` border.
- Primary colour `#8687e7` for primary buttons, selected states, the floating add button and the
  selected calendar day. A disabled primary button is the same colour at 50% opacity.
- Error/destructive colour `#ff4949` (Delete Task, Log out, fingerprint error).
- Text: main `rgba(255,255,255,0.87)`, secondary/timestamps `#afafaf`, placeholders `#535353`.
- Font: **Lato** for everything (400/500/600/700). The iOS status bar and keyboard use SF Pro; they are
  system UI and should not be rebuilt.
- Layout is designed for a 375×812 viewport. Horizontal padding is 24px (content width 327px).
- Corner radius is 4px almost everywhere; chips use 6px; FAB, avatars and colour swatches are circles.
- Buttons and inputs are 48px tall. Task cards are 72px tall with 16px between them.
- Bottom nav: 5 slots (Index, Calendar, add button, Focus, Profile); the 64px circular primary
  "+" button sits in the middle and overlaps the top of the bar.
- Modals are centred 327px cards (`#363636`, radius 4) over a `rgba(0,0,0,0.74)` scrim, with a
  title, a 1px divider, content, then a Cancel (text, primary colour) + primary action button row.

## Caveats

- Figma names have typos that you should not copy into the UI unless they are visible text you want
  ("Onboading", "Calandar", "Focus Mood", "Conpleted", "Login with Appe", "Focuse", "Tack out dogs").
  Treat the visible text in the design as placeholder content.
- Positions in `spec.md` are absolute pixels from the design. Use them to check spacing and alignment,
  but build with flex/stack layouts, not absolute positioning.
- Renders were made from the file data without Figma itself. They match the design closely, but a
  few iOS keyboard glyphs (shift/globe) are missing and background blur is not shown.

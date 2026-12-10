# UpTodo UI kit — extracted from Figma

Drop this folder into your project (e.g. `design/uptodo-ui/`) and tell Claude Code to follow
`design/uptodo-ui/CLAUDE.md`, or reference it from your project's own CLAUDE.md:

```
## UI
Match all UI to the reference in design/uptodo-ui/. Read design/uptodo-ui/CLAUDE.md first.
```

## What's inside

| Path | Contents |
|---|---|
| `CLAUDE.md` | Instructions and design rules for a coding agent |
| `SCREENS.md` | Index of all 50 screens, grouped by section |
| `screens/<id>/` | `screen.png` (2x), `screen.svg`, `spec.md` (layer tree with sizes, colours, fonts, text), `spec.json` |
| `elements/` | 37 reusable UI pieces cut out of the screens (PNG 3x + SVG) and a README |
| `components/` | The file's Figma components (brand logos, search bar, calendar, time picker, status bar) with specs |
| `COMPONENTS.md` | Component and icon list |
| `assets/icons/` | 33 Vuesax icons as SVG (`currentColor`) |
| `assets/illustrations/` | Onboarding, empty-state, fingerprint and logo art as SVG + PNG (3x) |
| `assets/images/` | The two avatar photos |
| `tokens/` | `tokens.css`, `tokens.json` (curated) and `usage-raw.json` (every colour/font/radius/spacing found, with counts) |
| `overview/` | Contact sheets: all screens, one per section, and all elements |
| `manifest.json` | Machine-readable index of everything above |
| `cover.png` | The file's cover image |

Sections: Intro (5), Login and Register (9), Index/Home (8), Category (5), Task Screen (8),
Calendar (8), Focus Mode (2), User Profile (4), Settings (1).

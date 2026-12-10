# Settings

Section: **Settings** · Frame 375×812 · Background #121212

![screen](screen.png)

Coordinates are absolute within the screen (top-left = 0,0) in points (1x). Colors are hex; names in parentheses are the design's color styles.
Status bar, keyboard and icon internals are summarised as components.

## Layer tree

- **Settings** `frame` @(0,0) 375×812 · bg #121212 (BG Color)
  - **Rectangle 90** `rect` @(121,799) 134×5 · bg #ffffff (Label Color/Dark/Primary) · radius 36
  - **Settings** `text` @(154,52) 68×20 — "Settings" Lato Regular 20px/20px · color #ffffffde · align center
  - **StatusBar / iPhone X (or newer)** (component: StatusBar / iPhone X (or newer) [Dark Mode=True, Type=Default]) `instance` @(0,0) 375×44
  - **vuesax/outline/arrow-left** `symbol` @(24,50) 24×24
  - **Settings** `text` @(24,93) 50×21 — "Settings" Lato Regular 14px/auto · color #afafaf (gray)
  - **Import** `text` @(24,294) 43×21 — "Import" Lato Regular 14px/auto · color #afafaf (gray)
  - **Group 328** `frame` @(24,230) 327×48
    - **Rectangle 137** `rect` @(24,230) 327×48 · radius 4
    - **vuesax/outline/language-square** `symbol` @(24,242) 24×24
    - **Change app language** `text` @(58,242) 149×24 — "Change app language" Lato Regular 16px/auto · color #ffffffde
    - **vuesax/outline/arrow-left** (component) `instance` @(351,266) 24×24
  - **Group 326** `frame` @(24,118) 327×48
    - **Rectangle 135** `rect` @(24,118) 327×48 · radius 4
    - **Change app color** `text` @(58,130) 122×24 — "Change app color" Lato Regular 16px/auto · color #ffffffde
    - **vuesax/outline/arrow-left** (component) `instance` @(351,154) 24×24
    - **vuesax/outline/brush** `symbol` @(24,130) 24×24
  - **Group 327** `frame` @(24,174) 327×48
    - **Rectangle 136** `rect` @(24,174) 327×48 · radius 4
    - **Change app typography** `text` @(58,186) 166×24 — "Change app typography" Lato Regular 16px/auto · color #ffffffde
    - **vuesax/outline/arrow-left** (component) `instance` @(351,210) 24×24
    - **vuesax/outline/text** `symbol` @(24,186) 24×24
  - **Group 329** `frame` @(24,319) 327×48
    - **Rectangle 135** `rect` @(24,319) 327×48 · radius 4
    - **Import from Google calendar** `text` @(58,331) 202×24 — "Import from Google calendar" Lato Regular 16px/auto · color #ffffffde
    - **vuesax/outline/arrow-left** (component) `instance` @(351,355) 24×24
    - **vuesax/outline/import** `symbol` @(24,331) 24×24

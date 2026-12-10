# Home Screen / Add Task

Section: **Index** · Frame 375×812 · Background #121212

![screen](screen.png)

Coordinates are absolute within the screen (top-left = 0,0) in points (1x). Colors are hex; names in parentheses are the design's color styles.
Status bar, keyboard and icon internals are summarised as components.

## Layer tree

- **Home Screen / Add Task** `frame` @(0,0) 375×812 · bg #121212 (BG Color)
  - **Group 172** `frame` @(24,56) 327×42
    - **Group 158** `frame` @(24,56) 42×42
      - **Rectangle 95** `rect` @(24,56) 42×42
      - **vuesax/outline/sort** (component) `instance` @(33,65) 24×24
    - **Group 159** `frame` @(309,56) 42×42
      - **Rectangle 95** `rect` @(309,56) 42×42
      - **Ellipse 13** `ellipse` @(309,56) 42×42 · bg image · radius 50%
    - **Index** `text` @(164,67) 47×20 — "Index" Lato Regular 20px/20px · color #ffffffde · align center
  - **Rectangle 103** `rect` @(0,0) 375×812 · bg #000000bd
  - **Rectangle 96** `rect` @(0,262) 375×228 · bg #363636 (Secondary Color) · radius 16/16/0/0
  - **vuesax/outline/tag** (component) `instance` @(80,449) 24×24
  - **vuesax/outline/timer** (component) `instance` @(24,449) 24×24
  - **Do math homework** `text` @(24,339) 156×27 — "Do math homework" Lato Regular 18px/auto · color #ffffffde
  - **Frame 164** `frame` @(24,387) 327×43 · border 1px #979797 · radius 4 · flex-row gap 10 pad 8/16/8/16
    - **Do chapter 2 to 5 for next week** `text` @(40,395) 247×27 — "Do chapter 2 to 5 for next week" Lato Regular 18px/auto · color #ffffffde
  - **Add Task** `text` @(25,287) 81×30 — "Add Task" Lato Bold 20px/auto · color #ffffffde
  - **vuesax/outline/send** (component) `instance` @(327,449) 24×24
  - **StatusBar / iPhone X (or newer)** (component: StatusBar / iPhone X (or newer) [Dark Mode=True, Type=Default]) `instance` @(0,0) 375×44
  - **vuesax/outline/flag** (component) `instance` @(136,449) 24×24
  - **Keyboard** (component) `instance` @(0,490) 375×322

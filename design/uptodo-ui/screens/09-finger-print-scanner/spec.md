# Finger Print Scanner

Section: **Login and Register** · Frame 375×812 · Background #121212

![screen](screen.png)

Coordinates are absolute within the screen (top-left = 0,0) in points (1x). Colors are hex; names in parentheses are the design's color styles.
Status bar, keyboard and icon internals are summarised as components.

## Layer tree

- **Finger Print Scanner** `frame` @(0,0) 375×812 · bg #121212 (BG Color)
  - **Rectangle 94** `rect` @(0,462) 375×350 · bg #363636 (Secondary Color) · radius 16/16/0/0
  - **Cancel Button** `frame` @(25,731) 153×48 · radius 4 · flex-row gap 10 pad 12/24/12/24
    - **Cancel** `text` @(77.5,743) 48×24 — "Cancel" Lato Regular 16px/auto · color #8687e7 (Primary Color)
  - **Password Button** `frame` @(198,731) 153×48 · bg #8687e7 (Primary Color) · radius 4 · flex-row gap 10 pad 12/24/12/24
    - **Use Password** `text` @(225.5,743) 98×24 — "Use Password" Lato Regular 16px/auto · color #ffffff (Label Color/Dark/Primary)
  - **fingerprint (1) 1** `frame` @(149,494) 78×78
    - **Vector** `vector` @(149,494) 78×78
    - **Vector** `vector` @(158.7,500.5) 58.5×65 · bg #ffffff (Label Color/Dark/Primary)
  - **Please hold your finger at the fingerprint scanner to verify your identity** `text` @(30,596) 315×84 — "Please hold your finger at the fingerprint scanner to verify your identity" Lato Regular 20px/116.25% · color #ffffffde · align center
  - **Rectangle 90** `rect` @(121,799) 134×5 · bg #ffffff (Label Color/Dark/Primary) · radius 36
  - **StatusBar / iPhone X (or newer)** (component: StatusBar / iPhone X (or newer) [Dark Mode=False, Type=Default]) `instance` @(0,0) 375×44

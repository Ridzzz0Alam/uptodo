# Start Screen

Section: **Intro** · Frame 375×812 · Background #121212

![screen](screen.png)

Coordinates are absolute within the screen (top-left = 0,0) in points (1x). Colors are hex; names in parentheses are the design's color styles.
Status bar, keyboard and icon internals are summarised as components.

## Layer tree

- **Start Screen** `frame` @(0,0) 375×812 · bg #121212 (BG Color)
  - **Welcome to UpTodo** `text` @(42,139) 291×38 — "Welcome to UpTodo" Lato Bold 32px/100% · color #ffffffde · align center
  - **Please login to your account or create new account to continue** `text` @(44,203) 287×48 — "Please login to your account or create new account to continue" Lato Regular 16px/auto · color #ffffffab · align center
  - **Frame 121** `frame` @(24,621) 327×48 · bg #8875ff · radius 4 · flex-row gap 10 pad 12/138/12/138
    - **LOGIN** `text` @(162.5,633) 50×24 — "LOGIN" Lato Regular 16px/auto · color #ffffff (Label Color/Dark/Primary)
  - **Frame 122** `frame` @(24,697) 327×48 · border 2px #8e7cff · radius 4 · flex-row gap 10 pad 12/24/12/24
    - **Create account** `text` @(117,709) 141×24 — "Create account" Lato Regular 16px/auto · color #ffffff (Label Color/Dark/Primary)
  - **vuesax/outline/arrow-left** `symbol` @(24,57) 24×24
  - **Rectangle 90** `rect` @(121,799) 134×5 · bg #ffffff (Label Color/Dark/Primary) · radius 36
  - **StatusBar / iPhone X (or newer)** (component: StatusBar / iPhone X (or newer) [Dark Mode=False, Type=Default]) `instance` @(0,0) 375×44

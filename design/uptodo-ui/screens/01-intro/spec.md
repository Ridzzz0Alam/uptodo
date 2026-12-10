# Intro

Section: **Intro** · Frame 375×812 · Background #121212

![screen](screen.png)

Coordinates are absolute within the screen (top-left = 0,0) in points (1x). Colors are hex; names in parentheses are the design's color styles.
Status bar, keyboard and icon internals are summarised as components.

## Layer tree

- **Intro** `frame` @(0,0) 375×812 · bg #121212 (BG Color)
  - **Group 173** `frame` @(117,316) 140×180
    - **Group 156** `frame` @(117,316) 140×180
      - **Group 151** `frame` @(131,316) 113×113
        - **Rectangle 89** `rect` @(131,316) 113×113
        - **Vector** `vector` @(139.8,331.9) 95×80.5 · bg #8685e7
      - **UpTodo** `text` @(117,448) 140×48 — "UpTodo" Lato Bold 40px/100% · color #ffffff (Label Color/Dark/Primary)
  - **StatusBar / iPhone X (or newer)** (component: StatusBar / iPhone X (or newer) [Dark Mode=False, Type=Default]) `instance` @(0,0) 375×44
  - **Rectangle 90** `rect` @(121,799) 134×5 · bg #ffffff (Label Color/Dark/Primary) · radius 36

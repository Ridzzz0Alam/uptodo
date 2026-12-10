# Task Screen / Edit Task

Section: **Task Screen** · Frame 375×812 · Background #121212

![screen](screen.png)

Coordinates are absolute within the screen (top-left = 0,0) in points (1x). Colors are hex; names in parentheses are the design's color styles.
Status bar, keyboard and icon internals are summarised as components.

## Layer tree

- **Task Screen / Edit Task** `frame` @(0,0) 375×812 · bg #121212 (BG Color)
  - **Rectangle 104** `rect` @(0,0) 375×812 · bg #363636 (Secondary Color)
  - **StatusBar / iPhone X (or newer)** (component: StatusBar / iPhone X (or newer) [Dark Mode=True, Type=Default]) `instance` @(0,0) 375×44
  - **Rectangle 90** `rect` @(121,799) 134×5 · bg #ffffff (Label Color/Dark/Primary) · radius 36
  - **Close** `frame` @(24,55) 32×32
    - **Rectangle 120** `rect` @(24,55) 32×32 · bg #1d1d1d · radius 4
    - **vuesax/outline/add** (component) `instance` @(28,59) 24×24
  - **Repeat** `frame` @(319,55) 32×32
    - **Rectangle 120** `rect` @(319,55) 32×32 · bg #1d1d1d · radius 4
    - **vuesax/outline/repeat** (component) `instance` @(323,59) 24×24
  - **Task Title** `frame` @(24,113) 327×61
    - **vuesax/outline/edit-2** (component) `instance` @(327,113) 24×24
    - **Ellipse 15** `ellipse` @(24,117) 16×16 · bg #363636 (Secondary Color) · border 1.5px #ffffff · radius 50%
    - **Do Math Homework** `text` @(61,114) 175×21 — "Do Math Homework" Lato Regular 20px/21px · color #ffffff (Label Color/Dark/Primary)
    - **Do chapter 2 to 5 for next week** `text` @(61,150) 220×24 — "Do chapter 2 to 5 for next week" Lato Regular 16px/auto · color #afafaf (gray)
  - **Sub - Task** `frame` @(24,416) 329×37
    - **Sub - Task** `text` @(56,424) 67×21 — "Sub - Task" Lato Regular 16px/21px · color #ffffff (Label Color/Dark/Primary)
    - **Frame 161** `frame` @(249,416) 104×37 · bg #ffffff36 · radius 6 · flex-row gap 10 pad 8/16/8/16
      - **Add Sub - Task** `text` @(265,424) 72×21 — "Add Sub - Task" Lato Regular 12px/21px · color #ffffff (Label Color/Dark/Primary)
    - **vuesax/outline/hierarchy** (component) `instance` @(24,423) 24×24
  - **Task Time** `frame` @(24,212) 327×37
    - **Task Time :** `text` @(56,220) 73×21 — "Task Time :" Lato Regular 16px/21px · color #ffffff (Label Color/Dark/Primary)
    - **Frame 159** `frame` @(243,212) 108×37 · bg #ffffff36 · radius 6 · flex-row gap 10 pad 8/16/8/16
      - **Today At 16:45** `text` @(259,220) 76×21 — "Today At 16:45" Lato Regular 12px/21px · color #ffffff (Label Color/Dark/Primary)
    - **vuesax/outline/timer** (component) `instance` @(24,219) 24×24
  - **Task Priority** `frame` @(24,350) 327×37
    - **Task Priority :** `text` @(56,358) 91×21 — "Task Priority :" Lato Regular 16px/21px · color #ffffff (Label Color/Dark/Primary)
    - **Frame 160** `frame` @(281,350) 70×37 · bg #ffffff36 · radius 6 · flex-row gap 10 pad 8/16/8/16
      - **Default** `text` @(297,358) 38×21 — "Default" Lato Regular 12px/21px · color #ffffff (Label Color/Dark/Primary)
    - **vuesax/outline/flag** (component) `instance` @(24,357) 24×24
  - **Task Category** `frame` @(24,283) 327×40
    - **Task Category :** `text` @(56,293) 102×21 — "Task Category :" Lato Regular 16px/21px · color #ffffff (Label Color/Dark/Primary)
    - **Frame 162** `frame` @(233,283) 118×40 · bg #ffffff36 · radius 6 · flex-row gap 10 pad 8/16/8/16
      - **mortarboard 1** `frame` @(249,291) 24×24
        - **Vector** `vector` @(250,295.6) 21×15.9 · bg #54adff
      - **University** `text` @(283,292.5) 52×21 — "University" Lato Regular 12px/21px · color #ffffff (Label Color/Dark/Primary)
    - **vuesax/outline/tag** (component) `instance` @(24,291) 24×24
  - **Delete Task** `frame` @(24,482) 114×24
    - **vuesax/outline/trash** (component) `instance` @(24,482) 24×24
    - **Delete Task** `text` @(59,483) 79×21 — "Delete Task" Lato Regular 16px/21px · color #ff4949 (Error)
  - **Create Category Button** `frame` @(24,735) 327×40 · bg #8687e7 (Primary Color) · radius 4 · flex-row gap 10 pad 8/16/8/16
    - **Edit Task** `text` @(156,743) 63×24 — "Edit Task" Lato Regular 16px/auto · color #ffffff (Label Color/Dark/Primary)
  - **Rectangle 103** `rect` @(0,0) 375×812 · bg #000000bd
  - **Edit Box** `frame` @(24,199) 327×225
    - **Rectangle 121** `rect` @(24,199) 327×225 · bg #363636 (Secondary Color) · radius 4
    - **Divider** `vector` @(32,239) 312×0 · border 1px #979797
    - **Frame 163** `frame` @(38,255) 300×40 · border 1px #979797 · radius 4 · flex-row gap 10 pad 8/16/8/16
      - **Do math homework** `text` @(54,263) 139×24 — "Do math homework" Lato Regular 16px/auto · color #ffffffde
    - **Do chapter 2 to 5 for next week** `text` @(38,312) 220×24 — "Do chapter 2 to 5 for next week" Lato Regular 16px/auto · color #afafaf (gray)
    - **Edit Task title** `text` @(149,209) 78×20 — "Edit Task title" SF Pro Display Medium 15px/20px · color #ffffffde · align center
    - **Cancel Button** `frame` @(32,372) 153×48 · radius 4 · flex-row gap 10 pad 12/24/12/24
      - **Cancel** `text` @(84.5,384) 48×24 — "Cancel" Lato Regular 16px/auto · color #8687e7 (Primary Color)
    - **Save Button** `frame` @(190,372) 153×48 · bg #8687e7 (Primary Color) · radius 4 · flex-row gap 10 pad 12/24/12/24
      - **Edit** `text` @(252,384) 29×24 — "Edit" Lato Regular 16px/auto · color #ffffff (Label Color/Dark/Primary)
  - **Keyboard** (component) `instance` @(0,490) 375×322

# Task Screen / Edit Task Time

Section: **Task Screen** · Frame 375×812 · Background #121212

![screen](screen.png)

Coordinates are absolute within the screen (top-left = 0,0) in points (1x). Colors are hex; names in parentheses are the design's color styles.
Status bar, keyboard and icon internals are summarised as components.

## Layer tree

- **Task Screen / Edit Task Time** `frame` @(0,0) 375×812 · bg #121212 (BG Color)
  - **Rectangle 104** `rect` @(0,0) 375×812 · bg #363636 (Secondary Color)
  - **StatusBar / iPhone X (or newer)** (component: StatusBar / iPhone X (or newer) [Dark Mode=True, Type=Default]) `instance` @(0,0) 375×44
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
  - **Create Category Button** `frame` @(24,724) 327×48 · bg #8687e7 (Primary Color) · radius 4 · flex-row gap 10 pad 12/24/12/24
    - **Edit Task** `text` @(156,736) 63×24 — "Edit Task" Lato Regular 16px/auto · color #ffffff (Label Color/Dark/Primary)
  - **Rectangle 103** `rect` @(0,0) 375×812 · bg #000000bd
  - **Choose Time** (component) `instance` @(24,305) 327×206
    - **Rectangle 114** `rect` @(24,305) 327×206 · bg #363636 (Secondary Color) · radius 4
    - **Choose Time** `text` @(142,315) 92×24 — "Choose Time" Lato Medium 16px/auto · color #ffffffde
    - **Rectangle 115** `rect` @(67,370) 64×64 · bg #272727 (Tertiary Color) · radius 4
    - **08** `text` @(85,384) 28×36 — "08" Lato SemiBold 24px/auto · color #ffffffde
    - **07** `text` @(90,368) 19×24 — "07" Lato SemiBold 16px/auto · color #ffffff1a
    - **09** `text` @(90,412) 19×24 — "09" Lato SemiBold 16px/auto · color #ffffff1a
    - **Rectangle 116** `rect` @(164,370) 64×64 · bg #272727 (Tertiary Color) · radius 4
    - **19** `text` @(187,368) 19×24 — "19" Lato SemiBold 16px/auto · color #ffffff1a
    - **20** `text` @(182,384) 28×36 — "20" Lato SemiBold 24px/auto · color #ffffffde
    - **21** `text` @(187,412) 19×24 — "21" Lato SemiBold 16px/auto · color #ffffff1a
    - **Rectangle 117** `rect` @(244,370) 64×64 · bg #272727 (Tertiary Color) · radius 4
    - **PM** `text` @(263,412) 25×24 — "PM" Lato SemiBold 16px/auto · color #ffffff1a
    - **AM** `text` @(256,384) 39×36 — "AM" Lato SemiBold 24px/auto · color #ffffffde
    - **:** `text` @(144,387) 6×30 — ":" Lato SemiBold 20px/auto · color #ffffffde
    - **Divider** `vector` @(32,349) 312×0 · border 1px #979797
    - **Cancel Button** `frame` @(32,455) 153×48 · radius 4 · flex-row gap 10 pad 12/24/12/24
      - **Cancel** `text` @(84.5,467) 48×24 — "Cancel" Lato Regular 16px/auto · color #8687e7 (Primary Color)
    - **Save Button** `frame` @(190,455) 153×48 · bg #8687e7 (Primary Color) · radius 4 · flex-row gap 10 pad 12/24/12/24
      - **Save** `text` @(252,467) 29×24 — "Edit" Lato Regular 16px/auto · color #ffffff (Label Color/Dark/Primary)
  - **Rectangle 90** `rect` @(121,799) 134×5 · bg #ffffff (Label Color/Dark/Primary) · radius 36

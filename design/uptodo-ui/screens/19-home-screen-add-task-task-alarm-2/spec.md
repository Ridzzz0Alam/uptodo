# Home Screen / Add Task / Task Alarm (variant 2)

Section: **Index** · Frame 375×812 · Background #121212

![screen](screen.png)

Coordinates are absolute within the screen (top-left = 0,0) in points (1x). Colors are hex; names in parentheses are the design's color styles.
Status bar, keyboard and icon internals are summarised as components.

## Layer tree

- **Home Screen / Add Task / Task Alarm** `frame` @(0,0) 375×812 · bg #121212 (BG Color)
  - **Group 172** `frame` @(24,56) 327×42
    - **Group 158** `frame` @(24,56) 42×42
      - **Rectangle 95** `rect` @(24,56) 42×42
      - **vuesax/outline/sort** (component) `instance` @(33,65) 24×24
    - **Group 159** `frame` @(309,56) 42×42
      - **Rectangle 95** `rect` @(309,56) 42×42
      - **Ellipse 13** `ellipse` @(309,56) 42×42 · bg image · radius 50%
    - **Index** `text` @(164,67) 47×20 — "Index" Lato Regular 20px/20px · color #ffffffde · align center
  - **Task Box** `frame` @(24,609) 327×186
    - **vuesax/outline/tag** (component) `instance` @(80,771) 24×24
    - **vuesax/outline/timer** (component) `instance` @(24,771) 24×24
    - **Do math homework** `text` @(24,661) 156×27 — "Do math homework" Lato Regular 18px/auto · color #ffffff (Label Color/Dark/Primary)
    - **Do chapter 2 to 5 for next week** `text` @(24,717) 247×27 — "Do chapter 2 to 5 for next week" Lato Regular 18px/auto · color #afafaf (gray)
    - **Add Task** `text` @(25,609) 81×30 — "Add Task" Lato Bold 20px/auto · color #ffffff (Label Color/Dark/Primary)
    - **vuesax/outline/send** (component) `instance` @(327,771) 24×24
    - **vuesax/outline/flag** (component) `instance` @(136,771) 24×24
  - **Rectangle 103** `rect` @(0,0) 375×812 · bg #000000bd
  - **StatusBar / iPhone X (or newer)** (component: StatusBar / iPhone X (or newer) [Dark Mode=True, Type=Default]) `instance` @(0,0) 375×44
  - **Choose Time** `symbol` @(24,305) 327×206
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
      - **Save** `text` @(250,467) 33×24 — "Save" Lato Regular 16px/auto · color #ffffff (Label Color/Dark/Primary)
  - **Rectangle 90** `rect` @(121,799) 134×5 · bg #ffffff (Label Color/Dark/Primary) · radius 36

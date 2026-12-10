# Home Screen / Add Task / Task Priority

Section: **Index** · Frame 375×812 · Background #121212

![screen](screen.png)

Coordinates are absolute within the screen (top-left = 0,0) in points (1x). Colors are hex; names in parentheses are the design's color styles.
Status bar, keyboard and icon internals are summarised as components.

## Layer tree

- **Home Screen / Add Task / Task Priority** `frame` @(0,0) 375×812 · bg #121212 (BG Color)
  - **Group 172** `frame` @(24,56) 327×42
    - **Group 158** `frame` @(24,56) 42×42
      - **Rectangle 95** `rect` @(24,56) 42×42
      - **vuesax/outline/sort** (component) `instance` @(33,65) 24×24
    - **Group 159** `frame` @(309,56) 42×42
      - **Rectangle 95** `rect` @(309,56) 42×42
      - **Ellipse 13** `ellipse` @(309,56) 42×42 · bg image · radius 50%
    - **Index** `text` @(165,67) 47×20 — "Index" Lato Regular 20px/20px · color #ffffffde · align center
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
  - **Rectangle 90** `rect` @(121,799) 134×5 · bg #ffffff (Label Color/Dark/Primary) · radius 36
  - **Edit Task Priority** `frame` @(24,228) 327×360
    - **Rectangle 121** `rect` @(24,228) 327×360 · bg #363636 (Secondary Color) · radius 4
    - **Divider** `vector` @(32,268) 312×0 · border 1px #979797
    - **Task Priority** `text` @(145,238) 85×20 — "Task Priority" Lato Bold 16px/20px · color #ffffffde · align center
    - **Cancel Button** `frame` @(32,532) 143×48 · radius 4 · flex-row gap 10 pad 12/24/12/24
      - **Cancel** `text` @(79.5,544) 48×24 — "Cancel" Lato Regular 16px/auto · color #8687e7 (Primary Color)
    - **Group 228** `frame` @(35,290) 64×64
      - **Rectangle 122** `rect` @(35,290) 64×64 · bg #8687e7 (Primary Color) · radius 4
      - **Group 227** `frame` @(55,297) 24×50
        - **1** `text` @(62,326) 10×21 — "1" Lato Regular 16px/21px · color #ffffffde
        - **vuesax/outline/flag** (component) `instance` @(55,297) 24×24
    - **Group 232** `frame` @(35,370) 64×64
      - **Rectangle 122** `rect` @(35,370) 64×64 · bg #272727 (Tertiary Color) · radius 4
      - **Group 227** `frame` @(55,377) 24×50
        - **5** `text` @(62,406) 10×21 — "5" Lato Regular 16px/21px · color #ffffffde
        - **vuesax/outline/flag** (component) `instance` @(55,377) 24×24
    - **Group 236** `frame` @(35,450) 64×64
      - **Rectangle 122** `rect` @(35,450) 64×64 · bg #272727 (Tertiary Color) · radius 4
      - **Group 227** `frame` @(55,457) 24×50
        - **9** `text` @(62,486) 10×21 — "9" Lato Regular 16px/21px · color #ffffffde
        - **vuesax/outline/flag** (component) `instance` @(55,457) 24×24
    - **Group 229** `frame` @(115,290) 64×64
      - **Rectangle 122** `rect` @(115,290) 64×64 · bg #272727 (Tertiary Color) · radius 4
      - **Group 227** `frame` @(135,297) 24×50
        - **2** `text` @(142,326) 10×21 — "2" Lato Regular 16px/21px · color #ffffffde
        - **vuesax/outline/flag** (component) `instance` @(135,297) 24×24
    - **Group 233** `frame` @(115,370) 64×64
      - **Rectangle 122** `rect` @(115,370) 64×64 · bg #272727 (Tertiary Color) · radius 4
      - **Group 227** `frame` @(135,377) 24×50
        - **6** `text` @(142,406) 10×21 — "6" Lato Regular 16px/21px · color #ffffffde
        - **vuesax/outline/flag** (component) `instance` @(135,377) 24×24
    - **Group 237** `frame` @(115,450) 64×64
      - **Rectangle 122** `rect` @(115,450) 64×64 · bg #272727 (Tertiary Color) · radius 4
      - **Group 227** `frame` @(135,457) 24×50
        - **10** `text` @(138,486) 19×21 — "10" Lato Regular 16px/21px · color #ffffffde
        - **vuesax/outline/flag** (component) `instance` @(135,457) 24×24
    - **Group 230** `frame` @(195,290) 64×64
      - **Rectangle 122** `rect` @(195,290) 64×64 · bg #272727 (Tertiary Color) · radius 4
      - **Group 227** `frame` @(215,297) 24×50
        - **3** `text` @(222,326) 10×21 — "3" Lato Regular 16px/21px · color #ffffffde
        - **vuesax/outline/flag** (component) `instance` @(215,297) 24×24
    - **Group 234** `frame` @(195,370) 64×64
      - **Rectangle 122** `rect` @(195,370) 64×64 · bg #272727 (Tertiary Color) · radius 4
      - **Group 227** `frame` @(215,377) 24×50
        - **7** `text` @(222,406) 10×21 — "7" Lato Regular 16px/21px · color #ffffffde
        - **vuesax/outline/flag** (component) `instance` @(215,377) 24×24
    - **Group 231** `frame` @(275,290) 64×64
      - **Rectangle 122** `rect` @(275,290) 64×64 · bg #272727 (Tertiary Color) · radius 4
      - **Group 227** `frame` @(295,297) 24×50
        - **4** `text` @(302,326) 10×21 — "4" Lato Regular 16px/21px · color #ffffffde
        - **vuesax/outline/flag** (component) `instance` @(295,297) 24×24
    - **Group 235** `frame` @(275,370) 64×64
      - **Rectangle 122** `rect` @(275,370) 64×64 · bg #272727 (Tertiary Color) · radius 4
      - **Group 227** `frame` @(295,377) 24×50
        - **8** `text` @(302,406) 10×21 — "8" Lato Regular 16px/21px · color #ffffffde
        - **vuesax/outline/flag** (component) `instance` @(295,377) 24×24
    - **Delete Button** `frame` @(190,532) 153×48 · bg #8687e7 (Primary Color) · radius 4 · flex-row gap 10 pad 12/24/12/24
      - **Save** `text` @(250,544) 33×24 — "Save" Lato Regular 16px/auto · color #ffffff (Label Color/Dark/Primary)

# Home Screen / Add Task / Task Title

Section: **Index** · Frame 375×812 · Background #121212

![screen](screen.png)

Coordinates are absolute within the screen (top-left = 0,0) in points (1x). Colors are hex; names in parentheses are the design's color styles.
Status bar, keyboard and icon internals are summarised as components.

## Layer tree

- **Home Screen / Add Task / Task Title** `frame` @(0,0) 375×812 · bg #121212 (BG Color)
  - **Botton Navigation Bar** `frame` @(0,688) 375×124
    - **Rectangle 96** `rect` @(0,712) 375×100 · bg #363636 (Secondary Color)
    - **Group 167** `frame` @(20,724) 48×50
      - **Rectangle 98** `rect` @(20,724) 48×50
      - **Group 160** `frame` @(28,724) 30×50
        - **vuesax/bold/home-2** (component) `instance` @(31,724) 24×24
        - **Index** `text` @(28,756) 30×18 — "Index" Lato Regular 12px/auto · color #ffffffde
    - **Group 162** `frame` @(156,680) 64×64
      - **Ellipse 14** `ellipse` @(156,680) 64×64 · bg #8687e7 (Primary Color) · radius 50%
      - **vuesax/outline/add** (component) `instance` @(172,696) 32×32
    - **Group 169** `frame` @(240,724) 48×50
      - **Rectangle 98** `rect` @(240,724) 48×50
      - **Group 163** `frame` @(246,724) 37×50
        - **vuesax/outline/clock** (component) `instance` @(253,724) 24×24
        - **Focuse** `text` @(246,756) 37×18 — "Focuse" Lato Regular 12px/auto · color #fffffffa
    - **Group 170** `frame` @(308,724) 48×50
      - **Rectangle 99** `rect` @(308,724) 48×50
      - **Group 164** `frame` @(314,724) 36×50
        - **vuesax/outline/user** (component) `instance` @(320,724) 24×24
        - **Profile** `text` @(314,756) 36×18 — "Profile" Lato Regular 12px/auto · color #fffffffa
    - **Group 168** `frame` @(88,724) 48×50
      - **Rectangle 97** `rect` @(88,724) 48×50
      - **Group 161** `frame` @(88,724) 48×50
        - **vuesax/outline/calendar** (component) `instance` @(100,724) 24×24
        - **Calendar** `text` @(88,756) 48×18 — "Calendar" Lato Regular 12px/auto · color #fffffffa
  - **Group 172** `frame` @(24,56) 327×42
    - **Group 158** `frame` @(24,56) 42×42
      - **Rectangle 95** `rect` @(24,56) 42×42
      - **vuesax/outline/sort** (component) `instance` @(33,65) 24×24
    - **Group 159** `frame` @(309,56) 42×42
      - **Rectangle 95** `rect` @(309,56) 42×42
      - **Ellipse 13** `ellipse` @(309,56) 42×42 · bg image · radius 50%
    - **Index** `text` @(165,67) 47×20 — "Index" Lato Regular 20px/20px · color #ffffffde · align center
  - **Rectangle 103** `rect` @(0,0) 375×812 · bg #000000bd
  - **Keyboard** `symbol` @(0,490) 375×322
    - **AlphabeticKeyboard** `frame` @(1,490) 374×322 · bg #313132 · background_blur 108.7px
      - **Emoji & Dictation** `frame` @(32,771) 312×28 · flex-row gap 23
        - **Icon / Emoji** `vector` @(32,771) 27×27 · bg #ffffff (Label Color/Dark/Primary)
        - **Icon / Dictation** `vector` @(325,771) 19×28 · bg #ffffff (Label Color/Dark/Primary)
      - **HomeIndicator** (component: HomeIndicator [Dark Mode=True]) `instance` @(2,778) 373×34
      - **_Suggestion** (component: _Suggestion [Dark Mode=True, Type=Words]) `instance` @(1,490) 374×46 · bg #313132 · background_blur 108.7px
        - **“Ios”** `text` @(45.5,503) 34×22 — "“Ios”" SF Pro Display Regular 17px/22px · color #ffffff (Label Color/Dark/Primary) · align center
        - **Divider** `rect` @(126,503) 1×25 · bg #636366 (Default/SystemGray/02/Dark) · radius 1 · opacity 0.5
        - **iOS** `text` @(175,503) 26×22 — "iOS" SF Pro Display Regular 17px/22px · color #ffffff (Label Color/Dark/Primary) · align center
        - **Divider** `rect` @(251,503) 1×25 · bg #636366 (Default/SystemGray/02/Dark) · radius 1 · opacity 0.5
        - **Ions** `text` @(299.5,503) 29×22 — "Ions" SF Pro Display Regular 17px/22px · color #ffffff (Label Color/Dark/Primary) · align center
    - **Keyboards / iPhone** (component: Keyboards / iPhone [Theme=Dark, Orientation=Portrait, Case=Uppercase, CTA=false, Dragger=false]) `instance` @(0,536) 375×218 · bg #ffffff66 + #000000d1 · flex-column gap 0 · background_blur 70px
  - **Group 262** `frame` @(0,262) 375×228
    - **Rectangle 96** `rect` @(0,262) 375×228 · bg #363636 (Secondary Color) · radius 16/16/0/0
    - **vuesax/outline/flag** `symbol` @(136,449) 24×24
    - **vuesax/outline/tag** `symbol` @(80,449) 24×24
    - **vuesax/outline/timer** `symbol` @(24,449) 24×24
    - **Frame 163** `frame` @(24,331) 325×43 · border 1px #979797 · radius 4 · flex-row gap 10 pad 8/16/8/16
      - **Do math homework** `text` @(40,339) 156×27 — "Do math homework" Lato Regular 18px/auto · color #ffffffde
    - **Description** `text` @(24,387) 93×27 — "Description" Lato Regular 18px/auto · color #afafaf (gray)
    - **Add Task** `text` @(25,287) 81×30 — "Add Task" Lato Bold 20px/auto · color #ffffffde
    - **vuesax/outline/send** `symbol` @(327,449) 24×24
  - **StatusBar / iPhone X (or newer)** (component: StatusBar / iPhone X (or newer) [Dark Mode=True, Type=Default]) `instance` @(0,0) 375×44

# Home Screen

Section: **Index** · Frame 375×812 · Background #121212

![screen](screen.png)

Coordinates are absolute within the screen (top-left = 0,0) in points (1x). Colors are hex; names in parentheses are the design's color styles.
Status bar, keyboard and icon internals are summarised as components.

## Layer tree

- **Home Screen** `frame` @(0,0) 375×812 · bg #121212 (BG Color)
  - **Rectangle 90** `rect` @(121,799) 134×5 · bg #ffffff (Label Color/Dark/Primary) · radius 36
  - **Search Bar** (component) `instance` @(24,114) 327×48 · bg #1d1d1d · border 0.8px #979797 · radius 4 · flex-row gap 12 pad 12/12/12/12
    - **vuesax/outline/search-normal** (component) `instance` @(36,126) 24×24
    - **Search for your task...** `text` @(72,126) 150×24 — "Search for your task..." Lato Regular 16px/auto · color #afafaf (gray)
  - **Group 172** `frame` @(24,56) 327×42
    - **Group 158** `frame` @(24,56) 42×42
      - **Rectangle 95** `rect` @(24,56) 42×42
      - **vuesax/outline/sort** (component) `instance` @(33,65) 24×24
    - **Group 159** `frame` @(309,56) 42×42
      - **Rectangle 95** `rect` @(309,56) 42×42
      - **Ellipse 13** `ellipse` @(309,56) 42×42 · bg image · radius 50%
    - **Index** `text` @(164,67) 47×20 — "Index" Lato Regular 20px/20px · color #ffffffde · align center
  - **StatusBar / iPhone X (or newer)** (component: StatusBar / iPhone X (or newer) [Dark Mode=True, Type=Default]) `instance` @(0,0) 375×44
  - **Frame 159** `frame` @(24,182) 76×31 · bg #ffffff36 · radius 6 · flex-row gap 10 pad 5/10/5/10
    - **Today** `text` @(34,187) 30×21 — "Today" Lato Regular 12px/21px · color #ffffffde
    - **vuesax/outline/arrow-down** `symbol` @(74,189.5) 16×16
  - **Frame 160** `frame` @(24,497) 102×31 · bg #ffffff36 · radius 6 · flex-row gap 10 pad 5/10/5/10
    - **Completed** `text` @(34,502) 56×21 — "Completed" Lato Regular 12px/21px · color #ffffffde
    - **vuesax/outline/arrow-down** (component) `instance` @(100,504.5) 16×16
  - **Group 177** `frame` @(24,544) 327×72
    - **Rectangle 104** `rect` @(24,544) 327×72 · bg #363636 (Secondary Color) · radius 4
    - **Group 249** `frame` @(34,556) 117×48
      - **Ellipse 15** `ellipse` @(34,572) 16×16 · bg #363636 (Secondary Color) · border 1.5px #ffffff · radius 50%
      - **Today At 16:45** `text` @(62,583) 89×21 — "Today At 16:45" Lato Regular 14px/21px · color #afafaf (gray)
      - **buy grocery** `text` @(62,556) 85×21 — "Buy Grocery" Lato Regular 16px/21px · color #ffffff (Label Color/Dark/Primary)
  - **Group 248** `frame` @(24,229) 327×72
    - **Rectangle 104** `rect` @(24,229) 327×72 · bg #363636 (Secondary Color) · radius 4
    - **Ellipse 15** `ellipse` @(34,257) 16×16 · bg #363636 (Secondary Color) · border 1.5px #ffffffde · radius 50%
    - **Group 240** `frame` @(62,241) 139×48
      - **Do Math Homework** `text` @(62,241) 139×21 — "Do Math Homework" Lato Regular 16px/21px · color #ffffffde
      - **Today At 16:45** `text` @(62,268) 89×21 — "Today At 16:45" Lato Regular 14px/21px · color #afafaf (gray)
    - **Group 241** `frame` @(200,268) 141×29
      - **Frame 187** `frame` @(200,268) 87×29 · bg #809cff · radius 4 · flex-row gap 5 pad 4/8/4/8
        - **mortarboard 1** `frame` @(208,275.5) 14×14
          - **Vector** `vector` @(208.6,278.2) 12.2×9.3 · bg #0055a3
        - **University** `text` @(227,272) 52×21 — "University" Lato Regular 12px/21px · color #ffffff (Label Color/Dark/Primary)
      - **Frame 188** `frame` @(299,268) 42×29 · border 1px #8687e7 · radius 4 · flex-row gap 5 pad 4/8/4/8
        - **vuesax/outline/flag** (component) `instance` @(307,275.5) 14×14
        - **1** `text` @(326,272) 7×21 — "1" Lato Regular 12px/21px · color #e8e8e8
  - **Group 247** `frame` @(24,317) 327×72
    - **Rectangle 104** `rect` @(24,317) 327×72 · bg #363636 (Secondary Color) · radius 4
    - **Ellipse 15** `ellipse` @(34,345) 16×16 · bg #363636 (Secondary Color) · border 1.5px #ffffffde · radius 50%
    - **Group 242** `frame` @(62,329) 91×48
      - **Tack out dogs** `text` @(62,329) 91×21 — "Tack out dogs" Lato Regular 16px/21px · color #ffffffde
      - **Today At 18:20** `text` @(62,356) 89×21 — "Today At 18:20" Lato Regular 14px/21px · color #afafaf (gray)
    - **Group 243** `frame` @(221,356) 120×29
      - **Frame 189** `frame` @(221,356) 66×29 · bg #ff8080 · radius 4 · flex-row gap 5 pad 4/8/4/8
        - **home (2) 1** `frame` @(229,363.5) 14×14
          - **Vector** `vector` @(230.7,364.7) 10.5×11.7 · bg #a30000
        - **Home** `text` @(248,360) 31×21 — "Home" Lato Regular 12px/21px · color #ffffff (Label Color/Dark/Primary)
      - **Frame 190** `frame` @(299,356) 42×29 · border 1px #8687e7 · radius 4 · flex-row gap 5 pad 4/8/4/8
        - **vuesax/outline/flag** (component) `instance` @(307,363.5) 14×14
        - **2** `text` @(326,360) 7×21 — "2" Lato Regular 12px/21px · color #e8e8e8
  - **Group 246** `frame` @(24,405) 327×72
    - **Rectangle 104** `rect` @(24,405) 327×72 · bg #363636 (Secondary Color) · radius 4
    - **Ellipse 15** `ellipse` @(34,433) 16×16 · bg #363636 (Secondary Color) · border 1.5px #ffffffde · radius 50%
    - **Group 244** `frame` @(62,417) 185×48
      - **Business meeting with CEO** `text` @(62,417) 185×21 — "Business meeting with CEO" Lato Regular 16px/21px · color #ffffffde
      - **Today At 08:15** `text` @(62,444) 89×21 — "Today At 08:15" Lato Regular 14px/21px · color #afafaf (gray)
    - **Group 245** `frame` @(223,444) 118×29
      - **Frame 191** `frame` @(223,444) 64×29 · bg #ffcc80 · radius 4 · flex-row gap 5 pad 4/8/4/8
        - **briefcase 1** `frame` @(231,451.5) 14×14
          - **Vector** `vector` @(231.4,452.8) 13.1×11.4 · bg #a36200
        - **Work** `text` @(250,448) 29×21 — "Work" Lato Regular 12px/21px · color #ffffff (Label Color/Dark/Primary)
      - **Frame 192** `frame` @(299,444) 42×29 · border 1px #8687e7 · radius 4 · flex-row gap 5 pad 4/8/4/8
        - **vuesax/outline/flag** (component) `instance` @(307,451.5) 14×14
        - **3** `text` @(326,448) 7×21 — "3" Lato Regular 12px/21px · color #e8e8e8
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

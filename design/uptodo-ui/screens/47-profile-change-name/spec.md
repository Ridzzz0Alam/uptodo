# Profile / Change name

Section: **User Profile** · Frame 375×812 · Background #121212

![screen](screen.png)

Coordinates are absolute within the screen (top-left = 0,0) in points (1x). Colors are hex; names in parentheses are the design's color styles.
Status bar, keyboard and icon internals are summarised as components.

## Layer tree

- **Profile / Change name** `frame` @(0,0) 375×812 · bg #121212 (BG Color)
  - **Profile** `text` @(159,57) 56×20 — "Profile" Lato Regular 20px/20px · color #ffffffde · align center
  - **StatusBar / iPhone X (or newer)** (component: StatusBar / iPhone X (or newer) [Dark Mode=True, Type=Default]) `instance` @(0,0) 375×44
  - **Mask group** `frame` @(145,101) 85×85
    - **Ellipse 28** `ellipse` @(145,101) 85×85 · bg #ffffff (Label Color/Dark/Primary) · radius 50%
    - **ben-blennerhassett-ZXfUUM_LR0k-unsplash 1** `rect` @(145,79) 85×130 · bg image
  - **Martha Hays** `text` @(131,196) 113×30 — "Martha Hays" Lato Medium 20px/auto · color #ffffffde
  - **Frame 202** `frame` @(24,246) 154×58 · bg #363636 (Secondary Color) · radius 4 · flex-row gap 10 pad 17/35/17/35
    - **10 Task left** `text` @(61,263) 80×24 — "10 Task left" Lato Regular 16px/auto · color #ffffff (Label Color/Dark/Primary)
  - **Frame 203** `frame` @(198,246) 153×58 · bg #363636 (Secondary Color) · radius 4 · flex-row gap 10 pad 17/35/17/35
    - **5 Task done** `text` @(233,263) 82×24 — "5 Task done" Lato Regular 16px/auto · color #ffffff (Label Color/Dark/Primary)
  - **Settings** `text` @(24,336) 50×21 — "Settings" Lato Regular 14px/auto · color #afafaf (gray)
  - **Account** `text` @(24,425) 52×21 — "Account" Lato Regular 14px/auto · color #afafaf (gray)
  - **Uptodo** `text` @(24,626) 47×21 — "Uptodo" Lato Regular 14px/auto · color #afafaf (gray)
  - **Group 315** `frame` @(24,361) 327×48
    - **Rectangle 135** `rect` @(24,361) 327×48 · radius 4
    - **App Settings** `text` @(58,373) 89×24 — "App Settings" Lato Regular 16px/auto · color #ffffffde
    - **vuesax/outline/arrow-left** (component) `instance` @(351,397) 24×24
    - **vuesax/outline/setting-2** (component) `instance` @(24,373) 24×24
  - **Group 316** `frame` @(24,450) 327×48
    - **Rectangle 136** `rect` @(24,450) 327×48 · radius 4
    - **Change account name** `text` @(58,462) 154×24 — "Change account name" Lato Regular 16px/auto · color #ffffffde
    - **vuesax/outline/arrow-left** (component) `instance` @(351,486) 24×24
    - **vuesax/outline/user** (component) `instance` @(24,462) 24×24
  - **Group 317** `frame` @(24,506) 327×48
    - **Rectangle 137** `rect` @(24,506) 327×48 · radius 4
    - **Change account password** `text` @(58,518) 183×24 — "Change account password" Lato Regular 16px/auto · color #ffffffde
    - **vuesax/outline/arrow-left** (component) `instance` @(351,542) 24×24
    - **vuesax/outline/key** (component) `instance` @(24,518) 24×24
  - **Group 318** `frame` @(24,562) 327×48
    - **Rectangle 138** `rect` @(24,562) 327×48 · radius 4
    - **Change account Image** `text` @(58,574) 158×24 — "Change account Image" Lato Regular 16px/auto · color #ffffffde
    - **vuesax/outline/arrow-left** (component) `instance` @(351,598) 24×24
    - **vuesax/outline/camera** (component) `instance` @(24,574) 24×24
  - **Group 325** `frame` @(24,651) 327×48
    - **Rectangle 138** `rect` @(24,651) 327×48 · radius 4
    - **About US** `text` @(58,663) 67×24 — "About US" Lato Regular 16px/auto · color #ffffffde
    - **vuesax/outline/arrow-left** (component) `instance` @(351,687) 24×24
    - **vuesax/outline/menu** (component) `instance` @(24,663) 24×24
  - **Group 324** `frame` @(24,707) 327×48
    - **Rectangle 139** `rect` @(24,707) 327×48 · radius 4
    - **FAQ** `text` @(58,718) 36×27 — "FAQ" Lato Regular 18px/auto · color #ffffffde
    - **vuesax/outline/arrow-left** (component) `instance` @(351,743) 24×24
    - **vuesax/outline/info-circle** (component) `instance` @(24,719) 24×24
  - **Group 323** `frame` @(24,763) 327×48
    - **Rectangle 140** `rect` @(24,763) 327×48 · radius 4
    - **Help & Feedback** `text` @(58,774) 133×27 — "Help & Feedback" Lato Regular 18px/auto · color #ffffffde
    - **vuesax/outline/arrow-left** (component) `instance` @(351,799) 24×24
    - **vuesax/outline/flash** (component) `instance` @(24,775) 24×24
  - **Frame 204** `frame` @(0,680) 375×132
    - **Group 266** `frame` @(0,680) 375×132
      - **Rectangle 96** `rect` @(0,712) 375×100 · bg #363636 (Secondary Color)
      - **Rectangle 98** `rect` @(20,724) 48×50
      - **Group 265** `frame` @(20,724) 48×50
        - **Rectangle 126** `rect` @(20,724) 48×50
        - **Group 264** `frame` @(29,724) 30×50
          - **Index** `text` @(29,756) 30×18 — "Index" Lato Regular 12px/auto · color #ffffffde
          - **vuesax/outline/home-2** (component) `instance` @(32,724) 24×24
      - **Group 162** `frame` @(156,680) 64×64
        - **Ellipse 14** `ellipse` @(156,680) 64×64 · bg #8687e7 (Primary Color) · radius 50%
        - **vuesax/outline/add** (component) `instance` @(172,696) 32×32
      - **Group 169** `frame` @(240,724) 48×50
        - **Rectangle 98** `rect` @(240,724) 48×50
        - **Group 163** `frame` @(246,724) 37×50
          - **vuesax/outline/clock** (component) `instance` @(253,724) 24×24
          - **Focuse** `text` @(246,756) 37×18 — "Focuse" Lato Regular 12px/auto · color #ffffffde
      - **Group 170** `frame` @(308,724) 48×50
        - **Rectangle 99** `rect` @(308,724) 48×50
        - **Group 164** `frame` @(314,724) 36×50
          - **vuesax/outline/user** (component) `instance` @(320,724) 24×24
          - **Profile** `text` @(314,756) 36×18 — "Profile" Lato Regular 12px/auto · color #ffffffde
      - **Group 168** `frame` @(88,724) 48×50
        - **Rectangle 97** `rect` @(88,724) 48×50
        - **Group 161** `frame` @(88,724) 48×50
          - **vuesax/outline/calendar** (component) `instance` @(100,724) 24×24
          - **Calendar** `text` @(88,756) 48×18 — "Calendar" Lato Regular 12px/auto · color #ffffffde
    - **Rectangle 90** `rect` @(121,799) 134×5 · bg #ffffff (Label Color/Dark/Primary) · radius 36
  - **Rectangle 103** `rect` @(0,0) 375×812 · bg #000000bd
  - **Group 330** `frame` @(24,275) 327×187
    - **Rectangle 139** `rect` @(24,275) 327×187 · bg #363636 (Secondary Color) · radius 4
    - **Frame 163** `frame` @(44,335) 287×43 · border 1px #979797 · radius 4 · flex-row gap 10 pad 8/16/8/16
      - **Martha Hays** `text` @(60,343) 102×27 — "Martha Hays" Lato Regular 18px/auto · color #ffffffde
    - **Divider** `vector` @(32,319) 312×0 · border 1px #979797
    - **Change account name** `text` @(111,285) 157×24 — "Change account name" Lato Bold 16px/auto · color #ffffffde
    - **Cancel Button** `frame` @(32,406) 153×48 · radius 4 · flex-row gap 10 pad 12/24/12/24
      - **Cancel** `text` @(84.5,418) 48×24 — "Cancel" Lato Regular 16px/auto · color #8687e7 (Primary Color)
    - **Save Button** `frame` @(190,406) 153×48 · bg #8687e7 (Primary Color) · radius 4 · flex-row gap 10 pad 12/24/12/24
      - **Edit** `text` @(252,418) 29×24 — "Edit" Lato Regular 16px/auto · color #ffffff (Label Color/Dark/Primary)
  - **Keyboard** (component) `instance` @(0,490) 375×322

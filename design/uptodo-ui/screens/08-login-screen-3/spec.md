# Login Screen (variant 3)

Section: **Login and Register** · Frame 375×812 · Background #121212

![screen](screen.png)

Coordinates are absolute within the screen (top-left = 0,0) in points (1x). Colors are hex; names in parentheses are the design's color styles.
Status bar, keyboard and icon internals are summarised as components.

## Layer tree

- **Login Screen** `frame` @(0,0) 375×812 · bg #121212 (BG Color)
  - **Login** `text` @(24,122) 78×38 — "Login" Lato Bold 32px/100% · color #ffffffde
  - **Back Button** (component: vuesax/outline/arrow-left) `instance` @(24,57) 24×24
  - **Rectangle 90** `rect` @(121,799) 134×5 · bg #ffffff (Label Color/Dark/Primary) · radius 36
  - **Username** `frame` @(24,213) 326×80
    - **Username Fuild** `frame` @(24,245) 326×48 · bg #1d1d1d · border 0.8px #979797 · radius 4 · flex-row gap 10 pad 12/12/12/12
      - **Mahsa Esfehany** `text` @(36,257) 114×24 — "Mahsa Esfehany" Lato Regular 16px/auto · color #ffffff (Label Color/Dark/Primary)
    - **Username** `text` @(24,213) 72×24 — "Username" Lato Regular 16px/auto · color #ffffffde
  - **Password** `frame` @(24,318) 326×80
    - **Password Fuild** `frame` @(24,350) 326×48 · bg #1d1d1d · border 0.8px #979797 · radius 4 · flex-row gap 8 pad 21/12/21/12
      - **Ellipse 1** `ellipse` @(36,371) 6×6 · bg #ffffff (Label Color/Dark/Primary) · radius 50%
      - **Ellipse 2** `ellipse` @(50,371) 6×6 · bg #ffffff (Label Color/Dark/Primary) · radius 50%
      - **Ellipse 3** `ellipse` @(64,371) 6×6 · bg #ffffff (Label Color/Dark/Primary) · radius 50%
      - **Ellipse 4** `ellipse` @(78,371) 6×6 · bg #ffffff (Label Color/Dark/Primary) · radius 50%
      - **Ellipse 5** `ellipse` @(92,371) 6×6 · bg #ffffff (Label Color/Dark/Primary) · radius 50%
      - **Ellipse 6** `ellipse` @(106,371) 6×6 · bg #ffffff (Label Color/Dark/Primary) · radius 50%
      - **Ellipse 7** `ellipse` @(120,371) 6×6 · bg #ffffff (Label Color/Dark/Primary) · radius 50%
      - **Ellipse 8** `ellipse` @(134,371) 6×6 · bg #ffffff (Label Color/Dark/Primary) · radius 50%
      - **Ellipse 9** `ellipse` @(148,371) 6×6 · bg #ffffff (Label Color/Dark/Primary) · radius 50%
      - **Ellipse 10** `ellipse` @(162,371) 6×6 · bg #ffffff (Label Color/Dark/Primary) · radius 50%
      - **Ellipse 11** `ellipse` @(176,371) 6×6 · bg #ffffff (Label Color/Dark/Primary) · radius 50%
      - **Ellipse 12** `ellipse` @(190,371) 6×6 · bg #ffffff (Label Color/Dark/Primary) · radius 50%
    - **Password** `text` @(24,318) 68×24 — "Password" Lato Regular 16px/auto · color #ffffffde
  - **Divider** `frame` @(24,546) 327×24
    - **or** `text` @(180,546) 16×24 — "or" Lato Regular 16px/auto · color #979797 (Border)
    - **Vector 1** `vector` @(24,560) 154×0 · border 1px #979797
    - **Vector 2** `vector` @(198,560) 153×0 · border 1px #979797
  - **StatusBar / iPhone X (or newer)** (component: StatusBar / iPhone X (or newer) [Dark Mode=False, Type=Default]) `instance` @(0,0) 375×44
  - **Don’t have an account? Register** `text` @(104,761) 167×18 — "Don’t have an account? Register" Lato Regular 12px/auto · color #ffffffde
  - **Login Button** `frame` @(24,467) 327×48 · bg #8687e7 (Primary Color) · radius 4 · flex-row gap 10 pad 12/24/12/24
    - **Login** `text` @(168.5,479) 38×24 — "Login" Lato Regular 16px/auto · color #ffffff (Label Color/Dark/Primary)
  - **Google** `frame` @(24,599) 327×48 · border 1px #8875ff · radius 4 · flex-row gap 10 pad 12/24/12/24
    - **google** (component) `instance` @(107.5,611) 24×24
      - **vector** `vector` @(119.7,621.1) 10.3×9.9 · bg #4285f4
      - **vector** `vector` @(110.1,625.1) 16.7×8.4 · bg #34a853
      - **vector** `vector` @(109,618.2) 4.6×9.5 · bg #fbbc05
      - **vector** `vector` @(110.1,612.5) 16.7×8.4 · bg #eb4335
    - **Login with Google** `text` @(141.5,611) 126×24 — "Login with Google" Lato Regular 16px/auto · color #ffffffde
  - **Apple** `frame` @(24,667) 327×48 · border 1px #8875ff · radius 4 · flex-row gap 10 pad 12/24/12/24
    - **apple** (component) `instance` @(114,679) 24×24
      - **bg** `vector` @(115.5,680.5) 21×21 · bg #283544
      - **apple** `vector` @(120.8,684.3) 10.5×12 · bg #ffffff (Label Color/Dark/Primary)
    - **Login with Appe** `text` @(148,679) 113×24 — "Login with Appe" Lato Regular 16px/auto · color #ffffffde

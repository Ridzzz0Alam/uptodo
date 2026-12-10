# Register Screen (variant 4)

Section: **Login and Register** · Frame 375×812 · Background #121212

![screen](screen.png)

Coordinates are absolute within the screen (top-left = 0,0) in points (1x). Colors are hex; names in parentheses are the design's color styles.
Status bar, keyboard and icon internals are summarised as components.

## Layer tree

- **Register Screen** `frame` @(0,0) 375×812 · bg #121212 (BG Color)
  - **Register** `text` @(24,97) 120×38 — "Register" Lato Bold 32px/100% · color #ffffffde
  - **Login Button** `frame` @(25,488) 326×48 · bg #8687e7 (Primary Color) · radius 4 · flex-row gap 10 pad 12/24/12/24
    - **Register** `text` @(158.5,500) 59×24 — "Register" Lato Regular 16px/auto · color #ffffff (Label Color/Dark/Primary)
  - **Back Button** (component: vuesax/outline/arrow-left) `instance` @(24,57) 24×24
  - **Rectangle 90** `rect` @(121,799) 134×5 · bg #ffffff (Label Color/Dark/Primary) · radius 36
  - **Username** `frame` @(24,158) 326×80
    - **Username Fuild** `frame` @(24,190) 326×48 · bg #1d1d1d · border 0.8px #979797 · radius 4 · flex-row gap 10 pad 12/12/12/12
      - **Mahsa Esfehany** `text` @(36,202) 114×24 — "Mahsa Esfehany" Lato Regular 16px/auto · color #ffffffde
    - **Username** `text` @(24,158) 72×24 — "Username" Lato Regular 16px/auto · color #ffffffde
  - **Password** `frame` @(24,263) 326×80
    - **Password Fuild** `frame` @(24,295) 326×48 · bg #1d1d1d · border 0.8px #979797 · radius 4 · flex-row gap 8 pad 21/12/21/12
      - **Ellipse 1** `ellipse` @(36,316) 6×6 · bg #ffffffde · radius 50%
      - **Ellipse 2** `ellipse` @(50,316) 6×6 · bg #ffffffde · radius 50%
      - **Ellipse 3** `ellipse` @(64,316) 6×6 · bg #ffffffde · radius 50%
      - **Ellipse 4** `ellipse` @(78,316) 6×6 · bg #ffffffde · radius 50%
      - **Ellipse 5** `ellipse` @(92,316) 6×6 · bg #ffffffde · radius 50%
      - **Ellipse 6** `ellipse` @(106,316) 6×6 · bg #ffffffde · radius 50%
      - **Ellipse 7** `ellipse` @(120,316) 6×6 · bg #ffffffde · radius 50%
      - **Ellipse 8** `ellipse` @(134,316) 6×6 · bg #ffffffde · radius 50%
      - **Ellipse 9** `ellipse` @(148,316) 6×6 · bg #ffffffde · radius 50%
      - **Ellipse 10** `ellipse` @(162,316) 6×6 · bg #ffffffde · radius 50%
      - **Ellipse 11** `ellipse` @(176,316) 6×6 · bg #ffffffde · radius 50%
      - **Ellipse 12** `ellipse` @(190,316) 6×6 · bg #ffffffde · radius 50%
    - **Password** `text` @(24,263) 68×24 — "Password" Lato Regular 16px/auto · color #ffffffde
  - **Password** `frame` @(24,368) 326×80
    - **Password Fuild** `frame` @(24,400) 326×48 · bg #1d1d1d · border 0.8px #979797 · radius 4 · flex-row gap 8 pad 21/12/21/12
      - **Ellipse 1** `ellipse` @(36,421) 6×6 · bg #ffffffde · radius 50%
      - **Ellipse 2** `ellipse` @(50,421) 6×6 · bg #ffffffde · radius 50%
      - **Ellipse 3** `ellipse` @(64,421) 6×6 · bg #ffffffde · radius 50%
      - **Ellipse 4** `ellipse` @(78,421) 6×6 · bg #ffffffde · radius 50%
      - **Ellipse 5** `ellipse` @(92,421) 6×6 · bg #ffffffde · radius 50%
      - **Ellipse 6** `ellipse` @(106,421) 6×6 · bg #ffffffde · radius 50%
      - **Ellipse 7** `ellipse` @(120,421) 6×6 · bg #ffffffde · radius 50%
      - **Ellipse 8** `ellipse` @(134,421) 6×6 · bg #ffffffde · radius 50%
      - **Ellipse 9** `ellipse` @(148,421) 6×6 · bg #ffffffde · radius 50%
      - **Ellipse 10** `ellipse` @(162,421) 6×6 · bg #ffffffde · radius 50%
      - **Ellipse 11** `ellipse` @(176,421) 6×6 · bg #ffffffde · radius 50%
      - **Ellipse 12** `ellipse` @(190,421) 6×6 · bg #ffffffde · radius 50%
    - **Confirm Password** `text` @(24,368) 129×24 — "Confirm Password" Lato Regular 16px/auto · color #ffffffde
  - **Divider** `frame` @(24,554) 327×24
    - **or** `text` @(180,554) 16×24 — "or" Lato Regular 16px/auto · color #979797 (Border)
    - **Vector 1** `vector` @(24,568) 154×0 · border 1px #979797
    - **Vector 2** `vector` @(198,568) 153×0 · border 1px #979797
  - **StatusBar / iPhone X (or newer)** (component: StatusBar / iPhone X (or newer) [Dark Mode=False, Type=Default]) `instance` @(0,0) 375×44
  - **Google** `frame` @(25,602) 326×48 · border 1px #8875ff · radius 4 · flex-row gap 10 pad 12/24/12/24
    - **google** (component) `instance` @(97.5,614) 24×24
      - **vector** `vector` @(109.7,624.1) 10.3×9.9 · bg #4285f4
      - **vector** `vector` @(100.1,628.1) 16.7×8.4 · bg #34a853
      - **vector** `vector` @(99,621.2) 4.6×9.5 · bg #fbbc05
      - **vector** `vector` @(100.1,615.5) 16.7×8.4 · bg #eb4335
    - **Register with Google** `text` @(131.5,614) 147×24 — "Register with Google" Lato Regular 16px/auto · color #ffffffde
  - **Apple** `frame` @(25,667) 326×48 · border 1px #8875ff · radius 4 · flex-row gap 10 pad 12/24/12/24
    - **apple** (component) `instance` @(104,679) 24×24
      - **bg** `vector` @(105.5,680.5) 21×21 · bg #283544
      - **apple** `vector` @(110.8,684.3) 10.5×12 · bg #ffffff (Label Color/Dark/Primary)
    - **Register with Appe** `text` @(138,679) 134×24 — "Register with Appe" Lato Regular 16px/auto · color #ffffffde
  - **Already have an account? Login** `text` @(106,761) 164×18 — "Already have an account? Login" Lato Regular 12px/auto · color #ffffffde

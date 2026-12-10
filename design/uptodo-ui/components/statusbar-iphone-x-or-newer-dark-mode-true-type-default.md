# Component: StatusBar / iPhone X (or newer) [Dark Mode=True, Type=Default]

Size 375×44 · used 36× across screens

![StatusBar / iPhone X (or newer) [Dark Mode=True, Type=Default]](statusbar-iphone-x-or-newer-dark-mode-true-type-default.png)

## Layer tree

- **Dark Mode=True, Type=Default** `symbol` @(0,0) 375×44
  - **Notch** `frame` @(78,-2) 219×30
    - **Notch** `vector` @(78,-2) 219×30 · bg #000000 (Label Color/Light/Primary)
  - **Right Side** `frame` @(293.7,17.3) 66.7×11.3
    - **Battery** `frame` @(336,17.3) 24.3×11.3
      - **Rectangle** `vector` @(336,17.3) 22×11.3 · border 1px #ffffff · opacity 0.35
      - **Combined Shape** `vector` @(359,21) 1.3×4 · bg #ffffff (Label Color/Dark/Primary) · opacity 0.4
      - **Rectangle** `vector` @(338,19.3) 18×7.3 · bg #ffffff (Label Color/Dark/Primary)
    - **Wifi** `vector` @(315.7,17.3) 15.3×11 · bg #ffffff (Label Color/Dark/Primary)
    - **Mobile Signal** `vector` @(293.7,17.7) 17×10.7 · bg #ffffff (Label Color/Dark/Primary)
  - **Left Side** `frame` @(21,12) 54×21
    - **_StatusBar-time** (component: _StatusBar-time [Dark Mode=True, Type=Default]) `instance` @(21,12) 54×21 · radius 24

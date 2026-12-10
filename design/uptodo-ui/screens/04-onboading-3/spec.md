# Onboading (variant 3)

Section: **Intro** · Frame 375×812 · Background #121212

![screen](screen.png)

Coordinates are absolute within the screen (top-left = 0,0) in points (1x). Colors are hex; names in parentheses are the design's color styles.
Status bar, keyboard and icon internals are summarised as components.

## Layer tree

- **Onboading** `frame` @(0,0) 375×812 · bg #121212 (BG Color)
  - **Orgonaize your tasks** `text` @(36,467) 303×38 — "Orgonaize your tasks" Lato Bold 32px/100% · color #ffffffde
  - **You can organize your daily tasks by adding your tasks into separate categories** `text` @(38,547) 299×48 — "You can organize your daily tasks by adding your tasks into separate categories" Lato Regular 16px/auto · color #ffffffde · align center
  - **Back** `text` @(24,721) 43×24 — "Back" Lato Regular 16px/auto · color #ffffff70
  - **Skip** `text` @(24,56) 35×24 — "Skip" Lato Regular 16px/auto · color #ffffff70
  - **Frame 121** `frame` @(201,709) 150×48 · bg #8875ff · radius 4 · flex-row gap 10 pad 12/24/12/24
    - **Get Started** `text` @(225,721) 102×24 — "Get Started" Lato Regular 16px/auto · color #ffffff (Label Color/Dark/Primary)
  - **Rectangle 90** `rect` @(121,799) 134×5 · bg #ffffff (Label Color/Dark/Primary) · radius 36
  - **NAV** `frame` @(141,413) 94.8×4
    - **Rectangle 100** `rect` @(209.6,413) 26.3×4 · bg #ffffffde · radius 56
    - **Rectangle 101** `rect` @(141,413) 26.3×4 · bg #afafaf (gray) · radius 56
    - **Rectangle 102** `rect` @(175.3,413) 26.3×4 · bg #afafaf (gray) · radius 56
  - **StatusBar / iPhone X (or newer)** (component: StatusBar / iPhone X (or newer) [Dark Mode=False, Type=Default]) `instance` @(0,0) 375×44
  - **Frame 161** `frame` @(59,98) 257×251
    - **Group 181** `frame` @(59,98) 257×251
      - **Vector** `vector` @(265.6,270.3) 0.7×59.5 · bg #231f20
      - **Vector** `vector` @(279.3,170.6) 0.7×150.3 · bg #231f20
      - **Vector** `vector` @(272.5,219.1) 0.7×110.7 · bg #231f20
      - **Vector** `vector` @(293,198) 0.7×114.3 · bg #231f20
      - **Vector** `vector` @(286.1,168.3) 0.7×154.3 · bg #231f20
      - **Vector** `vector` @(248.4,318) 43.9×43.9 · bg #cccccc
      - **Vector** `vector` @(262.8,294.2) 33.4×12.9 · bg #cccccc
      - **Group** `frame` @(257.1,302) 41×0.7
        - **Vector** `vector` @(257.1,302) 41×0.7 · bg #425ac2
      - **Vector** `vector` @(269.9,159.1) 23.7×29.9 · bg #ffc1c1
      - **Vector** `vector` @(239,250.4) 28×32 · bg #ffc1c1
      - **Vector** `vector` @(260.8,215.3) 23.2×43.3 · bg #ffc1c1
      - **Vector** `vector` @(289.9,188.3) 25.3×30.3 · bg #ffc1c1
      - **Vector** `vector` @(290.8,228.1) 25.2×26.6 · bg #ffc1c1
      - **Vector** `vector` @(277.6,262.1) 28.9×21.5 · bg #ffc1c1
      - **Vector** `vector` @(247.3,191.2) 2.3×2.3 · bg #ffffff (Label Color/Dark/Primary)
      - **Vector** `vector` @(278.3,177.8) 2.3×2.3 · bg #ffffff (Label Color/Dark/Primary)
      - **Vector** `vector` @(293.4,198.8) 2.3×2.3 · bg #ffffff (Label Color/Dark/Primary)
      - **Vector** `vector` @(278.1,230.3) 2.3×2.3 · bg #ffffff (Label Color/Dark/Primary)
      - **Vector** `vector` @(305.3,240.5) 2.3×2.3 · bg #ffffff (Label Color/Dark/Primary)
      - **Vector** `vector` @(298,272) 2.3×2.3 · bg #ffffff (Label Color/Dark/Primary)
      - **Vector** `vector` @(250.4,266.1) 2.3×2.3 · bg #ffffff (Label Color/Dark/Primary)
      - **Vector** `vector` @(99.2,203.7) 3.4×73.9 · bg #cccccc
      - **Vector** `vector` @(84,210.4) 3.4×65.2 · bg #cccccc
      - **Vector** `vector` @(115.3,215.1) 3.4×65.2 · bg #cccccc
      - **Vector** `vector` @(75.9,273.2) 52×66.9 · bg #c4c4c4
      - **Group** `frame` @(80.3,283.9) 63.1×0.7
        - **Vector** `vector` @(80.3,283.9) 63.1×0.7 · bg #ffc1c1
      - **Vector** `vector` @(59,166.1) 95.2×60.5 · bg #ffc1c1
      - **Vector** `vector` @(78.1,254.3) 16.8×10.8 · bg #ffc1c1
      - **Vector** `vector` @(97.8,238.2) 35×16.7 · bg #ffc1c1
      - **Vector** `vector` @(101,106.5) 187.7×140.5 · bg #a4b8ea
      - **Vector** `vector` @(115.6,128.6) 118.9×3.9 · bg #ffffff (Label Color/Dark/Primary)
      - **Vector** `vector` @(115.6,159.4) 118.9×3.9 · bg #ffffff (Label Color/Dark/Primary)
      - **Vector** `vector` @(115.6,190.2) 118.9×3.9 · bg #ffffff (Label Color/Dark/Primary)
      - **Vector** `vector` @(115.6,221) 118.9×3.9 · bg #ffffff (Label Color/Dark/Primary)
      - **Vector** `vector` @(244.4,121.1) 18.6×18.5 · bg #ffffff (Label Color/Dark/Primary)
      - **Vector** `vector` @(244.4,151.7) 18.6×18.5 · bg #ffffff (Label Color/Dark/Primary)
      - **Vector** `vector` @(244.4,182.3) 18.6×18.5 · bg #ffffff (Label Color/Dark/Primary)
      - **Vector** `vector` @(244.4,212.9) 18.6×18.5 · bg #ffffff (Label Color/Dark/Primary)
      - **Vector** `vector` @(243.7,195.8) 12.1×4.5 · bg #fe958e
      - **Vector** `vector` @(240.6,193.4) 10×10.8 · bg #ffb3b6
      - **Vector** `vector` @(140.1,243.7) 62.1×89.6 · bg #ffc1c1
      - **Vector** `vector` @(150.4,179.6) 52.5×64.2 · bg #425ac2
      - **Vector** `vector` @(169.5,169.3) 14.2×16.2 · bg #e98896
      - **Vector** `vector` @(163.4,146.6) 25.6×28.3 · bg #ffb3b6
      - **Vector** `vector` @(194.3,181.7) 51.4×43.8 · bg #425ac2
      - **Vector** `vector` @(126.1,181.4) 34.1×56.9 · bg #425ac2
      - **Vector** `vector` @(184.3,333.2) 17.6×6.2 · bg #fe958e
      - **Vector** `vector` @(145.5,333.2) 17.6×6.2 · bg #fe958e
      - **Group** `frame` @(151.9,195.6) 48.3×31.4
        - **Vector** `vector` @(199.5,195.6) 0.7×30.4 · bg #fc6262
        - **Vector** `vector` @(151.9,197) 0.7×30.1 · bg #fc6262
      - **Vector** `vector` @(252.3,186.2) 4.5×4.3 · bg #fee2e3
      - **Vector** `vector` @(255.9,185.4) 1.7×1.7 · bg #0e24a5
      - **Mask Group** `frame` @(140.1,243.7) 62.1×89.6
        - **Vector** `vector` @(140.1,243.7) 62.1×89.6 · bg #ffc1c1
        - **Group** `frame` @(132.3,246.6) 75.8×83.1
          - **Vector** `vector` @(156.2,246.6) 52×1.5 · bg #03053f
          - **Vector** `vector` @(132.3,252.2) 75.7×1.7 · bg #03053f
          - **Vector** `vector` @(132.3,258.1) 75.7×1.7 · bg #03053f
          - **Vector** `vector` @(132.3,263.9) 75.7×1.7 · bg #03053f
          - **Vector** `vector` @(132.3,269.8) 75.7×1.7 · bg #03053f
          - **Vector** `vector` @(132.3,275.6) 75.7×1.7 · bg #03053f
          - **Vector** `vector` @(132.3,281.4) 75.7×1.7 · bg #03053f
          - **Vector** `vector` @(132.3,287.3) 75.7×1.7 · bg #03053f
          - **Vector** `vector` @(132.3,293.1) 75.7×1.7 · bg #03053f
          - **Vector** `vector` @(132.3,298.9) 75.7×1.7 · bg #03053f
          - **Vector** `vector` @(132.3,304.8) 75.7×1.7 · bg #03053f
          - **Vector** `vector` @(132.3,310.6) 75.7×1.7 · bg #03053f
          - **Vector** `vector` @(132.3,316.4) 75.7×1.7 · bg #03053f
          - **Vector** `vector` @(132.3,322.3) 75.7×1.7 · bg #03053f
          - **Vector** `vector` @(132.3,328.1) 75.7×1.7 · bg #03053f
      - **Vector** `vector` @(161.3,137.7) 25.9×33.1 · bg #fe958e
      - **Vector** `vector` @(246.4,128.5) 2.2×10.1 · bg #fe958e
      - **Vector** `vector` @(252.2,134.3) 10.1×2.2 · bg #fe958e
      - **Vector** `vector` @(246.4,159) 2.2×10.1 · bg #fe958e
      - **Vector** `vector` @(252.2,164.7) 10.1×2.2 · bg #fe958e
      - **Vector** `vector` @(123.1,98) 6×20.3 · bg #425ac2
      - **Vector** `vector` @(264.6,98) 6×20.3 · bg #425ac2

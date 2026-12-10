# Categories screen / Create category (variant 4)

Section: **Category** · Frame 375×812 · Background #121212

![screen](screen.png)

Coordinates are absolute within the screen (top-left = 0,0) in points (1x). Colors are hex; names in parentheses are the design's color styles.
Status bar, keyboard and icon internals are summarised as components.

## Layer tree

- **Categories screen / Create category** `frame` @(0,0) 375×812 · bg #121212 (BG Color)
  - **StatusBar / iPhone X (or newer)** (component: StatusBar / iPhone X (or newer) [Dark Mode=True, Type=Default]) `instance` @(0,0) 375×44
  - **Create new category** `text` @(24,70) 177×20 — "Create new category" Lato Bold 20px/20px · color #ffffffde
  - **Category name :** `text` @(24,110) 107×20 — "Category name :" Lato Regular 16px/20px · color #ffffffde
  - **Category icon :** `text` @(24,214) 98×20 — "Category icon :" Lato Regular 16px/20px · color #ffffffde
  - **Category color :** `text` @(24,307) 104×20 — "Category color :" Lato Regular 16px/20px · color #ffffffde
  - **Search Bar** (component) `instance` @(24,146) 327×48 · bg #1d1d1d · border 0.8px #ffffff · radius 4 · flex-row gap 12 pad 12/12/12/12
    - **Search for your task...** `text` @(36,158) 47×24 — "Family" Lato Regular 16px/auto · color #ffffffde
  - **Frame 159** `frame` @(24,250) 42×42 · bg #ffffff36 · radius 6 · flex-row gap 10 pad 9/9/9/9
    - **home (2) 2** `frame` @(33,259) 24×24
      - **Vector** `vector` @(36,261) 18×20 · bg #ffffffde
  - **Ellipse 16** `ellipse` @(24,343) 36×36 · bg #c9cc41 · radius 50%
  - **Ellipse 17** `ellipse` @(72,343) 36×36 · bg #66cc41 · radius 50%
  - **Ellipse 18** `ellipse` @(120,343) 36×36 · bg #41cca7 · radius 50%
  - **Ellipse 19** `ellipse` @(168,343) 36×36 · bg #4181cc · radius 50%
  - **Ellipse 20** `ellipse` @(216,343) 36×36 · bg #41a2cc · radius 50%
  - **Ellipse 21** `ellipse` @(264,343) 36×36 · bg #cc8441 · radius 50%
  - **Ellipse 22** `ellipse` @(312,343) 36×36 · bg #9741cc · radius 50%
  - **Ellipse 23** `ellipse` @(360,343) 36×36 · bg #cc4173 · radius 50%
  - **Rectangle 90** `rect` @(121,799) 134×5 · bg #ffffff (Label Color/Dark/Primary) · radius 36
  - **check (2) 1** `frame` @(30,349) 24×24
    - **Vector** `vector` @(30,349) 24×24
    - **Vector** `vector` @(33.4,354.6) 17.6×13.4 · bg #ffffff (Label Color/Dark/Primary)
  - **Create Category Button** `frame` @(198,704) 153×48 · bg #8687e7 (Primary Color) · radius 4 · flex-row gap 10 pad 12/24/12/24
    - **Create Category** `text` @(216,716) 117×24 — "Create Category" Lato Regular 16px/auto · color #ffffff (Label Color/Dark/Primary)
  - **Create Category Button** `frame` @(24,704) 154×48 · radius 4 · flex-row gap 10 pad 12/24/12/24
    - **Cancel** `text` @(77,716) 48×24 — "Cancel" Lato Regular 16px/auto · color #8687e7 (Primary Color)

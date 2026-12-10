# today's tasks

Section: **App** · Frame 375×812 · Background #ffffff

![screen](screen.png)

Coordinates are absolute within the screen (top-left = 0,0) in points (1x). Colors are hex; names in parentheses are the design's color styles.
Status bar, keyboard and icon internals are summarised as components.

## Layer tree

- **today's tasks** `frame` @(0,0) 375×812 · bg #ffffff (Neutral/8 - FFFFFF)
  - **Group 1** `frame` @(-29,-14) 451×839 · opacity 0.8
    - **Ellipse 1** `ellipse` @(333,232) 60×60 · bg linear-gradient(#7c46f0 0%, #7c46f0 100%) · radius 50% · foreground_blur 150px
    - **Ellipse 3** `ellipse` @(-29,540) 96×96 · bg linear-gradient(#46bdf0 0%, #46b3f0 100%) · radius 50% · foreground_blur 150px
    - **Ellipse 12** `ellipse` @(72,210) 74×74 · bg linear-gradient(#5f27ff 0%, #cab8ff 100%) · radius 50% · foreground_blur 150px
    - **Ellipse 11** `ellipse` @(240,767) 58×58 · bg linear-gradient(#f0b646 0%, #f0cb46 100%) · radius 50% · foreground_blur 130px
    - **Ellipse 2** `ellipse` @(-16,-14) 70×70 · bg linear-gradient(#46f080 0%, #46f08a 100%) · radius 50% · foreground_blur 150px
    - **Ellipse 4** `ellipse` @(304,331) 118×118 · bg linear-gradient(#edf046 0%, #f0e946 100%) · radius 50% · foreground_blur 150px
  - **Iconly/Bold/Arrow - Left** (component) `instance` @(22,28) 24×24
    - **Iconly/Bold/Arrow - Left** (component) `instance` @(22,28) 24×24
      - **Arrow - Left** `frame` @(25,34) 18×12
        - **Arrow - Left** `boolean_operation` @(25,34) 18×12 · bg #24252c (Color/Black)
  - **Today’s Tasks** `text` @(122,28) 131×24 — "Today’s Tasks" Lexend Deca SemiBold 19px/100% · color #24252c (Color/Black)
  - **vuesax/bold/notification** (component) `instance` @(329,28) 24×24
  - **Rectangle 1054** `rect` @(156,84) 64×84 · bg #5f33e1 (Color/Primary) · radius 15
  - **Rectangle 1055** `rect` @(232,84) 64×84 · bg #ffffff (Neutral/8 - FFFFFF) · radius 15 · shadow 0px 4px 32px 0px #0000000a
  - **Rectangle 1056** `rect` @(308,84) 64×84 · bg #ffffff (Neutral/8 - FFFFFF) · radius 15 · shadow 0px 4px 32px 0px #0000000a
  - **Rectangle 1057** `rect` @(80,84) 64×84 · bg #ffffff (Neutral/8 - FFFFFF) · radius 15 · shadow 0px 4px 32px 0px #0000000a
  - **Rectangle 1058** `rect` @(4,84) 64×84 · bg #ffffff (Neutral/8 - FFFFFF) · radius 15 · shadow 0px 4px 32px 0px #0000000a
  - **May** `text` @(175,92) 23×14 — "May" Lexend Deca Regular 11px/100% · color #ffffff (Neutral/8 - FFFFFF)
  - **May** `text` @(253,92) 23×14 — "May" Lexend Deca Regular 11px/100% · color #24252c (Color/Black)
  - **May** `text` @(328,92) 23×14 — "May" Lexend Deca Regular 11px/100% · color #24252c (Color/Black)
  - **May** `text` @(100,92) 23×14 — "May" Lexend Deca Regular 11px/100% · color #24252c (Color/Black)
  - **May** `text` @(24,92) 23×14 — "May" Lexend Deca Regular 11px/100% · color #24252c (Color/Black)
  - **Sun** `text` @(176,146) 21×14 — "Sun" Lexend Deca Regular 11px/100% · color #ffffff (Neutral/8 - FFFFFF)
  - **Mon** `text` @(253,146) 23×14 — "Mon" Lexend Deca Regular 11px/100% · color #24252c (Color/Black)
  - **Tue** `text` @(330,146) 19×14 — "Tue" Lexend Deca Regular 11px/100% · color #24252c (Color/Black)
  - **Sat** `text` @(102,146) 19×14 — "Sat" Lexend Deca Regular 11px/100% · color #24252c (Color/Black)
  - **Fri** `text` @(28,146) 15×14 — "Fri" Lexend Deca Regular 11px/100% · color #24252c (Color/Black)
  - **25** `text` @(176,114) 22×24 — "25" Lexend Deca SemiBold 19px/100% · color #ffffff (Neutral/8 - FFFFFF)
  - **26** `text` @(254,114) 22×24 — "26" Lexend Deca SemiBold 19px/100% · color #24252c (Color/Black)
  - **27** `text` @(329,114) 21×24 — "27" Lexend Deca SemiBold 19px/100% · color #24252c (Color/Black)
  - **24** `text` @(100,114) 23×24 — "24" Lexend Deca SemiBold 19px/100% · color #24252c (Color/Black)
  - **23** `text` @(25,114) 22×24 — "23" Lexend Deca SemiBold 19px/100% · color #24252c (Color/Black)
  - **Rectangle 1037** `vector` @(22,200) 66×34 · bg #5f33e1 (Color/Primary)
  - **Rectangle 1059** `vector` @(100,200) 85×34 · bg #ede8ff
  - **Rectangle 1060** `vector` @(197,200) 126×34 · bg #ede8ff
  - **Rectangle 1061** `vector` @(335,200) 122×34 · bg #ede8ff
  - **All** `text` @(46,208) 18×18 — "All" Lexend Deca SemiBold 14px/100% · color #ffffff (Neutral/8 - FFFFFF)
  - **To do** `text` @(124,208) 37×18 — "To do" Lexend Deca Regular 14px/100% · color #5f33e1 (Color/Primary)
  - **In Progress** `text` @(221,208) 78×18 — "In Progress" Lexend Deca Regular 14px/100% · color #5f33e1 (Color/Primary)
  - **Completed** `text` @(359,208) 74×18 — "Completed" Lexend Deca Regular 14px/100% · color #5f33e1 (Color/Primary)
  - **Rectangle 1044** `rect` @(22,262) 331×94 · bg #ffffff (Neutral/8 - FFFFFF) · radius 15 · shadow 0px 4px 32px 0px #0000000a
  - **Rectangle 1063** `rect` @(22,372) 331×94 · bg #ffffff (Neutral/8 - FFFFFF) · radius 15 · shadow 0px 4px 32px 0px #0000000a
  - **Rectangle 1066** `rect` @(22,482) 331×94 · bg #ffffff (Neutral/8 - FFFFFF) · radius 15 · shadow 0px 4px 32px 0px #0000000a
  - **Rectangle 1069** `rect` @(22,592) 331×94 · bg #ffffff (Neutral/8 - FFFFFF) · radius 15 · shadow 0px 4px 32px 0px #0000000a
  - **Market Research** `text` @(38,300) 115×18 — "Market Research" Lexend Deca Regular 14px/100% · color #24252c (Color/Black)
  - **Competitive Analysis** `text` @(38,410) 143×18 — "Competitive Analysis" Lexend Deca Regular 14px/100% · color #24252c (Color/Black)
  - **Create Low-fidelity Wireframe** `text` @(38,520) 206×18 — "Create Low-fidelity Wireframe" Lexend Deca Regular 14px/100% · color #24252c (Color/Black)
  - **How to pitch a Design Sprint** `text` @(38,630) 194×18 — "How to pitch a Design Sprint" Lexend Deca Regular 14px/100% · color #24252c (Color/Black)
  - **Grocery shopping app design** `text` @(38,278) 158×14 — "Grocery shopping app design" Lexend Deca Regular 11px/100% · color #6e6a7c (Color/Secondery)
  - **Grocery shopping app design** `text` @(38,388) 158×14 — "Grocery shopping app design" Lexend Deca Regular 11px/100% · color #6e6a7c (Color/Secondery)
  - **Uber Eats redesign challange** `text` @(38,498) 157×14 — "Uber Eats redesign challange" Lexend Deca Regular 11px/100% · color #6e6a7c (Color/Secondery)
  - **About design sprint** `text` @(38,608) 105×14 — "About design sprint" Lexend Deca Regular 11px/100% · color #6e6a7c (Color/Secondery)
  - **10:00 AM** `text` @(58,326) 49×14 — "10:00 AM" Lexend Deca Regular 11px/100% · color #ab94ff
  - **12:00 PM** `text` @(58,436) 47×14 — "12:00 PM" Lexend Deca Regular 11px/100% · color #ab94ff
  - **07:00 PM** `text` @(58,546) 49×14 — "07:00 PM" Lexend Deca Regular 11px/100% · color #ab94ff
  - **09:00 PM** `text` @(58,656) 49×14 — "09:00 PM" Lexend Deca Regular 11px/100% · color #ab94ff
  - **Rectangle 1053** `rect` @(317,274) 24×24 · bg #ffe4f2 · radius 7
  - **Rectangle 1064** `rect` @(317,384) 24×24 · bg #ffe4f2 · radius 7
  - **vuesax/bold/briefcase** (component) `instance` @(322,279) 14×14
  - **vuesax/bold/briefcase** (component) `instance` @(322,389) 14×14
  - **Iconly/Bold/Time Circle** (component) `instance` @(38,326) 14×14
    - **Time Circle** `frame` @(39.2,327.2) 11.7×11.7
      - **Time Circle** `boolean_operation` @(39.2,327.2) 11.7×11.7 · bg #ab94ff
  - **Iconly/Bold/Time Circle** (component) `instance` @(38,436) 14×14
    - **Time Circle** `frame` @(39.2,437.2) 11.7×11.7
      - **Time Circle** `boolean_operation` @(39.2,437.2) 11.7×11.7 · bg #ab94ff
  - **Iconly/Bold/Time Circle** (component) `instance` @(38,546) 14×14
    - **Time Circle** `frame` @(39.2,547.2) 11.7×11.7
      - **Time Circle** `boolean_operation` @(39.2,547.2) 11.7×11.7 · bg #ab94ff
  - **Iconly/Bold/Time Circle** (component) `instance` @(38,656) 14×14
    - **Time Circle** `frame` @(39.2,657.2) 11.7×11.7
      - **Time Circle** `boolean_operation` @(39.2,657.2) 11.7×11.7 · bg #ab94ff
  - **Rectangle 1062** `rect` @(306,326) 35×14 · bg #ede8ff · radius 7
  - **Rectangle 1065** `rect` @(278,436) 63×14 · bg #ffe9e1 · radius 7
  - **Rectangle 1068** `rect` @(304,546) 37×14 · bg #e3f2ff · radius 7
  - **Rectangle 1070** `rect` @(304,656) 37×14 · bg #e3f2ff · radius 7
  - **Done** `text` @(312,327) 23×11 — "Done" Lexend Deca Regular 9px/100% · color #5f33e1 (Color/Primary)
  - **In Progress** `text` @(284,437) 51×11 — "In Progress" Lexend Deca Regular 9px/100% · color #ff7d53
  - **To-do** `text` @(310,547) 25×11 — "To-do" Lexend Deca Regular 9px/100% · color #0087ff
  - **To-do** `text` @(310,657) 25×11 — "To-do" Lexend Deca Regular 9px/100% · color #0087ff
  - **Rectangle 1048** `rect` @(317,494) 24×24 · bg #ede4ff · radius 7
  - **vuesax/bold/user-octagon** (component) `instance` @(322,499) 14×14
  - **Rectangle 1050** `rect` @(317,604) 24×24 · bg #ffe6d4 · radius 7
  - **vuesax/bold/book** (component) `instance` @(322,609) 14×14
  - **Group 5** `frame` @(0,734) 375×78
    - **Rectangle 1035** `vector` @(0,756) 375×56 · bg #eee9ff
    - **Ellipse 12** `ellipse` @(166,734) 44×44 · bg #5f33e1 (Color/Primary) · radius 50% · shadow 2px 10px 18px 0px #5f33e17d
    - **vuesax/linear/add** (component) `instance` @(174,742) 28×28
    - **vuesax/bulk/document-text** (component) `instance` @(253,772) 24×24
    - **vuesax/bulk/profile-2user** (component) `instance` @(319,772) 24×24
    - **vuesax/bold/calendar** `symbol` @(99,772) 24×24 · shadow 0px 6px 6px 0px #5f33e159
    - **vuesax/bulk/home** `symbol` @(32,772) 24×24

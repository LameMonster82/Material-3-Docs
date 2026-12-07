---
title: Profile
summary: A profile with a header, follow buttons, and tabs. Header above the tabs on a phone, beside them on a wide window.
order: 5
thumb: screen.profile.phone
uses: [TopAppBar, PrimaryTabRow, Tab, HorizontalPager, Button, OutlinedButton, FilledTonalButton, ListItem, VerticalDivider]
---

A user profile: picture, name, numbers, follow and message buttons, and tabs with the user's content.

::picture screen.profile.phone

::picture screen.profile.wide

## How it is built

- **Layout:** the header and the tabs are separate composables. On a phone they are stacked in a `Column`; on a wide window they sit in a `Row` with a [[VerticalDivider]] between them, and the header gets a fixed 320 dp.
- **Tabs and pages:** a [[PrimaryTabRow]] above a [[HorizontalPager]]. The selected tab is `pagerState.currentPage`, so swiping the pager moves the tab indicator. A tap on a tab calls `pagerState.animateScrollToPage(index)` from a coroutine scope. See the [[HorizontalPager]] page.
- **Pages fill the pager:** each page is a `LazyColumn(Modifier.fillMaxSize())`. Without the full size, short pages are centered vertically.
- **Follow button:** a filled [[Button]] "Follow" turns into an [[OutlinedButton]] "Following" once clicked. Strong when there is something to do, quiet when it is done.
- **The numbers:** a small `Stat` composable (value above label) used three times.

## Full code

::source samples/screens/Profile.kt

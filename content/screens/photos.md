---
title: Photos
summary: A photo grid with album filters. The grid adds columns by itself on wider windows.
order: 4
thumb: screen.photos.phone
uses: [LazyVerticalGrid, FilterChip, TopAppBar, NavigationBar, NavigationRail, IconButton]
---

A photo grid with filter chips for albums.

::picture screen.photos.phone

::picture screen.photos.wide

## How it is built

- **Layout:** a [[LazyVerticalGrid]] with `GridCells.Adaptive(minSize = 100.dp)`. It fits as many columns of at least 100 dp as it can: 3 on the phone, 7 on the wide window. The grid code is the same for both.
- **Navigation:** the only "if wide" in this screen. A [[NavigationRail]] at the side on medium and wider windows, a [[NavigationBar]] at the bottom on a phone.
- **Filters:** one [[FilterChip]] per album, in a `Row` with `Modifier.horizontalScroll(...)` so more albums can scroll. Only the selected chip shows a check mark (`leadingIcon`).
- **Photos:** gradients stand in for real pictures here. In an app, use `Image(painterResource(...))` or an image loading library. See the [Images and resources guide](../guides/resources.html). Each tile is square (`Modifier.aspectRatio(1f)`) with small rounded corners (`clip(MaterialTheme.shapes.small)`).
- **State:** the selected album uses `rememberSaveable`. The shown photos are computed from it on each recomposition.

## Full code

::source samples/screens/Photos.kt

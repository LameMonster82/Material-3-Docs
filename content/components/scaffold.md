---
title: Scaffold
api: Scaffold
category: Layout
thumb: scaffold.basic
summary: The layout of a screen: top bar, bottom bar, FAB, snackbars and content.
---

A scaffold lays out a whole screen. You give it the parts, and it places them: the top bar at the top, the bottom bar at the bottom, the FAB above the bottom bar, and your content in between.

Use one `Scaffold` per screen.

::example scaffold.basic

## param content
The main content of the screen.

It receives `PaddingValues`: the space taken by the bars. Apply it with `Modifier.padding(innerPadding)`, or your content goes under the bars.
For a list, pass it as `contentPadding` instead, so items can scroll under the bars.

## param topBar
The bar at the top. Usually a [[TopAppBar]].

## param bottomBar
The bar at the bottom. Usually a [[NavigationBar]] or a [[BottomAppBar]].

## param floatingActionButton
The main action of the screen. Usually a [[FloatingActionButton]].

## param floatingActionButtonPosition
Where the FAB sits: `FabPosition.End` (default), `Start`, `Center`, or `EndOverlay` (over the bottom bar).

## param snackbarHost
Where snackbars appear. Usually `SnackbarHost(snackbarHostState)`.
Show a snackbar with `snackbarHostState.showSnackbar("Saved")` from a coroutine.

## param modifier
Changes size, padding, or position of the scaffold. See the [Modifier guide](../guides/modifier.html).
Add `Modifier.nestedScroll(...)` here when the top bar has a `scrollBehavior`.

## param containerColor
The background color of the screen. Default: the theme's `background`.

## param contentColor
The default color for text and icons in the content.

## param contentWindowInsets
Space kept free for system bars around the content. The default is usually right.

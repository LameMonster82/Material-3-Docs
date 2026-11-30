---
title: Top app bar
api: TopAppBar
variants: [CenterAlignedTopAppBar, MediumTopAppBar, LargeTopAppBar, MediumFlexibleTopAppBar, LargeFlexibleTopAppBar, TwoRowsTopAppBar]
familyTitle: Top app bar types
category: Navigation
thumb: topappbar.basic
summary: The bar at the top of a screen, with title, navigation and actions.
form1: Basic | A title, with optional navigation icon and actions.
form2: With subtitle | Adds a `subtitle` below the title.
---

A top app bar shows the title of the screen, a navigation button on the left, and actions on the right.
Put it in the `topBar` slot of a [[Scaffold]].

::example topappbar.basic

There are four basic types. Medium and large bars start tall and can shrink to the small size while the user scrolls. See [Top app bar types](#family).

::example topappbar.variants

Expressive adds flexible medium and large bars, with an optional subtitle and centered title.

::example topappbar.flexible

## param title
The title of the screen. Usually one `Text`. Long titles are cut off with "…".

## param subtitle
A second, smaller line under the title.

::example topappbar.subtitle

## param navigationIcon
A button at the start of the bar, usually back or menu. Use an `IconButton`.

## param actions
Buttons at the end of the bar. Use `IconButton`s. Put rare actions in an overflow menu behind a "more" icon.
Items are placed in a `Row`.

## param modifier
Changes size, padding, or position of the bar. See the [Modifier guide](../guides/modifier.html).

## param titleHorizontalAlignment
Where the title sits: `Alignment.Start` or `Alignment.CenterHorizontally`.

## param colors
Sets the background, title and icon colors, and the background while content scrolls under the bar.
Make one with [[TopAppBarDefaults.topAppBarColors]].

::example topappbar.colors

## param scrollBehavior
How the bar reacts when the content scrolls. Default: it does not move.
Get one from [[TopAppBarDefaults]]:

- `pinnedScrollBehavior()`: stays put, changes color.
- `enterAlwaysScrollBehavior()`: hides when scrolling down, comes back when scrolling up.
- `exitUntilCollapsedScrollBehavior()`: medium and large bars shrink to the small size.

You must also connect the scrolling content: add `Modifier.nestedScroll(scrollBehavior.nestedScrollConnection)` to the `Scaffold`.

## param expandedHeight
The height of the bar. For medium and large bars, the height before shrinking.

## param collapsedHeight
The height of a medium or large bar after it shrinks.

## param windowInsets
Space kept free for system bars, like the status bar on phones. The default is usually right.

## param contentPadding
Space between the edge of the bar and its content.

## variant CenterAlignedTopAppBar
The title is in the middle. Use it on the main screen of an app.

::example topappbar.center

## variant MediumTopAppBar
A taller bar with the title on its own row. It shrinks to a normal bar when you scroll, if you pass a `scrollBehavior`.

::example topappbar.medium

## variant LargeTopAppBar
Like `MediumTopAppBar`, with a bigger title.

::example topappbar.large

## variant MediumFlexibleTopAppBar
An Expressive medium bar. It can show a `subtitle` and center the title.

::example topappbar.flexible

## variant LargeFlexibleTopAppBar
An Expressive large bar. It can show a `subtitle` and center the title.

::example topappbar.large.flexible

## variant TwoRowsTopAppBar
The bar the medium and large bars are built on. You set both heights, and the title gets `expanded` so it can change.

::example topappbar.tworows

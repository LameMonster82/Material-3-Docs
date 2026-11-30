---
title: Bottom app bar
api: BottomAppBar
variants: [FlexibleBottomAppBar]
familyTitle: Bottom app bar types
category: Navigation
thumb: bottomappbar.basic
summary: A bar at the bottom of the screen with actions and a FAB.
form1: Actions and FAB | Icon buttons on the start, a FAB on the end.
form2: Actions and FAB, hides on scroll | Adds `scrollBehavior`.
form3: Custom content | You place everything.
form4: Custom content, hides on scroll | Adds `scrollBehavior`.
---

A bottom app bar holds actions for the current screen, at the bottom where thumbs reach easily.
Put it in the `bottomBar` slot of a [[Scaffold]].

For switching between destinations, use a [[NavigationBar]] instead.

::example bottomappbar.basic

## param actions
Icon buttons at the start of the bar. Placed in a `Row`.

## param floatingActionButton
A FAB at the end of the bar. Give it `FloatingActionButtonDefaults.bottomAppBarFabElevation()` so it does not float.

## param content
Everything inside the bar, in a `Row`.

## param scrollBehavior
Hides the bar when the user scrolls down. Get one from `BottomAppBarDefaults.exitAlwaysScrollBehavior()`.
Also add `Modifier.nestedScroll(scrollBehavior.nestedScrollConnection)` to the `Scaffold`.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param containerColor
The background color.

## param contentColor
The default color for icons inside.

## param tonalElevation
Tints the background a little toward the primary color.

## param contentPadding
Space between the edge of the bar and its content.

## param horizontalArrangement
How the items are spread across the bar.

## param expandedHeight
The height of the bar.

## param windowInsets
Space kept free for system bars, like the gesture bar on phones. The default is usually right.

## variant FlexibleBottomAppBar
An Expressive bottom bar for actions only. It has no FAB slot; put a filled icon button in the row instead.

::example bottomappbar.flexible

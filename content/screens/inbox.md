---
title: Inbox
summary: A mail inbox. Bottom bar and list on a phone; rail, list and open message on a wide window.
order: 3
thumb: screen.inbox.phone
uses: [Scaffold, TopAppBar, NavigationBar, NavigationRail, ExtendedFloatingActionButton, FloatingActionButton, BadgedBox, LazyColumn, ListItem, VerticalDivider, FilledTonalButton, OutlinedButton]
---

A mail inbox with folders, a list of messages, and the open message.

::picture screen.inbox.phone

::picture screen.inbox.wide

## How it is built

- **Layout:** this screen writes the "if wide" by hand: `sizeClass.isWidthAtLeastBreakpoint(WIDTH_DP_EXPANDED_LOWER_BOUND)`. Compare with the [Settings](settings.html) screen, which lets a pane scaffold decide.
  - **Phone:** a [[Scaffold]] with a [[TopAppBar]], a [[NavigationBar]] as `bottomBar`, and an [[ExtendedFloatingActionButton]].
  - **Wide:** a `Row` with a [[NavigationRail]] (the FAB goes in its `header`), the list at 360 dp, a [[VerticalDivider]], and the open message.
- **One list of destinations:** an `enum class Destination` feeds both the bar and the rail, so they never get out of step.
- **Unread count:** [[BadgedBox]] puts a [[Badge]] with the count on the inbox icon. Unread subjects are bold.
- **Messages:** a [[LazyColumn]] of [[ListItem]]s with `key = { it.id }`. The sender is the `overlineContent`, the first line of the body the `supportingContent`, cut with `maxLines = 1` and `TextOverflow.Ellipsis`.
- **State:** the destination and the open message use `rememberSaveable`, so they survive rotation. See the [State guide](../guides/state.html#remembersaveable).

## Full code

::source samples/screens/Inbox.kt

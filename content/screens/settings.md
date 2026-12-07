---
title: Settings
summary: Categories and their switches. One pane on a phone, two side by side on a wide window.
order: 1
thumb: screen.settings.phone
uses: [ListDetailPaneScaffold, AnimatedPane, TopAppBar, ListItem, SegmentedListItem, Switch, IconButton]
---

A settings screen: a list of categories, and the switches of the open category.

::picture screen.settings.phone

::picture screen.settings.wide

## How it is built

- **Layout:** a [[ListDetailPaneScaffold]]. The categories are the list pane, the switches the detail pane. Its navigator decides how many panes fit, so the screen code has no "if wide". See the [Adaptive layouts guide](../guides/adaptive.html#pane-layouts).
- **Opening a category:** a click calls `navigator.navigateTo(ListDetailPaneScaffoldRole.Detail, index)`. On a phone this covers the list; the detail then shows a back button, because `navigator.canNavigateBack()` is `true`.
- **Selected row:** on a wide window the open category is highlighted with `ListItem(selected = ...)`. On a phone there is nothing to highlight, since the list is hidden while a category is open.
- **Switches:** each row is a [[SegmentedListItem]] in its checked form, so the whole row toggles. The `Switch` inside gets `onCheckedChange = null`: it only shows the value. `ListItemDefaults.segmentedShapes(index, count)` rounds only the outer corners of the group.
- **State:** all switch values live in one `mutableStateMapOf` in the screen, above both panes. They stay when the user switches categories. See [State hoisting](../guides/state.html#state-hoisting).

## Full code

::source samples/screens/Settings.kt

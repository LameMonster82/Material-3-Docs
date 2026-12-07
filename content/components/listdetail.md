---
title: List-detail layout
api: ListDetailPaneScaffold
parts: [AnimatedPane, LevitatedPaneScrim]
familyTitle: Parts
category: Layout
thumb: adaptive.listdetail.expanded
summary: A list and the selected item. Side by side on wide windows, one at a time on phones.
form1: With a value | You say which panes show. For full control or tests.
form2: With a state | Animates between layouts. Use this with a navigator.
---

A list-detail layout shows a list, and the details of the item the user picked. Think of a mail app.

- On a wide window, the list and the detail show **side by side**.
- On a phone, only **one pane** shows. Picking an item opens the detail; back goes to the list.

You don't write the "if wide, else" yourself. A **navigator** knows the window size and which item is open, and the scaffold shows the right panes.

::example adaptive.listdetail.expanded

::example adaptive.listdetail.compact

The steps:

1. Create a navigator with [[rememberListDetailPaneScaffoldNavigator]]. The type argument is the key of an item, here an `Int`.
2. Pass its `scaffoldDirective` and `scaffoldState` to `ListDetailPaneScaffold`.
3. Wrap each pane's content in [[AnimatedPane]].
4. When the user picks an item, call `navigator.navigateTo(ListDetailPaneScaffoldRole.Detail, key)`.
5. Read the open item from `navigator.currentDestination?.contentKey`.

`navigateTo` and `navigateBack` are `suspend` functions. Call them from `rememberCoroutineScope().launch { }`.

On a phone, give the detail pane a back button that calls `navigator.navigateBack()`. Show it only when `navigator.canNavigateBack()` is `true`. For the system back gesture, see the [Adaptive layouts guide](../guides/adaptive.html#back).

This is in a separate library: `org.jetbrains.compose.material3.adaptive:adaptive-layout`, plus `adaptive-navigation` for the navigator. It is experimental: add `@OptIn(ExperimentalMaterial3AdaptiveApi::class)`.

## param directive
How many panes fit and how much space goes between them. Pass `navigator.scaffoldDirective`.
To make your own, see [[calculatePaneScaffoldDirective]].

## param value
Which panes show and which are hidden, as a fixed value. Usually you pass `scaffoldState` instead.

## param scaffoldState
Which panes show, with animations between changes. Pass `navigator.scaffoldState`.

## param listPane
The list. Wrap it in `AnimatedPane { }`.

## param detailPane
The details of the open item. Wrap it in `AnimatedPane { }`. Show a hint like "Pick a message" when nothing is open.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param extraPane
An optional third pane, for more about the detail, like attachments. It shows next to the detail on very wide windows, and replaces it on smaller ones.

## param paneExpansionDragHandle
A handle between the panes that the user drags to change their widths. Usually a `VerticalDragHandle` with `Modifier.paneExpansionDraggable(...)`.

## param paneExpansionState
Remembers where the user dragged the handle. Create it with [[rememberPaneExpansionState]].

## param content@AnimatedPane
What the pane shows.

## param enterTransition
How the pane appears. The default slides and fades it in, depending on the layout change.

## param exitTransition
How the pane disappears.

## param boundsAnimationSpec
How the pane moves and resizes when the layout changes.

## param dragToResizeHandle
A handle to resize the pane when it floats over the others, for example as a sheet.

## param onClick
Called when the user taps the scrim. The default closes the floating pane.

## param color
The color of the scrim.

## param shape
The shape of the pane. Also used for its shadow when the pane floats over the others.

## variant AnimatedPane
The wrapper for the content of each pane. It animates the pane in and out when the layout changes, like when the window gets wider or the user opens an item.
Use it inside the pane slots of [[ListDetailPaneScaffold]] and [[SupportingPaneScaffold]] only.

::example adaptive.listdetail.expanded

## variant LevitatedPaneScrim
The dim layer behind a pane that floats over the others, like a dialog. Panes float when you use a "levitate" adapt strategy. See [[AdaptStrategy]].

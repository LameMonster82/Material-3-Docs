---
title: Supporting pane layout
api: SupportingPaneScaffold
category: Layout
thumb: adaptive.supporting
summary: Main content with a side pane of related content on wide windows.
form1: With a value | You say which panes show. For full control or tests.
form2: With a state | Animates between layouts. Use this with a navigator.
---

A supporting pane layout shows your main content, and a smaller pane with related content next to it. Think of a recipe with "similar recipes", or a document with comments.

- On a wide window, both show side by side.
- On a phone, only the main pane shows. Open the supporting pane with `navigator.navigateTo(SupportingPaneScaffoldRole.Supporting)`.

::example adaptive.supporting

It works like the [[ListDetailPaneScaffold|list-detail layout]]: create a navigator with [[rememberSupportingPaneScaffoldNavigator]], pass its `scaffoldDirective` and `scaffoldState`, and wrap each pane in [[AnimatedPane]].

Use a list-detail layout when the user picks one item from many. Use a supporting pane when the main content is always there and the side pane adds to it.

## param directive
How many panes fit and how much space goes between them. Pass `navigator.scaffoldDirective`.

## param value
Which panes show and which are hidden, as a fixed value. Usually you pass `scaffoldState` instead.

## param scaffoldState
Which panes show, with animations between changes. Pass `navigator.scaffoldState`.

## param mainPane
The main content. Wrap it in `AnimatedPane { }`.

## param supportingPane
The related content. Wrap it in `AnimatedPane { }`.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param extraPane
An optional third pane. It shows on very wide windows, and replaces the supporting pane on smaller ones.

## param paneExpansionDragHandle
A handle between the panes that the user drags to change their widths.

## param paneExpansionState
Remembers where the user dragged the handle. Create it with [[rememberPaneExpansionState]].

---
title: List-detail scenes
api: rememberListDetailSceneStrategy
variants: [rememberSupportingPaneSceneStrategy]
familyTitle: Pane scene strategies
section: foundation
category: Navigation
summary: Show list and detail entries of a NavDisplay side by side on wide windows.
also: [ListDetailSceneStrategy, SupportingPaneSceneStrategy]
---

A [[ListDetailSceneStrategy]] makes [[NavDisplay]] show a list entry and a detail entry **side by side** when the window is wide enough. On a phone, it shows one at a time, like any back stack.

It is the Navigation 3 way to build a [[ListDetailPaneScaffold]]. The difference: you don't use a navigator. The back stack is the only state, and the strategy reads the panes from it.

1. Create the strategy with `rememberListDetailSceneStrategy()` and pass it in `sceneStrategies`.
2. Mark entries with metadata: `ListDetailSceneStrategy.listPane()` on the list, `detailPane()` on the detail, optionally `extraPane()`.
3. Navigate as always: add the detail key to the back stack.

```kotlin
val listDetail = rememberListDetailSceneStrategy<Any>()
NavDisplay(
    backStack = backStack,
    sceneStrategies = listOf(listDetail),
    entryProvider = entryProvider {
        entry<NoteList>(metadata = ListDetailSceneStrategy.listPane(detailPlaceholder = { Text("Pick a note") })) { ... }
        entry<NoteDetail>(metadata = ListDetailSceneStrategy.detailPane()) { key -> ... }
    },
)
```

::example nav3.listdetail.wide

On a phone the same back stack shows only the note, like the second picture on the [[NavDisplay]] page.

When the user opens another note on a wide window, replace the detail key instead of adding one more. Otherwise back goes through every note they looked at.

It is experimental: add `@OptIn(ExperimentalMaterial3AdaptiveApi::class)`. The library is `org.jetbrains.compose.material3.adaptive:adaptive-navigation3`.

## param shouldHandleSinglePaneLayout
Set to `true` to use the scaffold also when only one pane fits. By default, single-pane layouts are left to the next strategy.

## param backNavigationBehavior
How back moves between panes. The default goes back until the shown panes change.

## param directive
How many panes fit, from the window size. The default reads the current window.

## param adaptStrategies
What happens to a pane that doesn't fit: hidden, or shown over the others.

## param paneExpansionDragHandle
A handle between the panes that the user drags to change their widths.

## param paneExpansionState
Remembers where the user dragged the handle.

## variant rememberSupportingPaneSceneStrategy
The same for a main entry with a supporting entry next to it. Mark entries with `SupportingPaneSceneStrategy.mainPane()` and `supportingPane()`. See [[SupportingPaneScaffold]] for when to use this layout.

---
api: ThreePaneScaffoldNavigator
summary: Decides which panes of a list-detail or supporting pane layout show, and keeps the back history.
get: Use [[rememberListDetailPaneScaffoldNavigator]] or [[rememberSupportingPaneScaffoldNavigator]].
---

The navigator of a [[ListDetailPaneScaffold]] or [[SupportingPaneScaffold]]. It knows the window size, which pane is open, which item is open, and how to go back.

You call `navigateTo` when the user opens something and `navigateBack` for back. The scaffold follows.

The type argument `T` is the key of what is open, like an item ID. Use a type that can be saved, like `Int` or `String`, so it survives screen rotation.

::example adaptive.listdetail.expanded

## member scaffoldDirective
How many panes fit in the window. Pass it to the scaffold's `directive`.

## member scaffoldState
Which panes show, with animations. Pass it to the scaffold's `scaffoldState`.

## member scaffoldValue
Which panes show right now, without animation state.

## member currentDestination
The open pane and its `contentKey`. `null` before anything was opened.

## member navigateTo
Opens a pane, like `ListDetailPaneScaffoldRole.Detail`, with an optional key. A `suspend` function.

## member canNavigateBack
`true` if there is something to go back to. Use it to show or hide a back button.

## member navigateBack
Goes back. Returns `false` if there was nothing to go back to. A `suspend` function.

## member seekBack
Moves part of the way back, for a predictive back gesture. `fraction` goes from 0 to 1.

## member peekPreviousScaffoldValue
The panes that would show after going back, without going back.

## member isDestinationHistoryAware
Whether back follows the full history, or only goes from detail to list.

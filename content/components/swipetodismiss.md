---
title: Swipe to dismiss
api: SwipeToDismissBox
category: Containment
thumb: swipe.basic
summary: Lets the user swipe an item away, showing an action behind it.
---

A swipe-to-dismiss box lets the user swipe an item sideways, for example to delete or archive it. While swiping, a background shows what will happen.

The box keeps the swipe position in a state. Create it with `rememberSwipeToDismissBoxState()`.

::example swipe.basic

When the item is swiped all the way, `onDismiss` runs with the direction. Remove the item from your list there.
Read `state.dismissDirection` in `backgroundContent` to show a different background for each direction.

## Longer Example

Swipe a row to the start to delete it, with an "Undo" action in a snackbar.

- Each row has its own `rememberSwipeToDismissBoxState()`. The `key` in `items` keeps it with the right row.
- `enableDismissFromStartToEnd = false` allows only one direction.
- `onDismiss` removes the item from the list and shows the snackbar. "Undo" puts it back at the same position.
- `Modifier.animateItem()` closes the gap smoothly.

::example lists.longer.swipe

## param state
The swipe position. Create it with `rememberSwipeToDismissBoxState()`.

## param content
The item, usually a `ListItem`.

## param backgroundContent
What shows behind the item while swiping, usually a color and an icon. Placed in a `Row`.

## param onDismiss
Called when the item is swiped away. Receives the direction: `StartToEnd` or `EndToStart`.

## param enableDismissFromStartToEnd
Set to `false` to block swiping from the start side.

## param enableDismissFromEndToStart
Set to `false` to block swiping from the end side.

## param gesturesEnabled
Set to `false` to turn off swiping.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

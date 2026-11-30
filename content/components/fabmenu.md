---
title: FAB menu
api: FloatingActionButtonMenu
parts: [FloatingActionButtonMenuItem, ToggleFloatingActionButton]
familyTitle: Parts
category: Actions
thumb: fabmenu.open
summary: An Expressive FAB that opens a short list of related actions.
---

A FAB menu opens from a floating action button and shows two to six related actions, like "Email", "Share" and "Contact".

It has three pieces:

1. `FloatingActionButtonMenu` holds everything. It opens while `expanded` is `true`.
2. A `ToggleFloatingActionButton` in the `button` slot. It morphs between closed and open.
3. One `FloatingActionButtonMenuItem` per action.

::example fabmenu.open

Inside `ToggleFloatingActionButton`, `checkedProgress` goes from 0 (closed) to 1 (open). Use it to switch the icon, and `Modifier.animateIcon { checkedProgress }` to animate its color and size.

## param expanded
Whether the menu is open. Pass your state here.

## param button
The button that opens and closes the menu. Use a [[ToggleFloatingActionButton]].

## param content
The actions. Add one [[FloatingActionButtonMenuItem]] each.

## param horizontalAlignment
Where the items line up: at the end (default), the start or the center.

## param checked
Whether the toggle button is in the open state.

## param onCheckedChange
Called with the new value when the toggle button is clicked. Update your state here.

## param onClick
Called when the item is clicked. Close the menu here too.

## param text
The label of the item.

## param icon
The icon of the item.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param containerColor
The background color. For the toggle button, a function of the progress, from closed to open color.

## param contentColor
The text and icon color of an item.

## param contentAlignment
Where the icon sits while the toggle button changes size.

## param containerSize
The size of the toggle button, as a function of the progress. Use the sizes in [[ToggleFloatingActionButtonDefaults]].

## param containerCornerRadius
The corner radius of the toggle button, as a function of the progress.

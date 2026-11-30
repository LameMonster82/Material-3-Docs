---
title: App bar row
api: AppBarRow
variants: [AppBarColumn]
parts: [AppBarOverflowIndicator]
familyTitle: Types and parts
category: Actions
thumb: appbarrow.overflow
summary: A row of actions that moves extra actions into a menu.
---

An app bar row lays out actions for an app bar or toolbar. Actions that don't fit, or go past `maxItemCount`, move into an overflow menu behind a "more" button.

Use it in the `actions` slot of a [[TopAppBar]], or in a toolbar. `AppBarColumn` does the same top to bottom.

Like [[ButtonGroup]], it takes items, not composables: add them with `clickableItem`, `toggleableItem` and `customItem`. Each item needs a `label`, shown in the menu.

::example appbarrow.overflow

## param content
The items. Add them with `clickableItem(onClick, icon, label)`, `toggleableItem(...)` or `customItem(...)`.

## param maxItemCount
The most items shown. The rest go into the menu. Default: as many as fit.

## param overflowIndicator
The button that opens the menu. Default: [[AppBarOverflowIndicator]], a "more" icon button.

## param menuState
Opens and closes the overflow menu. Passed to you in `overflowIndicator`.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param enabled
Set to `false` to make the overflow button gray and not clickable.

## param shape
Sets the outline of the overflow button.

## param colors
Sets the colors of the overflow button.

## param interactionSource
Lets you observe or control press, hover and focus states. Leave it `null` unless your code must react to them. See [[InteractionSource]].

## variant AppBarColumn
The same as `AppBarRow`, but the items go top to bottom. Use it in a vertical toolbar or a rail.

::example appbarcolumn.overflow

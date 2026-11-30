---
title: Short navigation bar
api: ShortNavigationBar
parts: [ShortNavigationBarItem]
familyTitle: Parts
category: Navigation
thumb: shortnavbar.basic
summary: The Expressive navigation bar. Shorter, with icons beside labels on wide screens.
---

The short navigation bar is the Expressive version of the [[NavigationBar]]. It is shorter, and on medium-width screens it can put labels next to icons.

Use it the same way: in the `bottomBar` slot of a [[Scaffold]], with one item per destination. You keep the selected index in a variable.

::example shortnavbar.basic

## param content
The items. Add one [[ShortNavigationBarItem]] for each destination.

## param arrangement
How the items fill the bar: spread over the full width, or centered.

## param selected
Whether this item is the current destination.

## param onClick
Called when the item is clicked. Set your selected index and navigate here.

## param icon
The icon of the item.

## param label
The name of the destination. Required. Pass `null` only if the icon is very clear.

## param iconPosition
Where the icon sits: above the label (`NavigationItemIconPosition.Top`), or before it (`Start`).

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param enabled
Set to `false` to make the item gray and not clickable.

## param containerColor
The background color of the bar.

## param contentColor
The default color for content inside the bar.

## param windowInsets
Space kept free for system bars. The default is usually right.

## param colors
Sets icon, label and indicator colors. Make one with [[ShortNavigationBarItemDefaults.colors]].

## param interactionSource
Lets you observe or control press, hover and focus states. Leave it `null` unless your code must react to them. See [[InteractionSource]].

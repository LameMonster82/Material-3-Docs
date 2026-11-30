---
title: Navigation bar
api: NavigationBar
parts: [NavigationBarItem]
familyTitle: Parts
category: Navigation
thumb: navbar.basic
summary: The bar at the bottom of a phone screen, for switching between 3–5 main destinations.
---

A navigation bar switches between the main destinations of an app. Use it on phones, with three to five items.
On wider screens, use a [[NavigationRail]] instead.

Put it in the `bottomBar` slot of a [[Scaffold]]. Inside, add one `NavigationBarItem` per destination.

The bar does not know which item is selected. You keep the selected index in a variable.

::example navbar.basic

## param content
The items. Add one [[NavigationBarItem]] for each destination. They share the width equally.

## param selected
Whether this item is the current destination. Usually `index == selectedIndex`.

## param onClick
Called when the item is clicked. Set your selected index and navigate here.

## param icon
The icon of the item. Wrap it in a `BadgedBox` to show a count.

::example navbar.badge

## param label
The name of the destination. Keep it to one short word.

## param alwaysShowLabel
Set to `false` to show the label only on the selected item.

::example navbar.labels.selected

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param enabled
Set to `false` to make the item gray and not clickable.

## param containerColor
The background color of the bar.

## param contentColor
The default color for content inside the bar.

## param tonalElevation
Tints the background a little toward the primary color, to set the bar apart from the page.

## param windowInsets
Space kept free for system bars, like the gesture bar on phones. The default is usually right.

## param colors
Sets icon, label and indicator colors for selected, unselected and disabled items.
Make one with [[NavigationBarItemDefaults.colors]].

## param interactionSource
Lets you observe or control press, hover and focus states. Leave it `null` unless your code must react to them. See [[InteractionSource]].

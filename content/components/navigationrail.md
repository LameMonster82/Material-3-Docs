---
title: Navigation rail
api: NavigationRail
parts: [NavigationRailItem]
familyTitle: Parts
category: Navigation
thumb: navrail.basic
summary: A narrow side bar for switching destinations on tablets and desktops.
---

A navigation rail switches between the main destinations of an app, like a [[NavigationBar]], but sits at the side.
Use it on tablets and desktops. Put it next to your content in a `Row`.

Inside, add one `NavigationRailItem` per destination. You keep the selected index in a variable.

::example navrail.basic

## param content
The items. Add one [[NavigationRailItem]] for each destination. Items are placed in a `Column`, top to bottom.

## param header
Something above the items, usually a [[FloatingActionButton]] or a menu button.

## param selected
Whether this item is the current destination. Usually `index == selectedIndex`.

## param onClick
Called when the item is clicked. Set your selected index and navigate here.

## param icon
The icon of the item.

## param label
The name of the destination. Keep it to one short word.

## param alwaysShowLabel
Set to `false` to show the label only on the selected item.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param enabled
Set to `false` to make the item gray and not clickable.

## param containerColor
The background color of the rail.

## param contentColor
The default color for content inside the rail.

## param windowInsets
Space kept free for system bars. The default is usually right.

## param colors
Sets icon, label and indicator colors for selected, unselected and disabled items.
Make one with [[NavigationRailItemDefaults.colors]].

## param interactionSource
Lets you observe or control press, hover and focus states. Leave it `null` unless your code must react to them. See [[InteractionSource]].

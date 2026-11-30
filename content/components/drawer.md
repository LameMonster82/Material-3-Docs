---
title: Navigation drawer
api: ModalNavigationDrawer
variants: [DismissibleNavigationDrawer, PermanentNavigationDrawer]
parts: [ModalDrawerSheet, DismissibleDrawerSheet, PermanentDrawerSheet, NavigationDrawerItem]
familyTitle: Drawer types and parts
category: Navigation
thumb: drawer.modal
summary: A side panel with the app's destinations.
form1: Basic | The sheet does not follow the drawer state.
form2: With drawer state | Takes `drawerState`, for predictive back on Android.
---

A navigation drawer is a side panel with the app's destinations. Use it when there are more than five, or on large screens.

A drawer has three layers:

1. The drawer itself (`ModalNavigationDrawer`) wraps your whole screen.
2. A sheet (`ModalDrawerSheet`) goes in `drawerContent`. It is the panel.
3. Items (`NavigationDrawerItem`) go in the sheet, one per destination.

::example drawer.modal

There are three types:

- **Modal**: slides over the screen with a dim layer. Use on phones.
- **Dismissible**: pushes the screen aside. Use on tablets.
- **Permanent**: always visible. Use on desktops.

Each type has its own sheet. Use the matching one.

To open a modal drawer from a menu button, call `drawerState.open()` from a coroutine.

## param drawerContent
The panel. Use the sheet that matches the drawer type, like [[ModalDrawerSheet]].

## param content
The screen behind the drawer. For a sheet, the items inside it, placed in a `Column`.

## param drawerState
Whether the drawer is open. Create it with `rememberDrawerState(DrawerValue.Closed)`. Call `open()` and `close()` on it.

## param gesturesEnabled
Set to `false` to stop the user from swiping the drawer open or closed.

## param scrimColor
The color of the dim layer behind a modal drawer.

## param label
The name of the destination.

## param selected
Whether this item is the current destination.

## param onClick
Called when the item is clicked. Navigate and close the drawer here.

## param icon
An icon before the label.

## param badge
Something at the end of the item, like a count.

## param modifier
Changes size, padding, or position. Items usually get `Modifier.padding(horizontal = 12.dp)`.

## param shape
Sets the outline of the item. Default: fully round.

## param colors
Sets item colors for selected and unselected. Make one with [[NavigationDrawerItemDefaults.colors]].

## param drawerShape
Sets the outline of the sheet.

## param drawerContainerColor
The background color of the sheet.

## param drawerContentColor
The default color for text and icons in the sheet.

## param drawerTonalElevation
Tints the sheet a little toward the primary color.

## param windowInsets
Space kept free for system bars inside the sheet.

## param interactionSource
Lets you observe or control press, hover and focus states. Leave it `null` unless your code must react to them. See [[InteractionSource]].

## variant DismissibleNavigationDrawer
A drawer that pushes the content aside instead of covering it. There is no dim layer.

::example drawer.dismissible

## variant PermanentNavigationDrawer
A drawer that is always open, next to the content. Use it on wide screens.

::example drawer.permanent

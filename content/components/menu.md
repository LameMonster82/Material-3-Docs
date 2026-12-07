---
title: Menu
api: DropdownMenu
parts: [DropdownMenuItem, CheckableDropdownMenuItem, SelectableDropdownMenuItem, DropdownMenuGroup, DropdownMenuPopup]
familyTitle: Parts
category: Selection
thumb: menu.basic
summary: A list of choices that opens on top of the screen.
form1: Basic | Text, icons and `onClick`.
form2: Expressive | Takes a `shape`, `supportingText` and `trailingContent`.
---

A menu shows a list of choices on top of the screen, usually opened from a "more" button.

The menu opens next to its parent. Put the button and the `DropdownMenu` in the same `Box`.
The menu is shown while `expanded` is `true`. You keep that in a variable.

::example menu.basic

::example menu.icons

For options that stay on or off, use [[CheckableDropdownMenuItem]]. For one choice from a few, use [[SelectableDropdownMenuItem]]. Both are new in material3 1.13 and work inside `DropdownMenuGroup`s:

::example menu.checkable

Expressive menus can split items into groups: put `DropdownMenuGroup`s inside a `DropdownMenuPopup`.

To pick a value in a form, use an [[ExposedDropdownMenuBox]] instead.

## param expanded
Whether the menu is open. Pass your state here.

## param onDismissRequest
Called when the user taps outside the menu or presses back. Set your state to `false` here.

## param content
The items. Add one [[DropdownMenuItem]] each. Items are placed in a `Column`. Add a `HorizontalDivider` between groups.

## param text
The label of the item.

## param supportingText
A second, smaller line under the label.

## param onClick
Called when the item is clicked. Close the menu here too.

## param checked
Whether a checkable item is checked.

## param onCheckedChange
Called with the new value when a checkable item is clicked.

## param selected
Whether a selectable item is selected.

## param leadingIcon
An icon before the label.

## param checkedLeadingIcon
The leading icon while the item is checked, usually a checkmark.

## param selectedLeadingIcon
The leading icon while the item is selected.

## param trailingContent
Something after the label: an icon, or a short text like a keyboard shortcut.

## param trailingIcon
An icon or a short text after the label, like a keyboard shortcut.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param enabled
Set to `false` to make the item gray and not clickable.

## param offset
Moves the menu from its default position.

## param scrollState
Controls scrolling when the menu is too long for the screen.

## param properties
Popup options, like whether the menu takes focus.

## param shape
Sets the outline of the menu or item. See the [Shapes guide](../guides/shapes.html).

## param shapes
Sets the item shapes at rest, checked and pressed.

## param containerColor
The background color of the menu.

## param tonalElevation
Tints the menu background a little toward the primary color.

## param shadowElevation
The size of the shadow under the menu.

## param border
Draws an outline around the menu.

## param colors
Sets text and icon colors of the item. Make one with [[MenuDefaults.itemColors]].

## param horizontalArrangement
Space between the icons and the label.

## param contentPadding
Space between the edge of the item and its content.

## param interactionSource
Lets you observe or control press, hover and focus states. Leave it `null` unless your code must react to them. See [[InteractionSource]].

## param popupPositionProvider
Where the popup opens. The default puts it next to its parent.

## variant CheckableDropdownMenuItem
An Expressive menu item that works like a checkbox: it shows a checkmark when `checked`, and stays in the menu. Use it for options like "Show hidden files". Before material3 1.13 this was a form of `DropdownMenuItem`.

::example menu.checkable

## variant SelectableDropdownMenuItem
An Expressive menu item that works like a radio button: one item of a group is `selected`. Use it for choices like "Sort by: name, date, size". Before material3 1.13 this was a form of `DropdownMenuItem`.

::example menu.checkable

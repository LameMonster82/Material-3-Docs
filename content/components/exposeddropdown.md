---
title: Exposed drop-down menu
api: ExposedDropdownMenuBox
parts: [ExposedDropdownMenu]
familyTitle: Parts
category: Selection
thumb: menu.exposed
summary: A text field that opens a menu to pick a value.
---

An exposed drop-down menu is a text field with a menu under it. Use it in forms to pick one value from a list, like a size or a country.

It has three pieces, all inside the box:

1. A text field with `Modifier.menuAnchor(...)`. The menu opens under it.
2. `ExposedDropdownMenuDefaults.TrailingIcon` to show the arrow.
3. `ExposedDropdownMenu` with one `DropdownMenuItem` per option.

`menuAnchor` and `ExposedDropdownMenu` only exist inside the box.

::example menu.exposed

Use `ExposedDropdownMenuAnchorType.PrimaryNotEditable` with a `readOnly` field to pick from a fixed list. Use `PrimaryEditable` if the user can also type to filter the list.

## param expanded
Whether the menu is open. Pass your state here.

## param onExpandedChange
Called when the user clicks the field. Set your state to the new value here.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param content
The text field and the menu. See the three pieces above.

## param onDismissRequest
Called when the user taps outside the menu or presses back. Set `expanded` to `false` here.

## param scrollState
Controls scrolling when the list is longer than the menu.

## param matchAnchorWidth
Set to `false` to let the menu be as wide as its items, instead of as wide as the text field.

## param shape
The outline of the menu.

## param containerColor
The background color of the menu.

## param tonalElevation
Tints the menu background a little toward the primary color.

## param shadowElevation
The size of the shadow under the menu.

## param border
Draws an outline around the menu.

## variant ExposedDropdownMenu
The menu under the text field, inside an [[ExposedDropdownMenuBox]]. Put one [[DropdownMenuItem]] per option in it. Since Compose 1.13 it is a normal function, not only part of the box's scope; it still has to be inside the box.

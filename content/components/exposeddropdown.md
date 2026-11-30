---
title: Exposed drop-down menu
api: ExposedDropdownMenuBox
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

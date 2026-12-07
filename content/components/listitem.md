---
title: List item
api: ListItem
variants: [SegmentedListItem]
familyTitle: List item types
category: Containment
thumb: listitem.leading.trailing
summary: One row in a list, with text, an icon and a control.
form1: Basic | Not clickable. The headline goes in the trailing `content` lambda.
form2: Clickable | Takes `onClick`. The headline goes in `content`.
form3: Selectable | Takes `selected` and `onClick`.
form4: Toggleable | Takes `checked` and `onCheckedChange`. The whole row toggles.
---

A list item is one row in a list. It has a headline, and optionally a line above, a line below, something at the start, and something at the end.

Put list items in a `LazyColumn` for long lists.

::example listitem.basic

::example listitem.leading.trailing

The headline goes in the trailing lambda: `ListItem(supportingContent = { ... }) { Text("Headline") }`. Before material3 1.13 it was a `headlineContent` parameter; that form is deprecated.

The clickable, selectable and toggleable forms make the whole row react, and change shape while pressed. They are Expressive.

::example listitem.checkbox

`SegmentedListItem` is for lists where items touch, like a settings group. Give each item the shape for its position, so only the outer corners of the group are round.

## Longer Example

A contact list: avatar, name and email, a favorite toggle, and dividers that start after the avatar.

The list is a `mutableStateListOf`. Changing an element (`contacts[i] = contact.copy(...)`) updates the screen. A whole row is clickable with `Modifier.clickable`; the star is its own button inside it.

::example lists.longer.listitem

## param content
The main text of the row, the headline. Usually one `Text`.

## param overlineContent
A small line above the headline.

## param supportingContent
A line or two below the headline, with more detail.

## param leadingContent
Something at the start: an icon, an avatar or a checkbox.

::example listitem.avatar

## param trailingContent
Something at the end: a switch, a checkbox, a time or an icon.

## param onClick
Called when the row is clicked.

## param onLongClick
Called when the row is pressed for a long time.

## param onLongClickLabel
What a long press does, for screen readers.

## param selected
Whether the row is selected.

## param checked
Whether the row is checked.

## param onCheckedChange
Called with the new value when the row is clicked.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param enabled
Set to `false` to make the row gray and not clickable.

## param verticalAlignment
How the leading and trailing content line up with the text: top or centered.

## param colors
Sets background and content colors.
Make one with [[ListItemDefaults.colors]].

::example listitem.colors

## param shapes
Sets the row shape at rest, pressed, selected and so on.

## param elevation
Sets the tint and shadow in different states.

## param tonalElevation
Tints the background a little toward the primary color.

## param shadowElevation
The size of the shadow under the row.

## param contentPadding
Space between the edge of the row and its content.

## param interactionSource
Lets you observe or control press, hover and focus states. Leave it `null` unless your code must react to them. See [[InteractionSource]].

## variant SegmentedListItem
Get the shape for each position with `ListItemDefaults.segmentedShapes(index, count)`, and keep a small gap between the items.

::example listitem.segmented

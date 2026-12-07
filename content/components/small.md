---
title: Small helpers
api: ProvideTextStyle
variants: [Scrim, VerticalDragHandle, Label, ScrollField]
familyTitle: Helpers on this page
category: Basics
thumb: small.providetextstyle
summary: ProvideTextStyle, Scrim, VerticalDragHandle, Label and ScrollField.
---

Smaller pieces that other components use, or that help build your own.

## ProvideTextStyle
Sets the text style for all `Text` inside it.

::example small.providetextstyle

## Scrim
A dim layer that covers content, for example behind your own popup.

::example small.scrim

## VerticalDragHandle
A handle to drag, for example between two resizable panes.

::example small.draghandle

## Label
Shows a short label on hover or long press, like a tooltip without a box.

::example small.label

## ScrollField
An Expressive wheel to pick a number by scrolling.

::example small.scrollfield

## param value
The text style for `Text` inside, for example `MaterialTheme.typography.titleMedium`.

## param content
The content this helper applies to.

## param label
The text of the label, shown on hover or long press.

## param isPersistent
Set to `true` to always show the label, not only on hover or long press.

## param contentDescription
What the scrim is, for screen readers, like "Close menu". Pass `null` if it can't be clicked.

## param onClick
Called when the scrim is clicked, usually to close what is on top.

## param alpha
How strong the scrim is, from 0 (clear) to 1 (full color). A function, so it can animate cheaply.

## param color
The scrim color.

## param sizes
The size of the drag handle, at rest and pressed.

## param shapes
The shape of the drag handle, at rest and pressed.

## param colors
The colors of the drag handle or scroll field.

## param state
The selected number of a scroll field and its range.

## param field
Draws one number in the scroll field.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param interactionSource
Lets you observe or control press, hover and focus states. Leave it `null` unless your code must react to them. See [[InteractionSource]].

## param contentDescription
What the scroll field picks, for screen readers, with the range if it isn't obvious: "Minutes, 0 to 59". The wheel wraps around, so this is the only way to learn its bounds.

## param enabled
Set to `false` to make the scroll field gray and not scrollable.

## param fieldAccessibilityDescription
What screen readers say for the number at an index. Should match what `field` shows.

## variant Scrim
A dim layer over content. Use it behind your own popup, and close the popup in `onClick`.

::example small.scrim

## variant VerticalDragHandle
A handle the user drags to resize two panes. You move the panes yourself, for example with `Modifier.draggable`.

::example small.draghandle

## variant Label
Shows a short label above its content on hover or long press. Lighter than a tooltip.

::example small.label

## variant ScrollField
A wheel of numbers. The user scrolls to pick one, like the minutes in a time picker.

::example small.scrollfield

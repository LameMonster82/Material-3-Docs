---
title: Checkbox
api: Checkbox
variants: [TriStateCheckbox]
familyTitle: Checkbox types
category: Selection
thumb: checkbox.states
summary: Selects one or more items from a list.
form1: Basic | Uses the default line widths.
form2: Custom strokes | Takes `checkmarkStroke` and `outlineStroke` to change line widths.
---

A checkbox turns an item on or off. Use checkboxes when the user can pick several items from a list.
For a single setting that takes effect right away, use a [[Switch]].

The checkbox does not remember its state. You keep it in a variable and update it in `onCheckedChange`.

::example checkbox.basic

::example checkbox.states

## param checked
Whether the box is checked. Pass your state here.

## param onCheckedChange
Called with the new value when the user clicks. Update your state here.
Pass `null` if a whole row handles the click. This makes the label clickable too.

::example checkbox.label

## param state
The state of a `TriStateCheckbox`: `On`, `Off` or `Indeterminate` (a dash).
Use it for a parent checkbox when only some of its children are checked.

::example checkbox.tristate

## param onClick
Called when a `TriStateCheckbox` is clicked. You decide the next state.
Pass `null` if a whole row handles the click.

## param modifier
Changes size, padding, or position of the checkbox. See the [Modifier guide](../guides/modifier.html).

## param enabled
Set to `false` to make the checkbox gray and not clickable.

## param colors
Sets the box, checkmark and border colors for every state.
Make one with [[CheckboxDefaults.colors]]. Pass only the colors you want to change.

::example checkbox.colors

## param checkmarkStroke
The line style of the checkmark, for example `Stroke(width = 3f)`.

## param outlineStroke
The line style of the box outline.

## param interactionSource
Lets you observe or control press, hover and focus states. Leave it `null` unless your code must react to them. See [[InteractionSource]].

## variant TriStateCheckbox
A checkbox with a third state: partly checked. Use it for a "select all" box when only some items are checked.

::example checkbox.tristate

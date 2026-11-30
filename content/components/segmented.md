---
title: Segmented button
api: SingleChoiceSegmentedButtonRow
variants: [MultiChoiceSegmentedButtonRow]
parts: [SegmentedButton]
familyTitle: Rows and buttons
category: Selection
thumb: segmented.single
summary: A row of joined buttons to pick one or several options.
form1: Checkable | For a multi-choice row. Takes `checked` and `onCheckedChange`.
form2: Selectable | For a single-choice row. Takes `selected` and `onClick`.
---

A segmented button is a row of joined buttons. Use it to switch views or pick options, with two to five choices.

- `SingleChoiceSegmentedButtonRow`: one option at a time, like radio buttons.
- `MultiChoiceSegmentedButtonRow`: any number of options, like checkboxes.

Inside the row, add one `SegmentedButton` per option. `SegmentedButton` only exists inside a row.

::example segmented.single

::example segmented.multi

## param content
The buttons. Add one [[SegmentedButton]] per option.

## param space
The overlap between buttons, so their borders join. Default: one border width.

## param shape
The outline of one button. Use `SegmentedButtonDefaults.itemShape(index, count)`: it rounds only the outer corners of the first and last button.

## param selected
Whether this option is selected, in a single-choice row.

## param onClick
Called when the button is clicked. Set your selected option here.

## param checked
Whether this option is checked, in a multi-choice row.

## param onCheckedChange
Called with the new value when the button is clicked.

## param label
The text of the button.

## param icon
The icon before the label. Default: a checkmark while selected.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param enabled
Set to `false` to make the button gray and not clickable.

## param colors
Sets colors for selected, unselected and disabled. Make one with [[SegmentedButtonDefaults.colors]].

## param border
The outline of the button.

## param contentPadding
Space between the edge of the button and its content.

## param interactionSource
Lets you observe or control press, hover and focus states. Leave it `null` unless your code must react to them. See [[InteractionSource]].

## variant MultiChoiceSegmentedButtonRow
A row where more than one button can be on at once.

::example segmented.multi

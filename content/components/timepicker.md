---
title: Time picker
api: TimePicker
variants: [TimeInput]
parts: [TimePickerDialog]
familyTitle: Types and parts
category: Selection
thumb: timepicker.basic
summary: A clock dial, or text fields, to pick a time.
form1: Basic | Uses the default shapes.
form2: Expressive | Takes `shapes` for the time boxes and AM/PM buttons.
---

A time picker picks an hour and a minute. `TimePicker` shows a clock dial. `TimeInput` shows two text fields, which is better with a keyboard.

The picker keeps its choice in a state. Create it with `rememberTimePickerState()`, and read `state.hour` and `state.minute`.

::example timepicker.basic

::example timepicker.input

To show the picker in a dialog, put it inside a `TimePickerDialog`.

## param state
Holds the hour, the minute, and whether the clock uses 24 hours.
Create it with `rememberTimePickerState(initialHour = 9, initialMinute = 30)`. `is24Hour` follows the system setting by default.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param colors
Sets all colors of the picker. Make one with [[TimePickerDefaults.colors]].

## param shapes
Sets the shapes of the time boxes and the AM/PM buttons.

## param layoutType
Puts the dial below the time (`Vertical`) or beside it (`Horizontal`). Default: depends on the screen shape.

## param onDismissRequest
Called when the user taps outside the dialog or presses back. Close the dialog here.

## param confirmButton
The button that confirms, like "OK". Read the state and close the dialog in its `onClick`.

## param dismissButton
The button that cancels, like "Cancel".

## param title
The text at the top of the dialog, like "Select time".

## param modeToggleButton
A button to switch between the dial and the text fields.

## param content
The picker inside the dialog. A `TimePicker` or `TimeInput`.

## param shape
Sets the outline of the dialog.

## param containerColor
The background color of the dialog.

## param properties
Window options of the dialog, like whether back closes it.

## param toggle
A control to switch between picker modes, like between `TimeInput` and the new `TimeScroll`.

## variant TimeInput
Two text fields for hours and minutes, instead of a clock.

::example timepicker.input

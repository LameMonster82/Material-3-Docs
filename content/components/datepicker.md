---
title: Date picker
api: DatePicker
variants: [DateRangePicker]
parts: [DatePickerDialog]
familyTitle: Types and parts
category: Selection
thumb: datepicker.basic
summary: A calendar to pick a date or a range of dates.
---

A date picker shows a calendar to pick a date. The user can also switch to typing the date.

The picker keeps its choice in a state. Create it with `rememberDatePickerState()`, and read `state.selectedDateMillis`.
Dates are milliseconds since 1 January 1970, in UTC. Convert them with `kotlinx-datetime` or `java.time`.

::example datepicker.basic

`DateRangePicker` picks a start and an end date. Read `selectedStartDateMillis` and `selectedEndDateMillis` from its state.

::example datepicker.range

To show the picker in a dialog, put it inside a `DatePickerDialog`, with OK and Cancel buttons.

## param state
Holds the selected date, the shown month, the year range and which dates can be picked.
Create it with `rememberDatePickerState(initialSelectedDateMillis = ...)` or `rememberDateRangePickerState(...)`.
To block some dates, pass `selectableDates` to it.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param dateFormatter
How dates and months are written in the headline and year list.

## param colors
Sets all colors of the picker. Make one with [[DatePickerDefaults.colors]].

## param title
The small text at the top, like "Select date". Pass `null` to hide it.

## param headline
The large text showing the chosen date. Pass `null` to hide it.

## param showModeToggle
Set to `false` to hide the pencil button that switches to typing the date.

## param focusRequester
Moves keyboard focus to the picker when it opens.

## param onDismissRequest
Called when the user taps outside the dialog or presses back. Close the dialog here.

## param confirmButton
The button that confirms, like "OK". Read the state and close the dialog in its `onClick`.

## param dismissButton
The button that cancels, like "Cancel".

## param content
The picker inside the dialog. Usually a `DatePicker`.

## param shape
Sets the outline of the dialog.

## param tonalElevation
Tints the dialog background a little toward the primary color.

## param properties
Window options of the dialog, like whether back closes it.

## variant DateRangePicker
Picks a start and an end date.

::example datepicker.range

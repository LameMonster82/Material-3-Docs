---
title: Dialog
api: AlertDialog
variants: [BasicAlertDialog]
familyTitle: Dialog types
category: Communication
thumb: dialog.basic
summary: Asks the user to confirm or decide something before going on.
---

A dialog interrupts the user to ask for a decision, like confirming a delete.
Use it only for important questions. For a short message, use a snackbar.

A dialog is shown while it is in the composition. Keep a `Boolean` state and wrap the dialog in `if (showDialog) { ... }`.

::example dialog.basic

For a dialog with your own layout, use `BasicAlertDialog`. It gives you an empty dialog window; put a `Surface` inside.

## param onDismissRequest
Called when the user taps outside the dialog or presses back. Usually set your state to `false` here.
The dialog does not close by itself.

## param confirmButton
The button that confirms, like "Delete" or "OK". Use a `TextButton`.
Close the dialog in its `onClick`.

## param dismissButton
The button that cancels, like "Cancel". Use a `TextButton`.

## param icon
An icon above the title. When set, the title is centered.

::example dialog.icon

## param title
A short question or statement, like "Delete 3 photos?".

## param text
More detail about the decision. Keep it to one or two sentences.

## param modifier
Changes size, padding, or position of the dialog. See the [Modifier guide](../guides/modifier.html).

## param shape
Sets the outline. Default: the theme's `extraLarge` shape (28 dp corners).

## param containerColor
The background color of the dialog.

## param iconContentColor
The color of the icon.

## param titleContentColor
The color of the title.

## param textContentColor
The color of the text.

## param tonalElevation
Tints the background a little toward the primary color.

## param properties
Window options, like whether tapping outside or pressing back closes the dialog. See `DialogProperties`.

## param content
The whole dialog of a `BasicAlertDialog`. Put a `Surface` with your layout inside.

## variant BasicAlertDialog
An empty dialog window. You build the inside yourself, usually a `Surface` with your layout.

::example dialog.custom

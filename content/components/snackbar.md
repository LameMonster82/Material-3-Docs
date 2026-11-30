---
title: Snackbar
api: Snackbar
parts: [SnackbarHost]
familyTitle: Parts
category: Communication
thumb: snackbar.basic
summary: A short message at the bottom of the screen, with an optional action.
form1: Custom content | You place the message and the buttons.
form2: From SnackbarData | Draws a message shown with `SnackbarHostState`. Used by `SnackbarHost`.
---

A snackbar shows a short message at the bottom of the screen, like "Photo deleted". It can have one action, like "Undo". It goes away after a few seconds.

::example snackbar.basic

You usually don't place a `Snackbar` yourself. Instead:

1. Create a `SnackbarHostState` with `remember { SnackbarHostState() }`.
2. Pass `SnackbarHost(state)` to the `snackbarHost` slot of a [[Scaffold]].
3. Show a message from a coroutine: `state.showSnackbar("Photo deleted", actionLabel = "Undo")`.

`showSnackbar` waits until the snackbar is gone and returns whether the user pressed the action.

## param content
The message. Usually one `Text`. Keep it to one or two lines.

## param action
A button for one action, like "Undo". Use a `TextButton`.

## param dismissAction
A close button at the end.

::example snackbar.long

## param actionOnNewLine
Set to `true` to put the action under a long message.

## param snackbarData
The message, action label and callbacks of a snackbar shown with `SnackbarHostState`.

## param hostState
The state that shows messages. Call `showSnackbar` on it.

## param snackbar
How each message is drawn. Default: a standard `Snackbar`.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param shape
Sets the outline. See the [Shapes guide](../guides/shapes.html).

## param containerColor
The background color. Default: the theme's `inverseSurface`, so it stands out.

## param contentColor
The message color.

## param actionColor
The color of the action label.

## param actionContentColor
The color of the action button content.

## param dismissActionContentColor
The color of the close button.

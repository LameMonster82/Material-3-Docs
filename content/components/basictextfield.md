---
title: Basic text field
api: BasicTextField
variants: [BasicSecureTextField]
familyTitle: Basic text fields
section: foundation
category: Text
summary: A text input without Material styling. For your own text field designs.
form1: With a state | The current API. The text lives in a `TextFieldState`.
form2: With a String | The older API. You keep the text in your own state.
form3: With a TextFieldValue | The older API, with the cursor and selection.
---

`BasicTextField` is a plain area where the user types. It has no label, no outline, no background: only the text and the cursor.

Use the Material [[TextField]] or [[OutlinedTextField]] in Material apps. Use `BasicTextField` for your own design, like a search field in a custom bar.

```kotlin
val state = rememberTextFieldState()
BasicTextField(
    state = state,
    textStyle = MaterialTheme.typography.bodyLarge,
    decorator = { innerTextField ->
        Box(Modifier.border(1.dp, Color.Gray).padding(8.dp)) { innerTextField() }
    },
)
```

Read the text with `state.text`. Change it with `state.setTextAndPlaceCursorAtEnd("...")` or `state.edit { }`.

The older forms take a `value` and an `onValueChange`, like a checkbox. They still work, but new code should use the form with a state.

## param state
Holds the text, the cursor and the selection. Create it with `rememberTextFieldState()`.

## param value
The text to show. Update it in `onValueChange`.

## param onValueChange
Called with the new text when the user types. Save it in your state.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param enabled
Set to `false` to stop editing and selecting.

## param readOnly
Set to `true` to allow selecting and copying, but not editing.

## param inputTransformation
Changes or rejects what the user types, like only digits: `InputTransformation.maxLength(4)`.

## param outputTransformation
Changes how the text looks without changing it, like adding spaces in a phone number.

## param textStyle
Font, size and color of the text. Without it, the text is black, even in dark mode.

## param keyboardOptions
The kind of on-screen keyboard, like numbers or email, and its action key.

## param onKeyboardAction
Called when the user presses the action key, like "Search" or "Done".

## param keyboardActions
What the keyboard action keys do. For the older forms.

## param lineLimits
`TextFieldLineLimits.SingleLine` for one line, or `MultiLine(minHeightInLines, maxHeightInLines)`.

## param singleLine
Set to `true` for one line. For the older forms.

## param maxLines
The most lines before it scrolls. For the older forms.

## param minLines
The fewest lines of height. For the older forms.

## param visualTransformation
Changes how the text looks, like hiding a password. For the older forms.

## param onTextLayout
Called with the measured text.

## param interactionSource
Lets you observe or control press, hover and focus states. Leave it `null` unless your code must react to them. See [[InteractionSource]].

## param cursorBrush
The color of the cursor. Set it for dark backgrounds: `SolidColor(Color.White)`.

## param decorator
Draws around the text: a border, a placeholder, icons. Call `innerTextField()` once where the text goes.

## param decorationBox
The same as `decorator`, for the older forms.

## param scrollState
The scroll position when the text is longer than the field.

## param textObfuscationMode
How a password is hidden: always, or showing the last typed character for a moment.

## param textObfuscationCharacter
The character shown instead of each letter. Default: a dot.

## variant BasicSecureTextField
A basic field for passwords. It hides the text, and doesn't allow copying it.

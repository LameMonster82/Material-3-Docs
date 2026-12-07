---
title: Text field
api: TextField
variants: [OutlinedTextField, SecureTextField, OutlinedSecureTextField]
familyTitle: Text field types
category: Text input
thumb: textfield.basic
summary: Lets the user enter and edit text. Filled or outlined.
form1: State | The recommended form. Takes a `TextFieldState` that holds the text.
form2: String | The older form. You keep the text in a `String` and update it in `onValueChange`.
form3: TextFieldValue | Like the String form, but also gives you the cursor and selection.
---

A text field lets the user enter and edit text. There are two looks: filled (`TextField`) and outlined (`OutlinedTextField`). They take the same parameters.

::example textfield.basic

::example textfield.variants

For passwords, use `SecureTextField` or `OutlinedSecureTextField`. They hide the text and stop copying.

::example textfield.secure

There are three forms. Use the first one, with `TextFieldState`, for new code. Create the state with `rememberTextFieldState()`.

## param state
Holds the text and the cursor. Create it with `rememberTextFieldState("initial text")` and read it with `state.text`.

## param value
The current text. Pass your state here.

## param onValueChange
Called with the new text on every change. Update your state here. If you do not, the field does not change.

::example textfield.string

## param label
A short name for the field, like "Email". It sits inside the field and moves up when the field has text or focus.

## param labelPosition
Where the label sits: inside the field (default for `TextField`), cut into the outline (default for `OutlinedTextField`), or above it.

## param placeholder
Gray text shown while the field is empty and focused, like an example value.

::example textfield.placeholder

## param leadingIcon
An icon at the start of the field, like a search icon.

::example textfield.icons

## param trailingIcon
An icon at the end of the field, like a clear button or a password toggle.

## param prefix
Text before the input that the user cannot edit, like a currency symbol.

::example textfield.prefix

## param suffix
Text after the input that the user cannot edit, like a unit.

## param supportingText
A line of help or error text below the field.

## param isError
Set to `true` to show the field in the error color. Explain the error in `supportingText`.

::example textfield.error

## param modifier
Changes size, padding, or position of the field. See the [Modifier guide](../guides/modifier.html).
Use `Modifier.fillMaxWidth()` to stretch it.

## param enabled
Set to `false` to make the field gray. The user cannot focus, edit or copy it.

## param readOnly
Set to `true` to block editing. The user can still focus, select and copy the text.

## param textStyle
The style of the entered text. Default: the current `LocalTextStyle`.

## param lineLimits
One line or several. `TextFieldLineLimits.SingleLine` stops Enter from adding a new line.

::example textfield.multiline

## param singleLine
Set to `true` to keep the text on one line. The String-form version of `lineLimits`.

## param maxLines
The most lines shown before the field scrolls.

## param minLines
The fewest lines shown, even when empty.

## param inputTransformation
Changes or rejects what the user types, for example to allow only digits.

## param outputTransformation
Changes how the text is shown without changing the text itself, for example to add spaces to a phone number.

## param visualTransformation
Changes how the text is shown, for the String form. The String-form version of `outputTransformation`. For passwords, use [[SecureTextField]] instead: `PasswordVisualTransformation` is deprecated since Compose 1.13.

## param keyboardOptions
Which keyboard to show (text, number, email, …) and what the action key says (Done, Search, Next, …).

## param onKeyboardAction
Called when the user presses the keyboard action key.

## param keyboardActions
Called when the user presses the keyboard action key. The String-form version of `onKeyboardAction`.

## param onTextLayout
Called with the text layout after it changes. Rarely needed.

## param scrollState
Controls scrolling inside the field. Rarely needed.

## param shape
Sets the outline. See the [Shapes guide](../guides/shapes.html).

## param colors
Sets colors for every state: focused, unfocused, disabled and error.
Make one with [[TextFieldDefaults.colors]] or [[OutlinedTextFieldDefaults.colors]].

## param contentPadding
Space between the edge of the field and the text.

## param interactionSource
Lets you observe or control press, hover and focus states. Leave it `null` unless your code must react to them. See [[InteractionSource]].

## param textObfuscationMode
How a secure field hides the text: hide all, show the last typed character briefly, or show all (for a "show password" toggle).

## param textObfuscationCharacter
The character shown instead of each hidden letter. Default: a dot.

## variant OutlinedTextField
A text field with an outline instead of a fill. The label sits in the outline.

::example textfield.outlined

## variant SecureTextField
A filled field for passwords. It hides what the user types.

::example textfield.secure.filled

## variant OutlinedSecureTextField
An outlined field for passwords.

::example textfield.secure

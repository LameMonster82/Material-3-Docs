---
title: Sign in
summary: A sign-in form. Full width on a phone, in a card in the middle of a wide window.
order: 2
thumb: screen.signin.phone
uses: [OutlinedTextField, OutlinedSecureTextField, Checkbox, Button, TextButton, OutlinedButton, ElevatedCard, HorizontalDivider]
---

A sign-in form with email, password, "Remember me", and a way to create an account.

::picture screen.signin.phone

::picture screen.signin.wide

## How it is built

- **Layout:** the form is one composable, `SignInForm`. The screen only decides where it goes: on a phone it fills the screen, on a wide window it sits in an [[ElevatedCard]] 420 dp wide, on a darker `surfaceContainer` background. A form stretched over a whole desktop window is hard to read.
- **Fields:** an [[OutlinedTextField]] for the email and an [[OutlinedSecureTextField]] for the password. Both keep their text in a `TextFieldState` from `rememberTextFieldState()`. `supportingText` shows the hint under the password.
- **Remember me:** the [[Checkbox]] and its label sit in one `Row` with `Modifier.toggleable(..., role = Role.Checkbox)`, so a tap on the text toggles it too. The checkbox itself gets `onCheckedChange = null`.
- **Buttons by importance:** a full-width filled [[Button]] for the main action, an [[OutlinedButton]] for the second choice, and a [[TextButton]] for "Forgot password?". See the [[Button]] page.
- **The "or" line:** two [[HorizontalDivider]]s with `Modifier.weight(1f)` and a `Text` between them.
- **State:** the screen keeps all state and passes it into the form. The form has no state of its own, so it is easy to reuse and preview.

## Full code

::source samples/screens/SignIn.kt

---
title: Split button
api: SplitButtonLayout
category: Actions
thumb: splitbutton.basic
summary: An Expressive button with a main action and a menu arrow.
---

A split button has two parts: a main action on the left, and an arrow on the right that opens a menu with related actions.

`SplitButtonLayout` places the two parts. Use the matching buttons from [[SplitButtonDefaults]]: `LeadingButton` and `TrailingButton` (or the `Tonal`, `Outlined` and `Elevated` versions).

::example splitbutton.basic

The trailing button is checkable. While checked, its arrow turns. Open a [[DropdownMenu]] when it is checked.

## param leadingButton
The main action. Use `SplitButtonDefaults.LeadingButton`.

## param trailingButton
The menu arrow. Use `SplitButtonDefaults.TrailingButton` with `checked` and `onCheckedChange`.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param spacing
The gap between the two buttons.

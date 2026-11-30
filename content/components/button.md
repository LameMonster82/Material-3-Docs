---
title: Button
api: Button
variants: [FilledTonalButton, ElevatedButton, OutlinedButton, TextButton]
familyTitle: Button types
category: Actions
thumb: button.basic
summary: A clickable container with a label. Five types, from filled to text-only.
form1: Basic | Takes one `shape`.
form2: Expressive | Takes `shapes`: one shape at rest and one while pressed. The button morphs between them.
---

A button runs an action when clicked. Put a `Text` inside, and optionally an `Icon`.

::example button.basic

There are five button types. Use the filled `Button` for the main action on a screen. Use the others for less important actions. See [Button types](#family) for how they differ.

::example button.variants

## param onClick
Called when the button is clicked.

## param content
What the button shows. Usually a `Text`, sometimes an `Icon` and a `Text`.
The content is placed in a `Row`, so items sit side by side.

::example button.content.icon

## param modifier
Changes size, padding, or position of the button. See the [Modifier guide](../guides/modifier.html).

Expressive has five button heights, from `ButtonDefaults.ExtraSmallContainerHeight` to `ButtonDefaults.ExtraLargeContainerHeight`. Set the height with `Modifier.heightIn()`, then use the `…For(height)` helpers in [[ButtonDefaults]] so padding, text and shape match.

::example button.size.expressive

## param enabled
Set to `false` to make the button gray and not clickable.

::example button.enabled.false

## param shape
Sets the outline of the button. Default: fully rounded.
Use `ButtonDefaults.squareShape` for the square style, or any other `Shape`. The [Shapes guide](../guides/shapes.html) lists the options.

::example button.shape.rounded

## param shapes
Sets two shapes: one at rest and one while pressed. The button animates between them.
Make one with [[ButtonDefaults.shapes]]. See the [Shapes guide](../guides/shapes.html#expressive-shapes-that-change-on-press).

::example button.shapes.default

## param colors
Sets the background and text colors, for both enabled and disabled.
Make one with [[ButtonDefaults.buttonColors]]. Each button type has its own function, for example [[ButtonDefaults.outlinedButtonColors]].

::example button.colors.custom

::example button.colors.error

## param elevation
Sets the shadow height. Pass `null` for no shadow.
Make one with [[ButtonDefaults.buttonElevation]].

::example button.elevation.raised

## param border
Draws an outline. `null` means no outline. `OutlinedButton` has one by default.

::example button.border.thick

## param contentPadding
Space between the edge of the button and the content.
Use [[ButtonDefaults.ButtonWithIconContentPadding]] when the button has a leading icon.

## param interactionSource
Lets you observe or control press, hover and focus states. Leave it `null` unless your code must react to them. See [[InteractionSource]].

## variant FilledTonalButton
A button with a light fill. Less strong than `Button`. Use it for actions that matter, but are not the main one.

::example button.tonal

## variant ElevatedButton
A light button with a shadow. Use it when a button must stand out from a patterned background.

::example button.elevated

## variant OutlinedButton
A button with only an outline. Use it for secondary actions, like "Cancel" next to "Save".

::example button.outlined

## variant TextButton
A button with only text. Use it for the least important actions, and in dialogs and cards.

::example button.text

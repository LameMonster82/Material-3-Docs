---
title: Icon button
api: IconButton
variants: [FilledIconButton, FilledTonalIconButton, OutlinedIconButton]
familyTitle: Icon button types
category: Actions
thumb: iconbutton.variants
summary: A button with only an icon. Four types.
form1: Basic | Takes one `shape`.
form2: Expressive | Takes `shapes`: one shape at rest and one while pressed.
---

An icon button runs an action with just an icon. Use it in toolbars and lists, where text would take too much space.

::example iconbutton.basic

The standard `IconButton` has no background. The others add a filled, tonal or outlined container. See [Icon button types](#family).

::example iconbutton.variants

## param onClick
Called when the button is clicked.

## param content
The icon. Always set a `contentDescription` on the `Icon`, so screen readers can say what the button does.

## param modifier
Changes size, padding, or position of the button. See the [Modifier guide](../guides/modifier.html).

Expressive has five sizes. Set one with `Modifier.size(IconButtonDefaults.mediumContainerSize())`, and the icon size with `IconButtonDefaults.mediumIconSize`.

::example iconbutton.sizes

## param enabled
Set to `false` to make the button gray and not clickable.

::example iconbutton.disabled

## param shape
Sets the outline. Default: round. [[IconButtonDefaults]] has round and square presets for each size, like `smallSquareShape`.

::example iconbutton.shape.square

## param shapes
Sets two shapes: one at rest and one while pressed. Make one with [[IconButtonDefaults.shapes]].

::example iconbutton.shapes

## param colors
Sets the container and icon colors, for both enabled and disabled.
Each type has its own function in [[IconButtonDefaults]], for example `filledIconButtonColors()`.

::example iconbutton.colors

## param border
Draws an outline. Only on `OutlinedIconButton`. `null` means no outline.

## param interactionSource
Lets you observe or control press, hover and focus states. Leave it `null` unless your code must react to them. See [[InteractionSource]].

## variant FilledIconButton
An icon button with a strong fill. Use it for the main action among icon buttons.

::example iconbutton.filled

## variant FilledTonalIconButton
An icon button with a light fill.

::example iconbutton.tonal

## variant OutlinedIconButton
An icon button with an outline.

::example iconbutton.outlined

---
title: Toggle button
api: ToggleButton
variants: [ElevatedToggleButton, FilledTonalToggleButton, OutlinedToggleButton]
familyTitle: Toggle button types
category: Actions
thumb: togglebutton.variants
summary: An Expressive button that stays on or off, and changes shape when on.
also: [ToggleButtonSize, ToggleButtonShapes]
---

A toggle button is a [[Button]] that stays on or off, like "Bold" in a text editor. When checked, it changes color and shape.

The button does not remember its state. You keep it in a variable and update it in `onCheckedChange`.

::example togglebutton.variants

Toggle buttons are the pieces of a connected [[ButtonGroup]].

Each type has its own defaults object: [[ToggleButtonDefaults]], [[ElevatedToggleButtonDefaults]], [[FilledTonalToggleButtonDefaults]] and [[OutlinedToggleButtonDefaults]]. Use the one that matches the button, like `FilledTonalToggleButtonDefaults.colors(...)` for a `FilledTonalToggleButton`.

## param checked
Whether the button is on. Pass your state here.

## param onCheckedChange
Called with the new value when the button is clicked. Update your state here.

## param content
What the button shows. Usually a `Text`. Placed in a `Row`.

## param icon
An icon before the content. Its size and the space after it follow `buttonSize`.

::example togglebutton.icon

## param buttonSize
The size of the button, from `ToggleButtonSize.ExtraSmall` to `ExtraLarge`. It sets the height, the default shapes, the padding and the icon size together. Default: small.

::example togglebutton.sizes

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param enabled
Set to `false` to make the button gray and not clickable.

## param shapes
Sets three shapes: at rest, pressed and checked. The default fits `buttonSize`: `ToggleButtonDefaults.shapesFor(buttonSize)`.
Default: round at rest, square when checked.

## param colors
Sets colors for on, off and disabled. Make one with the `colors(...)` function of the button's defaults object, like [[ToggleButtonDefaults.colors]].

## param elevation
Sets the shadow height. Pass `null` for no shadow.

## param border
Draws an outline. `OutlinedToggleButton` has one by default.

## param contentPadding
Space between the edge of the button and the content. The default fits `buttonSize`.

## param interactionSource
Lets you observe or control press, hover and focus states. Leave it `null` unless your code must react to them. See [[InteractionSource]].

## variant ElevatedToggleButton
A toggle button with a shadow.

::example togglebutton.elevated

## variant FilledTonalToggleButton
A toggle button with a light fill when off. Called `TonalToggleButton` before material3 1.13.

::example togglebutton.tonal

## variant OutlinedToggleButton
A toggle button with an outline when off.

::example togglebutton.outlined

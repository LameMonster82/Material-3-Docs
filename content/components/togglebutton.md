---
title: Toggle button
api: ToggleButton
variants: [ElevatedToggleButton, TonalToggleButton, OutlinedToggleButton]
familyTitle: Toggle button types
category: Actions
thumb: togglebutton.variants
summary: An Expressive button that stays on or off, and changes shape when on.
---

A toggle button is a [[Button]] that stays on or off, like "Bold" in a text editor. When checked, it changes color and shape.

The button does not remember its state. You keep it in a variable and update it in `onCheckedChange`.

::example togglebutton.variants

Toggle buttons are the pieces of a connected [[ButtonGroup]].

## param checked
Whether the button is on. Pass your state here.

## param onCheckedChange
Called with the new value when the button is clicked. Update your state here.

## param content
What the button shows. Usually a `Text`, sometimes an `Icon` and a `Text`. Placed in a `Row`.

::example togglebutton.icon

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param enabled
Set to `false` to make the button gray and not clickable.

## param shapes
Sets three shapes: at rest, pressed and checked. Make one with [[ToggleButtonDefaults.shapes]].
Default: round at rest, square when checked.

## param colors
Sets colors for on, off and disabled. Make one with [[ToggleButtonDefaults.toggleButtonColors]]. Each type has its own function.

## param elevation
Sets the shadow height. Pass `null` for no shadow.

## param border
Draws an outline. `OutlinedToggleButton` has one by default.

## param contentPadding
Space between the edge of the button and the content.

## param interactionSource
Lets you observe or control press, hover and focus states. Leave it `null` unless your code must react to them. See [[InteractionSource]].

## variant ElevatedToggleButton
A toggle button with a shadow.

::example togglebutton.elevated

## variant TonalToggleButton
A toggle button with a light fill when off.

::example togglebutton.tonal

## variant OutlinedToggleButton
A toggle button with an outline when off.

::example togglebutton.outlined

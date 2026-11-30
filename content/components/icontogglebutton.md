---
title: Icon toggle button
api: IconToggleButton
variants: [FilledIconToggleButton, FilledTonalIconToggleButton, OutlinedIconToggleButton]
familyTitle: Icon toggle button types
category: Actions
thumb: icontogglebutton.variants
summary: An icon button that stays on or off, like a "like" button.
form1: Basic | Takes one `shape`.
form2: Expressive | Takes `shapes`: separate shapes for rest, pressed and checked.
---

An icon toggle button is an [[IconButton]] that stays on or off, like a favorite or bookmark button.

The button does not remember its state. You keep it in a variable and update it in `onCheckedChange`.
To show the state, you can also change the icon, for example from an outlined to a filled heart.

::example icontogglebutton.variants

## param checked
Whether the button is on. Pass your state here.

## param onCheckedChange
Called with the new value when the button is clicked. Update your state here.

## param content
The icon. Set a `contentDescription` on the `Icon`.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param enabled
Set to `false` to make the button gray and not clickable.

## param shape
Sets the outline. Default: round.

## param shapes
Sets shapes for rest, pressed and checked. Make one with [[IconButtonDefaults.toggleableShapes]].

## param colors
Sets colors for on, off and disabled. Make one with [[IconButtonDefaults.iconToggleButtonColors]]. Each type has its own function.

## param border
Draws an outline. Only on `OutlinedIconToggleButton`.

## param interactionSource
Lets you observe or control press, hover and focus states. Leave it `null` unless your code must react to them. See [[InteractionSource]].

## variant FilledIconToggleButton
A toggle with a fill when on.

::example icontogglebutton.filled

## variant FilledTonalIconToggleButton
A toggle with a light fill when on.

::example icontogglebutton.tonal

## variant OutlinedIconToggleButton
A toggle with an outline when off and a fill when on.

::example icontogglebutton.outlined

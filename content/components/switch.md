---
title: Switch
api: Switch
category: Selection
thumb: switch.states
summary: Turns one setting on or off.
---

A switch turns one setting on or off. The change takes effect right away.

The switch does not remember its state. You keep it in a variable and update it in `onCheckedChange`.

::example switch.basic

::example switch.states

## param checked
Whether the switch is on. Pass your state here.

## param onCheckedChange
Called with the new value when the user flips the switch. Update your state here.
Pass `null` if the switch should not react, for example when a whole row handles the click.

## param modifier
Changes size, padding, or position of the switch. See the [Modifier guide](../guides/modifier.html).

To make a label clickable too, put both in a `Row` and give the `Row` a `Modifier.toggleable`.

::example switch.label

## param thumbContent
Something drawn inside the thumb, usually an `Icon`.
Size the icon with [[SwitchDefaults.IconSize]].

::example switch.thumb.icon

## param enabled
Set to `false` to make the switch gray and not clickable.

## param colors
Sets the thumb, track, border and icon colors for every state.
Make one with [[SwitchDefaults.colors]]. Pass only the colors you want to change.

::example switch.colors.custom

## param interactionSource
Lets you observe or control press, hover and focus states. Leave it `null` unless your code must react to them. See [[InteractionSource]].

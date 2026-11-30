---
title: Radio button
api: RadioButton
category: Selection
thumb: radio.states
summary: Selects one option from a set.
---

A radio button selects one option from a set. Selecting one deselects the others.
Use radio buttons when the user should see all options at once. For many options, use a menu instead.

A radio button does not know about the others. You keep the selected option in a variable.

::example radio.group

::example radio.states

## param selected
Whether this option is selected. Usually `option == selectedOption`.

## param onClick
Called when the user clicks. Set your state to this option here.
Pass `null` if a whole row handles the click. This makes the label clickable too, as in the first example.
Also add `Modifier.selectableGroup()` to the parent, so screen readers treat the options as one group.

## param modifier
Changes size, padding, or position of the radio button. See the [Modifier guide](../guides/modifier.html).

## param enabled
Set to `false` to make the radio button gray and not clickable.

## param colors
Sets the colors for selected, unselected and disabled.
Make one with [[RadioButtonDefaults.colors]].

::example radio.colors

## param interactionSource
Lets you observe or control press, hover and focus states. Leave it `null` unless your code must react to them. See [[InteractionSource]].

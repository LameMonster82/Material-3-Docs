---
title: Card
api: Card
variants: [ElevatedCard, OutlinedCard]
familyTitle: Card types
category: Containment
thumb: card.basic
summary: A container for content about one subject. Three types.
form1: Basic | Not clickable. Use it to group content.
form2: Clickable | Takes `onClick`. The whole card reacts to clicks.
---

A card groups content about one subject, like a message, a photo or a setting.

::example card.basic

There are three card types. They differ only in color, shadow and outline. See [Card types](#family).

::example card.variants

## param content
What the card shows. Items are placed in a `Column`, top to bottom.
The card adds no padding. Add it yourself, usually 16 dp.

::example card.content.actions

## param onClick
Called when the card is clicked. Only on the clickable form.

::example card.clickable

## param modifier
Changes size, padding, or position of the card. See the [Modifier guide](../guides/modifier.html).
A card is as wide as its content by default. Use `Modifier.fillMaxWidth()` to stretch it.

## param enabled
Set to `false` to make a clickable card gray and not clickable.

::example card.enabled.false

## param shape
Sets the outline of the card. Default: the theme's `medium` shape (12 dp corners).
See the [Shapes guide](../guides/shapes.html).

::example card.shape.large

## param colors
Sets the background and content colors.
Make one with [[CardDefaults.cardColors]]. Each card type has its own function.

::example card.colors.custom

## param elevation
Sets the shadow height, also while pressed or dragged.
Make one with [[CardDefaults.cardElevation]].

::example card.elevation.raised

## param border
Draws an outline. `null` means no outline. `OutlinedCard` has one by default.

::example card.border.primary

## param interactionSource
Lets you observe or control press, hover and focus states. Leave it `null` unless your code must react to them. See [[InteractionSource]].

## variant ElevatedCard
A card with a shadow, so it looks raised above the page.

::example card.elevated

## variant OutlinedCard
A card with an outline and no shadow.

::example card.outlined

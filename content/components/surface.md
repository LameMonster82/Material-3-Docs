---
title: Surface
api: Surface
category: Basics
thumb: surface.basic
summary: A plain container with a color, shape, shadow and outline. Most components are built on it.
form1: Basic | Not clickable.
form2: Clickable | Takes `onClick`.
form3: Selectable | Takes `selected` and `onClick`, like a tab or a radio button.
form4: Toggleable | Takes `checked` and `onCheckedChange`, like a switch.
---

A surface is a container with a background color, a shape, an optional shadow and an optional outline.
Most Material components, like `Card` and `Button`, are a `Surface` with some defaults. Use it when no component fits.

A surface also sets the content color: text and icons inside get the matching "on" color, like `onPrimaryContainer` on `primaryContainer`.

::example surface.basic

## param content
What the surface shows. The surface adds no padding and no layout. Put a `Column` or `Row` inside if you have several items.

## param onClick
Called when the surface is clicked. Only on the clickable, selectable and toggleable forms.

::example surface.clickable

## param selected
Whether the surface is selected. Screen readers announce it.

## param checked
Whether the surface is checked. Screen readers announce it as on or off.

## param onCheckedChange
Called with the new value when the surface is clicked.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param enabled
Set to `false` to make it not clickable. The surface does not turn gray by itself.

## param shape
Sets the outline. Default: square corners. See the [Shapes guide](../guides/shapes.html).

## param color
The background color. Default: the theme's `surface`.

## param contentColor
The default color for text and icons inside. Default: the matching "on" color for `color`.

## param tonalElevation
Tints the background a little toward the primary color. Higher values give a stronger tint.
This only works when `color` is the theme's `surface`.

## param shadowElevation
The size of the shadow under the surface.

## param border
Draws an outline. `null` means no outline.

## param interactionSource
Lets you observe or control press, hover and focus states. Leave it `null` unless your code must react to them. See [[InteractionSource]].

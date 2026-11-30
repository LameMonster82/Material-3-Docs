---
title: Slider
api: Slider
variants: [RangeSlider, VerticalSlider]
familyTitle: Slider types
category: Selection
thumb: slider.basic
summary: Picks a value, or a range, by dragging along a track.
form1: Basic | Takes `value` and `onValueChange`.
form2: Custom thumb and track | Like basic, plus `thumb` and `track` to draw your own.
form3: State | Takes a `SliderState` that holds the value.
---

A slider picks a value from a range by dragging. Use it for settings like volume or brightness, where the exact number matters less.

The slider does not remember its value. You keep it in a variable and update it in `onValueChange`.

::example slider.basic

`RangeSlider` has two thumbs, for a start and an end. `VerticalSlider` goes up and down. See [Slider types](#family).

::example slider.range

## param value
The current value. Pass your state here. For a `RangeSlider`, a range like `20f..60f`.

## param onValueChange
Called with the new value while the user drags. Update your state here.

## param onValueChangeFinished
Called once when the user lets go. Use it to save the value or start an action.

## param state
Holds the value, range and steps. Create it with `remember { SliderState(value = 0.5f) }`.

## param valueRange
The lowest and highest value. Default: `0f..1f`.

## param steps
The number of stops between the ends. The thumb snaps to them. Default: 0, which means no stops.
For 1 to 5 in whole numbers, use `steps = 3`.

::example slider.steps

## param modifier
Changes size, padding, or position. Set the width (or height for a vertical slider) here.

## param enabled
Set to `false` to make the slider gray and not draggable.

## param colors
Sets thumb, track and tick colors.
Make one with [[SliderDefaults.colors]].

::example slider.colors

## param thumb
Draws the thumb. Default: `SliderDefaults.Thumb`.

## param startThumb
Draws the start thumb of a `RangeSlider`.

## param endThumb
Draws the end thumb of a `RangeSlider`.

## param track
Draws the track. Default: `SliderDefaults.Track`.

## param reverseDirection
Set to `true` to put the lowest value at the top of a vertical slider.

::example slider.vertical

## param interactionSource
Lets you observe or control press, drag and focus states.

## param startInteractionSource
The interaction source of the start thumb of a `RangeSlider`.

## param endInteractionSource
The interaction source of the end thumb of a `RangeSlider`.

## variant RangeSlider
A slider with two thumbs that picks a range, like a price from 20 to 80.

::example slider.range

## variant VerticalSlider
A slider that goes up and down. Expressive.

::example slider.vertical

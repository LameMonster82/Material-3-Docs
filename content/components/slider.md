---
title: Slider
api: Slider
variants: [RangeSlider, VerticalSlider]
familyTitle: Slider types
category: Selection
thumb: slider.basic
summary: Picks a value, or a range, by dragging along a track.
also: [SliderState, RangeSliderState, rememberSliderState, rememberRangeSliderState]
---

A slider picks a value from a range by dragging. Use it for settings like volume or brightness, where the exact number matters less.

The value lives in a **state**: create one with [[rememberSliderState]], and read it with `state.value`. While the user drags, `onValueChange` gets each new value. Write it back to the state to accept it:

```kotlin
val volume = rememberSliderState(value = 0.4f)
Slider(state = volume, onValueChange = { volume.value = it })
```

Because the value goes through `onValueChange`, you can also change or reject it, like rounding it or keeping it below a limit.

::example slider.basic

`RangeSlider` has two thumbs, for a start and an end. `VerticalSlider` goes up and down. See [Slider types](#family).

::example slider.range

Before material3 1.13, `Slider` also took a plain `value` and `valueRange`. Those forms are deprecated: the range and steps now live in the state.

## param state
Holds the value, the range (`trackRange`) and the steps. Create it with [[rememberSliderState]], or [[rememberRangeSliderState]] for a `RangeSlider`.

The range and the steps are set when you create the state: `rememberSliderState(value = 3f, steps = 3, trackRange = 1f..5f)` picks whole numbers from 1 to 5.

::example slider.steps

## param onValueChange
Called with the new value while the user drags. Write it to the state to accept it: `{ state.value = it }`. For a `RangeSlider` it gets a range; set `startValue` and `endValue`.

## param onValueChangeFinished
Called once when the user lets go. Use it to save the value or start an action.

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

## param topToBottom
For a vertical slider: `true` (default) puts the lowest value at the top. Set to `false` to put it at the bottom.

::example slider.vertical

## param interactionSource
Lets you observe or control press, drag and focus states. See [[InteractionSource]].

## param startThumbInteractionSource
The interaction source of the start thumb of a `RangeSlider`.

## param endThumbInteractionSource
The interaction source of the end thumb of a `RangeSlider`.

## variant RangeSlider
A slider with two thumbs that picks a range, like a price from 20 to 80. Its state has `startValue` and `endValue`.

::example slider.range

## variant VerticalSlider
A slider that goes up and down. Expressive.

::example slider.vertical

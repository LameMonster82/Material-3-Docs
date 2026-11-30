---
title: Progress indicator
api: LinearProgressIndicator
variants: [CircularProgressIndicator, LinearWavyProgressIndicator, CircularWavyProgressIndicator]
familyTitle: Progress indicator types
category: Communication
thumb: progress.circular
summary: Shows how far a task is, or that something is loading.
form1: Known progress | Takes `progress`. Fills from 0 to 1.
form2: Unknown progress | No `progress`. Moves in a loop.
---

A progress indicator shows that something is happening. There are two kinds:

- **Known progress**: pass `progress`, a value from 0 to 1. Use it for downloads or uploads.
- **Unknown progress**: leave `progress` out. It moves in a loop. Use it when you can't tell how long it takes.

There are linear and circular versions, and wavy versions from Expressive. See [Progress indicator types](#family).

::example progress.linear

::example progress.circular

::example progress.wavy

## param progress
A function that returns how far the task is, from 0 to 1.
It is a function, so the indicator can read it often without recomposing the screen.

## param modifier
Changes size, padding, or position. Set the width of a linear indicator here.

## param color
The color of the filled part. Default: the theme's `primary`.

::example progress.colors

## param trackColor
The color of the empty part.

## param strokeCap
The shape of the line ends: round or square.

## param strokeWidth
How thick the circle is.

## param gapSize
The gap between the filled part and the empty part.

## param drawStopIndicator
Draws the small dot at the end of the track. Pass `{}` to hide it.

## param stroke
The line style of the filled part of a wavy indicator.

## param trackStroke
The line style of the empty part of a wavy indicator.

## param stopSize
The size of the dot at the end of the track.

## param amplitude
How high the waves are. As a function, it can change with progress, for example flat at 0 and 1.

## param wavelength
The length of one wave.

## param waveSpeed
How fast the waves move. Default: one wavelength per cycle.

## variant CircularProgressIndicator
A ring that fills up, or spins when you pass no `progress`.

::example progress.circular

## variant LinearWavyProgressIndicator
An Expressive bar with a wavy line.

::example progress.wavy

## variant CircularWavyProgressIndicator
An Expressive ring with a wavy line.

::example progress.wavy

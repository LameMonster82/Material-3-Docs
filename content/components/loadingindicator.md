---
title: Loading indicator
api: LoadingIndicator
variants: [ContainedLoadingIndicator]
familyTitle: Loading indicator types
category: Communication
thumb: loading.basic
summary: An Expressive shape that morphs while content loads.
form1: Known progress | Takes `progress`. The shape changes as progress grows.
form2: Unknown progress | No `progress`. Morphs in a loop.
---

A loading indicator shows that content is loading, with a shape that morphs between Material shapes. Use it for short waits, under five seconds.
For longer tasks with known progress, use a [[LinearProgressIndicator]].

`ContainedLoadingIndicator` puts the shape in a round container, so it stands out on top of content, for example in pull-to-refresh.

::example loading.basic

## param progress
A function that returns how far the task is, from 0 to 1.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param color
The color of the shape.

## param indicatorColor
The color of the shape inside the container.

## param containerColor
The color of the round container.

## param containerShape
The shape of the container. Default: a circle.

## param polygons
The shapes to morph between. They come from [[MaterialShapes]].

## variant ContainedLoadingIndicator
The loading indicator inside a colored circle, so it shows on any background.

::example loading.contained

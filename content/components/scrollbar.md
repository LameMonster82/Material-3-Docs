---
title: Scrollbar
api: nonInteractiveScrollbar
category: Containment
thumb: scrollbar.basic
summary: A thin bar that shows where you are in a scrolling list. New in material3 1.13.
also: [NonInteractiveScrollbarDefaults, ScrollIndicatorState]
---

`Modifier.nonInteractiveScrollbar` draws a scrollbar on a scrolling list or column. It only **shows** the position: the user can't drag it.

```kotlin
val listState = rememberLazyListState()
LazyColumn(
    state = listState,
    modifier = Modifier.nonInteractiveScrollbar(
        state = listState.scrollIndicatorState!!,
        orientation = Orientation.Vertical,
    ),
) { ... }
```

::example scrollbar.basic

- It is drawn at the end edge for vertical scrolling, and at the bottom for horizontal scrolling.
- It only appears when the content is bigger than the list.
- By default it shows while scrolling, and fades out shortly after.

The state comes from the list's own state: `LazyListState`, `LazyGridState`, `LazyStaggeredGridState`, `PagerState` and `ScrollState` (for `verticalScroll`) all provide a `scrollIndicatorState`, so `!!` is safe for these. Other scrollables return `null`.

It is new in material3 1.13. Before, Compose Multiplatform only had a desktop-only scrollbar (`VerticalScrollbar` in the desktop library); this one works on all platforms.

## param state
Where the content is scrolled to, and how big it is. Pass `listState.scrollIndicatorState!!`, or the same from a `ScrollState` or grid state.

## param orientation
`Orientation.Vertical` for a column or `LazyColumn`, `Orientation.Horizontal` for a row.

## param thumbColor
The color of the moving part.

## param trackColor
The color of the line behind the thumb. Default: transparent.

## param thickness
How thick the scrollbar is.

## param thumbMinLength
The shortest the thumb can be, so it stays visible in very long lists.

## param thumbMaxLengthFraction
The longest the thumb can be, as a part of the track.

## param isFadeEnabled
Set to `false` to show the scrollbar all the time, not only while scrolling.

## param fadeDurationMillis
How long fading out takes.

## param fadeDelayMillis
How long the scrollbar stays after scrolling stops.

## param mainAxisTrackInset
Space at both ends of the track.

## param crossAxisTrackInset
Space between the scrollbar and the edge.

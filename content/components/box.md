---
title: Box
api: Box
variants: [BoxWithConstraints]
familyTitle: Box types
section: foundation
category: Layout
summary: Stack children on top of each other.
form1: With content | Children are stacked, the last one on top.
form2: Empty | A box with no children, for a colored area or a placeholder.
---

A `Box` stacks its children on top of each other. The first child is at the bottom, the last one on top.

Use it to put a badge on an image, text over a picture, or a button in a corner of an area.

```kotlin
Box(Modifier.size(120.dp)) {
    Image(painter, contentDescription = null, Modifier.fillMaxSize())
    Text("New", Modifier.align(Alignment.TopEnd).padding(8.dp))
}
```

A `Box` is as big as its biggest child, unless you give it a size.

Inside the content, children get extra modifiers from [[BoxScope]]:

- `Modifier.align(Alignment.BottomEnd)` places one child in a corner or edge.
- `Modifier.matchParentSize()` makes a child as big as the box, without making the box bigger. Good for a background layer.

An empty `Box(Modifier.size(48.dp).background(color))` is a simple colored area.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param contentAlignment
Where children go when they are smaller than the box. Default: top start. Use `Alignment.Center` to center them all.

## param propagateMinConstraints
Set to `true` to make children at least as big as the minimum size of the box. Rarely needed.

## param content
The children, from bottom to top.

## variant BoxWithConstraints
A `Box` that tells its content how much space it has. Inside, `maxWidth` and `maxHeight` give the available size in `dp`.

```kotlin
BoxWithConstraints {
    if (maxWidth < 400.dp) NarrowLayout() else WideLayout()
}
```

Use it when a part of the screen changes with its own size. For the whole window, use window size classes; see the [Adaptive layouts guide](../guides/adaptive.html).

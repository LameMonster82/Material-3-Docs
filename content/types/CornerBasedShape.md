---
api: CornerBasedShape
summary: A shape made of four corners.
---

A `Shape` made of four corners, each with its own [[CornerSize]].

You rarely write this name. You create a [[RoundedCornerShape]] or [[CutCornerShape]] instead.
You see it in the theme: every value in [[Shapes]] is a `CornerBasedShape`.

Use `copy()` to change some corners of an existing shape:

```kotlin
MaterialTheme.shapes.large.copy(bottomStart = CornerSize(0.dp), bottomEnd = CornerSize(0.dp))
```

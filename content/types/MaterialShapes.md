---
api: MaterialShapes
summary: 35 decorative Expressive shapes, like Cookie9Sided and Heart.
---

35 decorative shapes from Material 3 Expressive.

Each one is a `RoundedPolygon`, not a [[Shape]]. Call [[toShape]] to use it as a `shape`:

```kotlin
Button(onClick = {}, shape = MaterialShapes.Cookie9Sided.toShape()) { /* ... */ }
```

::example button.shape.polygon

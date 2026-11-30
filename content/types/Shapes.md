---
api: Shapes
summary: The theme's set of shapes, from extraSmall to extraExtraLarge.
---

The set of shapes in the theme. Read it with `MaterialTheme.shapes`.
Components use these values by default, so changing them changes the look of the whole app.

```kotlin
MaterialTheme(shapes = Shapes(medium = RoundedCornerShape(6.dp))) { /* app */ }
```

Every value is a [[CornerBasedShape]], so you can pass it to any `shape` parameter.
See the [Shapes guide](../guides/shapes.html).

## member extraSmall
4 dp corners by default.

## member small
8 dp corners by default.

## member medium
12 dp corners by default.

## member large
16 dp corners by default.

## member largeIncreased
20 dp corners by default. Part of Expressive.

## member extraLarge
28 dp corners by default.

## member extraLargeIncreased
32 dp corners by default. Part of Expressive.

## member extraExtraLarge
48 dp corners by default. Part of Expressive.

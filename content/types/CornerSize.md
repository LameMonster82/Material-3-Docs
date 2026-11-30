---
api: CornerSize
summary: The size of one corner, in dp, pixels or percent.
---

The size of one corner. A [[CornerBasedShape]] has four of them.

```kotlin
CornerSize(8.dp)        // fixed size
CornerSize(50)          // percent of the shorter side of the shape
CornerSize(16f)         // pixels
```

You rarely need this. [[RoundedCornerShape]] and [[CutCornerShape]] accept `Dp` and percent values directly.

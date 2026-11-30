---
title: Custom layout
api: Layout
section: foundation
category: Layout
summary: Measure and place children yourself, when Row, Column and Box are not enough.
form1: With content | Measures and places children.
form2: Without content | A leaf that only takes up space.
form3: With several content slots | Each slot is a separate list of children.
---

`Layout` lets you measure and place children with your own rules. Row, Column and Box are built on it.

```kotlin
@Composable
fun Stagger(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Layout(content, modifier) { measurables, constraints ->
        // 1. Measure each child.
        val placeables = measurables.map { it.measure(constraints) }
        // 2. Decide your own size.
        val width = placeables.maxOf { it.width }
        val height = placeables.sumOf { it.height }
        // 3. Place the children.
        layout(width, height) {
            var y = 0
            placeables.forEachIndexed { i, p ->
                p.place(x = if (i % 2 == 0) 0 else width - p.width, y = y)
                y += p.height
            }
        }
    }
}
```

The rules:

- Measure each child **once**, with constraints: the smallest and largest size it may take.
- Your own size must fit the `constraints` you got.
- Sizes and positions are in **pixels**.

Try [[Row]], [[Column]], [[Box]], [[FlowRow]] or `Modifier.layout { }` first. You need `Layout` only for arrangements none of them can do.

## param content
The children to measure and place.

## param contents
Several lists of children. The measure policy gets one list of measurables per slot.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param measurePolicy
Your measuring and placing code. A lambda with `measurables` and `constraints` that ends with `layout(width, height) { place... }`.

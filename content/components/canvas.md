---
title: Canvas
api: Canvas
section: foundation
category: Images and drawing
summary: An area you draw on yourself: lines, circles, paths, text.
form1: Basic | For decoration.
form2: With a description | For drawings that mean something, like a chart.
---

A `Canvas` is an empty area you draw on yourself. Use it for charts, gauges, or shapes that no component has.

```kotlin
Canvas(Modifier.size(100.dp)) {
    drawCircle(color = Color.Red, radius = size.minDimension / 2)
    drawLine(Color.Black, start = Offset.Zero, end = Offset(size.width, size.height), strokeWidth = 4f)
}
```

Inside the lambda, `size` is the canvas size in **pixels**, not dp. Use `4.dp.toPx()` to convert. The drawing functions are `drawRect`, `drawCircle`, `drawLine`, `drawArc`, `drawPath`, `drawImage` and more.

A `Canvas` must have a size: give it one with a modifier. To draw behind or over an existing element instead, use `Modifier.drawBehind { }` or `Modifier.drawWithContent { }`; see the [Modifier guide](../guides/modifier.html#drawing-your-own).

## param modifier
The size of the canvas, like `Modifier.size(100.dp)` or `Modifier.fillMaxWidth().height(200.dp)`. Without one, it is empty.

## param contentDescription
What the drawing shows, for screen readers. Like "Sales went up 20 % in May".

## param onDraw
Your drawing code. Runs again when a state it reads changes.

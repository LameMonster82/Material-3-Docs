---
api: ButtonShapes
summary: Two shapes for an Expressive button: at rest and while pressed.
get: Use [[ButtonDefaults.shapes]]. With no arguments it gives the theme defaults.
---

Two shapes for one button: `shape` at rest and `pressedShape` while pressed. The button animates between them.

Pass it to the `shapes` parameter of [[Button]] and the other button types.

```kotlin
Button(
    onClick = {},
    shapes = ButtonDefaults.shapes(pressedShape = RoundedCornerShape(4.dp)),
) { Text("Press me") }
```

::example button.shapes.custom

## member shape
The shape when the button is not pressed.

## member pressedShape
The shape while the button is pressed.

## member copy
Returns a copy with one or both shapes replaced.

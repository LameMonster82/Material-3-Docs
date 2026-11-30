---
api: ButtonDefaults
summary: Default values and helper functions for buttons.
---

Default values and helper functions for [[Button]] and the other button types.

Use it to get a default and change one part of it, for example `ButtonDefaults.buttonColors(containerColor = Color.Red)`.

Values come in groups:

- **Shapes**: `shape`, `squareShape`, `pressedShape`, and `shapes()` for Expressive buttons.
- **Colors**: `buttonColors()`, `filledTonalButtonColors()`, `outlinedButtonColors()`, …
- **Sizes**: `MinHeight`, `MediumContainerHeight`, `IconSize`, `IconSpacing`, …
- **Padding**: `ContentPadding`, `ButtonWithIconContentPadding`, …
- **Helpers for a height**: `shapesFor()`, `contentPaddingFor()`, `iconSizeFor()`, `textStyleFor()`.

## member shape
Fully round. The default for `Button`.

## member squareShape
The theme's `medium` shape (12 dp corners by default).

## member pressedShape
The theme's `small` shape (8 dp corners by default). Used while an Expressive button is pressed.

## member shapes
Makes a [[ButtonShapes]]. With no arguments: round at rest, `pressedShape` while pressed.

## member shapesFor
Picks a [[ButtonShapes]] that fits a button of the given height.

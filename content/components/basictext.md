---
title: Basic text
api: BasicText
section: foundation
category: Text
summary: Text without Material styling. The base of Material's Text.
form1: Plain | A `String`.
form2: Styled | An `AnnotatedString` with several styles, and inline content.
---

`BasicText` shows text without any theme. It doesn't read the Material colors or the text style of the theme; you pass everything in `style`.

Use [[Text]] in Material apps. It uses `BasicText` inside, and adds the theme's text style and content color. Use `BasicText` only when you build your own design system without Material.

```kotlin
BasicText("Hello", style = TextStyle(fontSize = 18.sp, color = Color.DarkGray))
```

## param text
The text to show. An `AnnotatedString` can mix styles, made with `buildAnnotatedString { }`.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param style
Font, size, color, line height and more, as one [[TextStyle]].

## param onTextLayout
Called with the measured text: line count, positions, whether it was cut off.

## param overflow
What happens when the text doesn't fit: cut (`Clip`), or `Ellipsis` (…).

## param softWrap
Set to `false` to keep the text on one line.

## param maxLines
The most lines. More are cut off, as set by `overflow`.

## param minLines
The fewest lines. The text takes that much height even if it is shorter.

## param color
The text color, read each time it is drawn. Cheap to animate. Overrides the color in `style`.

## param autoSize
Makes the font smaller until the text fits. Use `TextAutoSize.StepBased()`.

## param inlineContent
Composables placed inside the text, like an icon. Mark their places with `appendInlineContent(id)` in the `AnnotatedString`.

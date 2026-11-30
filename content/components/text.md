---
title: Text
api: Text
category: Basics
thumb: text.basic
summary: Shows text in the theme's font and color.
form1: String | Plain text.
form2: String, changing color | Takes `color` as a function, for colors that animate often.
form3: Styled text | Takes an `AnnotatedString`, with different styles in one text.
form4: Styled text, changing color | `AnnotatedString` with `color` as a function.
---

`Text` shows text. Pick a style from the theme with `MaterialTheme.typography`, instead of setting sizes by hand.

::example text.basic

The Material `Text` uses the theme: its color comes from the surrounding component (`LocalContentColor`), and its style from `LocalTextStyle`. Inside a `Button`, it gets the button's text color automatically.

## param text
The text to show. A `String`, or an `AnnotatedString` for mixed styles.

::example text.styled

## param modifier
Changes size, padding, or position of the text. See the [Modifier guide](../guides/modifier.html).

## param color
The text color. Default: taken from `style`, or else from the surrounding component.
In the "changing color" forms, pass a function that returns the color. This avoids recomposing while the color animates.

## param style
A whole text style: font, size, weight, line height. Use one from `MaterialTheme.typography`, like `titleMedium`.
Single parameters like `fontSize` override parts of it.

## param fontSize
The size of the text, in `sp`. Prefer a `style` from the theme.

## param fontStyle
`FontStyle.Italic` or `FontStyle.Normal`.

## param fontWeight
How bold the text is, for example `FontWeight.Bold`.

## param fontFamily
The typeface. Default: the theme's font.

## param letterSpacing
Extra space between letters.

## param textDecoration
`TextDecoration.Underline` or `TextDecoration.LineThrough`.

## param textAlign
How lines are aligned: start, center, end or justify. Only visible when the text is wider than one line or has a set width.

::example text.align

## param lineHeight
The height of each line.

## param overflow
What to do with text that does not fit. `TextOverflow.Ellipsis` ends it with "…". Default: cut off.

::example text.overflow

## param softWrap
Set to `false` to keep the text on one line, even if it does not fit.

## param maxLines
The most lines to show. Combine with `overflow`.

## param minLines
The fewest lines to take up, even if the text is shorter.

## param autoSize
Makes the text shrink or grow to fit its space, for example `TextAutoSize.StepBased()`.

## param inlineContent
Composables placed inside the text, like small icons. Used with `appendInlineContent` in an `AnnotatedString`.

## param onTextLayout
Called with the text layout after it is measured, for example to find out if the text was cut off.

---
title: BasicTooltipBox
api: BasicTooltipBox
section: foundation
category: Advanced
summary: A tooltip without Material styling. The base of Material's TooltipBox.
---

`BasicTooltipBox` shows a popup next to its content, when the user hovers it, long-presses it, or when you show it from code. It has no look of its own: you draw the tooltip yourself.

Use the Material [[TooltipBox]] with [[PlainTooltip]] or [[RichTooltip]] in Material apps. They use this inside and add the shape, colors and position.

It is **experimental**: add `@OptIn(ExperimentalFoundationApi::class)`.

## Read more

- [Tooltip](https://developer.android.com/develop/ui/compose/components/tooltip) (Android Developers): the Material tooltips
- [Tooltips on desktop](https://kotlinlang.org/docs/multiplatform/compose-desktop-tooltips.html) (JetBrains, Kotlin Multiplatform docs)
- [BasicTooltipBox reference](https://developer.android.com/reference/kotlin/androidx/compose/foundation/BasicTooltipBox.composable) (Android Developers)

## param positionProvider
Where the tooltip goes, relative to the content.

## param tooltip
What the tooltip shows. Give it a background; it has none.

## param state
Whether the tooltip is visible. Create it with `rememberBasicTooltipState()`; call `show()` and `dismiss()` from a coroutine.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param focusable
Whether the tooltip takes focus when it opens. Set to `true` if it has buttons.

## param enableUserInput
Set to `false` to stop hover and long-press from opening it. Then only your code opens it.

## param propagateMinConstraints
Set to `true` to pass the minimum size of the box on to the content.

## param content
The element the tooltip belongs to, like an icon button.

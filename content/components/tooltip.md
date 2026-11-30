---
title: Tooltip
api: TooltipBox
parts: [PlainTooltip, RichTooltip]
familyTitle: Parts
category: Communication
thumb: tooltip.plain
summary: A short label or explanation shown on hover or long press.
---

A tooltip explains an element, usually an icon button. It shows on hover with a mouse, or on long press on touch screens.

Wrap the element in a `TooltipBox`, and put a `PlainTooltip` or `RichTooltip` in its `tooltip` slot.

::example tooltip.plain

A rich tooltip has a title, more text and an action. Use it to explain a feature.

::example tooltip.rich

## param content
The element the tooltip explains. Usually an `IconButton`.

## param tooltip
The tooltip. A [[PlainTooltip]] or a [[RichTooltip]].

## param positionProvider
Where the tooltip shows. Use `TooltipDefaults.rememberTooltipPositionProvider(TooltipAnchorPosition.Above)`.

## param state
Whether the tooltip is visible. Create it with `rememberTooltipState()`.
Set `isPersistent = true` for rich tooltips with an action, so they stay until dismissed.

## param onDismissRequest
Called when the user taps outside a visible tooltip.

## param focusable
Set to `true` if the tooltip has buttons the user should reach with the keyboard.

## param enableUserInput
Set to `false` to show the tooltip only from code, not on hover or long press.

## param hasAction
Set to `true` when the tooltip has an action. It then stays visible longer.

## param text
The main text of a rich tooltip.

## param title
A short title above the text of a rich tooltip.

## param action
A button in a rich tooltip, like "Learn more".

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param caretShape
A small arrow pointing at the element. `null` means no arrow.

## param maxWidth
The widest the tooltip can be. Longer text wraps.

## param shape
Sets the outline. See the [Shapes guide](../guides/shapes.html).

## param contentColor
The text color of a plain tooltip.

## param containerColor
The background color of a plain tooltip.

## param colors
Sets the colors of a rich tooltip. Make one with [[TooltipDefaults.richTooltipColors]].

## param tonalElevation
Tints the background a little toward the primary color.

## param shadowElevation
The size of the shadow under the tooltip.

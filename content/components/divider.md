---
title: Divider
api: HorizontalDivider
variants: [VerticalDivider]
familyTitle: Divider types
category: Basics
thumb: divider.horizontal
summary: A thin line that separates content.
---

A divider is a thin line between groups of content, like items in a list.
`HorizontalDivider` fills the width. `VerticalDivider` fills the height.

::example divider.horizontal

A vertical divider in a `Row` needs a height. Give the row `Modifier.height(IntrinsicSize.Min)`, so the divider is as tall as the other items.

::example divider.vertical

## param modifier
Changes size, padding, or position. Use padding to indent the line, for example to line up with text in a list.

## param thickness
How thick the line is. Default: 1 dp.

## param color
The line color. Default: the theme's `outlineVariant`.

## variant VerticalDivider
A vertical line between items in a row. Give the row a height, for example with `Modifier.height(IntrinsicSize.Min)`.

::example divider.vertical

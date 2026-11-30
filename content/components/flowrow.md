---
title: Flow layouts
api: FlowRow
variants: [FlowColumn]
familyTitle: Flow types
section: foundation
category: Layout
summary: A Row or Column that wraps to the next line when it is full.
---

A `FlowRow` places children next to each other like a [[Row]], but starts a new line when the next child doesn't fit. Use it for tags, chips or buttons of different widths.

```kotlin
FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(8.dp),
) {
    tags.forEach { tag -> AssistChip(onClick = {}, label = { Text(tag) }) }
}
```

`FlowRow` creates all children at once. For hundreds of items, use a lazy grid instead.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param horizontalArrangement
In a `FlowRow`: the space between items in a line. In a `FlowColumn`: the space between columns.

## param verticalArrangement
In a `FlowRow`: the space between lines. In a `FlowColumn`: the space between items in a column.

## param itemVerticalAlignment
How items of different heights line up within a line: top, center or bottom.

## param itemHorizontalAlignment
How items of different widths line up within a column.

## param maxItemsInEachRow
The most items in one line. Then it wraps, even if more would fit.

## param maxItemsInEachColumn
The most items in one column.

## param maxLines
The most lines. Items that don't fit are not shown.

## param content
The items.

## variant FlowColumn
The same, turned vertical: items go top to bottom, and a new column starts when the height is full. Give it a height, or it never wraps.

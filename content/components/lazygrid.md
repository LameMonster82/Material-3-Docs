---
title: Lazy grids
api: LazyVerticalGrid
variants: [LazyHorizontalGrid, LazyVerticalStaggeredGrid, LazyHorizontalStaggeredGrid]
familyTitle: Grid types
section: foundation
category: Lists and grids
summary: Scrolling grids that only create the items on screen.
also: [GridCells, StaggeredGridCells, rememberLazyGridState]
---

A `LazyVerticalGrid` places items in columns and scrolls down. Like a [[LazyColumn]], it only creates the items on screen.

```kotlin
LazyVerticalGrid(
    columns = GridCells.Adaptive(minSize = 120.dp),
    contentPadding = PaddingValues(16.dp),
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(8.dp),
) {
    items(photos, key = { it.id }) { photo -> PhotoTile(photo) }
}
```

The number of columns comes from [[GridCells]]:

- `GridCells.Fixed(3)`: always 3 columns.
- `GridCells.Adaptive(120.dp)`: as many columns of at least 120 dp as fit. Good for any window size.
- `GridCells.FixedSize(120.dp)`: columns of exactly 120 dp.

Items are added with `item { }` and `items(list) { }`, like in a lazy list. An item can span more columns: `item(span = { GridItemSpan(maxLineSpan) }) { Header() }` makes a full-width header.

In a staggered grid, items can have different heights, like a photo wall.

## param columns
How many columns, and how wide. See [[GridCells]] above.

## param rows
How many rows, and how high, for a horizontal grid.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param state
Reads and controls the scroll position. Create it with `rememberLazyGridState()`.

## param contentPadding
Space around all items, inside the scroll area.

## param reverseLayout
Set to `true` to start from the other end.

## param verticalArrangement
The space between rows.

## param horizontalArrangement
The space between columns.

## param verticalItemSpacing
The space between items in a column of a staggered grid.

## param horizontalItemSpacing
The space between items in a row of a horizontal staggered grid.

## param flingBehavior
How the grid slows down after a swipe.

## param userScrollEnabled
Set to `false` to stop the user from scrolling.

## param overscrollEffect
What shows when the user scrolls past the end. Pass `null` for none.

## param content
The items: calls to `item` and `items`.

## param cacheWindow
How far ahead and behind the visible area items are prepared and kept. Increase it if fast scrolling stutters.

## variant LazyHorizontalGrid
A grid with a fixed number of rows that scrolls sideways. Set the rows with `rows = GridCells.Fixed(2)`, and give the grid a height.

## variant LazyVerticalStaggeredGrid
A vertical grid where items keep their own height. Each item goes into the shortest column, so there are no gaps. Set the columns with `StaggeredGridCells.Fixed(2)` or `StaggeredGridCells.Adaptive(160.dp)`.

## variant LazyHorizontalStaggeredGrid
A sideways staggered grid: items keep their own width.

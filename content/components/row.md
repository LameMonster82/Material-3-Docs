---
title: Row and Column
api: Row
variants: [Column]
familyTitle: Linear layouts
section: foundation
category: Layout
summary: Place children next to each other, or one under the other.
---

`Row` places its children next to each other, from start to end. [[Column]] places them one under the other, from top to bottom. Most screens are made of these two.

```kotlin
Row(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalAlignment = Alignment.CenterVertically,
) {
    Icon(Icons.Filled.Star, contentDescription = null)
    Text("Favorites")
}
```

Two ideas set where children go:

- **Arrangement** is along the main direction: horizontal in a `Row`, vertical in a `Column`. It spreads the children or puts space between them. See [[Arrangement]].
- **Alignment** is across it: vertical in a `Row`, horizontal in a `Column`. It lines the children up at the top, center or bottom. See [[Alignment]].

Inside the content, children get extra modifiers from [[RowScope]] or [[ColumnScope]]:

- `Modifier.weight(1f)` shares the free space between children. See the [Modifier guide](../guides/modifier.html#space-inside-rows-and-columns).
- `Modifier.align(...)` aligns one child differently from the others.

A `Row` or `Column` doesn't scroll. Add `Modifier.horizontalScroll(...)` or `Modifier.verticalScroll(...)`, or use [[LazyRow]] or [[LazyColumn]] for long lists.

When children don't fit in one line, use [[FlowRow]]: it wraps to the next line.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param horizontalArrangement
How children are spread from start to end. `Arrangement.spacedBy(8.dp)` puts 8 dp between them; `SpaceBetween` pushes the first and last to the edges.
In a `Row` this is the main direction. The space is only visible when the `Row` is wider than its children, for example with `fillMaxWidth()`.

## param verticalArrangement
How children are spread from top to bottom. `Arrangement.spacedBy(8.dp)` puts 8 dp between them.
In a `Column` this is the main direction.

## param verticalAlignment
How children line up vertically: `Alignment.Top`, `CenterVertically` or `Bottom`.

## param horizontalAlignment
How children line up horizontally: `Alignment.Start`, `CenterHorizontally` or `End`.

## param content
The children. Each composable you call inside is one child, in order.

## variant Column
The same as `Row`, turned vertical. Arrangement is now top to bottom, and alignment is start to end.

```kotlin
Column(
    verticalArrangement = Arrangement.spacedBy(4.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
) {
    Text("Title", style = MaterialTheme.typography.titleLarge)
    Text("Subtitle")
}
```

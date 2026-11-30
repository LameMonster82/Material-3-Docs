---
api: Arrangement
summary: How a Row, Column or lazy list spreads its children along its main direction.
get: Use the values and functions below, like `Arrangement.spacedBy(8.dp)`.
---

`Arrangement` sets where children go along the main direction of a layout: horizontally in a [[Row]], vertically in a [[Column]] or [[LazyColumn]].

```text
Start         [A][B][C]
Center              [A][B][C]
End                       [A][B][C]
SpaceBetween  [A]       [B]       [C]
SpaceAround     [A]     [B]     [C]
SpaceEvenly      [A]    [B]    [C]
spacedBy(8)   [A] [B] [C]
```

You only see a difference when the layout is bigger than its children, for example with `Modifier.fillMaxWidth()`.

`spacedBy` is the one you use most: the same gap between all children. `spacedBy(8.dp, Alignment.CenterHorizontally)` also centers them.

## member Start
Children at the start. In right-to-left languages, that is the right.

## member End
Children at the end.

## member Center
Children in the middle.

## member Top
Children at the top. For columns.

## member Bottom
Children at the bottom. For columns.

## member SpaceBetween
The first and last child at the edges, the free space shared between the others.

## member SpaceAround
Free space shared around each child. The edges get half a gap.

## member SpaceEvenly
Free space shared evenly, the edges included.

## member spacedBy
A fixed gap between children. Optionally also where to put the group.

## member aligned
Children packed together at one alignment, like `aligned(Alignment.End)`.

## member Absolute
Arrangements that ignore right-to-left languages: `Left` is always left.

## member Horizontal
The type for `horizontalArrangement` parameters.

## member Vertical
The type for `verticalArrangement` parameters.

## member HorizontalOrVertical
An arrangement that works in both directions, like `spacedBy` or `Center`.

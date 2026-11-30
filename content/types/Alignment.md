---
api: Alignment
summary: Where something goes inside a bigger area: top, center, end, and so on.
get: Use the values below, like `Alignment.Center` or `Alignment.CenterVertically`.
---

`Alignment` says where a smaller thing goes inside a bigger area. There are three kinds, and parameters ask for the one they need:

| Kind | Values | Used by |
| --- | --- | --- |
| `Alignment` (both directions) | `TopStart`, `TopCenter`, `TopEnd`, `CenterStart`, `Center`, `CenterEnd`, `BottomStart`, `BottomCenter`, `BottomEnd` | [[Box]] `contentAlignment`, `Modifier.align` in a box |
| `Alignment.Horizontal` | `Start`, `CenterHorizontally`, `End` | [[Column]] `horizontalAlignment` |
| `Alignment.Vertical` | `Top`, `CenterVertically`, `Bottom` | [[Row]] `verticalAlignment` |

`Start` and `End` flip in right-to-left languages.

Along the main direction of a `Row` or `Column`, use [[Arrangement]] instead.

## member TopStart
Top, start corner.

## member TopCenter
Top edge, centered.

## member TopEnd
Top, end corner.

## member CenterStart
Start edge, centered vertically.

## member Center
The middle.

## member CenterEnd
End edge, centered vertically.

## member BottomStart
Bottom, start corner.

## member BottomCenter
Bottom edge, centered.

## member BottomEnd
Bottom, end corner.

## member Top
Top. For vertical alignment in a row.

## member CenterVertically
Centered vertically. For a row.

## member Bottom
Bottom. For a row.

## member Start
Start. For horizontal alignment in a column.

## member CenterHorizontally
Centered horizontally. For a column.

## member End
End. For a column.

## member Horizontal
The type for horizontal alignment parameters.

## member Vertical
The type for vertical alignment parameters.

## member align
Computes the position for a size inside a space. For custom layouts.

---
title: Spacer
api: Spacer
section: foundation
category: Layout
summary: Empty space of a given size.
---

A `Spacer` is empty space. It draws nothing; it only takes up the size you give it with a modifier.

```kotlin
Column {
    Text("Title")
    Spacer(Modifier.height(16.dp))
    Text("Body")
}
```

Push the next children to the end of a `Row` with a weight:

```kotlin
Row {
    Text("Total")
    Spacer(Modifier.weight(1f))  // takes all free space
    Text("12.50 €")
}
```

For the same space between all children, `Arrangement.spacedBy(8.dp)` on the [[Row]] or [[Column]] is simpler than a `Spacer` between each.

## param modifier
The size of the space: `Modifier.height(16.dp)`, `Modifier.width(8.dp)` or `Modifier.weight(1f)`. Without a size, the spacer is empty and takes no space.

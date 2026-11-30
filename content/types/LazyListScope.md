---
api: LazyListScope
summary: What you can call inside a LazyColumn or LazyRow: item, items, stickyHeader.
get: It is the `this` inside the content of [[LazyColumn]] and [[LazyRow]].
also: [itemsIndexed]
---

Inside a [[LazyColumn]] or [[LazyRow]], you don't call composables directly. You describe the items, and the list creates them when they scroll into view.

```kotlin
LazyColumn {
    item { Header() }
    items(contacts, key = { it.id }) { contact -> ContactRow(contact) }
    item { Footer() }
}
```

Besides the members below, there are extension functions for lists and arrays: `items(list) { element -> }` and `itemsIndexed(list) { index, element -> }`. Your editor imports them from `androidx.compose.foundation.lazy`.

## member item
Adds one item, like a header or a footer.

## member items
Adds `count` items. The content gets the index: `items(100) { index -> Text("Row $index") }`.

## member stickyHeader
Adds a header that stays at the top while the items after it scroll, until the next sticky header pushes it away.

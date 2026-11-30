---
api: Modifier
summary: An ordered list of changes to size, position, looks and input. Every composable takes one.
get: Start with `Modifier` and add calls: `Modifier.padding(16.dp).fillMaxWidth()`.
---

A `Modifier` changes how an element is sized, placed, drawn and how it reacts to input. Pass it to the `modifier` parameter of any composable.

`Modifier` on its own is the empty modifier. Each call like `.padding(16.dp)` returns a new, longer one. The order matters: the chain is applied from outside to inside.

The [Modifier guide](../guides/modifier.html) lists what modifiers exist and how to use them.

::example modifier.order

## member then
Joins two modifiers: `Modifier.padding(8.dp).then(otherModifier)`. Useful to add a modifier only sometimes.

## member any
`true` if any element in the chain matches. Rarely needed in app code.

## member all
`true` if all elements in the chain match. Rarely needed in app code.

## member foldIn
Walks the chain from outside to inside. For library code.

## member foldOut
Walks the chain from inside to outside. For library code.

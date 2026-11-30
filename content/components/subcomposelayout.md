---
title: SubcomposeLayout
api: SubcomposeLayout
section: foundation
category: Advanced
summary: A layout that creates some children only after measuring others.
form1: Basic | The usual form.
form2: With a state | Lets you keep and reuse children between layouts.
---

A normal [[Layout]] gets all its children first, then measures them. `SubcomposeLayout` can measure some children, and **then decide** what other children to create, using what it measured.

`Scaffold`, `BoxWithConstraints` and the lazy lists are built on it. For example, `Scaffold` measures the top bar first, then creates the content with the right padding.

```kotlin
SubcomposeLayout { constraints ->
    val header = subcompose("header") { Header() }.map { it.measure(constraints) }
    val headerHeight = header.sumOf { it.height }
    // The body is created only now, and knows how tall the header is.
    val body = subcompose("body") { Body(headerHeight) }.map { it.measure(constraints) }
    layout(constraints.maxWidth, constraints.maxHeight) {
        header.forEach { it.place(0, 0) }
        body.forEach { it.place(0, headerHeight) }
    }
}
```

It is slower than a normal layout. Use it only when one child's content really depends on another's size. Often [[BoxWithConstraints]] or a custom [[Layout]] is enough.

## Read more

- [Custom layouts](https://developer.android.com/jetpack/compose/layouts/custom) (Android Developers)
- [Advanced layouts in Compose](https://developer.android.com/develop/ui/compose/quick-guides/content/video/advanced-layouts-compose) (Android Developers, video): the layout phase, subcomposition and intrinsic sizes
- [SubcomposeLayout reference](https://developer.android.com/reference/kotlin/androidx/compose/ui/layout/SubcomposeLayout.composable) (Android Developers)

## param state
Keeps children between layouts so they can be reused. Create it with `remember { SubcomposeLayoutState() }`.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param measurePolicy
Your measuring code. Call `subcompose(slotId) { ... }` to create children, measure them, and end with `layout(width, height) { ... }`.

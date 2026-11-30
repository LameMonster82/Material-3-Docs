---
title: FlexBox
api: FlexBox
section: foundation
category: Layout
summary: A row or column whose children grow, shrink and wrap, like CSS Flexbox. Experimental.
---

`FlexBox` lays out children in one direction and wraps them onto new lines, like [[FlowRow]]. In addition, each child can **grow** to fill free space or **shrink** when space is short, like CSS Flexbox. It can do everything [[Row]], [[Column]] and the flow layouts do.

It is new and **experimental**: add `@OptIn(ExperimentalFlexBoxApi::class)`. Its API may still change.

```kotlin
FlexBox(
    config = FlexBoxConfig {
        direction(FlexDirection.Row)
        wrap(FlexWrap.Wrap)
        gap(8.dp)
    },
) {
    Text("Grows", Modifier.flex { grow(1f) })
    Text("Fixed")
    Text("Shrinks first", Modifier.flex { shrink(2f) })
}
```

- The container settings go in `config`: `direction`, `wrap`, `justifyContent` (along the line), `alignItems` (across it), and `gap`.
- Each child sets its own behavior with `Modifier.flex { }`: `grow`, `shrink`, `basis` (its starting size), `alignSelf` and `order`.

If a [[Row]] with `Modifier.weight` or a [[FlowRow]] does what you need, use those. They are stable.

## Read more

- [FlexBox: get started](https://developer.android.com/develop/adaptive-apps/guides/flexbox/get-started) (Android Developers)
- [Layout containers](https://developer.android.com/develop/ui/compose/layouts/containers) (Android Developers): how FlexBox compares to the other layouts
- [Meet FlexBox: the powerful new layout system for Compose](https://proandroiddev.com/meet-flexbox-the-powerful-new-layout-system-for-compose-446b1f65cc62) (ProAndroidDev blog)

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param config
Direction, wrapping, alignment and gaps of the container. Create it with `FlexBoxConfig { ... }`.

## param content
The children. Each can use `Modifier.flex { }` to grow, shrink or align itself.

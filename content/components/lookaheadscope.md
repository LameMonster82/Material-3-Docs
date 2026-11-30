---
title: LookaheadScope
api: LookaheadScope
section: foundation
category: Advanced
summary: Lets layouts know where they will end up, to animate their size and position there.
---

Inside a `LookaheadScope`, Compose measures the layout twice. First a **lookahead** pass works out where everything will end up. Then the real pass can move each element there step by step. This is the base for animating size and position changes.

You rarely use it directly. These APIs are built on it:

- `SharedTransitionLayout` and `Modifier.sharedElement`: an element flies from one screen to the next.
- `Modifier.animateBounds(lookaheadScope)`: an element animates to its new size and position when the layout changes.
- The adaptive pane layouts, like [[ListDetailPaneScaffold]], which animate panes when the window changes.

```kotlin
LookaheadScope {
    // this is the LookaheadScope
    val itemModifier = Modifier.animateBounds(this)
    if (wide) Row { Item(itemModifier); Item(itemModifier) }
    else Column { Item(itemModifier); Item(itemModifier) }
}
```

## Read more

- [Shared element transitions in Compose](https://developer.android.com/develop/ui/compose/animation/shared-elements) (Android Developers): the most common use
- [animateBounds reference](https://developer.android.com/reference/kotlin/androidx/compose/animation/animateBounds.modifier) (Android Developers)
- [LookaheadScope reference](https://developer.android.com/reference/kotlin/androidx/compose/ui/layout/LookaheadScope.composable) (Android Developers): how to write your own lookahead-aware modifiers

## param content
The layouts that take part in lookahead. Inside, `this` is the scope; pass it to `Modifier.animateBounds(this)`.

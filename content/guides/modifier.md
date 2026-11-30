---
title: Modifier
summary: What a Modifier is, why the order matters, and the modifiers for size, looks, clicks, scrolling and layout.
order: 2
---

Almost every composable has a `modifier` parameter. A [[Modifier]] changes how an element is sized, placed, drawn, and how it reacts to input, without the composable having a parameter for each.

## Example

```kotlin
Text(
    "Hello",
    modifier = Modifier
        .padding(16.dp)          // space around it
        .fillMaxWidth()          // as wide as the parent
        .clickable { /* ... */ } // react to clicks
)
```

## What a Modifier is

A `Modifier` is an ordered list of instructions. `Modifier` on its own is the empty list. Each call like `.padding(16.dp)` returns a new, longer list; nothing is changed in place.

That is why every chain starts with `Modifier` and is passed as one value:

```kotlin
val cardModifier = Modifier.fillMaxWidth().padding(8.dp)  // a value like any other
Card(modifier = cardModifier) { ... }
```

Modifier functions come from several libraries, but you use them the same way. Your editor imports them as you type.

## Order matters

The chain is applied from left to right, outside to inside. Each modifier wraps everything after it.

::example modifier.order

- `padding(16.dp).background(...)`: first make room, then paint the smaller area that is left.
- `background(...).padding(16.dp)`: first paint the whole area, then make room inside it.

The same goes for clicks. `Modifier.clickable { }.padding(16.dp)` makes the padding clickable too; `Modifier.padding(16.dp).clickable { }` doesn't. A good rule: put `clickable` and `clip` before `padding`, so the click area and the ripple cover the whole element.

## Size

::example modifier.size

| Modifier | Does |
| --- | --- |
| [[Modifier.size]], [[Modifier.width]], [[Modifier.height]] | A fixed size, in `dp` |
| [[Modifier.fillMaxWidth]], [[Modifier.fillMaxHeight]], [[Modifier.fillMaxSize]] | As big as the parent allows. Pass a fraction, like `0.5f`, for part of it |
| [[Modifier.widthIn]], [[Modifier.heightIn]], [[Modifier.sizeIn]] | A smallest and largest size: `widthIn(min = 120.dp, max = 400.dp)` |
| [[Modifier.defaultMinSize]] | A smallest size, only if nothing else sets one |
| [[Modifier.wrapContentSize]] | As small as the content, even if the parent asks for more |
| [[Modifier.aspectRatio]] | Height follows width: `aspectRatio(16f / 9f)` |
| [[Modifier.requiredSize]] | A size even if the parent says it doesn't fit. Rarely needed |

The parent always has the last word. A `size(500.dp)` inside a 300 dp wide `Column` gets 300 dp, unless you use `requiredSize`.

## Space inside rows and columns

Some modifiers only exist inside a certain parent. They come from its **scope**, the `this` inside its content lambda:

::example modifier.weight

- [[RowScope.weight]] and [[ColumnScope.weight]] share the free space: `weight(2f)` gets twice as much as `weight(1f)`.
- [[RowScope.align]], [[ColumnScope.align]] and [[BoxScope.align]] move one child, like `Modifier.align(Alignment.End)`.
- [[BoxScope.matchParentSize]] makes a child as big as the `Box`, without making the `Box` bigger.

If your editor doesn't offer `weight`, you are not directly inside a `Row` or `Column`.

## Padding and position

- [[Modifier.padding]]: space around the content. `padding(16.dp)`, `padding(horizontal = 16.dp)`, or `padding(start = 8.dp, top = 4.dp)`.
- [[Modifier.offset]]: moves the element without moving anything else. Its old space stays empty.
- [[Modifier.systemBarsPadding]], [[Modifier.safeDrawingPadding]], [[Modifier.imePadding]]: keep clear of the status bar, the navigation bar, a notch, or the on-screen keyboard. On desktop they are zero.

Padding takes no colors. For space between children, prefer `Arrangement.spacedBy(8.dp)` on the `Row` or `Column` over padding on each child.

## Looks

::example modifier.looks

| Modifier | Does |
| --- | --- |
| [[Modifier.background]] | Fills with a color or `Brush`, optionally in a shape |
| [[Modifier.border]] | Draws an outline: `border(1.dp, color, shape)` |
| [[Modifier.clip]] | Cuts off everything outside a [[Shape]]. Content and clicks too |
| [[Modifier.shadow]] | A shadow in a shape, like elevation |
| [[Modifier.alpha]] | Makes it see-through: `alpha(0.5f)` |
| [[Modifier.blur]] | Blurs it |

Inside Material components, use their own parameters instead, like `shape` and `colors` on a [[Card]]. They also handle the disabled and pressed states.

## Transformations

::example modifier.transform

[[Modifier.offset]], [[Modifier.rotate]], [[Modifier.scale]] and [[Modifier.alpha]] change how the element is drawn, not its size in the layout. Neighbors don't move.

For several at once, or values that animate every frame, use [[Modifier.graphicsLayer]]:

```kotlin
Modifier.graphicsLayer {
    rotationZ = angle
    scaleX = 1.2f
    alpha = 0.8f
}
```

## Drawing your own

::example modifier.draw

- [[Modifier.drawBehind]]: draw under the content.
- [[Modifier.drawWithContent]]: draw under and over it. Call `drawContent()` where the content goes.
- [[Modifier.drawWithCache]]: like the others, but keeps objects like brushes between frames.

Inside, `size` is the size of the element in pixels, and you have `drawCircle`, `drawRect`, `drawLine`, `drawPath` and more.

## Clicks and input

```kotlin
Modifier.clickable { open(item) }
Modifier.combinedClickable(onClick = { open(item) }, onLongClick = { select(item) })
Modifier.toggleable(value = checked, onValueChange = { checked = it })
Modifier.selectable(selected = isSelected, onClick = { pick(item) })
```

- [[Modifier.clickable]]: a click, with a ripple and the right screen reader info.
- [[Modifier.combinedClickable]]: also long-click and double-click.
- [[Modifier.toggleable]] and [[Modifier.selectable]]: for a whole row that works like a checkbox or radio button. Use [[Modifier.selectableGroup]] on the parent of radio-like rows.
- [[Modifier.draggable]], [[Modifier.pointerInput]]: drags and your own gestures.
- [[Modifier.hoverable]], [[Modifier.focusable]]: hover and keyboard focus. Useful on desktop and web.

Buttons, cards and list items already have `onClick`. Use these modifiers for your own elements.

To know whether an element is pressed, hovered or focused, pass your own `interactionSource` and read it. See [[InteractionSource]].

## Scrolling

```kotlin
Column(Modifier.verticalScroll(rememberScrollState())) { ... }
Row(Modifier.horizontalScroll(rememberScrollState())) { ... }
```

[[Modifier.verticalScroll]] and [[Modifier.horizontalScroll]] make a `Column` or `Row` scroll. For long lists, use `LazyColumn` and `LazyRow` instead: they only create the items on screen.

## Reading size and position

- [[Modifier.onSizeChanged]]: called with the size in pixels when it changes.
- [[Modifier.onGloballyPositioned]]: called with the position on screen.
- [[Modifier.layout]]: measure and place the element yourself.

## Screen readers and tests

- [[Modifier.semantics]]: adds information for screen readers, like `contentDescription` or a role.
- [[Modifier.clearAndSetSemantics]]: replaces what the children say with one description.
- [[Modifier.testTag]]: a name to find the element in UI tests.

## Material's own modifiers

- [[Modifier.minimumInteractiveComponentSize]]: makes small clickable elements at least 48 dp for touch. Material components already use it.
- [[Modifier.pullToRefresh]]: the gesture behind [[PullToRefreshBox]].
- [[Modifier.animateFloatingActionButton]]: hides or shows a FAB with an animation.

## Writing composables that take a Modifier

Give your own composables a `modifier` parameter too. The convention:

1. Name it `modifier`, type `Modifier`, default `Modifier`.
2. Make it the first parameter with a default value.
3. Apply it to the outermost element, first in the chain. Add your own modifiers after it.
4. Apply it once only, not to children.

::example modifier.param

Then callers can size, place and pad your composable from outside, like any Material component.

## Modifiers that depend on a condition

Use `then` to add a modifier only sometimes:

```kotlin
Modifier
    .padding(8.dp)
    .then(if (isSelected) Modifier.border(2.dp, MaterialTheme.colorScheme.primary) else Modifier)
```

`Modifier` on its own adds nothing, so the `else` branch keeps the chain as it is.

## Summary

| You want | Write |
| --- | --- |
| Space around | `Modifier.padding(16.dp)` |
| A fixed size | `Modifier.size(48.dp)` |
| Full width | `Modifier.fillMaxWidth()` |
| Share space in a Row | `Modifier.weight(1f)` |
| A colored, rounded box | `Modifier.clip(RoundedCornerShape(8.dp)).background(color)` |
| An outline | `Modifier.border(1.dp, color, shape)` |
| Clickable | `Modifier.clickable { }` |
| Scrolling | `Modifier.verticalScroll(rememberScrollState())` |
| Only sometimes | `.then(if (x) Modifier.border(...) else Modifier)` |

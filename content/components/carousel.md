---
title: Carousel
api: HorizontalMultiBrowseCarousel
variants: [HorizontalUncontainedCarousel, HorizontalCenteredHeroCarousel]
parts: [carouselParallaxScrollEffect]
familyTitle: Carousel types
also: [CarouselParallaxScrollEffectState]
category: Containment
thumb: carousel.multibrowse
summary: A scrolling row of items, usually images, that change size as they move.
---

A carousel is a horizontal list of items, usually photos, that the user swipes through.

- `HorizontalMultiBrowseCarousel`: one large item, then smaller ones that grow as they scroll in.
- `HorizontalUncontainedCarousel`: all items the same width. The last one is cut off at the edge.
- `HorizontalCenteredHeroCarousel`: one large item in the center, small ones on both sides.

::example carousel.multibrowse

Inside each item, use `Modifier.maskClip(shape)` instead of `clip`. It lets the carousel change the item's shape while it scrolls.

::example carousel.uncontained

## param state
The scroll position and item count. Create it with `rememberCarouselState { itemCount }`.

## param content
Draws one item. Receives the item index.

## param preferredItemWidth
The width of the large item. The carousel fits as many as it can, and fills the rest with smaller items.

## param itemWidth
The width of every item in an uncontained carousel.

## param minSmallItemWidth
The narrowest a small item can be.

## param maxSmallItemWidth
The widest a small item can be.

## param itemSpacing
The gap between items.

## param modifier
Changes size, padding, or position. Set the height here.

## param flingBehavior
How the carousel moves after a swipe: one item at a time, or freely.

## param userScrollEnabled
Set to `false` to stop the user from scrolling.

## param contentPadding
Space before the first and after the last item.

## variant HorizontalUncontainedCarousel
All items have the same width. Items at the edge are cut off.

::example carousel.uncontained

## variant HorizontalCenteredHeroCarousel
One big item in the middle, with small items on both sides.

::example carousel.hero

## variant carouselParallaxScrollEffect
A modifier that gives the items of your own `LazyRow` or lazy grid the look of a carousel: each item is clipped to a shape, and its content moves a little slower than the list while scrolling (parallax). New in material3 1.13.

Unlike the carousels above, items can have **different sizes**, like photos with different aspect ratios.

::example carousel.parallax

1. Create the effect state from the list state: `remember(listState) { CarouselParallaxScrollEffectState(listState) }`.
2. Add `Modifier.carouselParallaxScrollEffect(index, state, shape)` to each item, before its background or image.

## param index
The position of this item in the list.

## param state@carouselParallaxScrollEffect
The effect state, made from the list state: `remember(listState) { CarouselParallaxScrollEffectState(listState) }`.

## param shape@carouselParallaxScrollEffect
The shape each item is clipped to, like `MaterialTheme.shapes.extraLarge`.

## param border@carouselParallaxScrollEffect
An outline around each item, drawn on the clipped shape.

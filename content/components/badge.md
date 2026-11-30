---
title: Badge
api: BadgedBox
parts: [Badge]
familyTitle: Parts
category: Communication
thumb: badge.basic
summary: A small dot or count on top of an icon.
---

A badge shows a count or a dot on an icon, for example unread messages.

Put the icon in a `BadgedBox`, and the `Badge` in its `badge` slot. The box places the badge on the top end corner.

::example badge.basic

A badge without content is a small dot. With a `Text` inside, it grows to fit. Keep the text short, like "999+".

::example badge.navbar

## param badge
The badge. Usually a [[Badge]].

## param content@BadgedBox
The thing the badge sits on. Usually an `Icon`.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param containerColor
The badge color. Default: the theme's `error` color.

## param contentColor
The text color. Default: the theme's `onError` color.

## param content@Badge
The text of a `Badge`, usually a number. Leave empty for a dot.

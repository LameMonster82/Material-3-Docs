---
title: Colors
summary: Color roles, "on" colors, surface containers, and how components pick their colors.
order: 4
---

Components never use fixed colors. They take them from the theme's [[ColorScheme]]. Read it with `MaterialTheme.colorScheme`.

## Example

```kotlin
// Use a color from the theme
Text("Hi", color = MaterialTheme.colorScheme.primary)

// Change one color of one component
Button(onClick = {}, colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary)) { ... }

// Change colors for the whole app
MaterialTheme(colorScheme = lightColorScheme(primary = Color(0xFF006A60))) { App() }
```

Use theme colors, not `Color(0xFF...)`, inside your screens. Then dark mode and custom themes work without changes.

## Color roles

A `ColorScheme` is a set of named colors called **roles**. Each role says what the color is for, not what it looks like.

::example colors.roles

- `primary`: the main color. Filled buttons, the FAB, selected items.
- `secondary`: less strong. Filter chips, tonal buttons.
- `tertiary`: a contrast color for accents you want to stand out from primary.
- `error`: errors and destructive actions.
- `surface`: the background of the screen, cards, sheets and bars.
- `outline` and `outlineVariant`: borders and dividers.
- `inverseSurface`: a dark box on a light screen, or the other way round. Snackbars use it.

## "On" colors

Each role has an **on** color: the color for text and icons placed on it. `onPrimary` goes on `primary`, `onSurface` goes on `surface`, and so on. The pairs always have enough contrast to read.

**Container** roles are lighter versions for big areas: `primaryContainer` with `onPrimaryContainer`.

## Text color is set for you

You rarely set the color of `Text` or `Icon`. A [[Surface]] sets [[LocalContentColor]] to the matching "on" color, and `Text` and `Icon` use that.

::example colors.content

[[contentColorFor]] finds the "on" color for a background. Components use it as the default for their `contentColor` parameter:

```kotlin
Surface(color = MaterialTheme.colorScheme.primaryContainer) {
    // Text inside is onPrimaryContainer, because
    // contentColor = contentColorFor(color) by default.
}
```

If you pass a color that is not in the theme, `contentColorFor` can't find a pair. Then it keeps the current content color. Set `contentColor` yourself in that case.

## Surfaces and containers

Material 3 shows depth with color, not only with shadows. There are five surface containers, from lowest to highest:

::example colors.surfaces

Components pick one each. An elevated card uses `surfaceContainerLow`, a menu `surfaceContainer`, a filled card and a filled text field `surfaceContainerHighest`. Use them for your own boxes too, so they match.

`tonalElevation` on [[Surface]] does something similar: it tints `surface` toward the primary color. The containers are newer and give more control.

## Component colors

Components with several colors take one `colors` object, like [[ButtonColors]] or [[CardColors]]. You don't create these directly. Each component has a function in its `Defaults` object that fills in the theme colors, and you change only what you pass:

```kotlin
ButtonDefaults.buttonColors(containerColor = ...)
CardDefaults.cardColors(containerColor = ...)
SwitchDefaults.colors(checkedTrackColor = ...)
```

::example colors.component

The colors object also holds the disabled colors, so a disabled button still looks right after you change it.

## Your own color scheme

[[lightColorScheme]] and [[darkColorScheme]] return the baseline purple scheme. Pass only the roles you want to change:

```kotlin
val light = lightColorScheme(
    primary = Color(0xFF006A60),
    onPrimary = Color.White,
    primaryContainer = Color(0xFF74F8E5),
    onPrimaryContainer = Color(0xFF00201C),
)
```

When you change a role, change its "on" role and container too, or text can become hard to read.

A full scheme has more than 40 roles. Make one from a single seed color with the [Material Theme Builder](https://material-foundation.github.io/material-theme-builder/). It exports Kotlin code you can paste.

`expressiveLightColorScheme()` is the light scheme that [[MaterialExpressiveTheme]] uses.

On Android 12 and newer, `dynamicLightColorScheme(context)` builds a scheme from the user's wallpaper. It is Android only, so it is not in the common code these docs cover.

## Summary

| You want | Write |
| --- | --- |
| A theme color | `MaterialTheme.colorScheme.primary` |
| Text on a colored box | Put it in a `Surface(color = ...)`, it picks the "on" color |
| The "on" color for a background | `contentColorFor(background)` |
| A background for your own box | `MaterialTheme.colorScheme.surfaceContainer` |
| Change one component | `colors = XxxDefaults.xxxColors(...)` |
| Change the whole app | `MaterialTheme(colorScheme = lightColorScheme(...))` |
| Dark mode | See the [Theming guide](theming.html) |

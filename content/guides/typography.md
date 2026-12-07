---
title: Typography
summary: The 15 text styles, how Text picks one, and how to change fonts.
order: 7
---

The theme has a set of text styles called the **type scale**. It is a [[Typography]]. Read it with `MaterialTheme.typography`.

## Example

```kotlin
// Use a style from the theme
Text("Settings", style = MaterialTheme.typography.titleLarge)

// Change one thing of a style
Text("Done", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold))

// Change styles for the whole app
MaterialTheme(typography = Typography(titleLarge = TextStyle(...))) { App() }
```

## The type scale

There are five groups with three sizes each:

::example type.scale

| Group | Use it for | Sizes (large / medium / small) |
| --- | --- | --- |
| `display` | Big numbers or short words, like a clock | 57 / 45 / 36 sp |
| `headline` | Page and section titles | 32 / 28 / 24 sp |
| `title` | Smaller titles: app bars, cards, dialogs | 22 / 16 / 14 sp |
| `body` | Running text | 16 / 14 / 12 sp |
| `label` | Text in buttons, chips, tabs and badges | 14 / 12 / 11 sp |

`titleMedium`, `titleSmall` and all `label` styles use medium weight. The others use regular.

Each style is a [[TextStyle]]: font, size, weight, line height and letter spacing in one value.

## How Text picks a style

`Text` without a `style` uses [[LocalTextStyle]]. [[MaterialTheme]] sets it to `bodyLarge`.

Components set it for their own content. A `Button` sets `labelLarge`, a `TopAppBar` title `titleLarge`. That is why a plain `Text("Save")` inside a button already looks right.

You can do the same with [[ProvideTextStyle]]: every `Text` inside takes the style.

::example small.providetextstyle

## Picking a style

::example type.use

- Pick by role, not by size. A screen title is a `headline`, even if a `title` would fit.
- Use `copy()` to change one thing, like the weight or color. The rest still follows the theme.
- Avoid `fontSize = 18.sp` on single texts. A user who changes the theme fonts won't change those.

## Emphasized styles

Expressive adds an **emphasized** version of every style: `titleLargeEmphasized`, `bodyMediumEmphasized`, and so on. They are heavier, for text that should stand out, like a selected item or a key number.

::example type.emphasized

They work in any theme, not only [[MaterialExpressiveTheme]].

## Your own type scale

Create a [[Typography]] and pass only the styles you want to change. Start from the defaults with `copy()`, so the sizes and line heights stay right:

::example type.custom

To use one font everywhere, copy every style. A small helper keeps that short:

```kotlin
fun Typography.withFont(font: FontFamily) = Typography(
    displayLarge = displayLarge.copy(fontFamily = font),
    displayMedium = displayMedium.copy(fontFamily = font),
    // ... the same for all 15 styles
)
```

## Loading a font

In Compose Multiplatform, put the font files in `composeResources/font/`. Then load them in a `@Composable` with `Font(...)`:

```kotlin
@Composable
fun InterFamily() = FontFamily(
    Font(Res.font.inter_regular, FontWeight.Normal),
    Font(Res.font.inter_medium, FontWeight.Medium),
)
```

Add a file for each weight the theme uses: regular and medium. Without a medium file, the label and title styles fall back to regular.

## Summary

| You want | Write |
| --- | --- |
| A theme style | `style = MaterialTheme.typography.titleLarge` |
| Change one thing | `MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)` |
| A style for a whole block | `ProvideTextStyle(MaterialTheme.typography.titleMedium) { ... }` |
| Stronger text (Expressive) | `MaterialTheme.typography.titleLargeEmphasized` |
| Change fonts app-wide | `MaterialTheme(typography = Typography(...))` |

---
title: Image
api: Image
section: foundation
category: Images and drawing
summary: Shows a picture: a bitmap, a vector or any painter.
form1: Bitmap | An `ImageBitmap`, like a decoded photo.
form2: Vector | An `ImageVector`, like `Icons.Filled.Home`.
form3: Painter | Anything that can draw itself, like `painterResource(...)`.
---

`Image` shows a picture in its original colors. Most often you pass a painter from `painterResource(Res.drawable.photo)`; see the [Images and resources guide](../guides/resources.html).

```kotlin
Image(
    painter = painterResource(Res.drawable.landscape),
    contentDescription = "Hills at sunset",
    contentScale = ContentScale.Crop,
    modifier = Modifier.size(200.dp).clip(MaterialTheme.shapes.large),
)
```

For one-color icons that follow the theme, use [[Icon]] instead. It tints the picture with the content color.

To load pictures from the internet, use an image loading library, like Coil. Compose has no built-in network loading.

## param bitmap
A decoded picture. Get one with `imageResource(...)`, or decode bytes with `decodeToImageBitmap()`.

## param imageVector
A vector picture, like `Icons.Filled.Star` or `vectorResource(...)`.

## param painter
Anything that draws a picture. Usually `painterResource(...)`.

## param contentDescription
What the picture shows, for screen readers. Pass `null` if it is only decoration.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param alignment
Where the picture goes when it doesn't fill the area. Default: centered.

## param contentScale
How the picture fits the area: `Fit` shows all of it, `Crop` fills the area and cuts off the rest, `FillBounds` stretches it. See the [Images and resources guide](../guides/resources.html#images-png-and-jpeg).

## param alpha
How see-through it is, from 0 (invisible) to 1 (solid).

## param colorFilter
Changes the colors when drawing. `ColorFilter.tint(color)` paints it in one color.

## param filterQuality
How smooth the picture is when scaled. Use `FilterQuality.None` for sharp pixel art.

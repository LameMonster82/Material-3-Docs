---
title: Product
summary: A shop's product page. Picture above the details on a phone, beside them on a wide window.
order: 6
thumb: screen.product.phone
uses: [TopAppBar, Image, AssistChip, SingleChoiceSegmentedButtonRow, SegmentedButton, Button, FilledTonalIconToggleButton]
---

A product page: picture, name, price and rating, size choice, description and "Add to cart".

::picture screen.product.phone

::picture screen.product.wide

## How it is built

- **Layout:** `ProductImage` and `ProductDetails` are separate composables. On a phone they are in one `Column` with `verticalScroll`, so everything scrolls together. On a wide window they share a `Row`, each with `Modifier.weight(1f)`.
- **Picture:** an [[Image]] from `painterResource(Res.drawable.landscape)` with `ContentScale.Crop`, a 4:3 `aspectRatio` and large rounded corners. See the [Images and resources guide](../guides/resources.html).
- **Size choice:** one choice from a few, so a [[SingleChoiceSegmentedButtonRow]] of [[SegmentedButton]]s. `SegmentedButtonDefaults.itemShape(index, count)` rounds only the outer ends.
- **Info chips:** [[AssistChip]]s for "Free shipping" and "Ships in 2 days".
- **Actions:** a filled [[Button]] for "Add to cart", stretched with `weight(1f)`, and a [[FilledTonalIconToggleButton]] to save the product. Its icon switches between an outline heart and a filled one.
- **Text styles:** `headlineSmall` for the name, `titleLarge` in the primary color for the price, `bodyLarge` for the description. See the [Typography guide](../guides/typography.html).

## Full code

::source samples/screens/Product.kt

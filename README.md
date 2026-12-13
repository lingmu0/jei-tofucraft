# JEI TofuCraft (JEI 豆腐工艺)

![JEI TofuCraft cover](cover.png)

Supplements missing JEI recipe views, catalysts, hover tooltips, and display fixes for **TofuCraftReload**.

Supported versions: **Minecraft 1.20.1 Forge**, **Minecraft 1.21.1 NeoForge**, and **Minecraft 26.1.2 NeoForge**.

This branch targets **Minecraft 26.1.2** with **NeoForge 26.1.2.95+** and **Java 25**.

## Features

- **Fermentation & Aging**: Weighted barrels (including Glow Tofu barrel), hanging/drying, and aging recipes with hover tooltips.
- **Salt & Bittern Making**: Salt Furnace boiling, bottling, fluid extraction, and Salt Pan evaporation.
- **Soymilk Cauldron Cheese**: Cauldron solidification recipes including Soy Cheese Block workflows.
- **TF Storage Fuels**: Complete list of TF fuel items and their exact TF energy values.
- **Tofu Block Splitting**: Breaking tofu blocks into tofu pieces with tool / non-Silk-Touch reminders.
- **In-World Tofu Acquisition**: Stone pressing, freezing, TF Saturator, Mabou Terrain, Pale Glow Soybean Seeds, Tofu Fish Soy Sauce Bucket, and more.
- **Catalysts & Fixes**: Adds missing catalysts (such as TF Oven), fixes the upstream `BitternCategory` duplicate-fluid bug, and provides full hover tooltips on hint lines.

## Dependencies

| Minecraft | Loader | JEI | TofuCraftReload |
| --- | --- | --- | --- |
| 1.20.1 | Forge | JEI 15+ | TofuCraftReload 1.20.1-5.0+ |
| 1.21.1 | NeoForge | JEI 19+ | TofuCraftReload 1.21.1-12.0+ |
| 26.1.2 | NeoForge | JEI 29.43+ | TofuCraftReload 26.1.2-26.12+ |

## Build this branch

Use Java 25 and run `./gradlew build` (Windows: `gradlew.bat build`). The release JAR is generated in `build/libs/`.

Source branches: `mc-1.20.1` (`main`), `mc-1.21.1`, and `mc-26.1.2-neoforge`.

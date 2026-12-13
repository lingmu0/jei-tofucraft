# JEI TofuCraft (JEI 豆腐工艺)

![JEI TofuCraft cover](cover.png)

Supplements missing JEI recipe views, catalysts, hover tooltips, and display fixes for **TofuCraftReload**.

Supported versions: **Minecraft 1.20.1 Forge**, **Minecraft 1.21.1 NeoForge**, and **Minecraft 26.1.2 NeoForge**.

This branch targets **Minecraft 1.21.1** with **NeoForge 21.1+** and **Java 21**.

## Features

- **Fermentation & Aging**: Weighted barrels, hanging/drying, and aging recipes with full hover tooltips.
- **Salt & Bittern Making**: Salt Furnace boiling, bottling, fluid extraction, and Salt Pan evaporation.
- **Soymilk Cauldron Cheese**: Cauldron solidification for regular and flavored soymilk cheeses.
- **TF Storage Fuels**: Complete list of TF fuel items and their exact TF energy values.
- **Tofu Block Splitting**: Breaking tofu blocks into tofu pieces with tool / non-Silk-Touch reminders.
- **In-World Tofu Acquisition**: Stone pressing, freezing, heating, and world interactions.
- **Catalysts & Fixes**: Adds missing catalysts (such as TF Oven & TF Crafter) and fixes JEI display issues, with full hover tooltips on all hint lines.

## Dependencies

| Minecraft | Loader | JEI | TofuCraftReload |
| --- | --- | --- | --- |
| 1.20.1 | Forge | JEI 15+ | TofuCraftReload 1.20.1-5.0+ |
| 1.21.1 | NeoForge | JEI 19+ | TofuCraftReload 1.21.1-12.0+ |
| 26.1.2 | NeoForge | JEI 29.43+ | TofuCraftReload 26.1.2-26.12+ |

## Build this branch

Use Java 21 and run `./gradlew build` (Windows: `gradlew.bat build`). The release JAR is generated in `build/libs/`.

Source branches: `mc-1.20.1` (`main`), `mc-1.21.1`, and `mc-26.1.2-neoforge`.

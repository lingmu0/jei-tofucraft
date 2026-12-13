# JEI TofuCraft (JEI 豆腐工艺)

![JEI TofuCraft cover](cover.png)

Supplements missing JEI recipe views, catalysts, hover tooltips, and display fixes for **TofuCraftReload**.

Supported versions: **Minecraft 1.20.1 Forge**, **Minecraft 1.21.1 NeoForge**, and **Minecraft 26.1.2 NeoForge**.

This branch targets **Minecraft 1.20.1** with **Forge 47+** and **Java 17**.

## Features

- **Fermentation & Aging**: Weighted barrels (miso, soy sauce, miso tofu, natto, etc.), hanging/drying and sun-drying recipes with step-by-step hints.
- **Salt & Bittern Making**: Salt Furnace boiling, bottling, fluid extraction, and Salt Pan evaporation.
- **Soymilk Cauldron Cheese**: Cauldron solidification for regular and flavored soymilk cheeses.
- **TF Storage Fuels**: Full list of TF fuel items and their exact TF energy values.
- **Tofu Block Splitting**: Breaking tofu blocks into tofu pieces with tool / non-Silk-Touch reminders.
- **Tofu Work Station**: Visualizes banner-style Tofu Work Station crafting recipes.
- **In-World Tofu Acquisition**: Stone pressing, freezing, fire/campfire heating, bucket scooping, and other in-world block conversions.
- **Hover Tooltips & Upstream Fixes**: Hover any title or truncated hint line to read the full instructions; adds missing catalysts and fixes upstream JEI visual quirks.

## Dependencies

| Minecraft | Loader | JEI | TofuCraftReload |
| --- | --- | --- | --- |
| 1.20.1 | Forge | JEI 15+ | TofuCraftReload 1.20.1-5.0+ |
| 1.21.1 | NeoForge | JEI 19+ | TofuCraftReload 1.21.1-12.0+ |
| 26.1.2 | NeoForge | JEI 29.43+ | TofuCraftReload 26.1.2-26.12+ |

## Build this branch

Use Java 17 and run `./gradlew build` (Windows: `gradlew.bat build`). The release JAR is generated in `build/libs/`.

Source branches: `mc-1.20.1` (`main`), `mc-1.21.1`, and `mc-26.1.2-neoforge`.

---

## 简介（中文）

为 **豆腐工艺（TofuCraftReload）** 补全原模组缺失的 JEI 合成与获取方式视图，并修复部分 JEI 显示问题与缺失催化剂：

- **发酵与熟成**：压制发酵桶、晾晒与发酵类产物的获取步骤；
- **制盐与卤水**：煮盐炉煮盐/产卤/装瓶/管道导出与晒盐盘蒸发；
- **炼药锅干酪发酵**：各类豆浆在炼药锅中凝固获取干酪的流程；
- **TF 能量燃料**：展示所有可用燃料及其提供的 TF 能量值；
- **豆腐块挖掘拆分**：展示豆腐块挖掘拆分为豆腐片的工具与采集提示；
- **豆腐工作台**：展示豆腐工作台相关制作配方；
- **世界内特殊获取**：补全压制、冻结、火焰加热、右键交互等世界内获取途径；
- **悬停详情提示**：鼠标悬停在较长提示文本上可查看完整说明。

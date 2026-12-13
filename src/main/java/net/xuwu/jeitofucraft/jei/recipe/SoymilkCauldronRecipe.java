package net.xuwu.jeitofucraft.jei.recipe;

import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

public record SoymilkCauldronRecipe(
        Identifier id,
        ItemStack soymilkBucket,
        ItemStack cheeseOutput
) {
}

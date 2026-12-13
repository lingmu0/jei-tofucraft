package net.xuwu.jeitofucraft.jei.recipe;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public record SoymilkCauldronRecipe(
        ResourceLocation id,
        ItemStack soymilkBucket,
        ItemStack cheeseOutput
) {
}

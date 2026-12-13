package net.xuwu.jeitofucraft.jei.recipe;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public record TofuBreakingRecipe(
        ResourceLocation id,
        ItemStack tofuBlock,
        ItemStack tofuItem,
        boolean requiresPickaxe
) {
}

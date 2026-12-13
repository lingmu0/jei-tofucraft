package net.xuwu.jeitofucraft.jei.recipe;

import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

public record TofuBreakingRecipe(
        Identifier id,
        ItemStack tofuBlock,
        ItemStack tofuItem,
        boolean requiresPickaxe
) {
}

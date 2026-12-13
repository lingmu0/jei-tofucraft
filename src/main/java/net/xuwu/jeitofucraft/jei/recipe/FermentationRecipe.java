package net.xuwu.jeitofucraft.jei.recipe;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public record FermentationRecipe(
        ResourceLocation id,
        ItemStack sourceItem,
        @Nullable ItemStack actionItem,
        boolean actionIsInput,
        boolean needsWeight,
        List<ItemStack> outputs,
        String titleKey,
        String hintKey,
        String actionTooltipKey
) {
}

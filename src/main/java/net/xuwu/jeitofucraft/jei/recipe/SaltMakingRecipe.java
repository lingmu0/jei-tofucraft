package net.xuwu.jeitofucraft.jei.recipe;

import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.fluids.FluidStack;

import java.util.List;

public record SaltMakingRecipe(
        Identifier id,
        List<ItemStack> itemInputs,
        FluidStack fluidInput,
        ItemStack machine,
        List<ItemStack> itemOutputs,
        FluidStack fluidOutput,
        String titleKey,
        String hintKey,
        String tooltipKey
) {
}

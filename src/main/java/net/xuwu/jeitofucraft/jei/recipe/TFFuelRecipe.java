package net.xuwu.jeitofucraft.jei.recipe;

import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.fluids.FluidStack;
import org.jetbrains.annotations.Nullable;

public record TFFuelRecipe(
        Identifier id,
        @Nullable ItemStack itemFuel,
        @Nullable FluidStack fluidFuel,
        int tfAmount
) {
}

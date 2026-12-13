package net.xuwu.jeitofucraft.jei.recipe;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import org.jetbrains.annotations.Nullable;

public record TFFuelRecipe(
        ResourceLocation id,
        @Nullable ItemStack itemFuel,
        @Nullable FluidStack fluidFuel,
        int tfAmount
) {
}

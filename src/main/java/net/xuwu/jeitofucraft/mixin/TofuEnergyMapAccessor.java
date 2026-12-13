package net.xuwu.jeitofucraft.mixin;

import baguchan.tofucraft.api.tfenergy.TofuEnergyMap;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.fluids.FluidStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.HashMap;

@Mixin(value = TofuEnergyMap.class, remap = false)
public interface TofuEnergyMapAccessor {
    @Accessor("recipes")
    static HashMap<ItemStack, Integer> jeiTofucraft$getRecipes() {
        throw new AssertionError();
    }

    @Accessor("fluidRecipes")
    static HashMap<FluidStack, Integer> jeiTofucraft$getFluidRecipes() {
        throw new AssertionError();
    }
}

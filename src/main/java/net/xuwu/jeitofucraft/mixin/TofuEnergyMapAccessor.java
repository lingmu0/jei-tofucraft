package net.xuwu.jeitofucraft.mixin;

import baguchi.tofucraft.api.tfenergy.TofuEnergyMap;
import net.minecraft.world.item.ItemStackTemplate;
import net.neoforged.neoforge.fluids.FluidStackTemplate;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.HashMap;

@Mixin(value = TofuEnergyMap.class, remap = false)
public interface TofuEnergyMapAccessor {
    @Accessor("recipes")
    static HashMap<ItemStackTemplate, Integer> jeiTofucraft$getRecipes() {
        throw new AssertionError();
    }

    @Accessor("fluidRecipes")
    static HashMap<FluidStackTemplate, Integer> jeiTofucraft$getFluidRecipes() {
        throw new AssertionError();
    }
}

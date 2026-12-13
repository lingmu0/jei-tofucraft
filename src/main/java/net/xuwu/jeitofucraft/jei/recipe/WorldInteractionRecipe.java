package net.xuwu.jeitofucraft.jei.recipe;

import mezz.jei.api.recipe.RecipeIngredientRole;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.fluids.FluidStack;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public record WorldInteractionRecipe(
        ResourceLocation id,
        List<SlotEntry> leftSlots,
        List<ItemStack> outputs,
        String titleKey,
        String line1Key,
        @Nullable String line2Key
) {
    public record SlotEntry(
            RecipeIngredientRole role,
            @Nullable Ingredient items,
            @Nullable List<FluidStack> fluids,
            @Nullable String tooltipKey
    ) {
        public static SlotEntry itemInput(Ingredient ingredient, @Nullable String tooltipKey) {
            return new SlotEntry(RecipeIngredientRole.INPUT, ingredient, null, tooltipKey);
        }

        public static SlotEntry itemInput(ItemStack stack, @Nullable String tooltipKey) {
            return new SlotEntry(RecipeIngredientRole.INPUT, Ingredient.of(stack), null, tooltipKey);
        }

        public static SlotEntry itemCatalyst(Ingredient ingredient, @Nullable String tooltipKey) {
            return new SlotEntry(RecipeIngredientRole.CATALYST, ingredient, null, tooltipKey);
        }

        public static SlotEntry itemCatalyst(ItemStack stack, @Nullable String tooltipKey) {
            return new SlotEntry(RecipeIngredientRole.CATALYST, Ingredient.of(stack), null, tooltipKey);
        }

        public static SlotEntry renderOnly(Ingredient ingredient, @Nullable String tooltipKey) {
            return new SlotEntry(RecipeIngredientRole.RENDER_ONLY, ingredient, null, tooltipKey);
        }

        public static SlotEntry renderOnly(ItemStack stack, @Nullable String tooltipKey) {
            return new SlotEntry(RecipeIngredientRole.RENDER_ONLY, Ingredient.of(stack), null, tooltipKey);
        }

        public static SlotEntry fluidInput(List<FluidStack> fluids, @Nullable String tooltipKey) {
            return new SlotEntry(RecipeIngredientRole.INPUT, null, fluids, tooltipKey);
        }
    }
}

package net.xuwu.jeitofucraft.jei.recipe;

import mezz.jei.api.recipe.RecipeIngredientRole;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.fluids.FluidStack;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public record WorldInteractionRecipe(
        Identifier id,
        List<SlotEntry> leftSlots,
        List<ItemStack> outputs,
        String titleKey,
        String line1Key,
        @Nullable String line2Key
) {
    public record SlotEntry(
            RecipeIngredientRole role,
            @Nullable Ingredient items,
            @Nullable SlotDisplay slotDisplay,
            @Nullable List<FluidStack> fluids,
            @Nullable String tooltipKey
    ) {
        public static SlotEntry itemInput(Ingredient ingredient, @Nullable String tooltipKey) {
            return new SlotEntry(RecipeIngredientRole.INPUT, ingredient, null, null, tooltipKey);
        }

        public static SlotEntry itemInput(ItemLike item, @Nullable String tooltipKey) {
            return new SlotEntry(RecipeIngredientRole.INPUT, Ingredient.of(item), null, null, tooltipKey);
        }

        public static SlotEntry tagInput(TagKey<Item> tag, @Nullable String tooltipKey) {
            return new SlotEntry(RecipeIngredientRole.INPUT, null, new SlotDisplay.TagSlotDisplay(tag), null, tooltipKey);
        }

        public static SlotEntry itemCatalyst(ItemLike item, @Nullable String tooltipKey) {
            return new SlotEntry(RecipeIngredientRole.CRAFTING_STATION, Ingredient.of(item), null, null, tooltipKey);
        }

        public static SlotEntry renderOnly(Ingredient ingredient, @Nullable String tooltipKey) {
            return new SlotEntry(RecipeIngredientRole.RENDER_ONLY, ingredient, null, null, tooltipKey);
        }

        public static SlotEntry renderOnly(ItemLike item, @Nullable String tooltipKey) {
            return new SlotEntry(RecipeIngredientRole.RENDER_ONLY, Ingredient.of(item), null, null, tooltipKey);
        }

        public static SlotEntry fluidInput(List<FluidStack> fluids, @Nullable String tooltipKey) {
            return new SlotEntry(RecipeIngredientRole.INPUT, null, null, fluids, tooltipKey);
        }
    }
}

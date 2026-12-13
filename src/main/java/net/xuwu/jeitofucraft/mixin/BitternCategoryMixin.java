package net.xuwu.jeitofucraft.mixin;

import baguchan.tofucraft.compat.jei.BitternCategory;
import baguchan.tofucraft.recipe.BitternRecipe;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = BitternCategory.class, remap = false)
public abstract class BitternCategoryMixin {

    @Inject(method = "setRecipe(Lmezz/jei/api/gui/builder/IRecipeLayoutBuilder;Lbaguchan/tofucraft/recipe/BitternRecipe;Lmezz/jei/api/recipe/IFocusGroup;)V", at = @At("TAIL"), remap = false)
    private void jeiTofucraft$addMissingCoagulantSlot(
            IRecipeLayoutBuilder builder,
            BitternRecipe recipe,
            IFocusGroup focuses,
            CallbackInfo ci
    ) {
        if (recipe.getIngredient() != null && !recipe.getIngredient().isEmpty()) {
            builder.addSlot(RecipeIngredientRole.INPUT, 10, 18)
                    .addIngredients(recipe.getIngredient())
                    .addTooltipCallback((slotView, tooltip) ->
                            tooltip.add(Component.translatable("jei_tofucraft.tooltip.bittern_right_click")
                                    .withStyle(ChatFormatting.GRAY)));
        }
    }

    @Inject(method = "draw(Lbaguchan/tofucraft/recipe/BitternRecipe;Lmezz/jei/api/gui/ingredient/IRecipeSlotsView;Lnet/minecraft/client/gui/GuiGraphics;DD)V", at = @At("TAIL"), remap = false)
    private void jeiTofucraft$drawBitternHint(
            BitternRecipe recipe,
            IRecipeSlotsView recipeSlotsView,
            GuiGraphics guiGraphics,
            double mouseX,
            double mouseY,
            CallbackInfo ci
    ) {
        Font font = Minecraft.getInstance().font;
        Component hint = Component.translatable("jei_tofucraft.hint.bittern");
        int textWidth = font.width(hint);
        guiGraphics.drawString(font, hint, Math.max(2, (144 - textWidth) / 2), 42, 0x555555, false);
    }
}

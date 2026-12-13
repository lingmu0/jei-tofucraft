package net.xuwu.jeitofucraft.mixin;

import baguchi.tofucraft.compat.jei.BitternCategory;
import baguchi.tofucraft.recipe.BitternRecipe;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.neoforge.NeoForgeTypes;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(value = BitternCategory.class, remap = false)
public abstract class BitternCategoryMixin {

    /**
     * Fixes upstream bug in TofuCraftReload 26.1.2 where BitternCategory.setRecipe
     * accidentally renders recipe.getFluid() twice at (38, 18) and (10, 18)
     * instead of showing recipe.getBitternIngredient() at (10, 18).
     */
    @Inject(
            method = "setRecipe(Lmezz/jei/api/gui/builder/IRecipeLayoutBuilder;Lbaguchi/tofucraft/recipe/BitternRecipe;Lmezz/jei/api/recipe/IFocusGroup;)V",
            at = @At("HEAD"),
            cancellable = true,
            remap = false
    )
    private void jeiTofucraft$fixBitternSlots(
            IRecipeLayoutBuilder builder,
            BitternRecipe recipe,
            IFocusGroup focuses,
            CallbackInfo ci
    ) {
        builder.addSlot(RecipeIngredientRole.INPUT, 38, 18)
                .setFluidRenderer(1000, false, 16, 16)
                .addIngredients(NeoForgeTypes.FLUID_STACK, List.of(recipe.getFluid().create()));

        if (recipe.getBitternIngredient() != null) {
            builder.addSlot(RecipeIngredientRole.INPUT, 10, 18)
                    .add(recipe.getBitternIngredient())
                    .addRichTooltipCallback((slotView, tooltip) ->
                            tooltip.add(Component.translatable("jei_tofucraft.tooltip.bittern_right_click")
                                    .withStyle(ChatFormatting.GRAY)));
        }

        builder.addSlot(RecipeIngredientRole.OUTPUT, 81, 18)
                .add(recipe.getResult().create());

        ci.cancel();
    }

    @Inject(
            method = "draw(Lbaguchi/tofucraft/recipe/BitternRecipe;Lmezz/jei/api/gui/ingredient/IRecipeSlotsView;Lnet/minecraft/client/gui/GuiGraphicsExtractor;DD)V",
            at = @At("TAIL"),
            remap = false
    )
    private void jeiTofucraft$drawBitternHint(
            BitternRecipe recipe,
            IRecipeSlotsView recipeSlotsView,
            GuiGraphicsExtractor guiGraphics,
            double mouseX,
            double mouseY,
            CallbackInfo ci
    ) {
        Font font = Minecraft.getInstance().font;
        Component hint = Component.translatable("jei_tofucraft.hint.bittern");
        int textWidth = font.width(hint);
        guiGraphics.text(font, hint, Math.max(2, (144 - textWidth) / 2), 42, 0xFF555555, false);
    }
}

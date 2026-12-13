package net.xuwu.jeitofucraft.mixin;

import baguchan.tofucraft.compat.jei.TFRecipeCategory;
import baguchan.tofucraft.recipe.TFCraftingRecipe;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = TFRecipeCategory.class, remap = false)
public abstract class TFRecipeCategoryMixin {

    @Inject(method = "draw(Lbaguchan/tofucraft/recipe/TFCraftingRecipe;Lmezz/jei/api/gui/ingredient/IRecipeSlotsView;Lnet/minecraft/client/gui/GuiGraphics;DD)V", at = @At("TAIL"), remap = false)
    private void jeiTofucraft$drawTfCost(
            TFCraftingRecipe recipe,
            IRecipeSlotsView recipeSlotsView,
            GuiGraphics guiGraphics,
            double mouseX,
            double mouseY,
            CallbackInfo ci
    ) {
        Font font = Minecraft.getInstance().font;
        Component text = Component.translatable("jei_tofucraft.hint.tf_cost", recipe.getNeedTF());
        guiGraphics.drawString(font, text, 76, 48, 0x26638A, false);
    }
}

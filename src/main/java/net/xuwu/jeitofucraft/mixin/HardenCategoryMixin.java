package net.xuwu.jeitofucraft.mixin;

import baguchan.tofucraft.compat.jei.HardenCategory;
import baguchan.tofucraft.recipe.HardenRecipe;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = HardenCategory.class, remap = false)
public abstract class HardenCategoryMixin {

    @Unique
    private IDrawable jeiTofucraft$slotDrawable;

    @Inject(method = "<init>(Lmezz/jei/api/helpers/IGuiHelper;)V", at = @At("TAIL"), remap = false)
    private void jeiTofucraft$captureSlotDrawable(IGuiHelper helper, CallbackInfo ci) {
        this.jeiTofucraft$slotDrawable = helper.getSlotDrawable();
    }

    @Inject(method = "setRecipe(Lmezz/jei/api/gui/builder/IRecipeLayoutBuilder;Lbaguchan/tofucraft/recipe/HardenRecipe;Lmezz/jei/api/recipe/IFocusGroup;)V", at = @At("TAIL"), remap = false)
    private void jeiTofucraft$addDripstoneBoostSlot(
            IRecipeLayoutBuilder builder,
            HardenRecipe recipe,
            IFocusGroup focuses,
            CallbackInfo ci
    ) {
        var slot = builder.addSlot(RecipeIngredientRole.CATALYST, 114, 24)
                .addItemStack(new ItemStack(Items.POINTED_DRIPSTONE))
                .addRichTooltipCallback((slotView, tooltip) -> {
                    tooltip.add(Component.translatable("jei_tofucraft.tooltip.harden_dripstone")
                            .withStyle(ChatFormatting.AQUA));
                    tooltip.add(Component.translatable("jei_tofucraft.tooltip.harden_weight_rule")
                            .withStyle(ChatFormatting.GRAY));
                });
        if (this.jeiTofucraft$slotDrawable != null) {
            slot.setBackground(this.jeiTofucraft$slotDrawable, -1, -1);
        }
    }

    @Inject(method = "draw(Lbaguchan/tofucraft/recipe/HardenRecipe;Lmezz/jei/api/gui/ingredient/IRecipeSlotsView;Lnet/minecraft/client/gui/GuiGraphics;DD)V", at = @At("TAIL"), remap = false)
    private void jeiTofucraft$drawHardenHints(
            HardenRecipe recipe,
            IRecipeSlotsView recipeSlotsView,
            GuiGraphics guiGraphics,
            double mouseX,
            double mouseY,
            CallbackInfo ci
    ) {
        Font font = Minecraft.getInstance().font;
        Component boostLabel = Component.translatable("jei_tofucraft.hint.harden_boost");
        int w = font.width(boostLabel);
        guiGraphics.drawString(font, boostLabel, 122 - w / 2, 12, 0x555555, false);

        Component weightHint = Component.translatable("jei_tofucraft.hint.harden_any_heavy");
        guiGraphics.drawString(font, weightHint, 2, 2, 0x555555, false);
    }
}

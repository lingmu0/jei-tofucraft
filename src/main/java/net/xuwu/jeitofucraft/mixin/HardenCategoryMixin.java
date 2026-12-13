package net.xuwu.jeitofucraft.mixin;

import baguchi.tofucraft.compat.jei.HardenCategory;
import baguchi.tofucraft.recipe.HardenRecipe;
import baguchi.tofucraft.registry.TofuBlocks;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(value = HardenCategory.class, remap = false)
public abstract class HardenCategoryMixin {

    @Unique
    private IDrawable jeiTofucraft$slotDrawable;

    @Inject(method = "<init>(Lmezz/jei/api/helpers/IGuiHelper;)V", at = @At("TAIL"), remap = false)
    private void jeiTofucraft$captureSlotDrawable(IGuiHelper helper, CallbackInfo ci) {
        this.jeiTofucraft$slotDrawable = helper.getSlotDrawable();
    }

    @Inject(
            method = "setRecipe(Lmezz/jei/api/gui/builder/IRecipeLayoutBuilder;Lbaguchi/tofucraft/recipe/HardenRecipe;Lmezz/jei/api/recipe/IFocusGroup;)V",
            at = @At("TAIL"),
            remap = false
    )
    private void jeiTofucraft$addBoostSlot(
            IRecipeLayoutBuilder builder,
            HardenRecipe recipe,
            IFocusGroup focuses,
            CallbackInfo ci
    ) {
        var slot = builder.addSlot(RecipeIngredientRole.CRAFTING_STATION, 114, 24)
                .addItemStacks(List.of(
                        new ItemStack(Items.POINTED_DRIPSTONE),
                        new ItemStack(TofuBlocks.TF_SATURATOR.get())
                ))
                .addRichTooltipCallback((slotView, tooltip) -> {
                    tooltip.add(Component.translatable("jei_tofucraft.tooltip.harden_dripstone")
                            .withStyle(ChatFormatting.AQUA));
                    tooltip.add(Component.translatable("jei_tofucraft.tooltip.harden_saturator")
                            .withStyle(ChatFormatting.GREEN));
                    tooltip.add(Component.translatable("jei_tofucraft.tooltip.harden_weight_rule")
                            .withStyle(ChatFormatting.GRAY));
                });
        if (this.jeiTofucraft$slotDrawable != null) {
            slot.setBackground(this.jeiTofucraft$slotDrawable, -1, -1);
        }
    }

    @Inject(
            method = "draw(Lbaguchi/tofucraft/recipe/HardenRecipe;Lmezz/jei/api/gui/ingredient/IRecipeSlotsView;Lnet/minecraft/client/gui/GuiGraphicsExtractor;DD)V",
            at = @At("TAIL"),
            remap = false
    )
    private void jeiTofucraft$drawHardenHints(
            HardenRecipe recipe,
            IRecipeSlotsView recipeSlotsView,
            GuiGraphicsExtractor guiGraphics,
            double mouseX,
            double mouseY,
            CallbackInfo ci
    ) {
        Font font = Minecraft.getInstance().font;
        Component boostLabel = Component.translatable("jei_tofucraft.hint.harden_boost");
        int w = font.width(boostLabel);
        guiGraphics.text(font, boostLabel, 122 - w / 2, 12, 0xFF555555, false);

        Component weightHint = Component.translatable("jei_tofucraft.hint.harden_any_heavy");
        guiGraphics.text(font, weightHint, 2, 2, 0xFF555555, false);
    }
}

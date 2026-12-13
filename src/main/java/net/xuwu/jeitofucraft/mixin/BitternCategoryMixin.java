package net.xuwu.jeitofucraft.mixin;

import baguchan.tofucraft.compat.jei.BitternCategory;
import baguchan.tofucraft.recipe.BitternRecipe;
import baguchan.tofucraft.registry.TofuFluids;
import baguchan.tofucraft.registry.TofuItems;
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
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.FluidStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = BitternCategory.class, remap = false)
public abstract class BitternCategoryMixin {

    @Unique
    private IDrawable jeiTofucraft$slotDrawable;

    @Inject(method = "<init>(Lmezz/jei/api/helpers/IGuiHelper;)V", at = @At("TAIL"), remap = false)
    private void jeiTofucraft$captureSlotDrawable(IGuiHelper helper, CallbackInfo ci) {
        this.jeiTofucraft$slotDrawable = helper.getSlotDrawable();
    }

    @Inject(method = "setRecipe(Lmezz/jei/api/gui/builder/IRecipeLayoutBuilder;Lbaguchan/tofucraft/recipe/BitternRecipe;Lmezz/jei/api/recipe/IFocusGroup;)V", at = @At("TAIL"), remap = false)
    private void jeiTofucraft$addCoagulantBottleSlot(
            IRecipeLayoutBuilder builder,
            BitternRecipe recipe,
            IFocusGroup focuses,
            CallbackInfo ci
    ) {
        ItemStack bottle = jeiTofucraft$resolveBottle(recipe.getExtraFluid());
        if (!bottle.isEmpty()) {
            var slot = builder.addSlot(RecipeIngredientRole.CATALYST, 114, 18)
                    .addItemStack(bottle)
                    .addRichTooltipCallback((slotView, tooltip) ->
                            tooltip.add(Component.translatable("jei_tofucraft.tooltip.bittern_right_click")
                                    .withStyle(ChatFormatting.GRAY)));
            if (this.jeiTofucraft$slotDrawable != null) {
                slot.setBackground(this.jeiTofucraft$slotDrawable, -1, -1);
            }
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

        if (!jeiTofucraft$resolveBottle(recipe.getExtraFluid()).isEmpty()) {
            Component bottleLabel = Component.translatable("jei_tofucraft.hint.bittern_bottle");
            int w = font.width(bottleLabel);
            guiGraphics.drawString(font, bottleLabel, 122 - w / 2, 6, 0x555555, false);
        }
    }

    @Unique
    private static ItemStack jeiTofucraft$resolveBottle(FluidStack extraFluid) {
        if (extraFluid == null || extraFluid.isEmpty()) {
            return ItemStack.EMPTY;
        }
        Fluid fluid = extraFluid.getFluid();
        if (fluid.isSame(TofuFluids.BITTERN.get())) {
            return new ItemStack(TofuItems.BITTERN_BOTTLE.get());
        }
        if (fluid.isSame(TofuFluids.WARPED.get())) {
            return new ItemStack(TofuItems.WARPED_BOTTLE.get());
        }
        if (fluid.isSame(TofuFluids.CRIMSON.get())) {
            return new ItemStack(TofuItems.CRIMSON_BOTTLE.get());
        }
        return ItemStack.EMPTY;
    }
}

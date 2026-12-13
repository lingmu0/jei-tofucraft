package net.xuwu.jeitofucraft.mixin;

import baguchi.tofucraft.compat.jei.TofuPotCategory;
import baguchi.tofucraft.recipe.TofuPotRecipe;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.xuwu.jeitofucraft.JeiTofuCraftMod;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = TofuPotCategory.class, remap = false)
public abstract class TofuPotCategoryMixin {
    @Unique
    private static final Identifier JEI_TOFUCRAFT$FLAME_TEX =
            Identifier.fromNamespaceAndPath(JeiTofuCraftMod.MOD_ID, "textures/gui/flame.png");

    @Unique
    private IDrawable jeiTofucraft$flameDrawable;

    @Inject(method = "<init>(Lmezz/jei/api/helpers/IGuiHelper;)V", at = @At("TAIL"), remap = false)
    private void jeiTofucraft$initFlame(IGuiHelper helper, CallbackInfo ci) {
        this.jeiTofucraft$flameDrawable = helper.drawableBuilder(JEI_TOFUCRAFT$FLAME_TEX, 0, 0, 14, 14)
                .setTextureSize(14, 14)
                .build();
    }

    @Inject(
            method = "draw(Lbaguchi/tofucraft/recipe/TofuPotRecipe;Lmezz/jei/api/gui/ingredient/IRecipeSlotsView;Lnet/minecraft/client/gui/GuiGraphicsExtractor;DD)V",
            at = @At("TAIL"),
            remap = false
    )
    private void jeiTofucraft$drawHeatAndTime(
            TofuPotRecipe recipe,
            IRecipeSlotsView recipeSlotsView,
            GuiGraphicsExtractor guiGraphics,
            double mouseX,
            double mouseY,
            CallbackInfo ci
    ) {
        Font font = Minecraft.getInstance().font;
        if (this.jeiTofucraft$flameDrawable != null) {
            this.jeiTofucraft$flameDrawable.draw(guiGraphics, 66, 53);
        }
        int seconds = Math.max(1, recipe.getCookTime() / 20);
        guiGraphics.text(font, seconds + "s", 83, 56, 0xFF555555, false);

        Component heat = Component.translatable("jei_tofucraft.hint.tofu_pot_heat");
        guiGraphics.text(font, heat, 64, 69, 0xFFA84300, false);
    }
}

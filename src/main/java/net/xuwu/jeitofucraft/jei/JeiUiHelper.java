package net.xuwu.jeitofucraft.jei;

import baguchan.tofucraft.TofuCraftReload;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.drawable.IDrawableAnimated;
import mezz.jei.api.helpers.IGuiHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.xuwu.jeitofucraft.JeiTofuCraftMod;

public final class JeiUiHelper {
    public static final ResourceLocation GENERAL_RECIPE_TEX =
            ResourceLocation.fromNamespaceAndPath(TofuCraftReload.MODID, "textures/gui/general_jei_recipe.png");

    private JeiUiHelper() {
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(JeiTofuCraftMod.MOD_ID, path);
    }

    public static IDrawable createStaticArrow(IGuiHelper helper) {
        return helper.createDrawable(GENERAL_RECIPE_TEX, 71, 34, 24, 17);
    }

    public static IDrawableAnimated createAnimatedArrow(IGuiHelper helper, int ticksPerCycle) {
        return helper.drawableBuilder(GENERAL_RECIPE_TEX, 176, 14, 24, 17)
                .buildAnimated(ticksPerCycle, IDrawableAnimated.StartDirection.LEFT, false);
    }

    public static void drawCentered(GuiGraphics guiGraphics, Component text, int centerX, int y, int color) {
        Font font = Minecraft.getInstance().font;
        int w = font.width(text);
        guiGraphics.drawString(font, text, centerX - w / 2, y, color, false);
    }

    public static void drawCenteredTruncated(GuiGraphics guiGraphics, Component text, int width, int y, int color) {
        Font font = Minecraft.getInstance().font;
        int textWidth = font.width(text);
        if (textWidth <= width - 4) {
            guiGraphics.drawString(font, text, (width - textWidth) / 2, y, color, false);
        } else {
            String trimmed = font.plainSubstrByWidth(text.getString(), width - 8) + "..";
            guiGraphics.drawString(font, trimmed, 2, y, color, false);
        }
    }

    public static boolean isHovering(double mouseX, double mouseY, int minX, int minY, int maxX, int maxY) {
        return mouseX >= minX && mouseX < maxX && mouseY >= minY && mouseY < maxY;
    }
}

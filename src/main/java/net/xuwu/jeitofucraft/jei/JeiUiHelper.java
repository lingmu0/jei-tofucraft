package net.xuwu.jeitofucraft.jei;

import baguchi.tofucraft.TofuCraftReload;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.drawable.IDrawableAnimated;
import mezz.jei.api.helpers.IGuiHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.xuwu.jeitofucraft.JeiTofuCraftMod;

public final class JeiUiHelper {
    public static final Identifier GENERAL_RECIPE_TEX =
            Identifier.fromNamespaceAndPath(TofuCraftReload.MODID, "textures/gui/general_jei_recipe.png");

    private JeiUiHelper() {
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(JeiTofuCraftMod.MOD_ID, path);
    }

    public static IDrawable createStaticArrow(IGuiHelper helper) {
        return helper.createDrawable(GENERAL_RECIPE_TEX, 71, 34, 24, 17);
    }

    public static IDrawableAnimated createAnimatedArrow(IGuiHelper helper, int ticksPerCycle) {
        return helper.drawableBuilder(GENERAL_RECIPE_TEX, 176, 14, 24, 17)
                .buildAnimated(ticksPerCycle, IDrawableAnimated.StartDirection.LEFT, false);
    }

    public static void drawCentered(GuiGraphicsExtractor guiGraphics, Component text, int centerX, int y, int argbColor) {
        Font font = Minecraft.getInstance().font;
        int w = font.width(text);
        guiGraphics.text(font, text, centerX - w / 2, y, argbColor, false);
    }

    public static void drawCenteredTruncated(GuiGraphicsExtractor guiGraphics, Component text, int width, int y, int argbColor) {
        Font font = Minecraft.getInstance().font;
        int textWidth = font.width(text);
        if (textWidth <= width - 4) {
            guiGraphics.text(font, text, (width - textWidth) / 2, y, argbColor, false);
        } else {
            String trimmed = font.plainSubstrByWidth(text.getString(), width - 8) + "..";
            guiGraphics.text(font, trimmed, 2, y, argbColor, false);
        }
    }

    public static boolean isHovering(double mouseX, double mouseY, int minX, int minY, int maxX, int maxY) {
        return mouseX >= minX && mouseX < maxX && mouseY >= minY && mouseY < maxY;
    }
}

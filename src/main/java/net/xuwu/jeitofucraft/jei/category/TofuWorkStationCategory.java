package net.xuwu.jeitofucraft.jei.category;

import baguchan.tofucraft.recipe.TofuWorkStationRecipe;
import baguchan.tofucraft.registry.TofuBlocks;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.drawable.IDrawableAnimated;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.xuwu.jeitofucraft.jei.JeiUiHelper;
import net.xuwu.jeitofucraft.jei.TofuCraftJeiAddonPlugin;

import java.util.List;

public class TofuWorkStationCategory implements IRecipeCategory<TofuWorkStationRecipe> {
    public static final int WIDTH = 152;
    public static final int HEIGHT = 64;

    private final IDrawable background;
    private final IDrawable icon;
    private final IDrawable slotDrawable;
    private final IDrawable staticArrow;
    private final IDrawableAnimated animatedArrow;
    private final Component title;

    public TofuWorkStationCategory(IGuiHelper helper) {
        this.title = Component.translatable("jei_tofucraft.category.tofu_work_station");
        this.background = helper.createBlankDrawable(WIDTH, HEIGHT);
        this.icon = helper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(TofuBlocks.TOFU_WORK_STATION.get()));
        this.slotDrawable = helper.getSlotDrawable();
        this.staticArrow = JeiUiHelper.createStaticArrow(helper);
        this.animatedArrow = JeiUiHelper.createAnimatedArrow(helper, 100);
    }

    @Override
    public RecipeType<TofuWorkStationRecipe> getRecipeType() {
        return TofuCraftJeiAddonPlugin.TOFU_WORK_STATION_TYPE;
    }

    @Override
    public Component getTitle() {
        return this.title;
    }

    @Override
    public IDrawable getBackground() {
        return this.background;
    }

    @Override
    public IDrawable getIcon() {
        return this.icon;
    }

    @Override
    public ResourceLocation getRegistryName(TofuWorkStationRecipe recipe) {
        return recipe.getId();
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, TofuWorkStationRecipe recipe, IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.INPUT, 18, 4)
                .setBackground(this.slotDrawable, -1, -1)
                .addIngredients(recipe.getBaseIngredient())
                .addTooltipCallback((view, tooltip) ->
                        tooltip.add(Component.translatable("jei_tofucraft.tooltip.workstation.base").withStyle(ChatFormatting.GRAY)));

        builder.addSlot(RecipeIngredientRole.INPUT, 18, 24)
                .setBackground(this.slotDrawable, -1, -1)
                .addIngredients(recipe.getIngredient())
                .addTooltipCallback((view, tooltip) ->
                        tooltip.add(Component.translatable("jei_tofucraft.tooltip.workstation.main").withStyle(ChatFormatting.GRAY)));

        builder.addSlot(RecipeIngredientRole.INPUT, 18, 44)
                .setBackground(this.slotDrawable, -1, -1)
                .addIngredients(recipe.getSubIngredient())
                .addTooltipCallback((view, tooltip) ->
                        tooltip.add(Component.translatable("jei_tofucraft.tooltip.workstation.sub").withStyle(ChatFormatting.GRAY)));

        builder.addSlot(RecipeIngredientRole.CATALYST, 50, 24)
                .setBackground(this.slotDrawable, -1, -1)
                .addItemStack(new ItemStack(TofuBlocks.TOFU_WORK_STATION.get()));

        builder.addSlot(RecipeIngredientRole.OUTPUT, 114, 24)
                .setBackground(this.slotDrawable, -1, -1)
                .addItemStack(recipe.getResult().copy());
    }

    @Override
    public void draw(TofuWorkStationRecipe recipe, IRecipeSlotsView recipeSlotsView, GuiGraphics guiGraphics, double mouseX, double mouseY) {
        this.staticArrow.draw(guiGraphics, 78, 24);
        this.animatedArrow.draw(guiGraphics, 78, 24);
        JeiUiHelper.drawCenteredTruncatedInBounds(guiGraphics, Component.translatable("jei_tofucraft.hint.workstation_select"), 38, WIDTH, 48, 0x555555);
    }

    @Override
    @SuppressWarnings("removal")
    public List<Component> getTooltipStrings(TofuWorkStationRecipe recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        if (JeiUiHelper.isHovering(mouseX, mouseY, 38, 45, WIDTH, HEIGHT)) {
            return List.of(Component.translatable("jei_tofucraft.hint.workstation_select"));
        }
        return List.of();
    }
}

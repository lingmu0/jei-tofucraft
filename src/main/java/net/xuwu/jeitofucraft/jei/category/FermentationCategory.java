package net.xuwu.jeitofucraft.jei.category;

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
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.xuwu.jeitofucraft.jei.JeiUiHelper;
import net.xuwu.jeitofucraft.jei.TofuCraftJeiAddonPlugin;
import net.xuwu.jeitofucraft.jei.recipe.FermentationRecipe;

import java.util.List;

public class FermentationCategory implements IRecipeCategory<FermentationRecipe> {
    public static final int WIDTH = 166;
    public static final int HEIGHT = 68;

    private final IDrawable background;
    private final IDrawable icon;
    private final IDrawable slotDrawable;
    private final IDrawable staticArrow;
    private final IDrawableAnimated animatedArrow;
    private final Component title;

    public FermentationCategory(IGuiHelper helper) {
        this.title = Component.translatable("jei_tofucraft.category.fermentation");
        this.background = helper.createBlankDrawable(WIDTH, HEIGHT);
        this.icon = helper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(TofuBlocks.BARREL_MISO.get()));
        this.slotDrawable = helper.getSlotDrawable();
        this.staticArrow = JeiUiHelper.createStaticArrow(helper);
        this.animatedArrow = JeiUiHelper.createAnimatedArrow(helper, 200);
    }

    @Override
    public RecipeType<FermentationRecipe> getRecipeType() {
        return TofuCraftJeiAddonPlugin.FERMENTATION_TYPE;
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
    public ResourceLocation getRegistryName(FermentationRecipe recipe) {
        return recipe.id();
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, FermentationRecipe recipe, IFocusGroup focuses) {
        if (recipe.needsWeight()) {
            builder.addSlot(RecipeIngredientRole.RENDER_ONLY, 18, 15)
                    .setBackground(this.slotDrawable, -1, -1)
                    .addIngredients(Ingredient.of(ItemTags.STONE_TOOL_MATERIALS))
                    .addTooltipCallback((view, tooltip) ->
                            tooltip.add(Component.translatable("jei_tofucraft.tooltip.fermentation_weight")
                                    .withStyle(ChatFormatting.GRAY)));

            builder.addSlot(RecipeIngredientRole.INPUT, 18, 33)
                    .setBackground(this.slotDrawable, -1, -1)
                    .addItemStack(recipe.sourceItem());
        } else {
            builder.addSlot(RecipeIngredientRole.INPUT, 18, 24)
                    .setBackground(this.slotDrawable, -1, -1)
                    .addItemStack(recipe.sourceItem());
        }

        if (recipe.actionItem() != null && !recipe.actionItem().isEmpty()) {
            RecipeIngredientRole role = recipe.actionIsInput()
                    ? RecipeIngredientRole.INPUT
                    : RecipeIngredientRole.RENDER_ONLY;
            builder.addSlot(role, 46, 24)
                    .setBackground(this.slotDrawable, -1, -1)
                    .addItemStack(recipe.actionItem())
                    .addTooltipCallback((view, tooltip) ->
                            tooltip.add(Component.translatable(recipe.actionTooltipKey())
                                    .withStyle(ChatFormatting.GRAY)));
        }

        int outX = 108;
        for (ItemStack output : recipe.outputs()) {
            builder.addSlot(RecipeIngredientRole.OUTPUT, outX, 24)
                    .setBackground(this.slotDrawable, -1, -1)
                    .addItemStack(output);
            outX += 20;
        }
    }

    @Override
    public void draw(FermentationRecipe recipe, IRecipeSlotsView recipeSlotsView, GuiGraphics guiGraphics, double mouseX, double mouseY) {
        JeiUiHelper.drawCenteredTruncated(guiGraphics, Component.translatable(recipe.titleKey()), WIDTH, 2, 0x333333);
        this.staticArrow.draw(guiGraphics, 74, 24);
        this.animatedArrow.draw(guiGraphics, 74, 24);
        JeiUiHelper.drawCenteredTruncated(guiGraphics, Component.translatable(recipe.hintKey()), WIDTH, 55, 0x555555);
    }

    @Override
    @SuppressWarnings("removal")
    public List<Component> getTooltipStrings(FermentationRecipe recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        if (JeiUiHelper.isHovering(mouseX, mouseY, 0, 0, WIDTH, 13)) {
            return List.of(Component.translatable(recipe.titleKey()));
        }
        if (JeiUiHelper.isHovering(mouseX, mouseY, 0, 52, WIDTH, HEIGHT)) {
            if (recipe.needsWeight()) {
                return List.of(
                        Component.translatable(recipe.hintKey()),
                        Component.translatable(recipe.actionTooltipKey()).withStyle(ChatFormatting.GRAY),
                        Component.translatable("jei_tofucraft.tooltip.fermentation_weight").withStyle(ChatFormatting.GRAY)
                );
            }
            return List.of(
                    Component.translatable(recipe.hintKey()),
                    Component.translatable(recipe.actionTooltipKey()).withStyle(ChatFormatting.GRAY)
            );
        }
        return List.of();
    }
}

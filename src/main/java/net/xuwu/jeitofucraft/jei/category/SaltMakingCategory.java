package net.xuwu.jeitofucraft.jei.category;

import baguchan.tofucraft.registry.TofuBlocks;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.forge.ForgeTypes;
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
import net.xuwu.jeitofucraft.jei.recipe.SaltMakingRecipe;

import java.util.List;

public class SaltMakingCategory implements IRecipeCategory<SaltMakingRecipe> {
    public static final int WIDTH = 166;
    public static final int HEIGHT = 64;

    private final IDrawable background;
    private final IDrawable icon;
    private final IDrawable slotDrawable;
    private final IDrawable staticArrow;
    private final IDrawableAnimated animatedArrow;
    private final Component title;

    public SaltMakingCategory(IGuiHelper helper) {
        this.title = Component.translatable("jei_tofucraft.category.salt_making");
        this.background = helper.createBlankDrawable(WIDTH, HEIGHT);
        this.icon = helper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(TofuBlocks.SALT_FURNACE.get()));
        this.slotDrawable = helper.getSlotDrawable();
        this.staticArrow = JeiUiHelper.createStaticArrow(helper);
        this.animatedArrow = JeiUiHelper.createAnimatedArrow(helper, 160);
    }

    @Override
    public RecipeType<SaltMakingRecipe> getRecipeType() {
        return TofuCraftJeiAddonPlugin.SALT_MAKING_TYPE;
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
    public ResourceLocation getRegistryName(SaltMakingRecipe recipe) {
        return recipe.id();
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, SaltMakingRecipe recipe, IFocusGroup focuses) {
        int inputX = 10;
        if (!recipe.fluidInput().isEmpty()) {
            builder.addSlot(RecipeIngredientRole.INPUT, inputX, 20)
                    .setBackground(this.slotDrawable, -1, -1)
                    .setFluidRenderer(Math.max(1000, recipe.fluidInput().getAmount()), false, 16, 16)
                    .addIngredients(ForgeTypes.FLUID_STACK, List.of(recipe.fluidInput()));
            inputX += 20;
        }
        for (ItemStack input : recipe.itemInputs()) {
            builder.addSlot(RecipeIngredientRole.INPUT, inputX, 20)
                    .setBackground(this.slotDrawable, -1, -1)
                    .addItemStack(input);
            inputX += 20;
        }

        builder.addSlot(RecipeIngredientRole.CATALYST, 56, 20)
                .setBackground(this.slotDrawable, -1, -1)
                .addItemStack(recipe.machine())
                .addTooltipCallback((view, tooltip) ->
                        tooltip.add(Component.translatable(recipe.tooltipKey()).withStyle(ChatFormatting.GRAY)));

        int outputX = 112;
        for (ItemStack output : recipe.itemOutputs()) {
            builder.addSlot(RecipeIngredientRole.OUTPUT, outputX, 20)
                    .setBackground(this.slotDrawable, -1, -1)
                    .addItemStack(output);
            outputX += 20;
        }
        if (!recipe.fluidOutput().isEmpty()) {
            builder.addSlot(RecipeIngredientRole.OUTPUT, outputX, 20)
                    .setBackground(this.slotDrawable, -1, -1)
                    .setFluidRenderer(Math.max(1000, recipe.fluidOutput().getAmount()), false, 16, 16)
                    .addIngredients(ForgeTypes.FLUID_STACK, List.of(recipe.fluidOutput()));
        }
    }

    @Override
    public void draw(SaltMakingRecipe recipe, IRecipeSlotsView recipeSlotsView, GuiGraphics guiGraphics, double mouseX, double mouseY) {
        JeiUiHelper.drawCenteredTruncated(guiGraphics, Component.translatable(recipe.titleKey()), WIDTH, 3, 0x333333);
        this.staticArrow.draw(guiGraphics, 80, 20);
        this.animatedArrow.draw(guiGraphics, 80, 20);
        JeiUiHelper.drawCenteredTruncated(guiGraphics, Component.translatable(recipe.hintKey()), WIDTH, 48, 0x555555);
    }

    @Override
    @SuppressWarnings("removal")
    public List<Component> getTooltipStrings(SaltMakingRecipe recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        if (JeiUiHelper.isHovering(mouseX, mouseY, 0, 0, WIDTH, 16)) {
            return List.of(Component.translatable(recipe.titleKey()));
        }
        if (JeiUiHelper.isHovering(mouseX, mouseY, 0, 44, WIDTH, HEIGHT)) {
            return List.of(
                    Component.translatable(recipe.hintKey()),
                    Component.translatable(recipe.tooltipKey()).withStyle(ChatFormatting.GRAY)
            );
        }
        return List.of();
    }
}

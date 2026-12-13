package net.xuwu.jeitofucraft.jei.category;

import baguchan.tofucraft.registry.TofuBlocks;
import baguchan.tofucraft.registry.TofuItems;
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
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.xuwu.jeitofucraft.jei.JeiUiHelper;
import net.xuwu.jeitofucraft.jei.TofuCraftJeiAddonPlugin;
import net.xuwu.jeitofucraft.jei.recipe.TofuBreakingRecipe;

import java.util.List;

public class TofuBreakingCategory implements IRecipeCategory<TofuBreakingRecipe> {
    public static final int WIDTH = 156;
    public static final int HEIGHT = 52;

    private final IDrawable background;
    private final IDrawable icon;
    private final IDrawable slotDrawable;
    private final IDrawable staticArrow;
    private final IDrawableAnimated animatedArrow;
    private final Component title;

    public TofuBreakingCategory(IGuiHelper helper) {
        this.title = Component.translatable("jei_tofucraft.category.tofu_breaking");
        this.background = helper.createBlankDrawable(WIDTH, HEIGHT);
        this.icon = helper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(TofuBlocks.ISHITOFU.get()));
        this.slotDrawable = helper.getSlotDrawable();
        this.staticArrow = JeiUiHelper.createStaticArrow(helper);
        this.animatedArrow = JeiUiHelper.createAnimatedArrow(helper, 100);
    }

    @Override
    public RecipeType<TofuBreakingRecipe> getRecipeType() {
        return TofuCraftJeiAddonPlugin.TOFU_BREAKING_TYPE;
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
    public ResourceLocation getRegistryName(TofuBreakingRecipe recipe) {
        return recipe.id();
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, TofuBreakingRecipe recipe, IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.INPUT, 18, 12)
                .setBackground(this.slotDrawable, -1, -1)
                .addItemStack(recipe.tofuBlock());

        if (recipe.requiresPickaxe()) {
            builder.addSlot(RecipeIngredientRole.RENDER_ONLY, 44, 12)
                    .setBackground(this.slotDrawable, -1, -1)
                    .addIngredients(Ingredient.of(
                            Items.WOODEN_PICKAXE,
                            Items.STONE_PICKAXE,
                            Items.IRON_PICKAXE,
                            TofuItems.TOFU_SOLID_PICKAXE.get(),
                            TofuItems.TOFU_METAL_PICKAXE.get()
                    ))
                    .addTooltipCallback((view, tooltip) ->
                            tooltip.add(Component.translatable("jei_tofucraft.tooltip.breaking_pickaxe")
                                    .withStyle(ChatFormatting.GRAY)));
        } else {
            builder.addSlot(RecipeIngredientRole.RENDER_ONLY, 44, 12)
                    .setBackground(this.slotDrawable, -1, -1)
                    .addIngredients(Ingredient.of(
                            Items.WOODEN_SHOVEL,
                            Items.IRON_SHOVEL,
                            TofuItems.TOFU_SOLID_SHOVEL.get()
                    ))
                    .addTooltipCallback((view, tooltip) ->
                            tooltip.add(Component.translatable("jei_tofucraft.tooltip.breaking_any")
                                    .withStyle(ChatFormatting.GRAY)));
        }

        builder.addSlot(RecipeIngredientRole.OUTPUT, 114, 12)
                .setBackground(this.slotDrawable, -1, -1)
                .addItemStack(recipe.tofuItem());
    }

    @Override
    public void draw(TofuBreakingRecipe recipe, IRecipeSlotsView recipeSlotsView, GuiGraphics guiGraphics, double mouseX, double mouseY) {
        this.staticArrow.draw(guiGraphics, 74, 12);
        this.animatedArrow.draw(guiGraphics, 74, 12);
        String key = recipe.requiresPickaxe()
                ? "jei_tofucraft.hint.breaking_pickaxe"
                : "jei_tofucraft.hint.breaking_soft";
        JeiUiHelper.drawCenteredTruncated(guiGraphics, Component.translatable(key), WIDTH, 36, 0x555555);
    }

    @Override
    @SuppressWarnings("removal")
    public List<Component> getTooltipStrings(TofuBreakingRecipe recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        if (JeiUiHelper.isHovering(mouseX, mouseY, 0, 33, WIDTH, HEIGHT)) {
            String hintKey = recipe.requiresPickaxe()
                    ? "jei_tofucraft.hint.breaking_pickaxe"
                    : "jei_tofucraft.hint.breaking_soft";
            String detailKey = recipe.requiresPickaxe()
                    ? "jei_tofucraft.tooltip.breaking_pickaxe"
                    : "jei_tofucraft.tooltip.breaking_any";
            return List.of(
                    Component.translatable(hintKey),
                    Component.translatable(detailKey).withStyle(ChatFormatting.GRAY)
            );
        }
        return List.of();
    }
}

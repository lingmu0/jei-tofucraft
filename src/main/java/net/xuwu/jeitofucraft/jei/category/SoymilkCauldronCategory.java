package net.xuwu.jeitofucraft.jei.category;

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
import net.xuwu.jeitofucraft.jei.JeiUiHelper;
import net.xuwu.jeitofucraft.jei.TofuCraftJeiAddonPlugin;
import net.xuwu.jeitofucraft.jei.recipe.SoymilkCauldronRecipe;

import java.util.List;

public class SoymilkCauldronCategory implements IRecipeCategory<SoymilkCauldronRecipe> {
    public static final int WIDTH = 158;
    public static final int HEIGHT = 56;

    private final IDrawable background;
    private final IDrawable icon;
    private final IDrawable slotDrawable;
    private final IDrawable staticArrow;
    private final IDrawableAnimated animatedArrow;
    private final Component title;

    public SoymilkCauldronCategory(IGuiHelper helper) {
        this.title = Component.translatable("jei_tofucraft.category.soymilk_cauldron");
        this.background = helper.createBlankDrawable(WIDTH, HEIGHT);
        this.icon = helper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(Items.CAULDRON));
        this.slotDrawable = helper.getSlotDrawable();
        this.staticArrow = JeiUiHelper.createStaticArrow(helper);
        this.animatedArrow = JeiUiHelper.createAnimatedArrow(helper, 200);
    }

    @Override
    public RecipeType<SoymilkCauldronRecipe> getRecipeType() {
        return TofuCraftJeiAddonPlugin.SOYMILK_CAULDRON_TYPE;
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
    public ResourceLocation getRegistryName(SoymilkCauldronRecipe recipe) {
        return recipe.id();
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, SoymilkCauldronRecipe recipe, IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.INPUT, 12, 14)
                .setBackground(this.slotDrawable, -1, -1)
                .addItemStack(recipe.soymilkBucket());

        builder.addSlot(RecipeIngredientRole.CATALYST, 42, 14)
                .setBackground(this.slotDrawable, -1, -1)
                .addItemStack(new ItemStack(Items.CAULDRON))
                .addTooltipCallback((view, tooltip) ->
                        tooltip.add(Component.translatable("jei_tofucraft.tooltip.cauldron_pour")
                                .withStyle(ChatFormatting.GRAY)));

        builder.addSlot(RecipeIngredientRole.OUTPUT, 102, 14)
                .setBackground(this.slotDrawable, -1, -1)
                .addItemStack(recipe.cheeseOutput());

        builder.addSlot(RecipeIngredientRole.OUTPUT, 124, 14)
                .setBackground(this.slotDrawable, -1, -1)
                .addItemStack(new ItemStack(Items.BUCKET))
                .addTooltipCallback((view, tooltip) ->
                        tooltip.add(Component.translatable("jei_tofucraft.tooltip.return_bucket")
                                .withStyle(ChatFormatting.GRAY)));
    }

    @Override
    public void draw(SoymilkCauldronRecipe recipe, IRecipeSlotsView recipeSlotsView, GuiGraphics guiGraphics, double mouseX, double mouseY) {
        JeiUiHelper.drawCentered(guiGraphics, Component.literal("+"), 35, 18, 0x555555);
        this.staticArrow.draw(guiGraphics, 68, 14);
        this.animatedArrow.draw(guiGraphics, 68, 14);
        JeiUiHelper.drawCenteredTruncated(guiGraphics, Component.translatable("jei_tofucraft.hint.soymilk_cauldron"), WIDTH, 40, 0x555555);
    }

    @Override
    @SuppressWarnings("removal")
    public List<Component> getTooltipStrings(SoymilkCauldronRecipe recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        if (JeiUiHelper.isHovering(mouseX, mouseY, 0, 36, WIDTH, HEIGHT)) {
            return List.of(
                    Component.translatable("jei_tofucraft.hint.soymilk_cauldron"),
                    Component.translatable("jei_tofucraft.tooltip.cauldron_pour").withStyle(ChatFormatting.GRAY)
            );
        }
        return List.of();
    }
}

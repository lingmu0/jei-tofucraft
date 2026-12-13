package net.xuwu.jeitofucraft.jei.category;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.drawable.IDrawableAnimated;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.category.IRecipeCategory;
import mezz.jei.api.recipe.types.IRecipeType;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;
import net.xuwu.jeitofucraft.jei.JeiUiHelper;
import net.xuwu.jeitofucraft.jei.TofuCraftJeiAddonPlugin;
import net.xuwu.jeitofucraft.jei.recipe.SoymilkCauldronRecipe;

public class SoymilkCauldronCategory implements IRecipeCategory<SoymilkCauldronRecipe> {
    public static final int WIDTH = 158;
    public static final int HEIGHT = 56;

    private final IDrawable icon;
    private final IDrawable slotDrawable;
    private final IDrawable staticArrow;
    private final IDrawableAnimated animatedArrow;
    private final Component title;

    public SoymilkCauldronCategory(IGuiHelper helper) {
        this.title = Component.translatable("jei_tofucraft.category.soymilk_cauldron");
        this.icon = helper.createDrawableItemLike(Items.CAULDRON);
        this.slotDrawable = helper.getSlotDrawable();
        this.staticArrow = JeiUiHelper.createStaticArrow(helper);
        this.animatedArrow = JeiUiHelper.createAnimatedArrow(helper, 200);
    }

    @Override
    public IRecipeType<SoymilkCauldronRecipe> getRecipeType() {
        return TofuCraftJeiAddonPlugin.SOYMILK_CAULDRON_TYPE;
    }

    @Override
    public Component getTitle() {
        return this.title;
    }

    @Override
    public int getWidth() {
        return WIDTH;
    }

    @Override
    public int getHeight() {
        return HEIGHT;
    }

    @Override
    public IDrawable getIcon() {
        return this.icon;
    }

    @Override
    public Identifier getIdentifier(SoymilkCauldronRecipe recipe) {
        return recipe.id();
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, SoymilkCauldronRecipe recipe, IFocusGroup focuses) {
        builder.addSlot(RecipeIngredientRole.INPUT, 12, 14)
                .setBackground(this.slotDrawable, -1, -1)
                .add(recipe.soymilkBucket());

        builder.addSlot(RecipeIngredientRole.CRAFTING_STATION, 42, 14)
                .setBackground(this.slotDrawable, -1, -1)
                .add(Items.CAULDRON)
                .addRichTooltipCallback((view, tooltip) ->
                        tooltip.add(Component.translatable("jei_tofucraft.tooltip.cauldron_pour")
                                .withStyle(ChatFormatting.GRAY)));

        builder.addSlot(RecipeIngredientRole.OUTPUT, 102, 14)
                .setBackground(this.slotDrawable, -1, -1)
                .add(recipe.cheeseOutput());

        builder.addSlot(RecipeIngredientRole.OUTPUT, 124, 14)
                .setBackground(this.slotDrawable, -1, -1)
                .add(Items.BUCKET)
                .addRichTooltipCallback((view, tooltip) ->
                        tooltip.add(Component.translatable("jei_tofucraft.tooltip.return_bucket")
                                .withStyle(ChatFormatting.GRAY)));
    }

    @Override
    public void draw(SoymilkCauldronRecipe recipe, IRecipeSlotsView recipeSlotsView, GuiGraphicsExtractor guiGraphics, double mouseX, double mouseY) {
        JeiUiHelper.drawCentered(guiGraphics, Component.literal("+"), 35, 18, 0xFF555555);
        this.staticArrow.draw(guiGraphics, 68, 14);
        this.animatedArrow.draw(guiGraphics, 68, 14);
        JeiUiHelper.drawCenteredTruncated(guiGraphics, Component.translatable("jei_tofucraft.hint.soymilk_cauldron"), WIDTH, 40, 0xFF555555);
    }

    @Override
    public void getTooltip(ITooltipBuilder tooltip, SoymilkCauldronRecipe recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        if (JeiUiHelper.isHovering(mouseX, mouseY, 0, 36, WIDTH, HEIGHT)) {
            tooltip.add(Component.translatable("jei_tofucraft.hint.soymilk_cauldron"));
            tooltip.add(Component.translatable("jei_tofucraft.tooltip.cauldron_pour").withStyle(ChatFormatting.GRAY));
        }
    }
}

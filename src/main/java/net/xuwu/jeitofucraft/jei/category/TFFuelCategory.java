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
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.xuwu.jeitofucraft.jei.JeiUiHelper;
import net.xuwu.jeitofucraft.jei.TofuCraftJeiAddonPlugin;
import net.xuwu.jeitofucraft.jei.recipe.TFFuelRecipe;

import java.util.List;

public class TFFuelCategory implements IRecipeCategory<TFFuelRecipe> {
    public static final int WIDTH = 152;
    public static final int HEIGHT = 40;

    private final IDrawable background;
    private final IDrawable icon;
    private final IDrawable slotDrawable;
    private final IDrawable staticArrow;
    private final IDrawableAnimated animatedArrow;
    private final Component title;

    public TFFuelCategory(IGuiHelper helper) {
        this.title = Component.translatable("jei_tofucraft.category.tf_fuel");
        this.background = helper.createBlankDrawable(WIDTH, HEIGHT);
        this.icon = helper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(TofuBlocks.TF_STORAGE.get()));
        this.slotDrawable = helper.getSlotDrawable();
        this.staticArrow = JeiUiHelper.createStaticArrow(helper);
        this.animatedArrow = JeiUiHelper.createAnimatedArrow(helper, 80);
    }

    @Override
    public RecipeType<TFFuelRecipe> getRecipeType() {
        return TofuCraftJeiAddonPlugin.TF_FUEL_TYPE;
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
    public ResourceLocation getRegistryName(TFFuelRecipe recipe) {
        return recipe.id();
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, TFFuelRecipe recipe, IFocusGroup focuses) {
        var slot = builder.addSlot(RecipeIngredientRole.INPUT, 14, 12)
                .setBackground(this.slotDrawable, -1, -1);
        if (recipe.fluidFuel() != null && !recipe.fluidFuel().isEmpty()) {
            slot.setFluidRenderer(Math.max(1000, recipe.fluidFuel().getAmount()), false, 16, 16)
                    .addIngredients(ForgeTypes.FLUID_STACK, List.of(recipe.fluidFuel()));
        } else if (recipe.itemFuel() != null && !recipe.itemFuel().isEmpty()) {
            slot.addItemStack(recipe.itemFuel());
        }
    }

    @Override
    public void draw(TFFuelRecipe recipe, IRecipeSlotsView recipeSlotsView, GuiGraphics guiGraphics, double mouseX, double mouseY) {
        this.staticArrow.draw(guiGraphics, 40, 12);
        this.animatedArrow.draw(guiGraphics, 40, 12);

        Font font = Minecraft.getInstance().font;
        Component energyText = Component.translatable("jei_tofucraft.hint.tf_gain", recipe.tfAmount());
        guiGraphics.drawString(font, energyText, 72, 10, 0x26638A, false);

        Component unitText = recipe.fluidFuel() != null
                ? Component.translatable("jei_tofucraft.hint.tf_per_mb", recipe.fluidFuel().getAmount())
                : Component.translatable("jei_tofucraft.hint.tf_per_item");
        guiGraphics.drawString(font, unitText, 72, 23, 0x555555, false);
    }
}

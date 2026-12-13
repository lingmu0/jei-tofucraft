package net.xuwu.jeitofucraft.jei.category;

import baguchan.tofucraft.registry.TofuItems;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import mezz.jei.api.gui.builder.ITooltipBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.drawable.IDrawableAnimated;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.neoforge.NeoForgeTypes;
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
import net.xuwu.jeitofucraft.jei.recipe.WorldInteractionRecipe;

public class WorldInteractionCategory implements IRecipeCategory<WorldInteractionRecipe> {
    public static final int WIDTH = 172;
    public static final int HEIGHT = 70;

    private final IDrawable icon;
    private final IDrawable slotDrawable;
    private final IDrawable staticArrow;
    private final IDrawableAnimated animatedArrow;
    private final Component title;

    public WorldInteractionCategory(IGuiHelper helper) {
        this.title = Component.translatable("jei_tofucraft.category.world_interaction");
        this.icon = helper.createDrawableIngredient(VanillaTypes.ITEM_STACK, new ItemStack(TofuItems.YUBA.get()));
        this.slotDrawable = helper.getSlotDrawable();
        this.staticArrow = JeiUiHelper.createStaticArrow(helper);
        this.animatedArrow = JeiUiHelper.createAnimatedArrow(helper, 160);
    }

    @Override
    public RecipeType<WorldInteractionRecipe> getRecipeType() {
        return TofuCraftJeiAddonPlugin.WORLD_INTERACTION_TYPE;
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
    public ResourceLocation getRegistryName(WorldInteractionRecipe recipe) {
        return recipe.id();
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, WorldInteractionRecipe recipe, IFocusGroup focuses) {
        int leftCount = recipe.leftSlots().size();
        int startX = leftCount == 1 ? 30 : (leftCount == 2 ? 18 : 8);
        for (int i = 0; i < leftCount; i++) {
            WorldInteractionRecipe.SlotEntry entry = recipe.leftSlots().get(i);
            IRecipeSlotBuilder slot = builder.addSlot(entry.role(), startX + i * 20, 18)
                    .setBackground(this.slotDrawable, -1, -1);
            if (entry.fluids() != null && !entry.fluids().isEmpty()) {
                slot.setFluidRenderer(1000, false, 16, 16)
                        .addIngredients(NeoForgeTypes.FLUID_STACK, entry.fluids());
            } else if (entry.items() != null) {
                slot.addIngredients(entry.items());
            }
            if (entry.tooltipKey() != null) {
                String key = entry.tooltipKey();
                slot.addRichTooltipCallback((view, tooltip) ->
                        tooltip.add(Component.translatable(key).withStyle(ChatFormatting.GRAY)));
            }
        }

        int outCount = recipe.outputs().size();
        int outStartX = outCount == 1 ? 118 : 110;
        for (int i = 0; i < outCount; i++) {
            builder.addSlot(RecipeIngredientRole.OUTPUT, outStartX + i * 20, 18)
                    .setBackground(this.slotDrawable, -1, -1)
                    .addItemStack(recipe.outputs().get(i));
        }
    }

    @Override
    public void draw(WorldInteractionRecipe recipe, IRecipeSlotsView recipeSlotsView, GuiGraphics guiGraphics, double mouseX, double mouseY) {
        JeiUiHelper.drawCenteredTruncated(guiGraphics, Component.translatable(recipe.titleKey()), WIDTH, 3, 0x333333);
        this.staticArrow.draw(guiGraphics, 76, 18);
        this.animatedArrow.draw(guiGraphics, 76, 18);
        JeiUiHelper.drawCenteredTruncated(guiGraphics, Component.translatable(recipe.line1Key()), WIDTH, 43, 0x555555);
        if (recipe.line2Key() != null) {
            JeiUiHelper.drawCenteredTruncated(guiGraphics, Component.translatable(recipe.line2Key()), WIDTH, 55, 0x666666);
        }
    }

    @Override
    public void getTooltip(ITooltipBuilder tooltip, WorldInteractionRecipe recipe, IRecipeSlotsView recipeSlotsView, double mouseX, double mouseY) {
        if (JeiUiHelper.isHovering(mouseX, mouseY, 0, 0, WIDTH, 15)) {
            tooltip.add(Component.translatable(recipe.titleKey()));
        } else if (JeiUiHelper.isHovering(mouseX, mouseY, 0, 40, WIDTH, HEIGHT)) {
            tooltip.add(Component.translatable(recipe.titleKey()).withStyle(ChatFormatting.YELLOW));
            tooltip.add(Component.translatable(recipe.line1Key()));
            if (recipe.line2Key() != null) {
                tooltip.add(Component.translatable(recipe.line2Key()).withStyle(ChatFormatting.GRAY));
            }
        }
    }
}

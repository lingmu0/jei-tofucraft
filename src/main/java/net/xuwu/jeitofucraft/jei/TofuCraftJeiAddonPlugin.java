package net.xuwu.jeitofucraft.jei;

import baguchi.tofucraft.compat.jei.JEIPlugin;
import baguchi.tofucraft.registry.TofuBlocks;
import baguchi.tofucraft.registry.TofuFluids;
import baguchi.tofucraft.registry.TofuItems;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.types.IRecipeType;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidStackTemplate;
import net.xuwu.jeitofucraft.JeiTofuCraftMod;
import net.xuwu.jeitofucraft.jei.category.FermentationCategory;
import net.xuwu.jeitofucraft.jei.category.SaltMakingCategory;
import net.xuwu.jeitofucraft.jei.category.SoymilkCauldronCategory;
import net.xuwu.jeitofucraft.jei.category.TFFuelCategory;
import net.xuwu.jeitofucraft.jei.category.TofuBreakingCategory;
import net.xuwu.jeitofucraft.jei.category.WorldInteractionCategory;
import net.xuwu.jeitofucraft.jei.recipe.FermentationRecipe;
import net.xuwu.jeitofucraft.jei.recipe.SaltMakingRecipe;
import net.xuwu.jeitofucraft.jei.recipe.SoymilkCauldronRecipe;
import net.xuwu.jeitofucraft.jei.recipe.TFFuelRecipe;
import net.xuwu.jeitofucraft.jei.recipe.TofuBreakingRecipe;
import net.xuwu.jeitofucraft.jei.recipe.WorldInteractionRecipe;
import net.xuwu.jeitofucraft.jei.recipe.WorldInteractionRecipe.SlotEntry;
import net.xuwu.jeitofucraft.mixin.TofuEnergyMapAccessor;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

@JeiPlugin
public class TofuCraftJeiAddonPlugin implements IModPlugin {
    public static final Identifier PLUGIN_UID = JeiUiHelper.id("jei_plugin");

    public static final IRecipeType<SaltMakingRecipe> SALT_MAKING_TYPE =
            IRecipeType.create(JeiTofuCraftMod.MOD_ID, "salt_making", SaltMakingRecipe.class);
    public static final IRecipeType<FermentationRecipe> FERMENTATION_TYPE =
            IRecipeType.create(JeiTofuCraftMod.MOD_ID, "fermentation", FermentationRecipe.class);
    public static final IRecipeType<SoymilkCauldronRecipe> SOYMILK_CAULDRON_TYPE =
            IRecipeType.create(JeiTofuCraftMod.MOD_ID, "soymilk_cauldron", SoymilkCauldronRecipe.class);
    public static final IRecipeType<TofuBreakingRecipe> TOFU_BREAKING_TYPE =
            IRecipeType.create(JeiTofuCraftMod.MOD_ID, "tofu_breaking", TofuBreakingRecipe.class);
    public static final IRecipeType<WorldInteractionRecipe> WORLD_INTERACTION_TYPE =
            IRecipeType.create(JeiTofuCraftMod.MOD_ID, "world_interaction", WorldInteractionRecipe.class);
    public static final IRecipeType<TFFuelRecipe> TF_FUEL_TYPE =
            IRecipeType.create(JeiTofuCraftMod.MOD_ID, "tf_fuel", TFFuelRecipe.class);

    @Override
    public Identifier getPluginUid() {
        return PLUGIN_UID;
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        IGuiHelper guiHelper = registration.getJeiHelpers().getGuiHelper();
        registration.addRecipeCategories(
                new SaltMakingCategory(guiHelper),
                new FermentationCategory(guiHelper),
                new SoymilkCauldronCategory(guiHelper),
                new TofuBreakingCategory(guiHelper),
                new WorldInteractionCategory(guiHelper),
                new TFFuelCategory(guiHelper)
        );
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        registration.addRecipes(SALT_MAKING_TYPE, buildSaltMakingRecipes());
        registration.addRecipes(FERMENTATION_TYPE, buildFermentationRecipes());
        registration.addRecipes(SOYMILK_CAULDRON_TYPE, buildSoymilkCauldronRecipes());
        registration.addRecipes(TOFU_BREAKING_TYPE, buildTofuBreakingRecipes());
        registration.addRecipes(WORLD_INTERACTION_TYPE, buildWorldInteractionRecipes());
        registration.addRecipes(TF_FUEL_TYPE, buildTFFuelRecipes());
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        // Missing crafting stations on TofuCraftReload & vanilla categories
        registration.addCraftingStation(JEIPlugin.BITTERN_JEI_TYPE, new ItemStack(TofuItems.WARPED_BOTTLE.get()));
        registration.addCraftingStation(JEIPlugin.BITTERN_JEI_TYPE, new ItemStack(TofuItems.CRIMSON_BOTTLE.get()));
        registration.addCraftingStation(JEIPlugin.HARDEN_JEI_TYPE, new ItemStack(Items.POINTED_DRIPSTONE));
        registration.addCraftingStation(JEIPlugin.HARDEN_JEI_TYPE, new ItemStack(TofuBlocks.TF_SATURATOR.get()));
        registration.addCraftingStation(RecipeTypes.SMELTING, new ItemStack(TofuBlocks.TF_OVEN.get()));

        // Salt Making (Salt Furnace + Salt Pan)
        registration.addCraftingStation(SALT_MAKING_TYPE, new ItemStack(TofuBlocks.SALT_FURNACE.get()));
        registration.addCraftingStation(SALT_MAKING_TYPE, new ItemStack(TofuBlocks.SALTPAN.get()));

        // Fermentation (Barrels + Natto Beds)
        registration.addCraftingStation(FERMENTATION_TYPE, new ItemStack(TofuBlocks.BARREL_MISO.get()));
        registration.addCraftingStation(FERMENTATION_TYPE, new ItemStack(TofuBlocks.BARREL_MISOTOFU.get()));
        registration.addCraftingStation(FERMENTATION_TYPE, new ItemStack(TofuBlocks.BARREL_ADV_TOFUGEM.get()));
        registration.addCraftingStation(FERMENTATION_TYPE, new ItemStack(TofuBlocks.BARREL_GLOWTOFU.get()));
        registration.addCraftingStation(FERMENTATION_TYPE, new ItemStack(TofuBlocks.NATTOBED.get()));
        registration.addCraftingStation(FERMENTATION_TYPE, new ItemStack(TofuBlocks.NETHER_NATTOBED.get()));

        // Soymilk Cauldron
        registration.addCraftingStation(SOYMILK_CAULDRON_TYPE, new ItemStack(Items.CAULDRON));

        // World Interaction catalysts
        registration.addCraftingStation(WORLD_INTERACTION_TYPE, new ItemStack(TofuBlocks.SPROUTSJAR.get()));
        registration.addCraftingStation(WORLD_INTERACTION_TYPE, new ItemStack(TofuItems.FILTERCLOTH.get()));

        // TF Fuel
        registration.addCraftingStation(TF_FUEL_TYPE, new ItemStack(TofuBlocks.TF_STORAGE.get()));
    }

    private static List<SaltMakingRecipe> buildSaltMakingRecipes() {
        ItemStack furnace = new ItemStack(TofuBlocks.SALT_FURNACE.get());
        ItemStack saltPan = new ItemStack(TofuBlocks.SALTPAN.get());
        return List.of(
                new SaltMakingRecipe(
                        JeiUiHelper.id("salt_furnace_boil"),
                        List.of(),
                        new FluidStack(Fluids.WATER, 200),
                        furnace,
                        List.of(new ItemStack(TofuItems.SALT.get(), 2)),
                        new FluidStack(TofuFluids.BITTERN.get(), 200),
                        "jei_tofucraft.salt.furnace_boil.title",
                        "jei_tofucraft.salt.furnace_boil.hint",
                        "jei_tofucraft.salt.furnace_boil.tooltip"
                ),
                new SaltMakingRecipe(
                        JeiUiHelper.id("salt_furnace_bottle"),
                        List.of(new ItemStack(Items.GLASS_BOTTLE)),
                        new FluidStack(TofuFluids.BITTERN.get(), 200),
                        furnace,
                        List.of(new ItemStack(TofuItems.BITTERN_BOTTLE.get(), 1)),
                        FluidStack.EMPTY,
                        "jei_tofucraft.salt.furnace_bottle.title",
                        "jei_tofucraft.salt.furnace_bottle.hint",
                        "jei_tofucraft.salt.furnace_bottle.tooltip"
                ),
                new SaltMakingRecipe(
                        JeiUiHelper.id("salt_pan_evaporate"),
                        List.of(new ItemStack(Items.WATER_BUCKET), new ItemStack(Items.GLASS_BOTTLE)),
                        FluidStack.EMPTY,
                        saltPan,
                        List.of(new ItemStack(TofuItems.SALT.get(), 2), new ItemStack(TofuItems.BITTERN_BOTTLE.get(), 1)),
                        FluidStack.EMPTY,
                        "jei_tofucraft.salt.pan.title",
                        "jei_tofucraft.salt.pan.hint",
                        "jei_tofucraft.salt.pan.tooltip"
                )
        );
    }

    private static List<FermentationRecipe> buildFermentationRecipes() {
        ItemStack axeHint = new ItemStack(Items.IRON_AXE);
        ItemStack bottle = new ItemStack(Items.GLASS_BOTTLE);
        ItemStack clockHint = new ItemStack(Items.CLOCK);
        ItemStack vanillaBarrel = new ItemStack(Blocks.BARREL);

        return List.of(
                new FermentationRecipe(
                        JeiUiHelper.id("ferment_miso"),
                        new ItemStack(TofuBlocks.BARREL_MISO.get()),
                        axeHint,
                        false,
                        true,
                        List.of(new ItemStack(TofuItems.MISO.get(), 3), vanillaBarrel),
                        "jei_tofucraft.ferment.barrel_break.title",
                        "jei_tofucraft.ferment.miso.hint",
                        "jei_tofucraft.tooltip.fermentation_break"
                ),
                new FermentationRecipe(
                        JeiUiHelper.id("ferment_soysauce"),
                        new ItemStack(TofuBlocks.BARREL_MISO.get()),
                        bottle,
                        true,
                        true,
                        List.of(new ItemStack(TofuItems.BOTTLE_SOYSAUSE.get(), 1)),
                        "jei_tofucraft.ferment.soysauce.title",
                        "jei_tofucraft.ferment.soysauce.hint",
                        "jei_tofucraft.tooltip.fermentation_bottle"
                ),
                new FermentationRecipe(
                        JeiUiHelper.id("ferment_tofumiso"),
                        new ItemStack(TofuBlocks.BARREL_MISOTOFU.get()),
                        axeHint,
                        false,
                        true,
                        List.of(new ItemStack(TofuItems.TOFU_MISO.get(), 3), vanillaBarrel),
                        "jei_tofucraft.ferment.barrel_break.title",
                        "jei_tofucraft.ferment.tofumiso.hint",
                        "jei_tofucraft.tooltip.fermentation_break"
                ),
                new FermentationRecipe(
                        JeiUiHelper.id("ferment_adv_tofugem"),
                        new ItemStack(TofuBlocks.BARREL_ADV_TOFUGEM.get()),
                        axeHint,
                        false,
                        true,
                        List.of(new ItemStack(TofuItems.ADVANCE_TOFUGEM.get(), 3), vanillaBarrel),
                        "jei_tofucraft.ferment.barrel_break.title",
                        "jei_tofucraft.ferment.adv_tofugem.hint",
                        "jei_tofucraft.tooltip.fermentation_break"
                ),
                new FermentationRecipe(
                        JeiUiHelper.id("ferment_glowtofu"),
                        new ItemStack(TofuBlocks.BARREL_GLOWTOFU.get()),
                        axeHint,
                        false,
                        true,
                        List.of(new ItemStack(TofuItems.TOFU_GLOW.get(), 3), vanillaBarrel),
                        "jei_tofucraft.ferment.barrel_break.title",
                        "jei_tofucraft.ferment.glowtofu.hint",
                        "jei_tofucraft.tooltip.fermentation_break"
                ),
                new FermentationRecipe(
                        JeiUiHelper.id("ferment_natto"),
                        new ItemStack(TofuBlocks.NATTOBED.get()),
                        axeHint,
                        false,
                        false,
                        List.of(new ItemStack(TofuItems.NATTO.get(), 6)),
                        "jei_tofucraft.ferment.natto.title",
                        "jei_tofucraft.ferment.natto.hint",
                        "jei_tofucraft.tooltip.fermentation_break_noweight"
                ),
                new FermentationRecipe(
                        JeiUiHelper.id("ferment_nether_natto"),
                        new ItemStack(TofuBlocks.NETHER_NATTOBED.get()),
                        axeHint,
                        false,
                        false,
                        List.of(new ItemStack(TofuItems.NETHER_NATTO.get(), 6)),
                        "jei_tofucraft.ferment.natto.title",
                        "jei_tofucraft.ferment.nether_natto.hint",
                        "jei_tofucraft.tooltip.fermentation_break_noweight"
                ),
                new FermentationRecipe(
                        JeiUiHelper.id("ferment_kouji"),
                        new ItemStack(TofuItems.KOUJI_BASE.get()),
                        clockHint,
                        false,
                        false,
                        List.of(new ItemStack(TofuItems.KOUJI.get(), 1)),
                        "jei_tofucraft.ferment.kouji.title",
                        "jei_tofucraft.ferment.kouji.hint",
                        "jei_tofucraft.tooltip.fermentation_inventory"
                )
        );
    }

    private static List<SoymilkCauldronRecipe> buildSoymilkCauldronRecipes() {
        return List.of(
                new SoymilkCauldronRecipe(
                        JeiUiHelper.id("cauldron_soy_cheese"),
                        new ItemStack(TofuItems.SOYMILK_BUCKET.get()),
                        new ItemStack(TofuBlocks.SOY_CHEESE_BLOCK.get(), 1)
                ),
                new SoymilkCauldronRecipe(
                        JeiUiHelper.id("cauldron_soy_nether_cheese"),
                        new ItemStack(TofuItems.SOYMILK_NETHER_BUCKET.get()),
                        new ItemStack(TofuBlocks.SOY_NETHER_CHEESE_BLOCK.get(), 1)
                ),
                new SoymilkCauldronRecipe(
                        JeiUiHelper.id("cauldron_soy_soul_cheese"),
                        new ItemStack(TofuItems.SOYMILK_SOUL_BUCKET.get()),
                        new ItemStack(TofuBlocks.SOY_SOUL_CHEESE_BLOCK.get(), 1)
                )
        );
    }

    private static List<TofuBreakingRecipe> buildTofuBreakingRecipes() {
        return List.of(
                breaking("kinu", TofuBlocks.KINUTOFU.get(), TofuItems.TOFU_KINU.get(), false),
                breaking("momen", TofuBlocks.MOMENTOFU.get(), TofuItems.TOFU_MOMEN.get(), false),
                breaking("ishi", TofuBlocks.ISHITOFU.get(), TofuItems.TOFU_ISHI.get(), true),
                breaking("metal", TofuBlocks.METALTOFU.get(), TofuItems.TOFU_METAL.get(), true),
                breaking("diamond", TofuBlocks.DIAMONDTOFU.get(), TofuItems.TOFU_DIAMOND.get(), true),
                breaking("dried", TofuBlocks.DRIEDTOFU.get(), TofuItems.TOFU_DRIED.get(), false),
                breaking("hell", TofuBlocks.HELLTOFU.get(), TofuItems.TOFU_HELL.get(), false),
                breaking("soul", TofuBlocks.SOULTOFU.get(), TofuItems.TOFU_SOUL.get(), false),
                breaking("miso", TofuBlocks.MISOTOFU.get(), TofuItems.TOFU_MISO.get(), false),
                breaking("grilled", TofuBlocks.GRILLED_TOFU.get(), TofuItems.TOFU_GRILLED.get(), false),
                breaking("zunda", TofuBlocks.ZUNDATOFU.get(), TofuItems.TOFU_ZUNDA.get(), false),
                breaking("egg", TofuBlocks.EGGTOFU.get(), TofuItems.TOFU_EGG.get(), false),
                breaking("sesame", TofuBlocks.SESAMETOFU.get(), TofuItems.TOFU_SESAME.get(), false),
                breaking("glow", TofuBlocks.GLOW_TOFU.get(), TofuItems.TOFU_GLOW.get(), false),
                breaking("minced", TofuBlocks.MINCEDTOFU.get(), TofuItems.TOFU_MINCED.get(), false)
        );
    }

    private static TofuBreakingRecipe breaking(String name, Block block, Item item, boolean pickaxe) {
        return new TofuBreakingRecipe(
                JeiUiHelper.id("break_" + name),
                new ItemStack(block),
                new ItemStack(item, 4),
                pickaxe
        );
    }

    private static List<WorldInteractionRecipe> buildWorldInteractionRecipes() {
        List<FluidStack> allSoymilks = List.of(
                new FluidStack(TofuFluids.SOYMILK.get(), 1000),
                new FluidStack(TofuFluids.SOYMILK_HELL.get(), 1000),
                new FluidStack(TofuFluids.SOYMILK_SOUL.get(), 1000)
        );
        TagKey<Item> soybeanTag = ItemTags.create(Identifier.fromNamespaceAndPath("c", "crops/soybean"));

        return List.of(
                // 1. Freeze Momen Tofu -> Dried Tofu Block
                new WorldInteractionRecipe(
                        JeiUiHelper.id("world_dried_tofu"),
                        List.of(
                                SlotEntry.itemInput(TofuBlocks.MOMENTOFU.get(), null),
                                SlotEntry.renderOnly(Blocks.SNOW_BLOCK, "jei_tofucraft.tooltip.world_cold_biome")
                        ),
                        List.of(new ItemStack(TofuBlocks.DRIEDTOFU.get())),
                        "jei_tofucraft.world.dried_tofu.title",
                        "jei_tofucraft.world.dried_tofu.line1",
                        "jei_tofucraft.world.dried_tofu.line2"
                ),
                // 2. Magma + Soymilk + Wooden Rod -> Yuba
                new WorldInteractionRecipe(
                        JeiUiHelper.id("world_yuba"),
                        List.of(
                                SlotEntry.fluidInput(List.of(new FluidStack(TofuFluids.SOYMILK.get(), 1000)), "jei_tofucraft.tooltip.world_soymilk_source"),
                                SlotEntry.renderOnly(Blocks.MAGMA_BLOCK, "jei_tofucraft.tooltip.world_magma_below"),
                                SlotEntry.tagInput(Tags.Items.RODS_WOODEN, "jei_tofucraft.tooltip.world_stick_scoop")
                        ),
                        List.of(new ItemStack(TofuItems.YUBA.get())),
                        "jei_tofucraft.world.yuba.title",
                        "jei_tofucraft.world.yuba.line1",
                        "jei_tofucraft.world.yuba.line2"
                ),
                // 3. Sprouts Jar -> Sprouts
                new WorldInteractionRecipe(
                        JeiUiHelper.id("world_sprouts"),
                        List.of(
                                SlotEntry.itemInput(TofuItems.SEEDS_SOYBEANS.get(), null),
                                SlotEntry.itemInput(Items.WATER_BUCKET, null),
                                SlotEntry.itemCatalyst(TofuBlocks.SPROUTSJAR.get(), "jei_tofucraft.tooltip.world_sprouts_dark")
                        ),
                        List.of(new ItemStack(TofuItems.SPROUTS.get())),
                        "jei_tofucraft.world.sprouts.title",
                        "jei_tofucraft.world.sprouts.line1",
                        "jei_tofucraft.world.sprouts.line2"
                ),
                // 4. Lava + Soymilk -> Tofuslate
                new WorldInteractionRecipe(
                        JeiUiHelper.id("world_tofuslate"),
                        List.of(
                                SlotEntry.fluidInput(List.of(new FluidStack(Fluids.LAVA, 1000)), null),
                                SlotEntry.fluidInput(allSoymilks, null)
                        ),
                        List.of(new ItemStack(TofuBlocks.TOFUSLATE.get())),
                        "jei_tofucraft.world.tofuslate.title",
                        "jei_tofucraft.world.tofuslate.line1",
                        "jei_tofucraft.world.tofuslate.line2"
                ),
                // 5. Bittern Fluid + Soymilk -> Tofu Terrain
                new WorldInteractionRecipe(
                        JeiUiHelper.id("world_tofu_terrain"),
                        List.of(
                                SlotEntry.fluidInput(List.of(new FluidStack(TofuFluids.BITTERN.get(), 1000)), null),
                                SlotEntry.fluidInput(allSoymilks, null)
                        ),
                        List.of(new ItemStack(TofuBlocks.TOFU_TERRAIN.get())),
                        "jei_tofucraft.world.tofu_terrain.title",
                        "jei_tofucraft.world.tofu_terrain.line1",
                        "jei_tofucraft.world.tofu_terrain.line2"
                ),
                // 6. Doubanjiang Fluid + Soymilk -> Mabou Terrain (NEW in 26.1.2)
                new WorldInteractionRecipe(
                        JeiUiHelper.id("world_mabou_terrain"),
                        List.of(
                                SlotEntry.fluidInput(List.of(new FluidStack(TofuFluids.DOUBANJIANG.get(), 1000)), null),
                                SlotEntry.fluidInput(allSoymilks, null)
                        ),
                        List.of(new ItemStack(TofuBlocks.MABOU_TERRAIN.get())),
                        "jei_tofucraft.world.mabou_terrain.title",
                        "jei_tofucraft.world.mabou_terrain.line1",
                        "jei_tofucraft.world.mabou_terrain.line2"
                ),
                // 7. Lightning on Tofu Terrain -> Zunda Tofu Terrain
                new WorldInteractionRecipe(
                        JeiUiHelper.id("world_tofu_terrain_zunda"),
                        List.of(
                                SlotEntry.itemInput(TofuBlocks.TOFU_TERRAIN.get(), null),
                                SlotEntry.renderOnly(Blocks.LIGHTNING_ROD, "jei_tofucraft.tooltip.world_lightning")
                        ),
                        List.of(new ItemStack(TofuBlocks.TOFU_TERRAIN_ZUNDA.get())),
                        "jei_tofucraft.world.zunda_terrain.title",
                        "jei_tofucraft.world.zunda_terrain.line1",
                        "jei_tofucraft.world.zunda_terrain.line2"
                ),
                // 8. Glass Bottle right-click Shroomlight -> Shroom Bottle
                new WorldInteractionRecipe(
                        JeiUiHelper.id("world_shroom_bottle"),
                        List.of(
                                SlotEntry.itemInput(Blocks.SHROOMLIGHT, "jei_tofucraft.tooltip.world_shroom_consume"),
                                SlotEntry.itemInput(Items.GLASS_BOTTLE, null)
                        ),
                        List.of(new ItemStack(TofuItems.SHROOM_BOTTLE.get())),
                        "jei_tofucraft.world.shroom_bottle.title",
                        "jei_tofucraft.world.shroom_bottle.line1",
                        "jei_tofucraft.world.shroom_bottle.line2"
                ),
                // 9. Hidden crafting byproduct: Okara
                new WorldInteractionRecipe(
                        JeiUiHelper.id("world_okara"),
                        List.of(
                                SlotEntry.tagInput(soybeanTag, null),
                                SlotEntry.itemInput(Items.BUCKET, null),
                                SlotEntry.itemInput(TofuItems.FILTERCLOTH.get(), "jei_tofucraft.tooltip.world_okara_cloth")
                        ),
                        List.of(new ItemStack(TofuItems.OKARA.get()), new ItemStack(TofuItems.SOYMILK_BUCKET.get())),
                        "jei_tofucraft.world.okara.title",
                        "jei_tofucraft.world.okara.line1",
                        "jei_tofucraft.world.okara.line2"
                ),
                // 10. Unripe Soybean Crop (age 5-6) -> Edamame
                new WorldInteractionRecipe(
                        JeiUiHelper.id("world_edamame"),
                        List.of(
                                SlotEntry.itemInput(TofuItems.SEEDS_SOYBEANS.get(), null),
                                SlotEntry.renderOnly(Ingredient.of(Blocks.FARMLAND, TofuBlocks.TOFU_FARMLAND.get()), "jei_tofucraft.tooltip.world_edamame_stage")
                        ),
                        List.of(new ItemStack(TofuItems.EDAMAME.get())),
                        "jei_tofucraft.world.edamame.title",
                        "jei_tofucraft.world.edamame.line1",
                        "jei_tofucraft.world.edamame.line2"
                ),
                // 11. Blooming Pale Soybean Crop at night -> Glowing Pale Soybeans (NEW in 26.1.2)
                new WorldInteractionRecipe(
                        JeiUiHelper.id("world_pale_glow_soybean"),
                        List.of(
                                SlotEntry.itemInput(TofuItems.SEEDS_SOYBEANS_PALE.get(), null),
                                SlotEntry.renderOnly(Ingredient.of(Blocks.PALE_MOSS_BLOCK, Blocks.GRASS_BLOCK), "jei_tofucraft.tooltip.world_pale_glow")
                        ),
                        List.of(new ItemStack(TofuItems.SEEDS_SOYBEANS_PALE_GLOW.get())),
                        "jei_tofucraft.world.pale_glow.title",
                        "jei_tofucraft.world.pale_glow.line1",
                        "jei_tofucraft.world.pale_glow.line2"
                ),
                // 12. Water Bucket on Tofu Fish -> Bucket of Tofu Fish
                new WorldInteractionRecipe(
                        JeiUiHelper.id("world_tofufish_bucket"),
                        List.of(
                                SlotEntry.itemInput(Items.WATER_BUCKET, null),
                                SlotEntry.renderOnly(TofuItems.TOFUFISH_SPAWN_EGG.get(), "jei_tofucraft.tooltip.world_entity_tofufish")
                        ),
                        List.of(new ItemStack(TofuItems.TOFUFISH_BUCKET.get())),
                        "jei_tofucraft.world.tofufish_water.title",
                        "jei_tofucraft.world.tofufish_water.line1",
                        "jei_tofucraft.world.tofufish_water.line2"
                ),
                // 13. Soymilk Bucket on Tofu Fish -> Soymilk Bucket of Tofu Fish
                new WorldInteractionRecipe(
                        JeiUiHelper.id("world_tofufish_soymilk_bucket"),
                        List.of(
                                SlotEntry.itemInput(TofuItems.SOYMILK_BUCKET.get(), null),
                                SlotEntry.renderOnly(TofuItems.TOFUFISH_SPAWN_EGG.get(), "jei_tofucraft.tooltip.world_entity_tofufish")
                        ),
                        List.of(new ItemStack(TofuItems.TOFUFISH_SOYMILK_BUCKET.get())),
                        "jei_tofucraft.world.tofufish_soymilk.title",
                        "jei_tofucraft.world.tofufish_soymilk.line1",
                        "jei_tofucraft.world.tofufish_soymilk.line2"
                ),
                // 14. Soysauce Bucket on Tofu Fish -> Soysauce Bucket of Tofu Fish (NEW in 26.1.2)
                new WorldInteractionRecipe(
                        JeiUiHelper.id("world_tofufish_soysauce_bucket"),
                        List.of(
                                SlotEntry.itemInput(TofuItems.SOYSAUCE_BUCKET.get(), null),
                                SlotEntry.renderOnly(TofuItems.TOFUFISH_SPAWN_EGG.get(), "jei_tofucraft.tooltip.world_entity_tofufish")
                        ),
                        List.of(new ItemStack(TofuItems.TOFUFISH_SOYSAUCE_BUCKET.get())),
                        "jei_tofucraft.world.tofufish_soysauce.title",
                        "jei_tofucraft.world.tofufish_soysauce.line1",
                        "jei_tofucraft.world.tofufish_soysauce.line2"
                ),
                // 15. Bucket on Tofu Cow -> Soymilk Bucket
                new WorldInteractionRecipe(
                        JeiUiHelper.id("world_tofucow_soymilk"),
                        List.of(
                                SlotEntry.itemInput(Items.BUCKET, null),
                                SlotEntry.renderOnly(TofuItems.TOFU_COW_SPAWN_EGG.get(), "jei_tofucraft.tooltip.world_entity_tofucow")
                        ),
                        List.of(new ItemStack(TofuItems.SOYMILK_BUCKET.get())),
                        "jei_tofucraft.world.tofucow.title",
                        "jei_tofucraft.world.tofucow.line1",
                        "jei_tofucraft.world.tofucow.line2"
                ),
                // 16. Zunda Arrow / Lightning / Zunda Forest on Tofu Slime -> Zunda Tofu
                new WorldInteractionRecipe(
                        JeiUiHelper.id("world_tofuslime_zunda"),
                        List.of(
                                SlotEntry.renderOnly(TofuItems.TOFU_SLIME_SPAWN_EGG.get(), "jei_tofucraft.tooltip.world_entity_tofuslime"),
                                SlotEntry.itemInput(TofuItems.ZUNDA_ARROW.get(), "jei_tofucraft.tooltip.world_zunda_arrow")
                        ),
                        List.of(new ItemStack(TofuItems.TOFU_ZUNDA.get(), 2)),
                        "jei_tofucraft.world.tofuslime.title",
                        "jei_tofucraft.world.tofuslime.line1",
                        "jei_tofucraft.world.tofuslime.line2"
                ),
                // 17. Fishing in Soymilk (Tofu World) -> Raw Tofu Fish
                new WorldInteractionRecipe(
                        JeiUiHelper.id("world_tofu_fishing"),
                        List.of(
                                SlotEntry.itemCatalyst(Items.FISHING_ROD, "jei_tofucraft.tooltip.world_tofu_fishing"),
                                SlotEntry.fluidInput(List.of(new FluidStack(TofuFluids.SOYMILK.get(), 1000)), "jei_tofucraft.tooltip.world_tofu_fishing")
                        ),
                        List.of(new ItemStack(TofuItems.RAW_TOFU_FISH.get())),
                        "jei_tofucraft.world.tofu_fishing.title",
                        "jei_tofucraft.world.tofu_fishing.line1",
                        "jei_tofucraft.world.tofu_fishing.line2"
                )
        );
    }

    private static List<TFFuelRecipe> buildTFFuelRecipes() {
        List<TFFuelRecipe> result = new ArrayList<>();

        Map<ItemStackTemplate, Integer> itemMap = TofuEnergyMapAccessor.jeiTofucraft$getRecipes();
        if (itemMap != null) {
            itemMap.entrySet().stream()
                    .filter(e -> e.getKey() != null && e.getValue() != null && e.getValue() > 0)
                    .sorted(Comparator.comparingInt((Map.Entry<ItemStackTemplate, Integer> e) -> e.getValue()).reversed()
                            .thenComparing(e -> BuiltInRegistries.ITEM.getKey(e.getKey().item().value()).toString()))
                    .forEach(entry -> {
                        ItemStack stack = entry.getKey().create();
                        if (stack.isEmpty()) {
                            return;
                        }
                        Identifier itemKey = BuiltInRegistries.ITEM.getKey(stack.getItem());
                        String path = itemKey.getNamespace() + "_" + itemKey.getPath();
                        result.add(new TFFuelRecipe(
                                JeiUiHelper.id("tf_fuel_item_" + path),
                                stack,
                                null,
                                entry.getValue()
                        ));
                    });
        }

        Map<FluidStackTemplate, Integer> fluidMap = TofuEnergyMapAccessor.jeiTofucraft$getFluidRecipes();
        if (fluidMap != null) {
            fluidMap.entrySet().stream()
                    .filter(e -> e.getKey() != null && e.getValue() != null && e.getValue() > 0)
                    .sorted(Comparator.comparingInt((Map.Entry<FluidStackTemplate, Integer> e) -> e.getValue()).reversed()
                            .thenComparing(e -> BuiltInRegistries.FLUID.getKey(e.getKey().fluid().value()).toString()))
                    .forEach(entry -> {
                        Fluid fluid = entry.getKey().fluid().value();
                        Identifier fluidKey = BuiltInRegistries.FLUID.getKey(fluid);
                        String path = fluidKey.getNamespace() + "_" + fluidKey.getPath();
                        FluidStack consumed = new FluidStack(fluid, entry.getValue());
                        result.add(new TFFuelRecipe(
                                JeiUiHelper.id("tf_fuel_fluid_" + path),
                                null,
                                consumed,
                                entry.getValue()
                        ));
                    });
        }

        return result;
    }
}

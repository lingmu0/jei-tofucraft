package net.xuwu.jeitofucraft.jei;

import baguchan.tofucraft.compat.jei.JEIPlugin;
import baguchan.tofucraft.recipe.TofuWorkStationRecipe;
import baguchan.tofucraft.registry.TofuBlocks;
import baguchan.tofucraft.registry.TofuFluids;
import baguchan.tofucraft.registry.TofuItems;
import baguchan.tofucraft.registry.TofuRecipes;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.common.Tags;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.registries.ForgeRegistries;
import net.xuwu.jeitofucraft.JeiTofuCraftMod;
import net.xuwu.jeitofucraft.jei.category.FermentationCategory;
import net.xuwu.jeitofucraft.jei.category.SaltMakingCategory;
import net.xuwu.jeitofucraft.jei.category.SoymilkCauldronCategory;
import net.xuwu.jeitofucraft.jei.category.TFFuelCategory;
import net.xuwu.jeitofucraft.jei.category.TofuBreakingCategory;
import net.xuwu.jeitofucraft.jei.category.TofuWorkStationCategory;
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
    public static final ResourceLocation PLUGIN_UID = JeiUiHelper.id("jei_plugin");

    public static final RecipeType<TofuWorkStationRecipe> TOFU_WORK_STATION_TYPE =
            RecipeType.create(JeiTofuCraftMod.MOD_ID, "tofu_work_station", TofuWorkStationRecipe.class);
    public static final RecipeType<SaltMakingRecipe> SALT_MAKING_TYPE =
            RecipeType.create(JeiTofuCraftMod.MOD_ID, "salt_making", SaltMakingRecipe.class);
    public static final RecipeType<FermentationRecipe> FERMENTATION_TYPE =
            RecipeType.create(JeiTofuCraftMod.MOD_ID, "fermentation", FermentationRecipe.class);
    public static final RecipeType<SoymilkCauldronRecipe> SOYMILK_CAULDRON_TYPE =
            RecipeType.create(JeiTofuCraftMod.MOD_ID, "soymilk_cauldron", SoymilkCauldronRecipe.class);
    public static final RecipeType<TofuBreakingRecipe> TOFU_BREAKING_TYPE =
            RecipeType.create(JeiTofuCraftMod.MOD_ID, "tofu_breaking", TofuBreakingRecipe.class);
    public static final RecipeType<WorldInteractionRecipe> WORLD_INTERACTION_TYPE =
            RecipeType.create(JeiTofuCraftMod.MOD_ID, "world_interaction", WorldInteractionRecipe.class);
    public static final RecipeType<TFFuelRecipe> TF_FUEL_TYPE =
            RecipeType.create(JeiTofuCraftMod.MOD_ID, "tf_fuel", TFFuelRecipe.class);

    @Override
    public ResourceLocation getPluginUid() {
        return PLUGIN_UID;
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        IGuiHelper guiHelper = registration.getJeiHelpers().getGuiHelper();
        registration.addRecipeCategories(
                new TofuWorkStationCategory(guiHelper),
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
        Minecraft mc = Minecraft.getInstance();
        if (mc.level != null) {
            List<TofuWorkStationRecipe> workStationRecipes =
                    mc.level.getRecipeManager().getAllRecipesFor(TofuRecipes.RECIPETYPE_TOFU_WORK_STATION.get());
            registration.addRecipes(TOFU_WORK_STATION_TYPE, workStationRecipes);
        }

        registration.addRecipes(SALT_MAKING_TYPE, buildSaltMakingRecipes());
        registration.addRecipes(FERMENTATION_TYPE, buildFermentationRecipes());
        registration.addRecipes(SOYMILK_CAULDRON_TYPE, buildSoymilkCauldronRecipes());
        registration.addRecipes(TOFU_BREAKING_TYPE, buildTofuBreakingRecipes());
        registration.addRecipes(WORLD_INTERACTION_TYPE, buildWorldInteractionRecipes());
        registration.addRecipes(TF_FUEL_TYPE, buildTFFuelRecipes());
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        // Fix missing catalysts on TofuCraftReload's own Bittern & Harden categories
        registration.addRecipeCatalyst(new ItemStack(TofuItems.WARPED_BOTTLE.get()), JEIPlugin.BITTERN_JEI_TYPE);
        registration.addRecipeCatalyst(new ItemStack(TofuItems.CRIMSON_BOTTLE.get()), JEIPlugin.BITTERN_JEI_TYPE);
        registration.addRecipeCatalyst(new ItemStack(Items.POINTED_DRIPSTONE), JEIPlugin.HARDEN_JEI_TYPE);

        // Tofu Work Station
        registration.addRecipeCatalyst(new ItemStack(TofuBlocks.TOFU_WORK_STATION.get()), TOFU_WORK_STATION_TYPE);

        // Salt Making (Salt Furnace + Salt Pan)
        registration.addRecipeCatalyst(new ItemStack(TofuBlocks.SALT_FURNACE.get()), SALT_MAKING_TYPE);
        registration.addRecipeCatalyst(new ItemStack(TofuBlocks.SALTPAN.get()), SALT_MAKING_TYPE);

        // Fermentation (Barrels + Natto Beds)
        registration.addRecipeCatalyst(new ItemStack(TofuBlocks.BARREL_MISO.get()), FERMENTATION_TYPE);
        registration.addRecipeCatalyst(new ItemStack(TofuBlocks.BARREL_MISOTOFU.get()), FERMENTATION_TYPE);
        registration.addRecipeCatalyst(new ItemStack(TofuBlocks.BARREL_ADV_TOFUGEM.get()), FERMENTATION_TYPE);
        registration.addRecipeCatalyst(new ItemStack(TofuBlocks.NATTOBED.get()), FERMENTATION_TYPE);
        registration.addRecipeCatalyst(new ItemStack(TofuBlocks.NETHER_NATTOBED.get()), FERMENTATION_TYPE);

        // Soymilk Cauldron
        registration.addRecipeCatalyst(new ItemStack(Items.CAULDRON), SOYMILK_CAULDRON_TYPE);

        // World Interaction focused catalysts
        registration.addRecipeCatalyst(new ItemStack(TofuBlocks.SPROUTSJAR.get()), WORLD_INTERACTION_TYPE);
        registration.addRecipeCatalyst(new ItemStack(TofuItems.FILTERCLOTH.get()), WORLD_INTERACTION_TYPE);

        // TF Fuel
        registration.addRecipeCatalyst(new ItemStack(TofuBlocks.TF_STORAGE.get()), TF_FUEL_TYPE);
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
                        JeiUiHelper.id("salt_furnace_bucket"),
                        List.of(new ItemStack(Items.BUCKET)),
                        new FluidStack(TofuFluids.BITTERN.get(), 1000),
                        furnace,
                        List.of(new ItemStack(TofuItems.BUCKET_BITTERN.get(), 1)),
                        FluidStack.EMPTY,
                        "jei_tofucraft.salt.furnace_bucket.title",
                        "jei_tofucraft.salt.furnace_bucket.hint",
                        "jei_tofucraft.salt.furnace_bucket.tooltip"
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
                        List.of(new ItemStack(TofuItems.TOFUMISO.get(), 3), vanillaBarrel),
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
                        new ItemStack(TofuItems.BUCKET_SOYMILK.get()),
                        new ItemStack(TofuItems.SOY_CHEESE.get(), 4)
                ),
                new SoymilkCauldronRecipe(
                        JeiUiHelper.id("cauldron_soy_nether_cheese"),
                        new ItemStack(TofuItems.BUCKET_SOYMILK_NETHER.get()),
                        new ItemStack(TofuItems.SOY_NETHER_CHEESE.get(), 4)
                ),
                new SoymilkCauldronRecipe(
                        JeiUiHelper.id("cauldron_soy_soul_cheese"),
                        new ItemStack(TofuItems.BUCKET_SOYMILK_SOUL.get()),
                        new ItemStack(TofuItems.SOY_SOUL_CHEESE.get(), 4)
                )
        );
    }

    private static List<TofuBreakingRecipe> buildTofuBreakingRecipes() {
        return List.of(
                breaking("kinu", TofuBlocks.KINUTOFU.get(), TofuItems.TOFUKINU.get(), false),
                breaking("momen", TofuBlocks.MOMENTOFU.get(), TofuItems.TOFUMOMEN.get(), false),
                breaking("ishi", TofuBlocks.ISHITOFU.get(), TofuItems.TOFUISHI.get(), true),
                breaking("metal", TofuBlocks.METALTOFU.get(), TofuItems.TOFUMETAL.get(), true),
                breaking("diamond", TofuBlocks.DIAMONDTOFU.get(), TofuItems.TOFUDIAMOND.get(), true),
                breaking("dried", TofuBlocks.DRIEDTOFU.get(), TofuItems.TOFUDRIED.get(), false),
                breaking("hell", TofuBlocks.HELLTOFU.get(), TofuItems.TOFUHELL.get(), false),
                breaking("soul", TofuBlocks.SOULTOFU.get(), TofuItems.TOFUSOUL.get(), false),
                breaking("miso", TofuBlocks.MISOTOFU.get(), TofuItems.TOFUMISO.get(), false),
                breaking("grilled", TofuBlocks.GRILLEDTOFU.get(), TofuItems.TOFUGRILLED.get(), false),
                breaking("zunda", TofuBlocks.ZUNDATOFU.get(), TofuItems.TOFUZUNDA.get(), false),
                breaking("egg", TofuBlocks.EGGTOFU.get(), TofuItems.TOFUEGG.get(), false),
                breaking("sesame", TofuBlocks.SESAMETOFU.get(), TofuItems.TOFUSESAME.get(), false),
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
        Ingredient soybeanTag = Ingredient.of(ItemTags.create(new ResourceLocation("forge", "crops/soybean")));

        return List.of(
                // 1. Freeze Momen Tofu -> Dried Tofu Block
                new WorldInteractionRecipe(
                        JeiUiHelper.id("world_dried_tofu"),
                        List.of(
                                SlotEntry.itemInput(new ItemStack(TofuBlocks.MOMENTOFU.get()), null),
                                SlotEntry.renderOnly(new ItemStack(Blocks.SNOW_BLOCK), "jei_tofucraft.tooltip.world_cold_biome")
                        ),
                        List.of(new ItemStack(TofuBlocks.DRIEDTOFU.get())),
                        "jei_tofucraft.world.dried_tofu.title",
                        "jei_tofucraft.world.dried_tofu.line1",
                        "jei_tofucraft.world.dried_tofu.line2"
                ),
                // 2. Magma + Soymilk + Wooden Stick -> Yuba
                new WorldInteractionRecipe(
                        JeiUiHelper.id("world_yuba"),
                        List.of(
                                SlotEntry.fluidInput(List.of(new FluidStack(TofuFluids.SOYMILK.get(), 1000)), "jei_tofucraft.tooltip.world_soymilk_source"),
                                SlotEntry.renderOnly(new ItemStack(Blocks.MAGMA_BLOCK), "jei_tofucraft.tooltip.world_magma_below"),
                                SlotEntry.itemInput(Ingredient.of(Tags.Items.RODS_WOODEN), "jei_tofucraft.tooltip.world_stick_scoop")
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
                                SlotEntry.itemInput(new ItemStack(TofuItems.SEEDS_SOYBEANS.get()), null),
                                SlotEntry.itemInput(new ItemStack(Items.WATER_BUCKET), null),
                                SlotEntry.itemCatalyst(new ItemStack(TofuBlocks.SPROUTSJAR.get()), "jei_tofucraft.tooltip.world_sprouts_dark")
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
                // 6. Lightning on Tofu Terrain -> Zunda Tofu Terrain
                new WorldInteractionRecipe(
                        JeiUiHelper.id("world_tofu_terrain_zunda"),
                        List.of(
                                SlotEntry.itemInput(new ItemStack(TofuBlocks.TOFU_TERRAIN.get()), null),
                                SlotEntry.renderOnly(new ItemStack(Blocks.LIGHTNING_ROD), "jei_tofucraft.tooltip.world_lightning")
                        ),
                        List.of(new ItemStack(TofuBlocks.TOFU_TERRAIN_ZUNDA.get())),
                        "jei_tofucraft.world.zunda_terrain.title",
                        "jei_tofucraft.world.zunda_terrain.line1",
                        "jei_tofucraft.world.zunda_terrain.line2"
                ),
                // 7. Glass Bottle right-click Shroomlight -> Shroom Bottle
                new WorldInteractionRecipe(
                        JeiUiHelper.id("world_shroom_bottle"),
                        List.of(
                                SlotEntry.itemInput(new ItemStack(Blocks.SHROOMLIGHT), "jei_tofucraft.tooltip.world_shroom_consume"),
                                SlotEntry.itemInput(new ItemStack(Items.GLASS_BOTTLE), null)
                        ),
                        List.of(new ItemStack(TofuItems.SHROOM_BOTTLE.get())),
                        "jei_tofucraft.world.shroom_bottle.title",
                        "jei_tofucraft.world.shroom_bottle.line1",
                        "jei_tofucraft.world.shroom_bottle.line2"
                ),
                // 8. Hidden crafting byproduct: Okara
                new WorldInteractionRecipe(
                        JeiUiHelper.id("world_okara"),
                        List.of(
                                SlotEntry.itemInput(soybeanTag, null),
                                SlotEntry.itemInput(new ItemStack(Items.BUCKET), null),
                                SlotEntry.itemInput(new ItemStack(TofuItems.FILTERCLOTH.get()), "jei_tofucraft.tooltip.world_okara_cloth")
                        ),
                        List.of(new ItemStack(TofuItems.OKARA.get()), new ItemStack(TofuItems.BUCKET_SOYMILK.get())),
                        "jei_tofucraft.world.okara.title",
                        "jei_tofucraft.world.okara.line1",
                        "jei_tofucraft.world.okara.line2"
                ),
                // 9. Unripe Soybean Crop (age 5-6) -> Edamame
                new WorldInteractionRecipe(
                        JeiUiHelper.id("world_edamame"),
                        List.of(
                                SlotEntry.itemInput(new ItemStack(TofuItems.SEEDS_SOYBEANS.get()), null),
                                SlotEntry.renderOnly(Ingredient.of(Blocks.FARMLAND, TofuBlocks.TOFU_FARMLAND.get()), "jei_tofucraft.tooltip.world_edamame_stage")
                        ),
                        List.of(new ItemStack(TofuItems.EDAMAME.get())),
                        "jei_tofucraft.world.edamame.title",
                        "jei_tofucraft.world.edamame.line1",
                        "jei_tofucraft.world.edamame.line2"
                ),
                // 10. Water Bucket on Tofu Fish -> Bucket of Tofu Fish
                new WorldInteractionRecipe(
                        JeiUiHelper.id("world_tofufish_bucket"),
                        List.of(
                                SlotEntry.itemInput(new ItemStack(Items.WATER_BUCKET), null),
                                SlotEntry.renderOnly(new ItemStack(TofuItems.TOFUFISH_SPAWNEGG.get()), "jei_tofucraft.tooltip.world_entity_tofufish")
                        ),
                        List.of(new ItemStack(TofuItems.TOFUFISH_BUCKET.get())),
                        "jei_tofucraft.world.tofufish_water.title",
                        "jei_tofucraft.world.tofufish_water.line1",
                        "jei_tofucraft.world.tofufish_water.line2"
                ),
                // 11. Soymilk Bucket on Tofu Fish -> Soymilk Bucket of Tofu Fish
                new WorldInteractionRecipe(
                        JeiUiHelper.id("world_tofufish_soymilk_bucket"),
                        List.of(
                                SlotEntry.itemInput(new ItemStack(TofuItems.BUCKET_SOYMILK.get()), null),
                                SlotEntry.renderOnly(new ItemStack(TofuItems.TOFUFISH_SPAWNEGG.get()), "jei_tofucraft.tooltip.world_entity_tofufish")
                        ),
                        List.of(new ItemStack(TofuItems.TOFUFISH_SOYMILK_BUCKET.get())),
                        "jei_tofucraft.world.tofufish_soymilk.title",
                        "jei_tofucraft.world.tofufish_soymilk.line1",
                        "jei_tofucraft.world.tofufish_soymilk.line2"
                ),
                // 12. Bucket on Tofu Cow -> Soymilk Bucket
                new WorldInteractionRecipe(
                        JeiUiHelper.id("world_tofucow_soymilk"),
                        List.of(
                                SlotEntry.itemInput(new ItemStack(Items.BUCKET), null),
                                SlotEntry.renderOnly(new ItemStack(TofuItems.TOFUCOW_SPAWNEGG.get()), "jei_tofucraft.tooltip.world_entity_tofucow")
                        ),
                        List.of(new ItemStack(TofuItems.BUCKET_SOYMILK.get())),
                        "jei_tofucraft.world.tofucow.title",
                        "jei_tofucraft.world.tofucow.line1",
                        "jei_tofucraft.world.tofucow.line2"
                ),
                // 13. Zunda Arrow / Lightning / Zunda Forest on Tofu Slime -> Zunda Tofu
                new WorldInteractionRecipe(
                        JeiUiHelper.id("world_tofuslime_zunda"),
                        List.of(
                                SlotEntry.renderOnly(new ItemStack(TofuItems.TOFUSLIME_SPAWNEGG.get()), "jei_tofucraft.tooltip.world_entity_tofuslime"),
                                SlotEntry.itemInput(new ItemStack(TofuItems.ZUNDA_ARROW.get()), "jei_tofucraft.tooltip.world_zunda_arrow")
                        ),
                        List.of(new ItemStack(TofuItems.TOFUZUNDA.get(), 2)),
                        "jei_tofucraft.world.tofuslime.title",
                        "jei_tofucraft.world.tofuslime.line1",
                        "jei_tofucraft.world.tofuslime.line2"
                )
        );
    }

    private static List<TFFuelRecipe> buildTFFuelRecipes() {
        List<TFFuelRecipe> result = new ArrayList<>();

        Map<ItemStack, Integer> itemMap = TofuEnergyMapAccessor.jeiTofucraft$getRecipes();
        if (itemMap != null) {
            itemMap.entrySet().stream()
                    .filter(e -> !e.getKey().isEmpty() && e.getValue() != null && e.getValue() > 0)
                    .sorted(Comparator.comparingInt((Map.Entry<ItemStack, Integer> e) -> e.getValue()).reversed()
                            .thenComparing(e -> String.valueOf(ForgeRegistries.ITEMS.getKey(e.getKey().getItem()))))
                    .forEach(entry -> {
                        ResourceLocation itemKey = ForgeRegistries.ITEMS.getKey(entry.getKey().getItem());
                        String path = itemKey == null ? "item" : itemKey.getNamespace() + "_" + itemKey.getPath();
                        result.add(new TFFuelRecipe(
                                JeiUiHelper.id("tf_fuel_item_" + path),
                                entry.getKey().copy(),
                                null,
                                entry.getValue()
                        ));
                    });
        }

        Map<FluidStack, Integer> fluidMap = TofuEnergyMapAccessor.jeiTofucraft$getFluidRecipes();
        if (fluidMap != null) {
            fluidMap.entrySet().stream()
                    .filter(e -> !e.getKey().isEmpty() && e.getValue() != null && e.getValue() > 0)
                    .sorted(Comparator.comparingInt((Map.Entry<FluidStack, Integer> e) -> e.getValue()).reversed()
                            .thenComparing(e -> String.valueOf(ForgeRegistries.FLUIDS.getKey(e.getKey().getFluid()))))
                    .forEach(entry -> {
                        ResourceLocation fluidKey = ForgeRegistries.FLUIDS.getKey(entry.getKey().getFluid());
                        String path = fluidKey == null ? "fluid" : fluidKey.getNamespace() + "_" + fluidKey.getPath();
                        FluidStack consumed = new FluidStack(entry.getKey().getFluid(), entry.getValue());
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

package dev.west.realnmod.datagen;

import dev.west.realnmod.block.*;

import dev.west.realnmod.block.custom.GoatFeedCropBlock;
import dev.west.realnmod.block.custom.GoldCropBlock;
import dev.west.realnmod.item.RealmItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;

import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.core.HolderLookup;


import net.minecraft.world.level.storage.loot.predicates.MatchBlock;


import java.util.concurrent.CompletableFuture;


public class RealmLootTableProvider extends FabricBlockLootSubProvider {
    public RealmLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }


    @Override
    public void generate() {






        dropSelf(RealmBlocks.MITHRIL_GLOW);
        dropSelf(RealmBlocks.DARK_SOUL_GLOW);
        dropSelf(RealmBlocks.GOLD_LIGHT_GLOW);













        add(RealmBlocks.MITHRIL_ORE, createOreDrop(RealmBlocks.MITHRIL_ORE, RealmItems.MITHRIL_INGOT));
        add(RealmBlocks.SILVER_ORE, createOreDrop(RealmBlocks.SILVER_ORE, RealmItems.SILVER_INGOT));
        add(RealmBlocks.SUN_ORE, createOreDrop(RealmBlocks.SUN_ORE, RealmItems.SUN_INGOT));
        add(RealmBlocks.BLACKIRON_ORE, createOreDrop(RealmBlocks.BLACKIRON_ORE, RealmItems.BLACKIRON));
        add(RealmBlocks.GRIZZ_ORE, createOreDrop(RealmBlocks.GRIZZ_ORE, RealmItems.GRIZZ_INGOT));
        add(RealmBlocks.UBLESE_ORE,createOreDrop(RealmBlocks.UBLESE_ORE, RealmItems.UBLESE_INGOT));
        add(RealmBlocks.TIN_ORE, createOreDrop(RealmBlocks.TIN_ORE, RealmItems.TIN_INGOT));
        add(RealmBlocks.CRUPT_ORE, createOreDrop(RealmBlocks.CRUPT_ORE, RealmItems.CRUPT_INGOT));
        add(RealmBlocks.BLACK_steel_ORE, createOreDrop(RealmBlocks.BLACK_steel_ORE, RealmItems.BLACK_STEEL));
        add(RealmBlocks.MOON_STEEL_ORE, createOreDrop(RealmBlocks.MOON_STEEL_ORE, RealmItems.moon_steel_ingot));
        add(RealmBlocks.embercrystal_ORE, createOreDrop(RealmBlocks.embercrystal_ORE, RealmItems.embercrystal_ingot));
        add(RealmBlocks.evermetal_ORE, createOreDrop(RealmBlocks.evermetal_ORE, RealmItems.evermetal_ingot));
        add(RealmBlocks.THAUMITE_ORE, createOreDrop(RealmBlocks.THAUMITE_ORE, RealmItems.thaumite_ingot));
        add(RealmBlocks.VOID_CRYSTAL_ORE, createOreDrop(RealmBlocks.VOID_CRYSTAL_ORE, RealmItems.void_crystal_ingot));
        add(RealmBlocks.manacite_ORE, createOreDrop(RealmBlocks.manacite_ORE, RealmItems.manacite_ingot));
        add(RealmBlocks.mancite_ORE, createOreDrop(RealmBlocks.mancite_ORE, RealmItems.mancite_ingot));
        add(RealmBlocks.nightiron_ORE, createOreDrop(RealmBlocks.nightiron_ORE, RealmItems.nightiron_ingot));
        add(RealmBlocks.eclipse_iron_ORE, createOreDrop(RealmBlocks.eclipse_iron_ORE, RealmItems.eclipse_iron_ingot));










        add(RealmBlocks.Gold_WHEAT, createCropDrops(RealmBlocks.Gold_WHEAT, RealmItems.GOLD_SEEDS, RealmItems.GOLD_SEEDS,
               MatchBlock.blockMatches(blocks,RealmBlocks.Gold_WHEAT,
                        StatePropertiesPredicate.Builder.properties().hasProperty(GoldCropBlock.AGE, GoldCropBlock.MAX_AGE))));

        add(RealmBlocks.GOATFEED_CROP, createCropDrops(RealmBlocks.GOATFEED_CROP, RealmItems.GOAT_FEED, RealmItems.GOLD_SEEDS,
               MatchBlock.blockMatches(blocks, RealmBlocks.GOATFEED_CROP,
                       StatePropertiesPredicate.Builder.properties().hasProperty(GoatFeedCropBlock.AGE, GoatFeedCropBlock.MAX_AGE))));

        add(RealmBlocks.DARK_SOUL_WHEAT, createCropDrops(RealmBlocks.DARK_SOUL_WHEAT, RealmItems.Dark_Soul_SEED, RealmItems.Dark_Soul_SEED,
                MatchBlock.blockMatches(blocks,RealmBlocks.DARK_SOUL_WHEAT,
                        StatePropertiesPredicate.Builder.properties().hasProperty(GoatFeedCropBlock.AGE, GoatFeedCropBlock.MAX_AGE))));

        add(RealmBlocks.BRIGHT_SILVER, createCropDrops(RealmBlocks.BRIGHT_SILVER, RealmItems.BRIGHT_SILVER_SEED, RealmItems.BRIGHT_SILVER_SEED,
                MatchBlock.blockMatches(blocks,RealmBlocks.BRIGHT_SILVER,
                        StatePropertiesPredicate.Builder.properties().hasProperty(GoatFeedCropBlock.AGE, GoatFeedCropBlock.MAX_AGE))));


        dropSelf(Realm_logs.GRIM_BIRCH_LOG);
        dropSelf(Realm_logs.WHITE_PINE_LOG);
        dropSelf(Realm_logs.MOSS_OAK_LOG);
        dropSelf(Realm_logs.MITHRIL_LOG);
        dropSelf(Realm_logs.GOLDEN_PINE_LOG);
        dropSelf(Realm_logs.CRYSTAL_OAK_LOG);
        dropSelf(Realm_logs.SPUS_LOG);
        dropSelf(Realm_logs.URBAN_LOG);
        dropSelf(Realm_logs.WHITE_OAK_LOG);
        dropSelf(Realm_logs.RED_WOOD_LOG);
        dropSelf(Realm_logs.BLUE_SPRUCE_LOG);
        dropSelf(Realm_logs.DARK_SOUL_LOG);
        dropSelf(Realm_logs.LIGHT_BIRCH_LOG);
        dropSelf(Realm_logs.ESWELL_BIRCH_LOG);
        dropSelf(Realm_logs.ESWELL_BIRCH_PLANKS);
        dropSelf(Realm_logs.ESWELL_BIRCH_WALL);
        dropSelf(Realm_logs.ESWELL_BIRCH_FENCE);
        dropSelf(Realm_logs.SUN_OAK_LOG);
        dropSelf(Realm_logs.BLOOD_OAK_LOG);
        dropSelf(Realm_logs.BLOOD_oak_LEAVES);
        dropSelf(Realm_logs.DARK_SOUL_PLANKS);
        dropSelf(Realm_logs.SUN_OAK_PLANKS);
        dropSelf(Realm_logs.WINTER_OAK_PLANKS);
        dropSelf(Realm_logs.WINTER_OAK_LOG);
        dropSelf(Realm_logs.ASH_OAK_LOG);
        dropSelf(Realm_logs.DARK_SOUL_STAIRS);
        dropSelf(Realm_logs.WINTER_OAK_LEAVES);
        dropSelf(Realm_logs.DARK_SOUL_LEAVES);
        dropSelf(Realm_logs.SUN_OAK_LEAVES);
        dropSelf(Realm_logs.MITHRIL_LEAVES);
        dropSelf(Realm_logs.WINTER_OAK_LEAVES);
        dropSelf(Realm_logs.ANGEL_BIRCH_LOG);
        dropSelf(Realm_logs.BURN_BIRCH_LOG);
        dropSelf(Realm_logs.BURN_BIRCH_PLANKS);
        dropSelf(Realm_logs.BURN_BIRCH_WALL);
        dropSelf(Realm_logs.BURN_BIRCH_SLAB);
        dropSelf(Realm_logs.BURN_BIRCH_fence);
        dropSelf(Realm_logs.THUNDER_OAK_LOG);
        dropSelf(Realm_logs.MOONSHADE_BIRCH_LOG);
        dropSelf(Realm_logs.GOLD_SHADOW_LOG);
        dropSelf(Realm_logs.VEIL_WOOD_LOG);
        dropSelf(Realm_logs.EMBERIAR_LOG);
        dropSelf(Realm_logs.MISTWOOD_LOG);
        dropSelf(Realm_logs.DEEPCORE_LOG);
        dropSelf(Realm_logs.SHADOW_BIRCH_LOG);
        dropSelf(Realm_logs.STARBLOOM_LOG);
        dropSelf(Realm_logs.DARK_SOUL_LOG_CHAIN);
        dropSelf(Realm_logs.ALDER_LOG);
        dropSelf(Realm_logs.ASH_BIRCH_LOG);
        dropSelf(Realm_logs.SHADOW_PINE_LOG);
        dropSelf(Realm_logs.SHADOW_PINE_PLANKS);
        dropSelf(Realm_logs.SHADOW_PINE_FENCE);
        dropSelf(Realm_logs.WINTER_OAK_FENCE);
        dropSelf(Realm_logs.WINTER_OAK_wall);
        dropSelf(Realm_logs.SILVER_OAK_LOG);
        dropSelf(Realm_logs.sorcerers_OAK_LOG);
        dropSelf(Realm_logs.WILLOW_BLOOM_LOG);
        dropSelf(Realm_logs.MAPLEHAVEN_LOG);
        dropSelf(Realm_logs.CORRUPT_BEECH_LOG);
        dropSelf(Realm_logs.OBANT_LOG);
        dropSelf(Realm_logs.moonroot_log);
        dropSelf(Realm_logs.FOXGLOVE_PLANK);
        dropSelf(Realm_logs.FOXGLOVE_PLANK1);
        dropSelf(Realm_logs.FOXGLOVE_FENCE1);
        dropSelf(Realm_logs.FOXGLOVE_FENCE);
        dropSelf(Realm_logs.FOXGLOVE_STAIR);
        dropSelf(Realm_logs.FOXGLOVE_STAIR1);
        dropSelf(Realm_logs.ancient_oak_plank);
        dropSelf(Realm_logs.ancient_oak_stair);
        dropSelf(Realm_logs.ancient_oak_log);
        dropSelf(Realm_logs.deepcore_planks);
        dropSelf(Realm_logs.deepcore_stair);
        dropSelf(Realm_logs.deepcore_fence);
        dropSelf(Realm_logs.weather_elderwell_LOG);
        dropSelf(Realm_logs.WEATHER_FOXGLOVE_LOG);
        dropSelf(Realm_logs.WEATHER_LIGHT_BIRCH_LOG);
        dropSelf(Realm_logs.SKYROOT_LOG);
        dropSelf(Realm_logs.VAELROOT_LOG);
        dropSelf(Realm_logs.LUMINA_OAK_LOG);





        dropSelf(RealmBlocks.MITHRIL_BLOCK);
        dropSelf(RealmBlocks.silver_BLOCK);
        dropSelf(RealmBlocks.ASH_BLOCK);
        dropSelf(RealmBlocks.LIGHT_YELLOW_BLOCK);
        dropSelf(RealmBlocks.DARK_GREEN_BLOCK);
        dropSelf(RealmBlocks.DARK_GLOW_BLOCK);
        dropSelf(RealmBlocks.DARK_GLOM_BLOCK);
        dropSelf(RealmBlocks.LIGHT_GRAY_BLOCK);
        dropSelf(RealmBlocks.LIGHT_ORG_BLOCK);
        dropSelf(RealmBlocks.cloudveil_grass_block);






        dropSelf(RealmLimestone.dark_limestone_black);
        dropSelf(RealmLimestone.dark_limestone_red);
        dropSelf(RealmLimestone.dark_limestone_red_wall);
        dropSelf(RealmLimestone.dark_limestone_red_slab);
        dropSelf(RealmLimestone.dark_limestone_red_age);
        dropSelf(RealmLimestone.dark_limestone_red_age_wall);
        dropSelf(RealmLimestone.dark_limestone_red_age_slab);
        dropSelf(RealmLimestone.dark_limestone_red_age_c);
        dropSelf(RealmLimestone.age_green_light_limestone);
        dropSelf(RealmLimestone.age_green_limestone);
        dropSelf(RealmLimestone.green_limestone);
        dropSelf(RealmLimestone.green_limestone_c);
        dropSelf(RealmLimestone.green_limestone_wall);
        dropSelf(RealmLimestone.green_limestone_slab);
        dropSelf(RealmStone.red_aged_limestone);
        dropSelf(RealmLimestone.red_limestone);
        dropSelf(RealmLimestone.red_limestone1);
        dropSelf(RealmLimestone.red_limestone2);
        dropSelf(RealmLimestone.red_limestone3);
        dropSelf(RealmLimestone.limestone1);
        dropSelf(RealmLimestone.limestone2);
        dropSelf(RealmLimestone.limestone3);
        dropSelf(RealmLimestone.limestone4);
        dropSelf(RealmLimestone.limestone5);
        dropSelf(RealmLimestone.limestone6);
        dropSelf(RealmLimestone.limestone7);
        dropSelf(RealmLimestone.limestone8);
        dropSelf(RealmLimestone.limestone9);
        dropSelf(RealmLimestone.aged_limestone);
        dropSelf(RealmLimestone.aged_limestone1);
        dropSelf(RealmLimestone.aged_limestone2);
        dropSelf(RealmLimestone.aged_limestone3);
        dropSelf(RealmLimestone.aged_limestone4);
        dropSelf(RealmLimestone.aged_limestone5);
        dropSelf(RealmLimestone.aged_limestone_3);
        dropSelf(RealmLimestone.aged_limestone_block);
        dropSelf(RealmLimestone.aged_limestone_spike);
        dropSelf(RealmLimestone.aged_limestone_small);
        dropSelf(RealmLimestone.light_limestone);
        dropSelf(RealmLimestone.light_limestone1);
        dropSelf(RealmLimestone.light_limestone2);
        dropSelf(RealmLimestone.light_limestone2_1);
        dropSelf(RealmLimestone.light_limestone2_2);
        dropSelf(RealmLimestone.old_limestone1);
        dropSelf(RealmLimestone.old_limestone);
        dropSelf(RealmLimestone.old_limestone_wall);
        dropSelf(RealmLimestone.old_limestone2);
        dropSelf(RealmLimestone.old_limestone_wet);
        dropSelf(RealmLimestone.old_limemithirl_wet);
        dropSelf(RealmLimestone.old_limestone_wet_wall);
        dropSelf(RealmLimestone.old_limestone_wet_slab);
        dropSelf(RealmLimestone.old_limemithirl_wet_wall);
        dropSelf(RealmLimestone.old_limemithirl_wet_slab);
        dropSelf(RealmLimestone.aged_wet_limestone_stone);
        dropSelf(RealmLimestone.aged_wet_limestone_stone_c);
        dropSelf(RealmLimestone.aged_wet_limestone_stone_wall);
        dropSelf(RealmLimestone.aged_wet_limestone_stone_brick);
        dropSelf(RealmLimestone.old_mithril_limestone);
        dropSelf(RealmLimestone.aged_mithril_limestone_c);
        dropSelf(RealmLimestone.aged_mithril_limestone_brick);
        dropSelf(RealmLimestone.aged_mithril_limestone_brick_slab);
        dropSelf(RealmLimestone.aged_mithril_limestone_brick_fence);
        dropSelf(RealmLimestone.weather_mithril_limestone);
        dropSelf(RealmLimestone.weather_mithril_limestone_slab);
        dropSelf(RealmLimestone.weather_mithril_limestone_fence);
        dropSelf(RealmLimestone.weather_mithril_limestone_wall);




        dropSelf(RealmGranite.granite_rock);
        dropSelf(RealmGranite.granite_rock1);
        dropSelf(RealmGranite.granite_rock2);
        dropSelf(RealmGranite.granite2_1);
        dropSelf(RealmGranite.granite2_2);
        dropSelf(RealmGranite.granite);
        dropSelf(RealmGranite.granite1);
        dropSelf(RealmGranite.granite2);
        dropSelf(RealmGranite.granite3);
        dropSelf(RealmGranite.granite4);
        dropSelf(RealmGranite.granite5);
        dropSelf(RealmGranite.granite6);
        dropSelf(RealmGranite.Granite5_slab);
        dropSelf(RealmGranite.granite5_fence);
        dropSelf(RealmGranite.weather_granite_stone);
        dropSelf(RealmGranite.weather_granite_rock);
        dropSelf(RealmGranite.granite_stone_rock);
        dropSelf(RealmGranite.granite_stone_rock_slab);



        //andesite
        dropSelf(RealmStone.weather_andesite_stone);
        dropSelf(RealmStone.weather_andesite_stone_rock);
        dropSelf(RealmStone.light_andesite_stone_rock);
        dropSelf(RealmStone.light_andesite_stone);
        dropSelf(RealmStone.weather_red_light_andesite_stone);
        dropSelf(RealmStone.weather_red_light_andesite_stone_rock);






        dropSelf(RealmBlocks.DEEP_SILVER_STONE);
        dropSelf(RealmBlocks.DEEP_SILVER_STONE1);





        dropSelf(RealmBlocks.GOLD_COINS);
        dropSelf(RealmBlocks.GOLD_COINS1);






        








        dropSelf(RealmStone.MITHRIL_STONE);
        dropSelf(RealmStone.MITHRIL_STONE1);
        dropSelf(RealmStone.MITHRIL_STONE2);
        dropSelf(RealmStone.MITHRIL_STONE_SLAB);
        dropSelf(RealmStone.MITHRIL_COBBLE);
        dropSelf(RealmStone.MITHRIL_COBBLE1);
        dropSelf(RealmStone.MITHRIL_COBBLE2);
        dropSelf(RealmStone.MITHRIL_COBBLE_SLAB);
        dropSelf(RealmStone.MITHRIL_COBBLE1_SLAB);
        dropSelf(RealmStone.MOSS_FORGE);
        dropSelf(RealmStone.GOLD_COBBLE);
        dropSelf(RealmStone.DARK_SOUL_COBBLE);
        dropSelf(RealmStone.dark_stone4);
        dropSelf(RealmStone.dark_stone4_slab);
        dropSelf(RealmStone.dark_stone4_stair);
        dropSelf(RealmStone.dark_stone4_wall);
        dropSelf(RealmStone.weather_stone_rock);



        dropSelf(RealmStone.BLACKSTONE1);
        dropSelf(RealmStone.BLACKSTONE2);
        dropSelf(RealmStone.BLACK_STONE_BLOCK);


        dropSelf(RealmStone.BLACKSTONE1_STAIR);




        dropSelf(RealmBlocks.BLACKIRON_SHARDS_BLOCK);
        dropSelf(RealmBlocks.EVIL_SHARDS);
        dropSelf(RealmBlocks.MITHRIL_SHARDS);
        dropSelf(RealmBlocks.LARGE_MITHRIL_SHARDS);
        dropSelf(RealmBlocks.MED_MITHRIL_SHARDS);
        dropSelf(RealmBlocks.BLACK_POSS_SHARDS);
        dropSelf(RealmBlocks.AZURITE_crystal);
        dropSelf(RealmBlocks.SYLVARITE_BLOCK);
        dropSelf(RealmBlocks.glizz_BLOCK);
        dropSelf(RealmBlocks.RAMMER_BLOCK);
        dropSelf(RealmBlocks.ANORITE_BLOCK);
        dropSelf(RealmBlocks.AURORA_BLOCK);
        dropSelf(RealmBlocks.AURORA_crystal);
        dropSelf(RealmBlocks.ANORITE);
        dropSelf(RealmBlocks.DAZZLING_CRYSTAL);
        dropSelf(RealmBlocks.CRYSTAlTA_BLOCK);
        dropSelf(RealmBlocks.crystalta_crystal);
        dropSelf(RealmBlocks.KHROT_BLOCK);
        dropSelf(RealmBlocks.khrot_crystal);
        dropSelf(RealmBlocks.ruby_pile);
        dropSelf(RealmBlocks.crystal_pile);





        //scrolls
        dropSelf(RealmBlocks.ANCIENT_SCROLL);
        dropSelf(RealmBlocks.ANCIENT_SCROLLS1);
        dropSelf(RealmBlocks.ANCIENT_MAP);



        dropSelf(RealmBlocks.bluedrip_berry);
        dropSelf(RealmBlocks.glow_berry);
        dropSelf(RealmBlocks.blue_aged_weed);
        dropSelf(RealmBlocks.large_crystal_flower);
        dropSelf(RealmBlocks.moon_bloom);
        dropSelf(RealmBlocks.emberthorn);
        dropSelf(RealmBlocks.bloodthorn);
        dropSelf(RealmBlocks.blackroot);
        dropSelf(RealmBlocks.ironcap);
        dropSelf(RealmBlocks.faeberry);
        dropSelf(RealmBlocks.mistberry);
        dropSelf(RealmBlocks.RUBY_STONE);
        dropSelf(RealmBlocks.oreflower);
        dropSelf(RealmBlocks.WYRMTHORN);
        dropSelf(RealmBlocks.ASTRAL);
        dropSelf(RealmBlocks.DEWCAP);
        dropSelf(RealmBlocks.RUNECAP);
        dropSelf(RealmBlocks.RUNCAP);
        dropSelf(RealmBlocks.DARKCAP);
        dropSelf(RealmBlocks.FORGECAP);
        dropSelf(RealmBlocks.GRAVECAP);
        dropSelf(RealmBlocks.goldveil);





        //glowstone
        dropSelf(RealmBlocks.gleamrock);
        dropSelf(RealmBlocks.goldfire_gem);
        dropSelf(RealmBlocks.silvaris);
        dropSelf(RealmBlocks.lythiel_stone);
        dropSelf(RealmBlocks.everglow_stone);



        dropSelf(RealmBlocks.LIGHT_MITHRIL_PILLAR_LOG);
        dropSelf(RealmBlocks.DARK_PILLAR_LOG);
        dropSelf(RealmBlocks.CRYSTAL_PILLAR_LOG);
        dropSelf(RealmBlocks.PILLAR_LOG);
        dropSelf(RealmBlocks.PILLAR1_LOG);
        dropSelf(RealmBlocks.PILLAR1_rune_LOG);
        dropSelf(RealmBlocks.PILLAR2_rune_LOG);
        dropSelf(RealmBlocks.PILLAR_1_LOG);
        dropSelf(RealmBlocks.MITHRILSPIRE_LOG);
        dropSelf(RealmBlocks.DARK_PILLAR1_LOG);
        dropSelf(RealmBlocks.HAMMERPEAK_LOG);
        dropSelf(RealmBlocks.silverleaf_pillar_LOG);
        dropSelf(RealmBlocks.oathstone_pillar_LOG);
        dropSelf(RealmBlocks.stonewardon_pillar_LOG);
        dropSelf(RealmBlocks.stonefather_pillar_LOG);
        dropSelf(RealmBlocks.mithirlwatch_pillar_LOG);
        dropSelf(RealmBlocks.hammerhall_pillar_LOG);
        dropSelf(RealmBlocks.red_rod_pillar_LOG);
        dropSelf(Realm_logs.ithildor_LOG);
        dropSelf(Realm_logs.fealith_LOG);
        dropSelf(Realm_logs.moonbloom_LOG);
        dropSelf(Realm_logs.prismoot_lOG);
        dropSelf(Realm_logs.starfall_log);
        dropSelf(Realm_logs.starfall_pine_log);
        dropSelf(Realm_logs.oak_bew_log);
        dropSelf(Realm_logs.chapel_log);
        dropSelf(Realm_logs.goldleaf_log);
        dropSelf(Realm_logs.peakroot_log);
        dropSelf(Realm_logs.VAELROOT_MOLD_LOG);
        dropSelf(Realm_logs.vlark_log);
        dropSelf(Realm_logs.dark_shadow_log);
        dropSelf(Realm_logs.durroot_log);
        dropSelf(Realm_logs.kingroot_log);
        dropSelf(Realm_logs.forgebloom_log);
        dropSelf(Realm_logs.clanoak_log);
        dropSelf(Realm_logs.silverleaf_log);
        dropSelf(Realm_logs.silverpine_log);


     //fantasy path
        dropSelf(RealmBlocks.mist_dirt);
        dropSelf(RealmBlocks.moonway);
        dropSelf(RealmBlocks.windpath);
        dropSelf(RealmBlocks.ash_path);
        dropSelf(RealmBlocks.grayvale);
        dropSelf(RealmBlocks.mistroot_way);
        dropSelf(RealmBlocks.shadow_walk);
        dropSelf(RealmBlocks.brook_way);
        dropSelf(RealmBlocks.echo_trail);




        //benches
        dropSelf(RealmBlocks.bench);


        dropSelf(RealmStone.dark_steel);
        dropSelf(RealmStone.dark_stone_steel);


        dropSelf(RealmMushroom.angel_mushroom);
        dropSelf(RealmMushroom.marshmoon_mushroom);
        dropSelf(RealmMushroom.dark_soul_mushroom);
        dropSelf(RealmMushroom.poss_mushroom);
        dropSelf(RealmMushroom.med_MUSHROOM);
        dropSelf(RealmMushroom.small_MUSHROOM);
        dropSelf(RealmMushroom.DEAD_MUSHROOM);
        dropSelf(RealmBlocks.blue_mushroom);
        dropSelf(RealmBlocks.light_mushroom);
        dropSelf(RealmBlocks.crystal_mushroom);
        dropSelf(RealmBlocks.shadow_mushroom);
        dropSelf(RealmBlocks.starpetal_mushroom);
        dropSelf(RealmBlocks.skybloom_mushroom);
        dropSelf(RealmMushroom.orebloom);
        dropSelf(RealmBlocks.ironmoss);
        dropSelf(RealmBlocks.ironspore);
        dropSelf(RealmBlocks.deeprose);
        dropSelf(RealmBlocks.silverbell);
        dropSelf(RealmBlocks.mooncup);
        dropSelf(RealmBlocks.dreammoss);
        dropSelf(RealmMushroom.mistbloom);
        dropSelf(RealmMushroom.starspore);
        dropSelf(RealmMushroom.deepgill);
        dropSelf(RealmMushroom.murrow);
        dropSelf(RealmMushroom.rootfern);
        dropSelf(RealmMushroom.crystalcliff);
        dropSelf(RealmMushroom.gowwisp);





        dropSelf(RealmBlocks.hillgrass_block);
        dropSelf(RealmBlocks.silverstalk_block);
        dropSelf(RealmBlocks.ravenstalk_block);
        dropSelf(RealmBlocks.crystalreed_block);








        dropSelf(RealmStone.mugearite_rock);
        dropSelf(RealmStone.mugearite_rock_c);
        dropSelf(RealmStone.muddy_granite);
        dropSelf(RealmStone.muddy_granite_slab);
        dropSelf(RealmStone.muddy_granite_wall);
        dropSelf(RealmStone.gloomrock_stone);
        dropSelf(RealmStone.AGED_LIGHT_STONE);
        dropSelf(RealmStone.AGED_STONE);
        dropSelf(RealmStone.AGED_STONE_SLAB);
        dropSelf(RealmStone.AGED_STONE_1);
        dropSelf(RealmStone.stone_block);
        dropSelf(RealmStone.stone);
        dropSelf(RealmStone.stone1);
        dropSelf(RealmStone.stone2);
        dropSelf(RealmStone.stone3);
        dropSelf(RealmStone.stone_1);
        dropSelf(RealmStone.stone_2);
        dropSelf(RealmStone.stone_3);
        dropSelf(RealmStone.stone_4);
        dropSelf(RealmStone.stone_5);
        dropSelf(RealmStone.stormstone);
        dropSelf(RealmStone.stonecrest);
        dropSelf(RealmStone.stonefall);
        dropSelf(RealmStone.stonepeak);
        dropSelf(RealmStone.coldpeak);
        dropSelf(RealmStone.cloudpeak);
        dropSelf(RealmChalk.chalk6);
        dropSelf(RealmStone.blackstone);
        dropSelf(RealmStone.dark_red_stone);
        dropSelf(RealmStone.dark_stone_red);
        dropSelf(RealmStone.dark_red_rock);
        dropSelf(RealmChalk.aged_chalk_brick);
        dropSelf(RealmChalk.aged_chalk);
        dropSelf(RealmStone.rock_stone1);
        dropSelf(RealmStone.weather_aged_stone);
        dropSelf(RealmStone.weather_aged_stone_brick);
        dropSelf(RealmStone.weather_aged_stone_rock);
        dropSelf(RealmStone.weather_aged_stone_rock_slab);
        dropSelf(RealmStone.worm_aged_stone_rock);
        dropSelf(RealmStone.worm_aged_stone);
        dropSelf(RealmStone.worm_aged_stone_brick);
        dropSelf(RealmStone.worm_light_andesite_stone);
        dropSelf(RealmStone.worm_light_andesite_stone_rock);
        dropSelf(RealmStone.weather_andesite_stone_brick);
        dropSelf(RealmStone.weather_dark_limestone);
        dropSelf(RealmStone.weather_dark_limestone_rock);
        dropSelf(RealmStone.weather_dark_limestone_stone);
        dropSelf(RealmStone.weather_dark_limestone_stone_brick);
        dropSelf(RealmStone.red_aged_limestone);
        dropSelf(RealmStone.red_weather_limestone);
        dropSelf(RealmStone.STONE_ROCK_n);




        dropSelf(RealmStoneBrick.stone_Brick);
        dropSelf(RealmStoneBrick.stone_Brick1);
        dropSelf(RealmStoneBrick.stone_Brick2);
        dropSelf(RealmStoneBrick.stone_Brick2_2);
        dropSelf(RealmStoneBrick.stone_Brick_1);
        dropSelf(RealmStoneBrick.stone_Brick_2);
        dropSelf(RealmStoneBrick.stone_Brick_3);
        dropSelf(RealmStoneBrick.stone_Brick_4);
        dropSelf(RealmStoneBrick.stone_Brick_5);
        dropSelf(RealmStoneBrick.stone_Brick_6);
        dropSelf(RealmStoneBrick.stone_Brick_7);
        dropSelf(RealmStoneBrick.stone_Brick_8);
        dropSelf(RealmStoneBrick.stone_Brick_9);
        dropSelf(RealmStoneBrick.stone_Brick_10);
        dropSelf(RealmStoneBrick.stone_Brick_11);
        dropSelf(RealmStoneBrick.stone_Brick_11_slab);
        dropSelf(RealmStoneBrick.stone_Brick_9_slab);
        dropSelf(RealmStone.STONE_ROCK);
        dropSelf(RealmStone.STONE_ROCK1);
        dropSelf(RealmStone.STONE_ROCK2);
        dropSelf(RealmStone.STONE_ROCK2_SLAB);
        dropSelf(RealmStone.STONE_ROCK2_WALL);
        dropSelf(RealmStone.STONE_ROCK2_1);
        dropSelf(RealmStone.STONE_ROCK_n1);
        dropSelf(RealmStone.STONE_DEEP_ROCK);
        dropSelf(RealmStone.STONE_DEEP_ROCK1);
        dropSelf(RealmStone.STONEBRICK);
        dropSelf(RealmStone.WHITE_STONE);
        dropSelf(RealmStone.WHITE_STONE_1);


        dropSelf(RealmRhyolite.rhyolite);
        dropSelf(RealmRhyolite.rhyolite1);
        dropSelf(RealmRhyolite.rhyolite_rock);
        dropSelf(RealmRhyolite.rhyolite_ash_stone);
        dropSelf(RealmRhyolite.rhyolite_weather_stone);
        dropSelf(RealmRhyolite.rhyolite_age_wet);





        dropSelf(RealmChalk.chalk);
        dropSelf(RealmChalk.chalk1);
        dropSelf(RealmChalk.chalk2);
        dropSelf(RealmChalk.chalk3);
        dropSelf(RealmChalk.chalk4);
        dropSelf(RealmChalk.chalk4_s);
        dropSelf(RealmChalk.chalk4_s1);
        dropSelf(RealmChalk.chalk_3);
        dropSelf(RealmChalk.chalk1_3);
        dropSelf(RealmChalk.chalk0_3);
        dropSelf(RealmChalk.highchalk);
        dropSelf(RealmChalk.aged_chalk);
        dropSelf(RealmChalk.aged_chalk_slab);
        dropSelf(RealmChalk.aged_chalk_wall);
        dropSelf(RealmChalk.aged_chalk_stone);
        dropSelf(RealmChalk.aged_chalk_stone_rock);
        dropSelf(RealmChalk.aged_chalk_stone_rock_slab);
        dropSelf(RealmChalk.aged_chalk_rock);
        dropSelf(RealmChalk.aged_chalk_weather_stone);
        dropSelf(RealmChalk.moon_chalk);
        dropSelf(RealmChalk.chalk_hollow);
        dropSelf(RealmChalk.chalk_hollow_wall);
        dropSelf(RealmChalk.chalk_hollow_slab);
        dropSelf(RealmChalk.dark_chalk);
        dropSelf(RealmChalk.dark_chalk_wall);
        dropSelf(RealmChalk.dark_chalk_slab);
        dropSelf(RealmChalk.chalk_field);
        dropSelf(RealmChalk.chalk_field_wall);
        dropSelf(RealmChalk.chalk_field_c);





 //slate
        dropSelf(RealmSlate.slate);
        dropSelf(RealmSlate.age_slate);
        dropSelf(RealmSlate.slate_slab);
        dropSelf(RealmSlate.slate_wall);
        dropSelf(RealmSlate.slate_c);




//norite
       dropSelf(RealmNorite.norite);
       dropSelf(RealmNorite.norite_slab);
       dropSelf(RealmNorite.norite_wall);
       dropSelf(RealmNorite.norite_c);






//siltstone
        dropSelf(RealmSiltstone.weather_siltstone_c);
        dropSelf(RealmSiltstone.weather_siltstone_slab);
        dropSelf(RealmSiltstone.weather_siltstone_wall);
        dropSelf(RealmSiltstone.weather_siltstone);
        dropSelf(RealmSiltstone.siltstone);
        dropSelf(RealmSiltstone.siltstone_slab);
        dropSelf(RealmSiltstone.siltstone_wall);
        dropSelf(RealmSiltstone.siltstone_c);
        dropSelf(RealmSiltstone.siltstone_age);










        dropSelf(RealmDesert.desert_stone);
        dropSelf(RealmDesert.desert_stone1);
        dropSelf(RealmDesert.desert_stone2);
        dropSelf(RealmDesert.desert_stone3);
        dropSelf(RealmDesert.desert_stone4);
        dropSelf(RealmDesert.desert_stone_rock);
        dropSelf(RealmDesert.desert_stone_rock1);
        dropSelf(RealmDesert.desert_rock);
        dropSelf(RealmDesert.desert_rock1);
        dropSelf(RealmDesert.desert_rock2);
        dropSelf(RealmStone.deep_black_stone);



        dropSelf(RealmTuff.tuff3);
        dropSelf(RealmTuff.tuff2);
        dropSelf(RealmTuff.tuff1);
        dropSelf(RealmTuff.tuff_brick);
        dropSelf(RealmTuff.tuff_brick1);
        dropSelf(RealmTuff.tuff_brick2);
        dropSelf(RealmTuff.tuff_brick3);
        dropSelf(RealmTuff.tuff_brick4);




        dropSelf(RealmStone.dark_rock2_c);
        dropSelf(RealmStone.dark_stone);
        dropSelf(RealmStone.dark_stone1);
        dropSelf(RealmStone.dark_stone2);
        dropSelf(RealmStone.deep_stone2);
        dropSelf(RealmStone.dark_stone_slab);
        dropSelf(RealmStone.dark_brick);
        dropSelf(RealmStone.dark_stonebrick);
        dropSelf(RealmStone.dark_weather_stone);
        dropSelf(RealmStone.black_weather_stone_brick);
        dropSelf(RealmStone.black_weather_stone);
        dropSelf(RealmStone.aged_weather_stone);
        dropSelf(RealmStone.aged_weather_stone_brick);
        dropSelf(RealmStone.red_weather_stone_brick);
        dropSelf(RealmStone.red_weather_stone);
        dropSelf(RealmStone.weather_red_stone);
        dropSelf(RealmStone.weather_red_stone_brick);
        dropSelf(RealmStone.red_weather_limestone_slab);
        dropSelf(RealmStone.red_weather_limestone_wall);
        dropSelf(RealmStone.red_aged_limestone_slab);
        dropSelf(RealmStone.weather_dark_limestone_slab);




        dropSelf(RealmBlocks.CRATE_LOG);
        dropSelf(RealmBlocks.CRATE1_LOG);
        dropSelf(RealmBlocks.rudy_crate);
        dropSelf(RealmBlocks.light_crystal_crate);
        dropSelf(RealmBlocks.small_light_crystal_crate);
        dropSelf(RealmBlocks.small1_light_crystal_crate);
        dropSelf(RealmBlocks.small2_light_crystal_crate);
        dropSelf(RealmBlocks.slim_light_crystal_crate);
        dropSelf(RealmBlocks.work_bench);
        dropSelf(RealmBlocks.starshard_crate);
        dropSelf(RealmBlocks.ironcrysl_crate);
        dropSelf(RealmBlocks.khrot_crystal_crate);




        dropSelf(Realm_Ruins.MITHRIL_RUNE);
        dropSelf(Realm_Ruins.MITHRIL_RUNE1);
        dropSelf(Realm_Ruins.EVIL_RUNE1);
        dropSelf(Realm_Ruins.SILVER_RUNE);
        dropSelf(Realm_Ruins.DARK_RUNE);
        dropSelf(Realm_Ruins.EVIL_RUNE);
        dropSelf(Realm_Ruins.DARK_RUNE1);
        dropSelf(Realm_Ruins.DARK_EVIL_RUNE);
        dropSelf(Realm_Ruins.LIGHT_BIRCH_LOG_RUNE);
        dropSelf(Realm_Ruins.DEEPSLATE_RUNE);
        dropSelf(Realm_Ruins.DEEPSLATE_RUNE1);
        dropSelf(Realm_Ruins.DEEPSLATE_RUNE2);



        dropSelf(RealmBlocks.SMALL_CRYSTAL);
        dropSelf(RealmBlocks.MED1_CRYSTAL);
        dropSelf(RealmBlocks.SYLVARITE);
        dropSelf(RealmBlocks.BERYLUV);
        dropSelf(RealmBlocks.QUARTZON);
        dropSelf(RealmBlocks.SYLVARITE_BLOCK);



        dropSelf(RealmLimestone.light_age_limestone);
        dropSelf(RealmLimestone.age_wet_stone_limestone);
        dropSelf(RealmLimestone.aged_limestone);
        dropSelf(RealmLimestone.aged_limestone1);
        dropSelf(RealmLimestone.aged_limestone2);
        dropSelf(RealmLimestone.aged_limestone3);
        dropSelf(RealmLimestone.aged_limestone4);
        dropSelf(RealmLimestone.limestone5);
        dropSelf(RealmLimestone.limestone6);
        dropSelf(RealmLimestone.weather_limestone_brick);
        dropSelf(RealmLimestone.weather_limestone_stone);
        dropSelf(RealmLimestone.weather_limestone_stone_c);
        dropSelf(RealmLimestone.aged_red_limestone_stone);
        dropSelf(RealmLimestone.aged_weather_red_limestone_stone);
        dropSelf(RealmLimestone.dark_limestone_yellow);
        dropSelf(RealmLimestone.weather_dark_limestone_yellow);
        dropSelf(RealmLimestone.weather_dark_limestone_yellow_slab);
        dropSelf(RealmLimestone.aged_dark_limestone_yellow);
        dropSelf(RealmLimestone.aged_dark_limestone_yellow_wall);




        //evil ice

        dropSelf(RealmBlocks.ash_ice_block);
        dropSelf(RealmBlocks.brown_ash_block);



        dropSelf(RealmStone.light_red_stone);




        dropSelf(RealmBlocks.epic_wool);
        dropSelf(RealmBlocks.epic_wool_slab);
        dropSelf(RealmBlocks.elder_wool);
        dropSelf(RealmBlocks.elder_wool_slab);
        dropSelf(RealmBlocks.elder_wool_stair);
        dropSelf(RealmBlocks.elder_wool_wall);
        dropSelf(RealmBlocks.woolforge_wool);
        dropSelf(RealmBlocks.woolforge_wool_slab);
        dropSelf(RealmBlocks.woolforge_wool_stair);
        dropSelf(RealmBlocks.silverfleece_wool);
        dropSelf(RealmBlocks.silverfleece_wool_slab);
        dropSelf(RealmBlocks.silverfleece_wool_stair);
        dropSelf(RealmBlocks.silverfleece_wool_wall);
        dropSelf(RealmBlocks.dark_star_wool);
        dropSelf(RealmBlocks.dark_star_wool_slab);
        dropSelf(RealmBlocks.dark_star_wool_stair);
        dropSelf(RealmBlocks.dark_under_wool);
        dropSelf(RealmBlocks.ironfleece);
        dropSelf(RealmBlocks.ironfleece_stair);
        dropSelf(RealmBlocks.runefleece);
        dropSelf(RealmBlocks.runefleece_stair);
        dropSelf(RealmBlocks.cavernwool);
        dropSelf(RealmBlocks.caverwool_stair);
        dropSelf(RealmBlocks.hearthwool);
        dropSelf(RealmBlocks.hearthwool_stair);


























    }
}

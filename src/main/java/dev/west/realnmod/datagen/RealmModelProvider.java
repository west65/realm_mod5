package dev.west.realnmod.datagen;

import dev.west.realnmod.block.*;
import dev.west.realnmod.item.RealmItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.client.renderer.block.dispatch.VariantMutator;
import net.minecraft.core.Direction;

import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;




public class RealmModelProvider extends FabricModelProvider {
    public RealmModelProvider(FabricPackOutput output) {
        super(output);
    }

    private static final PropertyDispatch<VariantMutator> ROTATION_HORIZONTAL_FACING = PropertyDispatch.modify(BlockStateProperties.HORIZONTAL_FACING)
            .select(Direction.EAST, BlockModelGenerators.Y_ROT_90)
            .select(Direction.SOUTH, BlockModelGenerators.Y_ROT_180)
            .select(Direction.WEST, BlockModelGenerators.Y_ROT_270)
            .select(Direction.NORTH, BlockModelGenerators.NOP);


    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        var realm2 = blockModelGenerators.family(Realm_logs.DARK_SOUL_PLANKS);
        var realm3 = blockModelGenerators.family(RealmStone.BLACKSTONE1);
        var realm1 = blockModelGenerators.family(RealmStone.dark_stone1);
        var realm4 = blockModelGenerators.family(RealmStone.MITHRIL_STONE);
        var realm5 = blockModelGenerators.family(RealmStone.MITHRIL_COBBLE);
        var realm6 =  blockModelGenerators.family(RealmStone.MITHRIL_COBBLE1);
        var realm7= blockModelGenerators.family(RealmStoneBrick.stone_Brick_11);
        var realm8 = blockModelGenerators.family(RealmStoneBrick.stone_Brick_9);
        var realm9 = blockModelGenerators.family(Realm_logs.SUN_OAK_PLANKS);
        var realm10 = blockModelGenerators.family(RealmStoneBrick.stone_Brick_2);
        var realm11 = blockModelGenerators.family(RealmChalk.chalk_3);
        var realm12 = blockModelGenerators.family(RealmChalk.chalk3);
        var realm13 = blockModelGenerators.family(RealmChalk.chalk4);
        var realm14 = blockModelGenerators.family(RealmGranite.granite2);
        var realm15 = blockModelGenerators.family(RealmLimestone.light_limestone2);
        var realm16 = blockModelGenerators.family(RealmGranite.granite5);
        var realm17 = blockModelGenerators.family(Realm_logs.SHADOW_PINE_PLANKS);
        var realm18 = blockModelGenerators.family(Realm_logs.BURN_BIRCH_PLANKS);
        var realm19 = blockModelGenerators.family(RealmStone.STONE_ROCK2);
        var realm20 = blockModelGenerators.family(Realm_logs.WINTER_OAK_PLANKS);
        var realm21 = blockModelGenerators.family(Realm_logs.ESWELL_BIRCH_PLANKS);
        var realm22 = blockModelGenerators.family(RealmStone.AGED_STONE);
        var realm23 = blockModelGenerators.family(RealmStone.LAVA_STONE);
        var realm24 = blockModelGenerators.family(RealmBlocks.epic_wool);
        var realm25 = blockModelGenerators.family(RealmBlocks.elder_wool);
        var realm26 = blockModelGenerators.family(RealmBlocks.woolforge_wool);
        var realm27 = blockModelGenerators.family(RealmBlocks.silverfleece_wool);
        var realm28 = blockModelGenerators.family(RealmBlocks.dark_star_wool);
        var realm29 = blockModelGenerators.family(Realm_logs.FOXGLOVE_PLANK);
        var realm30 = blockModelGenerators.family(Realm_logs.FOXGLOVE_PLANK1);
        var realm31 = blockModelGenerators.family(RealmStone.dark_stone4);
        var realm32 = blockModelGenerators.family(RealmBlocks.ironfleece);
        var realm33 = blockModelGenerators.family(RealmBlocks.runefleece);
        var realm34 = blockModelGenerators.family(RealmBlocks.cavernwool);
        var realm35 = blockModelGenerators.family(RealmBlocks.hearthwool);
        var realm36 = blockModelGenerators.family(Realm_logs.ancient_oak_plank);
        var realm37 = blockModelGenerators.family(Realm_logs.deepcore_planks);
        var realm38 = blockModelGenerators.family(RealmStone.red_weather_limestone);
        var realm39 = blockModelGenerators.family(RealmStone.red_aged_limestone);
        var realm40 = blockModelGenerators.family(RealmStone.weather_dark_limestone);
        var realm41 = blockModelGenerators.family(RealmStone.weather_aged_stone_rock);
        var realm42 = blockModelGenerators.family(RealmLimestone.aged_mithril_limestone_brick);
        var realm43 = blockModelGenerators.family(RealmLimestone.weather_mithril_limestone);
        var realm44 = blockModelGenerators.family(RealmChalk.aged_chalk_stone_rock);
        var realm45 = blockModelGenerators.family(RealmGranite.granite_stone_rock);
        var reaLM46 = blockModelGenerators.family(RealmLimestone.aged_dark_limestone_yellow);
        var realm47 = blockModelGenerators.family(RealmLimestone.weather_dark_limestone_yellow);
        var reaLM48 = blockModelGenerators.family(RealmChalk.aged_chalk);
        var realm49 = blockModelGenerators.family(RealmLimestone.old_limestone);
        var realm50 = blockModelGenerators.family(RealmLimestone.aged_wet_limestone_stone);
        var realm51 = blockModelGenerators.family(RealmChalk.chalk_hollow);
        var realm52 = blockModelGenerators.family(RealmChalk.dark_chalk);
        var realm53 = blockModelGenerators.family(RealmChalk.chalk_field);
        var realm54 = blockModelGenerators.family(RealmNorite.norite);
        var realm55 = blockModelGenerators.family(RealmSlate.slate);
        var realm56 = blockModelGenerators.family(RealmSiltstone.siltstone);
        var realm57 = blockModelGenerators.family(RealmSiltstone.weather_siltstone);
        var realm58 = blockModelGenerators.family(RealmLimestone.old_limestone_wet);
        var realm59 = blockModelGenerators.family(RealmLimestone.old_limemithirl_wet);
        var realm60 = blockModelGenerators.family(RealmLimestone.dark_limestone_red);
        var realm61 = blockModelGenerators.family(RealmLimestone.dark_limestone_red_age);
        var realm62 = blockModelGenerators.family(RealmLimestone.green_limestone);
        var realm63 = blockModelGenerators.family(RealmStone.muddy_granite);









//steel
        blockModelGenerators.createTrivialCube(RealmStone.dark_steel);
        blockModelGenerators.createTrivialCube(RealmStone.dark_stone_steel);
















//ore
        blockModelGenerators.createTrivialCube(RealmBlocks.MITHRIL_ORE);
        blockModelGenerators.createTrivialCube(RealmBlocks.SILVER_ORE);
        blockModelGenerators.createTrivialCube(RealmBlocks.SUN_ORE);
        blockModelGenerators.createTrivialCube(RealmBlocks.BLACKIRON_ORE);
        blockModelGenerators.createTrivialCube(RealmBlocks.GRIZZ_ORE);
        blockModelGenerators.createTrivialCube(RealmBlocks.UBLESE_ORE);
        blockModelGenerators.createTrivialCube(RealmBlocks.TIN_ORE);
        blockModelGenerators.createTrivialCube(RealmBlocks.CRUPT_ORE);
        blockModelGenerators.createTrivialCube(RealmBlocks.BLACK_steel_ORE);
        blockModelGenerators.createTrivialCube(RealmBlocks.MOON_STEEL_ORE);
        blockModelGenerators.createTrivialCube(RealmBlocks.embercrystal_ORE);
        blockModelGenerators.createTrivialCube(RealmBlocks.evermetal_ORE);
        blockModelGenerators.createTrivialCube(RealmBlocks.THAUMITE_ORE);
        blockModelGenerators.createTrivialCube(RealmBlocks.VOID_CRYSTAL_ORE);
        blockModelGenerators.createTrivialCube(RealmBlocks.manacite_ORE);
        blockModelGenerators.createTrivialCube(RealmBlocks.mancite_ORE);
        blockModelGenerators.createTrivialCube(RealmBlocks.eclipse_iron_ORE);
        blockModelGenerators.createTrivialCube(RealmBlocks.nightiron_ORE);










        blockModelGenerators.createTrivialCube(RealmBlocks.DEEP_SILVER_STONE);
        blockModelGenerators.createTrivialCube(RealmBlocks.DEEP_SILVER_STONE1);






        //glowstone
        blockModelGenerators.createTrivialCube(RealmBlocks.gleamrock);
        blockModelGenerators.createTrivialCube(RealmBlocks.goldfire_gem);
        blockModelGenerators.createTrivialCube(RealmBlocks.silvaris);
        blockModelGenerators.createTrivialCube(RealmBlocks.lythiel_stone);
        blockModelGenerators.createTrivialCube(RealmBlocks.everglow_stone);
        blockModelGenerators.createTrivialCube(RealmBlocks.duraglow);













//logs
        blockModelGenerators.woodProvider(Realm_logs.WHITE_PINE_LOG).log(Realm_logs.WHITE_PINE_LOG);
        blockModelGenerators.woodProvider(Realm_logs.MOSS_OAK_LOG).log(Realm_logs.MOSS_OAK_LOG);
        blockModelGenerators.woodProvider(Realm_logs.MITHRIL_LOG).log(Realm_logs.MITHRIL_LOG);
        blockModelGenerators.woodProvider(Realm_logs.GOLDEN_PINE_LOG).log(Realm_logs.GOLDEN_PINE_LOG);
        blockModelGenerators.woodProvider(Realm_logs.CRYSTAL_OAK_LOG).log(Realm_logs.CRYSTAL_OAK_LOG);
        blockModelGenerators.woodProvider(Realm_logs.WHITE_OAK_LOG).log(Realm_logs.WHITE_OAK_LOG);
        blockModelGenerators.woodProvider(Realm_logs.DARK_SOUL_LOG).log(Realm_logs.DARK_SOUL_LOG);
        blockModelGenerators.woodProvider(Realm_logs.SUN_OAK_LOG).log(Realm_logs.SUN_OAK_LOG);
        blockModelGenerators.woodProvider(Realm_logs.BLOOD_OAK_LOG).log(Realm_logs.BLOOD_OAK_LOG);
        blockModelGenerators.woodProvider(Realm_logs.WINTER_OAK_LOG).log(Realm_logs.WINTER_OAK_LOG);
        blockModelGenerators.woodProvider(Realm_logs.ASH_OAK_LOG).log(Realm_logs.ASH_OAK_LOG);
        blockModelGenerators.woodProvider(Realm_logs.ANGEL_BIRCH_LOG).log(Realm_logs.ANGEL_BIRCH_LOG);
        blockModelGenerators.woodProvider(Realm_logs.BURN_BIRCH_LOG).log(Realm_logs.BURN_BIRCH_LOG);
        blockModelGenerators.woodProvider(Realm_logs.THUNDER_OAK_LOG).log(Realm_logs.THUNDER_OAK_LOG);
        blockModelGenerators.woodProvider(Realm_logs.MOONSHADE_BIRCH_LOG).log(Realm_logs.MOONSHADE_BIRCH_LOG);
        blockModelGenerators.woodProvider(Realm_logs.LIGHT_BIRCH_LOG).log(Realm_logs.LIGHT_BIRCH_LOG);
        blockModelGenerators.woodProvider(Realm_logs.ESWELL_BIRCH_LOG).log(Realm_logs.ESWELL_BIRCH_LOG);
        blockModelGenerators.woodProvider(Realm_logs.GOLD_SHADOW_LOG).log(Realm_logs.GOLD_SHADOW_LOG);
        blockModelGenerators.woodProvider(Realm_logs.VEIL_WOOD_LOG).log(Realm_logs.VEIL_WOOD_LOG);
        blockModelGenerators.woodProvider(Realm_logs.EMBERIAR_LOG).log(Realm_logs.EMBERIAR_LOG);
        blockModelGenerators.woodProvider(Realm_logs.MISTWOOD_LOG).log(Realm_logs.MISTWOOD_LOG);
        blockModelGenerators.woodProvider(Realm_logs.DEEPCORE_LOG).log(Realm_logs.DEEPCORE_LOG);
        blockModelGenerators.woodProvider(Realm_logs.SHADOW_BIRCH_LOG).log(Realm_logs.SHADOW_BIRCH_LOG);
        blockModelGenerators.woodProvider(Realm_logs.DARK_SOUL_LOG_CHAIN).log(Realm_logs.DARK_SOUL_LOG_CHAIN);
        blockModelGenerators.woodProvider(Realm_logs.ORG_WILLOW_LOG).log(Realm_logs.ORG_WILLOW_LOG);
        blockModelGenerators.woodProvider(Realm_logs.STARBLOOM_LOG).log(Realm_logs.STARBLOOM_LOG);
        blockModelGenerators.woodProvider(Realm_logs.ALDER_LOG).log(Realm_logs.ALDER_LOG);
        blockModelGenerators.woodProvider(Realm_logs.SHADOW_PINE_LOG).log(Realm_logs.SHADOW_PINE_LOG);
        blockModelGenerators.woodProvider(Realm_logs.GRIM_BIRCH_LOG).log(Realm_logs.GRIM_BIRCH_LOG);
        blockModelGenerators.woodProvider(Realm_logs.SPUS_LOG).log(Realm_logs.SPUS_LOG);
        blockModelGenerators.woodProvider(Realm_logs.URBAN_LOG).log(Realm_logs.URBAN_LOG);
        blockModelGenerators.woodProvider(Realm_logs.SHADOW_EYE_PINE_LOG).log(Realm_logs.SHADOW_EYE_PINE_LOG);
        blockModelGenerators.woodProvider(Realm_logs.WINTER_BIRCH_LOG).log(Realm_logs.WINTER_BIRCH_LOG);
        blockModelGenerators.woodProvider(Realm_logs.HOLLOW_ELbER_LOG).log(Realm_logs.HOLLOW_ELbER_LOG);
        blockModelGenerators.woodProvider(Realm_logs.ASH_BIRCH_LOG).log(Realm_logs.ASH_BIRCH_LOG);
        blockModelGenerators.woodProvider(Realm_logs.RED_WOOD_LOG).log(Realm_logs.RED_WOOD_LOG);
        blockModelGenerators.woodProvider(Realm_logs.BLUE_SPRUCE_LOG).log(Realm_logs.BLUE_SPRUCE_LOG);
        blockModelGenerators.woodProvider(Realm_logs.SILVER_OAK_LOG).log(Realm_logs.SILVER_OAK_LOG);
        blockModelGenerators.woodProvider(Realm_logs.sorcerers_OAK_LOG).log(Realm_logs.sorcerers_OAK_LOG);
        blockModelGenerators.woodProvider(Realm_logs.WILLOW_BLOOM_LOG).log(Realm_logs.WILLOW_BLOOM_LOG);
        blockModelGenerators.woodProvider(Realm_logs.MAPLEHAVEN_LOG).log(Realm_logs.MAPLEHAVEN_LOG);
        blockModelGenerators.woodProvider(Realm_logs.CORRUPT_BEECH_LOG).log(Realm_logs.CORRUPT_BEECH_LOG);
        blockModelGenerators.woodProvider(Realm_logs.FOXGLOVE_LOG).log(Realm_logs.FOXGLOVE_LOG);
        blockModelGenerators.woodProvider(Realm_logs.OBANT_LOG).log(Realm_logs.OBANT_LOG);
        blockModelGenerators.woodProvider(Realm_logs.BRAMBLEGROVE_LOG).log(Realm_logs.BRAMBLEGROVE_LOG);
        blockModelGenerators.woodProvider(Realm_logs.moonroot_log).log(Realm_logs.moonroot_log);
        blockModelGenerators.woodProvider(Realm_logs.ancient_oak_log).log(Realm_logs.ancient_oak_log);
        blockModelGenerators.woodProvider(Realm_logs.elderwell_LOG).log(Realm_logs.elderwell_LOG);
        blockModelGenerators.woodProvider(Realm_logs.WEATHER_FOXGLOVE_LOG).log(Realm_logs.WEATHER_FOXGLOVE_LOG);
        blockModelGenerators.woodProvider(Realm_logs.weather_elderwell_LOG).log(Realm_logs.weather_elderwell_LOG);
        blockModelGenerators.woodProvider(Realm_logs.WEATHER_LIGHT_BIRCH_LOG).log(Realm_logs.WEATHER_LIGHT_BIRCH_LOG);
        blockModelGenerators.woodProvider(Realm_logs.SKYROOT_LOG).log(Realm_logs.SKYROOT_LOG);
        blockModelGenerators.woodProvider(Realm_logs.VAELROOT_LOG).log(Realm_logs.VAELROOT_LOG);
        blockModelGenerators.woodProvider(Realm_logs.ELMWOOD_LOG).log(Realm_logs.ELMWOOD_LOG);
        blockModelGenerators.woodProvider(Realm_logs.LUMINA_OAK_LOG).log(Realm_logs.LUMINA_OAK_LOG);
        blockModelGenerators.woodProvider(Realm_logs.ithildor_LOG).log(Realm_logs.ithildor_LOG);
        blockModelGenerators.woodProvider(Realm_logs.fealith_LOG).log(Realm_logs.fealith_LOG);
        blockModelGenerators.woodProvider(Realm_logs.moonbloom_LOG).log(Realm_logs.moonbloom_LOG);
        blockModelGenerators.woodProvider(Realm_logs.prismoot_lOG).log(Realm_logs.prismoot_lOG);
        blockModelGenerators.woodProvider(Realm_logs.starfall_log).log(Realm_logs.starfall_log);
        blockModelGenerators.woodProvider(Realm_logs.starfall_pine_log).log(Realm_logs.starfall_pine_log);
        blockModelGenerators.woodProvider(Realm_logs.oak_bew_log).log(Realm_logs.oak_bew_log);
        blockModelGenerators.woodProvider(Realm_logs.chapel_log).log(Realm_logs.chapel_log);
        blockModelGenerators.woodProvider(Realm_logs.goldleaf_log).log(Realm_logs.goldleaf_log);
        blockModelGenerators.woodProvider(Realm_logs.peakroot_log).log(Realm_logs.peakroot_log);
        blockModelGenerators.woodProvider(Realm_logs.VAELROOT_MOLD_LOG).log(Realm_logs.VAELROOT_MOLD_LOG);
        blockModelGenerators.woodProvider(Realm_logs.vlark_log).log(Realm_logs.vlark_log);
        blockModelGenerators.woodProvider(Realm_logs.dark_shadow_log).log(Realm_logs.dark_shadow_log);
        blockModelGenerators.woodProvider(Realm_logs.durroot_log).log(Realm_logs.durroot_log);
        blockModelGenerators.woodProvider(Realm_logs.kingroot_log).log(Realm_logs.kingroot_log);
        blockModelGenerators.woodProvider(Realm_logs.forgebloom_log).log(Realm_logs.forgebloom_log);
        blockModelGenerators.woodProvider(Realm_logs.clanoak_log).log(Realm_logs.clanoak_log);
        blockModelGenerators.woodProvider(Realm_logs.silverleaf_log).log(Realm_logs.silverleaf_log);
        blockModelGenerators.woodProvider(Realm_logs.silverpine_log).log(Realm_logs.silverpine_log);




















    //crystal
        blockModelGenerators.createAmethystCluster(RealmBlocks.BLACKIRON_SHARDS_BLOCK);
        blockModelGenerators.createAmethystCluster(RealmBlocks.EVIL_SHARDS);
        blockModelGenerators.createAmethystCluster(RealmBlocks.MITHRIL_SHARDS);
        blockModelGenerators.createAmethystCluster(RealmBlocks.LARGE_MITHRIL_SHARDS);
        blockModelGenerators.createAmethystCluster(RealmBlocks.MED_MITHRIL_SHARDS);
        blockModelGenerators.createAmethystCluster(RealmBlocks.BLACK_POSS_SHARDS);
        blockModelGenerators.createAmethystCluster(RealmBlocks.VORYN_SHARDS);
        blockModelGenerators.createAmethystCluster(RealmBlocks.SYLVARITE);
        blockModelGenerators.createAmethystCluster(RealmBlocks.BERYLUV);
        blockModelGenerators.createAmethystCluster(RealmBlocks.QUARTZON);
        blockModelGenerators.createAmethystCluster(RealmBlocks.DAZZLING_CRYSTAL);
        blockModelGenerators.createAmethystCluster(RealmBlocks.ANORITE);
        blockModelGenerators.createAmethystCluster(RealmBlocks.AURORA_crystal);
        blockModelGenerators.createAmethystCluster(RealmBlocks.crystalta_crystal);
        blockModelGenerators.createAmethystCluster(RealmBlocks.khrot_crystal);


//crystal block
        blockModelGenerators.createTrivialCube(RealmBlocks.SYLVARITE_BLOCK);
        blockModelGenerators.createTrivialCube(RealmBlocks.glizz_BLOCK);
        blockModelGenerators.createTrivialCube(RealmBlocks.RAMMER_BLOCK);
        blockModelGenerators.createTrivialCube(RealmBlocks.BEIGE_BLOCK);
        blockModelGenerators.createTrivialCube(RealmBlocks.ANORITE_BLOCK);
        blockModelGenerators.createTrivialCube(RealmBlocks.AURORA_BLOCK);
        blockModelGenerators.createTrivialCube(RealmBlocks.CRYSTAlTA_BLOCK);
        blockModelGenerators.createTrivialCube(RealmBlocks.KHROT_BLOCK);






//evil_ice
        blockModelGenerators.createTrivialCube(RealmBlocks.ash_ice_block);
        blockModelGenerators.createTrivialCube(RealmBlocks.brown_ash_block);






//siltstone
     realm56.slab(RealmSiltstone.siltstone_slab);
     realm56.wall(RealmSiltstone.siltstone_wall);
     blockModelGenerators.createTrivialCube(RealmSiltstone.siltstone_age);
     realm57.wall(RealmSiltstone.weather_siltstone_wall);
     realm57.slab(RealmSiltstone.weather_siltstone_slab);


     realm58.wall(RealmLimestone.old_limestone_wet_wall);
     realm58.slab(RealmLimestone.old_limestone_wet_slab);
     realm59.wall(RealmLimestone.old_limemithirl_wet_wall);
     realm59.slab(RealmLimestone.old_limemithirl_wet_slab);
     realm60.wall(RealmLimestone.dark_limestone_red_wall);
     realm60.slab(RealmLimestone.dark_limestone_red_slab);
     realm61.wall(RealmLimestone.dark_limestone_red_age_wall);
     realm61.slab(RealmLimestone.dark_limestone_red_age_slab);
     realm62.wall(RealmLimestone.green_limestone_wall);
     realm62.slab(RealmLimestone.green_limestone_slab);
     realm63.slab(RealmStone.muddy_granite_slab);
     realm63.wall(RealmStone.muddy_granite_wall);






















//limestone
        blockModelGenerators.createTrivialCube(RealmLimestone.light_age_limestone);
        blockModelGenerators.createTrivialCube(RealmLimestone.age_wet_stone_limestone);
        blockModelGenerators.createTrivialCube(RealmLimestone.dark_limestone_black);
        blockModelGenerators.createTrivialCube(RealmLimestone.age_green_light_limestone);
        blockModelGenerators.createTrivialCube(RealmLimestone.age_green_limestone);
        blockModelGenerators.createTrivialCube(RealmLimestone.aged_mithril_limestone);
        blockModelGenerators.createTrivialCube(RealmLimestone.old_mithril_limestone);
        blockModelGenerators.createTrivialCube(RealmLimestone.red_limestone);
        blockModelGenerators.createTrivialCube(RealmLimestone.red_limestone1);
        blockModelGenerators.createTrivialCube(RealmLimestone.red_limestone2);
        blockModelGenerators.createTrivialCube(RealmLimestone.red_limestone3);
        blockModelGenerators.createTrivialCube(RealmLimestone.limestone);
        blockModelGenerators.createTrivialCube(RealmLimestone.limestone1);
        blockModelGenerators.createTrivialCube(RealmLimestone.limestone2);
        blockModelGenerators.createTrivialCube(RealmLimestone.limestone3);
        blockModelGenerators.createTrivialCube(RealmLimestone.limestone4);
        blockModelGenerators.createTrivialCube(RealmLimestone.limestone5);
        blockModelGenerators.createTrivialCube(RealmLimestone.limestone6);
        blockModelGenerators.createTrivialCube(RealmLimestone.limestone7);
        blockModelGenerators.createTrivialCube(RealmLimestone.limestone8);
        blockModelGenerators.createTrivialCube(RealmLimestone.limestone9);
        blockModelGenerators.createTrivialCube(RealmLimestone.aged_limestone);
        blockModelGenerators.createTrivialCube(RealmLimestone.aged_limestone1);
        blockModelGenerators.createTrivialCube(RealmLimestone.aged_limestone2);
        blockModelGenerators.createTrivialCube(RealmLimestone.aged_limestone3);
        blockModelGenerators.createTrivialCube(RealmLimestone.aged_limestone4);
        blockModelGenerators.createTrivialCube(RealmLimestone.aged_limestone5);
        blockModelGenerators.createTrivialCube(RealmLimestone.aged_limestone_brick);
        blockModelGenerators.createTrivialCube(RealmLimestone.aged_limestone_brick1);
        blockModelGenerators.createTrivialCube(RealmLimestone.aged_limestone_brick2);
        blockModelGenerators.createTrivialCube(RealmLimestone.aged_limestone_brick3);
        blockModelGenerators.createTrivialCube(RealmLimestone.light_limestone);
        blockModelGenerators.createTrivialCube(RealmLimestone.light_limestone1);
        blockModelGenerators.createTrivialCube(RealmLimestone.old_limestone1);
        blockModelGenerators.createTrivialCube(RealmLimestone.old_limestone2);
        blockModelGenerators.createTrivialCube(RealmLimestone.weather_limestone_brick);
        blockModelGenerators.createTrivialCube(RealmLimestone.weather_limestone_stone);
        blockModelGenerators.createTrivialCube(RealmLimestone.aged_wet_limestone_stone_brick);
        blockModelGenerators.createTrivialCube(RealmLimestone.aged_red_limestone_stone);
        blockModelGenerators.createTrivialCube(RealmLimestone.aged_weather_red_limestone_stone);
        blockModelGenerators.createTrivialCube(RealmLimestone.dark_limestone_yellow);




        realm47.slab(RealmLimestone.weather_dark_limestone_yellow_slab);

        reaLM46.wall(RealmLimestone.aged_dark_limestone_yellow_wall);
        reaLM46.slab(RealmLimestone.aged_dark_limestone_yellow_slab);




        realm15.slab(RealmLimestone.light_limestone2_1);


        realm22.slab(RealmStone.AGED_STONE_SLAB);


        realm19.slab(RealmStone.STONE_ROCK2_SLAB);

        realm19.wall(RealmStone.STONE_ROCK2_WALL);


        realm18.wall(Realm_logs.BURN_BIRCH_WALL);




        realm18.slab(Realm_logs.BURN_BIRCH_SLAB);




        realm21.wall(Realm_logs.ESWELL_BIRCH_WALL);
        realm49.wall(RealmLimestone.old_limestone_wall);


        realm21.fence(Realm_logs.ESWELL_BIRCH_FENCE);
        realm29.fence(Realm_logs.FOXGLOVE_FENCE);
        realm30.fence(Realm_logs.FOXGLOVE_FENCE1);
        realm30.stairs(Realm_logs.FOXGLOVE_STAIR1);
        realm29.stairs(Realm_logs.FOXGLOVE_STAIR);
        realm37.stairs(Realm_logs.deepcore_stair);
        realm37.fence(Realm_logs.deepcore_fence);





        realm31.slab(RealmStone.dark_stone4_slab);
        realm31.stairs(RealmStone.dark_stone4_stair);
        realm31.wall(RealmStone.dark_stone4_wall);









        blockModelGenerators.createTrivialCube(RealmStone.STONE_ROCK);
        blockModelGenerators.createTrivialCube(RealmStone.STONEBRICK);





        blockModelGenerators.createTrivialCube(RealmChalk.chalk);
        blockModelGenerators.createTrivialCube(RealmChalk.chalk1);
        blockModelGenerators.createTrivialCube(RealmChalk.chalk2);
        blockModelGenerators.createTrivialCube(RealmChalk.chalk5);
        blockModelGenerators.createTrivialCube(RealmChalk.chalk6);
        blockModelGenerators.createTrivialCube(RealmChalk.aged_chalk_brick);
        blockModelGenerators.createTrivialCube(RealmChalk.aged_chalk_stone);
        blockModelGenerators.createTrivialCube(RealmChalk.aged_chalk_rock);
        blockModelGenerators.createTrivialCube(RealmChalk.aged_chalk_weather_stone);
        blockModelGenerators.createTrivialCube(RealmChalk.highchalk);
        blockModelGenerators.createTrivialCube(RealmChalk.moon_chalk);





        reaLM48.slab(RealmChalk.aged_chalk_slab);
        reaLM48.wall(RealmChalk.aged_chalk_wall);




        realm44.slab(RealmChalk.aged_chalk_stone_rock_slab);









        realm11.slab(RealmChalk.chalk1_3);
        realm12.slab(RealmChalk.chalk0_3);
        realm13.slab(RealmChalk.chalk4_s);

        realm51.wall(RealmChalk.chalk_hollow_wall);
        realm51.slab(RealmChalk.chalk_hollow_slab);



        realm52.wall(RealmChalk.dark_chalk_wall);
        realm52.slab(RealmChalk.dark_chalk_slab);

        realm53.wall(RealmChalk.chalk_field_wall);

        realm54.slab(RealmNorite.norite_slab);
        realm54.wall(RealmNorite.norite_wall);



        //slate
        realm55.slab(RealmSlate.slate_slab);
        realm55.wall(RealmSlate.slate_wall);




        blockModelGenerators.createTrivialCube(RealmDesert.desert_stone);
        blockModelGenerators.createTrivialCube(RealmDesert.desert_stone1);
        blockModelGenerators.createTrivialCube(RealmDesert.desert_stone2);
        blockModelGenerators.createTrivialCube(RealmDesert.desert_stone3);
        blockModelGenerators.createTrivialCube(RealmDesert.desert_stone4);
        blockModelGenerators.createTrivialCube(RealmDesert.desert_stone_rock);
        blockModelGenerators.createTrivialCube(RealmDesert.desert_stone_rock1);
        blockModelGenerators.createTrivialCube(RealmDesert.desert_rock);
        blockModelGenerators.createTrivialCube(RealmDesert.desert_rock1);
        blockModelGenerators.createTrivialCube(RealmDesert.desert_rock2);







        blockModelGenerators.createTrivialCube(RealmRhyolite.rhyolite);
        blockModelGenerators.createTrivialCube(RealmRhyolite.rhyolite1);
        blockModelGenerators.createTrivialCube(RealmRhyolite.rhyolite_rock);
        blockModelGenerators.createTrivialCube(RealmRhyolite.rhyolite_ash_stone);
        blockModelGenerators.createTrivialCube(RealmRhyolite.rhyolite_weather_stone);
        blockModelGenerators.createTrivialCube(RealmRhyolite.rhyolite_age_wet);



















        blockModelGenerators.createTrivialBlock(Realm_logs.WINTER_OAK_LEAVES, TexturedModel.LEAVES);
        blockModelGenerators.createTrivialBlock(Realm_logs.DARK_SOUL_LEAVES, TexturedModel.LEAVES);
        blockModelGenerators.createTrivialBlock(Realm_logs.SUN_OAK_LEAVES, TexturedModel.LEAVES);
        blockModelGenerators.createTrivialBlock(Realm_logs.MITHRIL_LEAVES, TexturedModel.LEAVES);
        blockModelGenerators.createTrivialBlock(Realm_logs.WHITE_PINE_LEAVES, TexturedModel.LEAVES);
        blockModelGenerators.createTrivialBlock(Realm_logs.ESWELL_LEAVES, TexturedModel.LEAVES);
        blockModelGenerators.createTrivialBlock(Realm_logs.SHADOW_birch_LEAVES, TexturedModel.LEAVES);
        blockModelGenerators.createTrivialBlock(Realm_logs.BLOOD_oak_LEAVES, TexturedModel.LEAVES);
        blockModelGenerators.createTrivialBlock(Realm_logs.CORRUPT_BEECH_LEAVES, TexturedModel.LEAVES);
        blockModelGenerators.createTrivialBlock(Realm_logs.ESWELL_BIRCH_LEAVES, TexturedModel.LEAVES);


        blockModelGenerators.createTrivialCube(RealmMushroom.angel_mushroom);
        blockModelGenerators.createTrivialCube(RealmMushroom.marshmoon_mushroom);
        blockModelGenerators.createTrivialCube(RealmMushroom.dark_soul_mushroom);
        blockModelGenerators.createTrivialCube(RealmMushroom.poss_mushroom);
        blockModelGenerators.createTrivialCube(RealmMushroom.silver_mushroom);
        blockModelGenerators.createTrivialCube(RealmMushroom.mithril_mushroom);
        blockModelGenerators.createTrivialCube(RealmMushroom.orebloom);
        blockModelGenerators.createTrivialCube(RealmMushroom.mistbloom);
        blockModelGenerators.createTrivialCube(RealmMushroom.starspore);
        blockModelGenerators.createTrivialCube(RealmMushroom.deepgill);
        blockModelGenerators.createTrivialCube(RealmMushroom.murrow);
        blockModelGenerators.createTrivialCube(RealmMushroom.rootfern);
        blockModelGenerators.createTrivialCube(RealmMushroom.crystalcliff);
        blockModelGenerators.createTrivialCube(RealmMushroom.gowwisp);









        blockModelGenerators.createTrivialCube(RealmSlate.age_slate);



















        blockModelGenerators.createCropBlock(RealmBlocks.GOATFEED_CROP, CropBlock.AGE, 0,1,2,3,4,5,6,7);
        blockModelGenerators.createCropBlock(RealmBlocks.Gold_WHEAT, CropBlock.AGE, 0,1,2,3,4,5,6,7);
        blockModelGenerators.createCropBlock(RealmBlocks.DARK_SOUL_WHEAT, CropBlock.AGE, 0,1,2,3,4,5,6,7);
        blockModelGenerators.createCropBlock(RealmBlocks.BRIGHT_SILVER, CropBlock.AGE, 0,1,2,3,4,5,6,7);

        realm2.stairs(Realm_logs.DARK_SOUL_STAIRS);



        realm14.fence(RealmGranite.granite2_2);
        realm9.fence(Realm_logs.SUN_OAK_FENCE);
        realm12.fence(RealmChalk.chalk4_s1);
        realm15.fence(RealmLimestone.light_limestone2_2);








        realm1.slab(RealmStone.dark_stone_slab);
        realm7.slab(RealmStoneBrick.stone_Brick_11_slab);
        realm8.slab(RealmStoneBrick.stone_Brick_9_slab);
        realm10.slab(RealmStoneBrick.stone_Brick_2_slab);




        blockModelGenerators.createTrivialCube(RealmBlocks.MITHRIL_GLOW);
        blockModelGenerators.createTrivialCube(RealmBlocks.DARK_SOUL_GLOW);
        blockModelGenerators.createTrivialCube(RealmBlocks.GOLD_LIGHT_GLOW);













        blockModelGenerators.createTrivialCube(RealmStone.deep_age_stone);
        blockModelGenerators.createTrivialCube(RealmStone.gloomrock_stone);
        blockModelGenerators.createTrivialCube(RealmStone.AGED_LIGHT_STONE);
        blockModelGenerators.createTrivialCube(RealmStone.AGED_STONE_BRICK2);
        blockModelGenerators.createTrivialCube(RealmStone.AGED_STONE_BRICK1);
        blockModelGenerators.createTrivialCube(RealmStone.AGED_STONE_BRICK);
        blockModelGenerators.createTrivialCube(RealmStone.stone_brick5);
        blockModelGenerators.createTrivialCube(RealmStone.stone_brick4);
        blockModelGenerators.createTrivialCube(RealmStone.stone_brick_m1);
        blockModelGenerators.createTrivialCube(RealmStone.stone_brick_m);
        blockModelGenerators.createTrivialCube(RealmStone.stone_age);
        blockModelGenerators.createTrivialCube(RealmStone.stone);
        blockModelGenerators.createTrivialCube(RealmStone.stone1);
        blockModelGenerators.createTrivialCube(RealmStone.stone2);
        blockModelGenerators.createTrivialCube(RealmStone.stone3);
        blockModelGenerators.createTrivialCube(RealmStone.stone_1);
        blockModelGenerators.createTrivialCube(RealmStone.stone_2);
        blockModelGenerators.createTrivialCube(RealmStone.stone_3);
        blockModelGenerators.createTrivialCube(RealmStone.stone_4);
        blockModelGenerators.createTrivialCube(RealmStone.stone_5);
        blockModelGenerators.createTrivialCube(RealmStone.stormstone);
        blockModelGenerators.createTrivialCube(RealmStone.stonecrest);
        blockModelGenerators.createTrivialCube(RealmStone.stonefall);
        blockModelGenerators.createTrivialCube(RealmStone.stonepeak);
        blockModelGenerators.createTrivialCube(RealmStone.coldpeak);
        blockModelGenerators.createTrivialCube(RealmStone.cloudpeak);
        blockModelGenerators.createTrivialCube(RealmStone.blackstone);
        blockModelGenerators.createTrivialCube(RealmStone.dark_red_stone);
        blockModelGenerators.createTrivialCube(RealmStone.dark_red_rock);
        blockModelGenerators.createTrivialCube(RealmStone.dark_stone_red);
        blockModelGenerators.createTrivialCube(RealmStone.red_stone);
        blockModelGenerators.createTrivialCube(RealmStone.red_stone1);
        blockModelGenerators.createTrivialCube(RealmStone.light_red_stone);
        blockModelGenerators.createTrivialCube(RealmStone.STONE_DEEP_ROCK);
        blockModelGenerators.createTrivialCube(RealmStone.STONE_DEEP_ROCK1);
        blockModelGenerators.createTrivialCube(RealmStone.WHITE_STONE);
        blockModelGenerators.createTrivialCube(RealmStone.rock_stone1);
        blockModelGenerators.createTrivialCube(RealmStone.weather_aged_stone);
        blockModelGenerators.createTrivialCube(RealmStone.weather_aged_stone_brick);
        blockModelGenerators.createTrivialCube(RealmStone.worm_aged_stone_rock);
        blockModelGenerators.createTrivialCube(RealmStone.worm_aged_stone);
        blockModelGenerators.createTrivialCube(RealmStone.worm_aged_stone_brick);
        blockModelGenerators.createTrivialCube(RealmStone.worm_light_andesite_stone);
        blockModelGenerators.createTrivialCube(RealmStone.worm_light_andesite_stone_rock);
        blockModelGenerators.createTrivialCube(RealmStone.weather_andesite_stone_brick);
        blockModelGenerators.createTrivialCube(RealmStone.weather_dark_limestone_rock);
        blockModelGenerators.createTrivialCube(RealmStone.weather_dark_limestone_stone);
        blockModelGenerators.createTrivialCube(RealmStone.weather_dark_limestone_stone_brick);
        blockModelGenerators.createTrivialCube(RealmStone.mugearite_rock);









        blockModelGenerators.createTrivialCube(RealmStone.dark_rock);
        blockModelGenerators.createTrivialCube(RealmStone.dark_rock1);
        blockModelGenerators.createTrivialCube(RealmStone.dark_rock2);
        blockModelGenerators.createTrivialCube(RealmStone.rock_stone);
        blockModelGenerators.createTrivialCube(RealmStone.deep_stone);
        blockModelGenerators.createTrivialCube(RealmStone.deep_stone1);
        blockModelGenerators.createTrivialCube(RealmStone.deep_black_stone);
        blockModelGenerators.createTrivialCube(RealmStone.DARK_STONE_evil);
        blockModelGenerators.createTrivialCube(RealmStone.DARK_STONE_DEEP);
        blockModelGenerators.createTrivialCube(RealmStone.DARK_STONE_DEEP_BRICK);
        blockModelGenerators.createTrivialCube(RealmStone.DARK_STONE_DEEP_BRICK1);
        blockModelGenerators.createTrivialCube(RealmStone.dark_stonebrick);
        blockModelGenerators.createTrivialCube(RealmStone.STONE_ROCK1);
        blockModelGenerators.createTrivialCube(RealmStone.STONE_ROCK_n);
        blockModelGenerators.createTrivialCube(RealmStone.STONE_ROCK_n1);
        blockModelGenerators.createTrivialCube(RealmStone.gorvask_stone);




        realm24.slab(RealmBlocks.epic_wool_slab);
        realm25.slab(RealmBlocks.elder_wool_slab);
        realm25.stairs(RealmBlocks.elder_wool_stair);
        realm25.wall(RealmBlocks.elder_wool_wall);
        realm26.slab(RealmBlocks.woolforge_wool_slab);
        realm26.stairs(RealmBlocks.woolforge_wool_stair);
        realm27.slab(RealmBlocks.silverfleece_wool_slab);
        realm27.stairs(RealmBlocks.silverfleece_wool_stair);
        realm27.wall(RealmBlocks.silverfleece_wool_wall);
        realm28.slab(RealmBlocks.dark_star_wool_slab);
        realm28.stairs(RealmBlocks.dark_star_wool_stair);
        realm32.stairs(RealmBlocks.ironfleece_stair);
        realm33.stairs(RealmBlocks.runefleece_stair);
        realm34.stairs(RealmBlocks.caverwool_stair);
        realm35.stairs(RealmBlocks.hearthwool_stair);
        realm36.stairs(Realm_logs.ancient_oak_stair);
        realm38.slab(RealmStone.red_weather_limestone_slab);
        realm38.wall(RealmStone.red_weather_limestone_wall);
        realm39.slab(RealmStone.red_aged_limestone_slab);
        realm40.slab(RealmStone.weather_dark_limestone_slab);
        realm41.slab(RealmStone.weather_aged_stone_rock_slab);
        realm42.slab(RealmLimestone.aged_mithril_limestone_brick_slab);
        realm43.slab(RealmLimestone.weather_mithril_limestone_slab);
        realm43.fence(RealmLimestone.weather_mithril_limestone_fence);
        realm43.wall(RealmLimestone.weather_mithril_limestone_wall);
        realm50.wall(RealmLimestone.aged_wet_limestone_stone_wall);



        blockModelGenerators.createTrivialCube(RealmBlocks.evil_wool);
        blockModelGenerators.createTrivialCube(RealmBlocks.moss_wool);
        blockModelGenerators.createTrivialCube(RealmBlocks.mithril_wool);
        blockModelGenerators.createTrivialCube(RealmBlocks.dark_under_wool);










        blockModelGenerators.createTrivialCube(RealmGranite.granite_rock);
        blockModelGenerators.createTrivialCube(RealmGranite.granite_rock1);
        blockModelGenerators.createTrivialCube(RealmGranite.granite_rock2);
        blockModelGenerators.createTrivialCube(RealmGranite.granite);
        blockModelGenerators.createTrivialCube(RealmGranite.granite3);
        blockModelGenerators.createTrivialCube(RealmGranite.granite4);
        blockModelGenerators.createTrivialCube(RealmGranite.weather_granite_stone);
        blockModelGenerators.createTrivialCube(RealmGranite.weather_granite_rock);



        realm45.slab(RealmGranite.granite_stone_rock_slab);










        //andesite
        blockModelGenerators.createTrivialCube(RealmStone.weather_andesite_stone);
        blockModelGenerators.createTrivialCube(RealmStone.weather_andesite_stone_rock);
        blockModelGenerators.createTrivialCube(RealmStone.light_andesite_stone_rock);
        blockModelGenerators.createTrivialCube(RealmStone.light_andesite_stone);
        blockModelGenerators.createTrivialCube(RealmStone.weather_red_light_andesite_stone);
        blockModelGenerators.createTrivialCube(RealmStone.weather_red_light_andesite_stone_rock);











        blockModelGenerators.createTrivialCube(RealmStone.MITHRIL_STONE1);
        blockModelGenerators.createTrivialCube(RealmStone.MITHRIL_STONE2);
        blockModelGenerators.createTrivialCube(RealmStone.MITHRIL_COBBLE2);
        blockModelGenerators.createTrivialCube(RealmStone.MOSS_FORGE);
        blockModelGenerators.createTrivialCube(RealmStone.GOLD_COBBLE);
        blockModelGenerators.createTrivialCube(RealmStone.DARK_SOUL_COBBLE);



        blockModelGenerators.createTrivialCube(RealmStone.DARK_SOUL_STONE_RUNE);
        blockModelGenerators.createTrivialCube(Realm_Ruins.STONE_RUNE);
        blockModelGenerators.createTrivialCube(Realm_Ruins.DEEP_STONE_RUNE);
        blockModelGenerators.createTrivialCube(Realm_Ruins.MITHRIL_RUNE1);



        realm6.slab(RealmStone.MITHRIL_COBBLE1_SLAB);


        realm5.slab(RealmStone.MITHRIL_COBBLE_SLAB);

        realm23.slab(RealmStone.LAVA_STONE_SLAB);
        realm23.fence(RealmStone.LAVA_STONE_FENCE);



        realm14.slab(RealmGranite.granite2_1);




        realm4.slab(RealmStone.MITHRIL_STONE_SLAB);


        realm20.fence(Realm_logs.WINTER_OAK_FENCE);


        realm20.wall(Realm_logs.WINTER_OAK_wall);



       realm3.stairs(RealmStone.BLACKSTONE1_STAIR);

       realm16.slab(RealmGranite.Granite5_slab);



       realm16.fence(RealmGranite.granite5_fence);
       realm17.fence(Realm_logs.SHADOW_PINE_FENCE);
       realm18.fence(Realm_logs.BURN_BIRCH_fence);
       realm42.fence(RealmLimestone.aged_mithril_limestone_brick_fence);

       blockModelGenerators.createTrivialCube(RealmStone.BLACKSTONE2);






       blockModelGenerators.createTrivialCube(RealmStone.weather_stone_rock);
        blockModelGenerators.createTrivialCube(RealmStoneBrick.stone_Brick);
        blockModelGenerators.createTrivialCube(RealmStoneBrick.stone_Brick1);
        blockModelGenerators.createTrivialCube(RealmStoneBrick.stone_Brick2);
        blockModelGenerators.createTrivialCube(RealmStoneBrick.stone_Brick2_1);
        blockModelGenerators.createTrivialCube(RealmStoneBrick.stone_Brick2_2);
        blockModelGenerators.createTrivialCube(RealmStoneBrick.stone_Brick_1);
        blockModelGenerators.createTrivialCube(RealmStoneBrick.stone_Brick_3);
        blockModelGenerators.createTrivialCube(RealmStoneBrick.stone_Brick_4);
        blockModelGenerators.createTrivialCube(RealmStoneBrick.stone_Brick_5);
        blockModelGenerators.createTrivialCube(RealmStoneBrick.stone_Brick_6);
        blockModelGenerators.createTrivialCube(RealmStoneBrick.stone_Brick_7);
        blockModelGenerators.createTrivialCube(RealmStoneBrick.stone_Brick_8);
        blockModelGenerators.createTrivialCube(RealmStoneBrick.stone_Brick_10);



        blockModelGenerators.createTrivialCube(RealmTuff.tuff_brick);
        blockModelGenerators.createTrivialCube(RealmTuff.tuff_brick1);
        blockModelGenerators.createTrivialCube(RealmTuff.tuff_brick2);
        blockModelGenerators.createTrivialCube(RealmTuff.tuff_brick3);
        blockModelGenerators.createTrivialCube(RealmTuff.tuff_brick4);


        blockModelGenerators.createTrivialCube(RealmTuff.tuff1);
        blockModelGenerators.createTrivialCube(RealmTuff.tuff2);
        blockModelGenerators.createTrivialCube(RealmTuff.tuff3);




        blockModelGenerators.createTrivialCube(RealmStone.dark_stone);
        blockModelGenerators.createTrivialCube(RealmStone.dark_stone2);
        blockModelGenerators.createTrivialCube(RealmStone.dark_weather_stone);
        blockModelGenerators.createTrivialCube(RealmStone.black_weather_stone_brick);
        blockModelGenerators.createTrivialCube(RealmStone.black_weather_stone);
        blockModelGenerators.createTrivialCube(RealmStone.aged_weather_stone);
        blockModelGenerators.createTrivialCube(RealmStone.aged_weather_stone_brick);
        blockModelGenerators.createTrivialCube(RealmStone.red_weather_stone_brick);
        blockModelGenerators.createTrivialCube(RealmStone.red_weather_stone);
        blockModelGenerators.createTrivialCube(RealmStone.weather_red_stone);
        blockModelGenerators.createTrivialCube(RealmStone.weather_red_stone_brick);
        blockModelGenerators.createTrivialCube(RealmStone.deep_stone2);
        blockModelGenerators.createTrivialCube(RealmStone.dark_brick);
































    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(RealmItems.DARK_APPLE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(RealmItems.SILVER_APPLE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(RealmItems.AURORA_INGOT, ModelTemplates.FLAT_ITEM);










    }


}

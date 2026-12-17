package dev.west.realnmod.datagen;

import dev.west.realnmod.block.*;
import dev.west.realnmod.block.custom.RealmSlab;
import dev.west.realnmod.tag.RealmTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.client.multiplayer.chat.report.ReportEnvironment;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;


import java.util.concurrent.CompletableFuture;

public class RealmTagProvider extends FabricTagsProvider.BlockTagsProvider {
    public RealmTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(RealmBlocks.getRK(RealmBlocks.BLACKIRON_SHARDS_BLOCK))
                .add(RealmBlocks.getRK(RealmBlocks.EVIL_SHARDS))
                .add(RealmBlocks.getRK(RealmBlocks.MITHRIL_SHARDS))
                .add(RealmBlocks.getRK(RealmBlocks.LARGE_MITHRIL_SHARDS))
                .add(RealmBlocks.getRK(RealmBlocks.VORYN_SHARDS))
                .add(RealmBlocks.getRK(RealmBlocks.SYLVARITE))
                .add(RealmBlocks.getRK(RealmBlocks.BERYLUV))
                .add(RealmBlocks.getRK(RealmBlocks.QUARTZON))
                .add(RealmBlocks.getRK(RealmBlocks.SYLVARITE_BLOCK))
                .add(RealmBlocks.getRK(RealmBlocks.glizz_BLOCK))
                .add(RealmBlocks.getRK(RealmBlocks.RAMMER_BLOCK))
                .add(RealmBlocks.getRK(RealmBlocks.BEIGE_BLOCK))
                .add(RealmBlocks.getRK(RealmBlocks.DAZZLING_CRYSTAL))
                .add(RealmBlocks.getRK(RealmBlocks.ANORITE_BLOCK))
                .add(RealmBlocks.getRK(RealmBlocks.ANORITE))
                .add(RealmBlocks.getRK(RealmBlocks.AURORA_BLOCK))
                .add(RealmBlocks.getRK(RealmBlocks.AURORA_crystal))
                .add(RealmBlocks.getRK(RealmBlocks.CRYSTAlTA_BLOCK))
                .add(RealmBlocks.getRK(RealmBlocks.crystalta_crystal))
                .add(RealmBlocks.getRK(RealmBlocks.KHROT_BLOCK))








                .add(RealmBlocks.getRK(RealmBlocks.MITHRIL_GLOW))
                .add(RealmBlocks.getRK(RealmBlocks.DARK_SOUL_GLOW))
                .add(RealmBlocks.getRK(RealmBlocks.GOLD_LIGHT_GLOW));







        tag(BlockTags.IRON_ORES)
                .add(RealmBlocks.getRK(RealmBlocks.eclipse_iron_ORE))
                .add(RealmBlocks.getRK(RealmBlocks.nightiron_ORE))
                .add(RealmBlocks.getRK(RealmBlocks.mancite_ORE))
                .add(RealmBlocks.getRK(RealmBlocks.manacite_ORE))
                .add(RealmBlocks.getRK(RealmBlocks.VOID_CRYSTAL_ORE))
                .add(RealmBlocks.getRK(RealmBlocks.THAUMITE_ORE))
                .add(RealmBlocks.getRK(RealmBlocks.evermetal_ORE))
                .add(RealmBlocks.getRK(RealmBlocks.embercrystal_ORE))
                .add(RealmBlocks.getRK(RealmBlocks.MOON_STEEL_ORE))
                .add(RealmBlocks.getRK(RealmBlocks.BLACK_steel_ORE))
                .add(RealmBlocks.getRK(RealmBlocks.UBLESE_ORE))
                .add(RealmBlocks.getRK(RealmBlocks.GRIZZ_ORE))
                .add(RealmBlocks.getRK(RealmBlocks.BLACKIRON_ORE))
                .add(RealmBlocks.getRK(RealmBlocks.SUN_ORE))
                .add(RealmBlocks.getRK(RealmBlocks.SILVER_ORE))
                .add(RealmBlocks.getRK(RealmBlocks.TIN_ORE))
                .add(RealmBlocks.getRK(RealmBlocks.MITHRIL_ORE));






        tag(RealmTags.BLOCK.steel)
                .add(RealmStone.getRK(RealmStone.dark_stone_steel))
                .add(RealmStone.getRK(RealmStone.dark_steel));










        tag(RealmTags.BLOCK.evil_ice)
                .add(RealmBlocks.getRK(RealmBlocks.brown_ash_block))
                .add(RealmBlocks.getRK(RealmBlocks.ash_ice_block));



















        tag(RealmTags.BLOCK.LIMESTONE)
                .add(RealmLimestone.getRK(RealmLimestone.dark_limestone_red_age))
                .add(RealmLimestone.getRK(RealmLimestone.light_age_limestone))
                .add(RealmLimestone.getRK(RealmLimestone.age_wet_stone_limestone))
                .add(RealmLimestone.getRK(RealmLimestone.dark_limestone_black))
                .add(RealmLimestone.getRK(RealmLimestone.dark_limestone_red))
                .add(RealmLimestone.getRK(RealmLimestone.age_green_light_limestone))
                .add(RealmLimestone.getRK(RealmLimestone.age_green_limestone))
                .add(RealmLimestone.getRK(RealmLimestone.green_limestone))
                .add(RealmLimestone.getRK(RealmLimestone.red_limestone3))
                .add(RealmLimestone.getRK(RealmLimestone.red_limestone2))
                .add(RealmLimestone.getRK(RealmLimestone.red_limestone1))
                .add(RealmLimestone.getRK(RealmLimestone.aged_dark_limestone_yellow))
                .add(RealmLimestone.getRK(RealmLimestone.weather_dark_limestone_yellow))
                .add(RealmLimestone.getRK(RealmLimestone.dark_limestone_yellow))
                .add(RealmLimestone.getRK(RealmLimestone.weather_mithril_limestone))
                .add(RealmLimestone.getRK(RealmLimestone.aged_mithril_limestone_brick))
                .add(RealmLimestone.getRK(RealmLimestone.old_mithril_limestone))
                .add(RealmLimestone.getRK(RealmLimestone.aged_wet_limestone_stone_brick))
                .add(RealmLimestone.getRK(RealmLimestone.aged_wet_limestone_stone))
                .add(RealmLimestone.getRK(RealmLimestone.weather_limestone_stone))
                .add(RealmLimestone.getRK(RealmLimestone.weather_limestone_brick))
                .add(RealmLimestone.getRK(RealmLimestone.old_limestone2))
                .add(RealmLimestone.getRK(RealmLimestone.old_limestone1))
                .add(RealmLimestone.getRK(RealmLimestone.old_limestone))
                .add(RealmLimestone.getRK(RealmLimestone.old_limestone_wet))
                .add(RealmLimestone.getRK(RealmLimestone.old_limemithirl_wet))
                .add(RealmLimestone.getRK(RealmLimestone.light_limestone1))
                .add(RealmLimestone.getRK(RealmLimestone.light_limestone))
                .add(RealmLimestone.getRK(RealmLimestone.limestone))
                .add(RealmLimestone.getRK(RealmLimestone.limestone3))
                .add(RealmLimestone.getRK(RealmLimestone.limestone2))
                .add(RealmLimestone.getRK(RealmLimestone.limestone1))
                .add(RealmLimestone.getRK(RealmLimestone.limestone4))
                .add(RealmLimestone.getRK(RealmLimestone.limestone5))
                .add(RealmLimestone.getRK(RealmLimestone.limestone6))
                .add(RealmLimestone.getRK(RealmLimestone.limestone7))
                .add(RealmLimestone.getRK(RealmLimestone.limestone9))
                .add(RealmLimestone.getRK(RealmLimestone.aged_limestone))
                .add(RealmLimestone.getRK(RealmLimestone.aged_limestone1))
                .add(RealmLimestone.getRK(RealmLimestone.aged_limestone2))
                .add(RealmLimestone.getRK(RealmLimestone.aged_limestone3))
                .add(RealmLimestone.getRK(RealmLimestone.aged_limestone4))
                .add(RealmLimestone.getRK(RealmLimestone.aged_limestone5))
                .add(RealmLimestone.getRK(RealmLimestone.aged_limestone_brick1))
                .add(RealmLimestone.getRK(RealmLimestone.aged_limestone_brick2))
                .add(RealmLimestone.getRK(RealmLimestone.aged_limestone_brick3))
                .add(RealmLimestone.getRK(RealmLimestone.aged_limestone_brick))
                .add(RealmLimestone.getRK(RealmLimestone.aged_red_limestone_stone))
                .add(RealmLimestone.getRK(RealmLimestone.aged_weather_red_limestone_stone))
                .add(RealmLimestone.getRK(RealmLimestone.red_limestone));





        tag(RealmTags.BLOCK.CHALK)
                .add(RealmChalk.getRK(RealmChalk.chalk_hollow))
                .add(RealmChalk.getRK(RealmChalk.moon_chalk))
                .add(RealmChalk.getRK(RealmChalk.highchalk))
                .add(RealmChalk.getRK(RealmChalk.aged_chalk_weather_stone))
                .add(RealmChalk.getRK(RealmChalk.aged_chalk_wall))
                .add(RealmChalk.getRK(RealmChalk.aged_chalk_slab))
                .add(RealmChalk.getRK(RealmChalk.aged_chalk_rock))
                .add(RealmChalk.getRK(RealmChalk.aged_chalk_stone_rock))
                .add(RealmChalk.getRK(RealmChalk.aged_chalk_stone))
                .add(RealmChalk.getRK(RealmChalk.aged_chalk))
                .add(RealmChalk.getRK(RealmChalk.aged_chalk_brick))
                .add(RealmChalk.getRK(RealmChalk.chalk6))
                .add(RealmChalk.getRK(RealmChalk.chalk1_3))
                .add(RealmChalk.getRK(RealmChalk.chalk_3))
                .add(RealmChalk.getRK(RealmChalk.chalk5))
                .add(RealmChalk.getRK(RealmChalk.chalk4))
                .add(RealmChalk.getRK(RealmChalk.chalk2))
                .add(RealmChalk.getRK(RealmChalk.chalk1))
                .add(RealmChalk.getRK(RealmChalk.chalk));


tag(RealmTags.BLOCK.desert)
        .add(RealmDesert.getRK(RealmDesert.desert_stone_rock1))
        .add(RealmDesert.getRK(RealmDesert.desert_stone_rock))
        .add(RealmDesert.getRK(RealmDesert.desert_stone4))
        .add(RealmDesert.getRK(RealmDesert.desert_stone3))
        .add(RealmDesert.getRK(RealmDesert.desert_stone2))
        .add(RealmDesert.getRK(RealmDesert.desert_stone1))
        .add(RealmDesert.getRK(RealmDesert.desert_rock))
        .add(RealmDesert.getRK(RealmDesert.desert_rock1))
        .add(RealmDesert.getRK(RealmDesert.desert_rock2))
        .add(RealmDesert.getRK(RealmDesert.desert_stone));




   tag(RealmTags.BLOCK.glowstone)
           .add(RealmBlocks.getRK(RealmBlocks.duraglow))
           .add(RealmBlocks.getRK(RealmBlocks.everglow_stone))
           .add(RealmBlocks.getRK(RealmBlocks.lythiel_stone))
           .add(RealmBlocks.getRK(RealmBlocks.silvaris))
           .add(RealmBlocks.getRK(RealmBlocks.goldfire_gem))
           .add(RealmBlocks.getRK(RealmBlocks.gleamrock));







    tag(RealmTags.BLOCK.rhyoite)
            .add(RealmRhyolite.getRK(RealmRhyolite.rhyolite_age_wet))
            .add(RealmRhyolite.getRK(RealmRhyolite.rhyolite_weather_stone))
            .add(RealmRhyolite.getRK(RealmRhyolite.rhyolite_ash_stone))
            .add(RealmRhyolite.getRK(RealmRhyolite.rhyolite_rock))
            .add(RealmRhyolite.getRK(RealmRhyolite.rhyolite1))
            .add(RealmRhyolite.getRK(RealmRhyolite.rhyolite));



    tag(RealmTags.BLOCK.granite)
            .add(RealmGranite.getRK(RealmGranite.granite_stone_rock))
            .add(RealmGranite.getRK(RealmGranite.weather_granite_rock))
            .add(RealmGranite.getRK(RealmGranite.weather_granite_stone))
            .add(RealmGranite.getRK(RealmGranite.Granite5_slab))
            .add(RealmGranite.getRK(RealmGranite.granite5))
            .add(RealmGranite.getRK(RealmGranite.granite4))
            .add(RealmGranite.getRK(RealmGranite.granite3))
            .add(RealmGranite.getRK(RealmGranite.granite))
            .add(RealmGranite.getRK(RealmGranite.granite2))
            .add(RealmGranite.getRK(RealmGranite.granite_rock1))
            .add(RealmGranite.getRK(RealmGranite.granite_rock));





    tag(RealmTags.BLOCK.slate)
            .add(RealmSlate.getRK(RealmSlate.slate_wall))
            .add(RealmSlate.getRK(RealmSlate.age_slate))
            .add(RealmSlate.getRK(RealmSlate.slate));




    tag(RealmTags.BLOCK.norite)
            .add(RealmNorite.getRK(RealmNorite.norite_slab))
            .add(RealmNorite.getRK(RealmNorite.norite_wall))
            .add(RealmNorite.getRK(RealmNorite.norite));




    tag(BlockTags.SLABS)
            .add(RealmStone.getRK(RealmStone.muddy_granite_slab))
            .add(RealmLimestone.getRK(RealmLimestone.dark_limestone_red_age_slab))
            .add(RealmLimestone.getRK(RealmLimestone.dark_limestone_red_slab))
            .add(RealmLimestone.getRK(RealmLimestone.old_limestone_wet_slab))
            .add(RealmLimestone.getRK(RealmLimestone.old_limemithirl_wet_slab))
            .add(RealmSiltstone.getRK(RealmSiltstone.weather_siltstone_slab))
            .add(RealmSiltstone.getRK(RealmSiltstone.siltstone_slab))
            .add(RealmSlate.getRK(RealmSlate.slate_slab))
            .add(RealmNorite.getRK(RealmNorite.norite_slab))
            .add(RealmChalk.getRK(RealmChalk.dark_chalk_slab))
            .add(RealmChalk.getRK(RealmChalk.chalk_hollow_slab))
            .add(RealmLimestone.getRK(RealmLimestone.weather_dark_limestone_yellow_slab))
            .add(RealmLimestone.getRK(RealmLimestone.aged_dark_limestone_yellow_slab))
            .add(RealmGranite.getRK(RealmGranite.granite_stone_rock_slab))
            .add(RealmChalk.getRK(RealmChalk.aged_chalk_stone_rock_slab))
            .add(RealmLimestone.getRK(RealmLimestone.weather_mithril_limestone_slab))
            .add(RealmLimestone.getRK(RealmLimestone.aged_mithril_limestone_brick_slab))
            .add(RealmStone.getRK(RealmStone.weather_aged_stone_rock_slab))
            .add(RealmStone.getRK(RealmStone.weather_dark_limestone_slab))
            .add(RealmStone.getRK(RealmStone.red_aged_limestone_slab))
            .add(RealmStone.getRK(RealmStone.red_weather_limestone_slab))
            .add(RealmStone.getRK(RealmStone.dark_stone4_slab))
            .add(RealmBlocks.getRK(RealmBlocks.dark_star_wool_slab))
            .add(RealmBlocks.getRK(RealmBlocks.silverfleece_wool_slab))
            .add(RealmBlocks.getRK(RealmBlocks.elder_wool_slab))
            .add(RealmBlocks.getRK(RealmBlocks.epic_wool_slab))
            .add(RealmStone.getRK(RealmStone.LAVA_STONE_SLAB))
            .add(RealmStone.getRK(RealmStone.AGED_STONE_SLAB))
            .add(Realm_logs.getRK(Realm_logs.BURN_BIRCH_SLAB))
            .add(RealmStone.getRK(RealmStone.STONE_ROCK2_SLAB))
            .add(RealmLimestone.getRK(RealmLimestone.light_limestone2_1))
            .add(RealmGranite.getRK(RealmGranite.granite2_1))
            .add(RealmChalk.getRK(RealmChalk.chalk0_3))
            .add(RealmChalk.getRK(RealmChalk.chalk1_3));





    tag(BlockTags.WALLS)
            .add(RealmStone.getRK(RealmStone.muddy_granite_wall))
            .add(RealmLimestone.getRK(RealmLimestone.green_limestone_wall))
            .add(RealmLimestone.getRK(RealmLimestone.dark_limestone_red_age_wall))
            .add(RealmLimestone.getRK(RealmLimestone.dark_limestone_red_wall))
            .add(RealmLimestone.getRK(RealmLimestone.old_limemithirl_wet_wall))
            .add(RealmLimestone.getRK(RealmLimestone.old_limestone_wet_wall))
            .add(RealmSiltstone.getRK(RealmSiltstone.weather_siltstone_wall))
            .add(RealmSiltstone.getRK(RealmSiltstone.siltstone_wall))
            .add(RealmSlate.getRK(RealmSlate.slate_wall))
            .add(RealmNorite.getRK(RealmNorite.norite_wall))
            .add(RealmChalk.getRK(RealmChalk.chalk_field_wall))
            .add(RealmChalk.getRK(RealmChalk.dark_chalk_wall))
            .add(RealmChalk.getRK(RealmChalk.chalk_hollow_wall))
            .add(RealmLimestone.getRK(RealmLimestone.aged_wet_limestone_stone_wall))
            .add(RealmLimestone.getRK(RealmLimestone.old_limestone_wall))
            .add(RealmLimestone.getRK(RealmLimestone.aged_dark_limestone_yellow_wall))
            .add(RealmLimestone.getRK(RealmLimestone.weather_mithril_limestone_wall))
            .add(RealmStone.getRK(RealmStone.red_weather_limestone_wall))
            .add(RealmStone.getRK(RealmStone.dark_stone4_wall))
            .add(RealmBlocks.getRK(RealmBlocks.silverfleece_wool_wall))
            .add(RealmBlocks.getRK(RealmBlocks.elder_wool_wall))
            .add(Realm_logs.getRK(Realm_logs.ESWELL_BIRCH_WALL))
            .add(Realm_logs.getRK(Realm_logs.WINTER_OAK_wall))
            .add(Realm_logs.getRK(Realm_logs.BURN_BIRCH_WALL))
            .add(RealmStone.getRK(RealmStone.STONE_ROCK2_WALL));




    tag(RealmTags.BLOCK.andesite)
            .add(RealmStone.getRK(RealmStone.weather_andesite_stone_brick))
            .add(RealmStone.getRK(RealmStone.worm_light_andesite_stone_rock))
            .add(RealmStone.getRK(RealmStone.worm_light_andesite_stone))
            .add(RealmStone.getRK(RealmStone.weather_red_light_andesite_stone_rock))
            .add(RealmStone.getRK(RealmStone.weather_red_light_andesite_stone))
            .add(RealmStone.getRK(RealmStone.light_andesite_stone))
            .add(RealmStone.getRK(RealmStone.light_andesite_stone_rock))
            .add(RealmStone.getRK(RealmStone.weather_andesite_stone_rock))
            .add(RealmStone.getRK(RealmStone.weather_andesite_stone));




       tag(RealmTags.BLOCK.siltstone)
               .add(RealmSiltstone.getRK(RealmSiltstone.weather_siltstone_slab))
               .add(RealmSiltstone.getRK(RealmSiltstone.weather_siltstone_wall))
               .add(RealmSiltstone.getRK(RealmSiltstone.weather_siltstone))
               .add(RealmSiltstone.getRK(RealmSiltstone.siltstone_age))
               .add(RealmSiltstone.getRK(RealmSiltstone.siltstone_wall))
               .add(RealmSiltstone.getRK(RealmSiltstone.siltstone_slab))
               .add(RealmSiltstone.getRK(RealmSiltstone.siltstone));







        tag(RealmTags.BLOCK.STONE)
                .add(RealmStone.getRK(RealmStone.muddy_granite))
                .add(RealmStone.getRK(RealmStone.mugearite_rock))
                .add(RealmStone.getRK(RealmStone.gloomrock_stone))
                .add(RealmStone.getRK(RealmStone.deep_age_stone))
                .add(RealmStone.getRK(RealmStone.cloudpeak))
                .add(RealmStone.getRK(RealmStone.coldpeak))
                .add(RealmStone.getRK(RealmStone.stonepeak))
                .add(RealmStone.getRK(RealmStone.stonefall))
                .add(RealmStone.getRK(RealmStone.stonecrest))
                .add(RealmStone.getRK(RealmStone.stormstone))
                .add(RealmStone.getRK(RealmStone.dark_stone_red))
                .add(RealmStone.getRK(RealmStone.weather_stone_rock))
                .add(RealmStone.getRK(RealmStone.red_aged_limestone))
                .add(RealmStone.getRK(RealmStone.weather_dark_limestone_stone))
                .add(RealmStone.getRK(RealmStone.weather_dark_limestone_stone_brick))
                .add(RealmStone.getRK(RealmStone.weather_dark_limestone_rock))
                .add(RealmStone.getRK(RealmStone.weather_dark_limestone))
                .add(RealmStone.getRK(RealmStone.worm_aged_stone_brick))
                .add(RealmStone.getRK(RealmStone.worm_aged_stone))
                .add(RealmStone.getRK(RealmStone.worm_aged_stone_rock))
                .add(RealmStone.getRK(RealmStone.weather_aged_stone_brick))
                .add(RealmStone.getRK(RealmStone.weather_aged_stone))
                .add(RealmStone.getRK(RealmStone.dark_red_rock))
                .add(RealmStone.getRK(RealmStone.dark_red_stone))
                .add(RealmStone.getRK(RealmStone.blackstone))
                .add(RealmStone.getRK(RealmStone.black_weather_stone))
                .add(RealmStone.getRK(RealmStone.black_weather_stone_brick))
                .add(RealmStone.getRK(RealmStone.dark_weather_stone))
                .add(RealmStone.getRK(RealmStone.light_red_stone))
                .add(RealmStone.getRK(RealmStone.gorvask_stone))
                .add(RealmStone.getRK(RealmStone.LAVA_STONE_FENCE))
                .add(RealmStone.getRK(RealmStone.LAVA_STONE_SLAB))
                .add(RealmStone.getRK(RealmStone.AGED_STONE))
                .add(RealmStone.getRK(RealmStone.AGED_LIGHT_STONE))
                .add(RealmStone.getRK(RealmStone.AGED_STONE_BRICK))
                .add(RealmStone.getRK(RealmStone.AGED_STONE_BRICK1))
                .add(RealmStone.getRK(RealmStone.AGED_STONE_BRICK2))
                .add(RealmStone.getRK(RealmStone.aged_weather_stone))
                .add(RealmStone.getRK(RealmStone.aged_weather_stone_brick))
                .add(RealmStone.getRK(RealmStone.red_weather_stone_brick))
                .add(RealmStone.getRK(RealmStone.red_weather_stone))
                .add(RealmStone.getRK(RealmStone.weather_red_stone))
                .add(RealmStone.getRK(RealmStone.weather_red_stone_brick))
                .add(RealmStone.getRK(RealmStone.STONE_ROCK2_SLAB))
                .add(RealmStone.getRK(RealmStone.STONE_ROCK_n1))
                .add(RealmStone.getRK(RealmStone.STONE_ROCK_n))
                .add(RealmStone.getRK(RealmStone.STONE_ROCK))
                .add(RealmStone.getRK(RealmStone.STONE_ROCK2))
                .add(RealmStone.getRK(RealmStone.STONE_ROCK1))
                .add(Realm_Ruins.getRK(Realm_Ruins.DEEP_STONE_RUNE))
                .add(RealmStone.getRK(RealmStone.red_stone))
                .add(Realm_Ruins.getRK(Realm_Ruins.STONE_RUNE))
                .add(RealmTuff.getRK(RealmTuff.tuff_brick))
                .add(RealmTuff.getRK(RealmTuff.tuff_brick1))
                .add(RealmTuff.getRK(RealmTuff.tuff_brick2))
                .add(RealmTuff.getRK(RealmTuff.tuff_brick3))
                .add(RealmTuff.getRK(RealmTuff.tuff_brick4))
                .add(RealmTuff.getRK(RealmTuff.tuff1))
                .add(RealmTuff.getRK(RealmTuff.tuff2))
                .add(RealmTuff.getRK(RealmTuff.tuff3))
                .add(RealmStone.getRK(RealmStone.dark_brick))
                .add(RealmStone.getRK(RealmStone.dark_stone1))
                .add(RealmStone.getRK(RealmStone.dark_stone_slab))
                .add(RealmStone.getRK(RealmStone.dark_stone))
                .add(RealmStone.getRK(RealmStone.dark_stone2))
                .add(RealmStone.getRK(RealmStone.dark_stone4))
                .add(RealmStone.getRK(RealmStone.dark_rock))
                .add(RealmStone.getRK(RealmStone.dark_rock1))
                .add(RealmStone.getRK(RealmStone.dark_rock2))
                .add(RealmStone.getRK(RealmStone.deep_stone))
                .add(RealmStone.getRK(RealmStone.deep_stone1))
                .add(RealmStone.getRK(RealmStone.deep_stone2))
                .add(RealmStone.getRK(RealmStone.deep_black_stone))
                .add(RealmStone.getRK(RealmStone.DARK_STONE_evil))
                .add(RealmStone.getRK(RealmStone.rock_stone))
                .add(RealmStone.getRK(RealmStone.rock_stone1))
                .add(RealmStoneBrick.getRK(RealmStoneBrick.stone_Brick))
                .add(RealmStoneBrick.getRK(RealmStoneBrick.stone_Brick1))
                .add(RealmStoneBrick.getRK(RealmStoneBrick.stone_Brick2))
                .add(RealmStone.getRK(RealmStone.stone_brick4))
                .add(RealmStone.getRK(RealmStone.stone_brick5))
                .add(RealmStoneBrick.getRK(RealmStoneBrick.stone_Brick2_1))
                .add(RealmStoneBrick.getRK(RealmStoneBrick.stone_Brick2_2))
                .add(RealmStoneBrick.getRK(RealmStoneBrick.stone_Brick_1))
                .add(RealmStoneBrick.getRK(RealmStoneBrick.stone_Brick_2))
                .add(RealmStoneBrick.getRK(RealmStoneBrick.stone_Brick_3))
                .add(RealmStoneBrick.getRK(RealmStoneBrick.stone_Brick_4))
                .add(RealmStoneBrick.getRK(RealmStoneBrick.stone_Brick_5))
                .add(RealmStoneBrick.getRK(RealmStoneBrick.stone_Brick_6))
                .add(RealmStoneBrick.getRK(RealmStoneBrick.stone_Brick_7))
                .add(RealmStoneBrick.getRK(RealmStoneBrick.stone_Brick_8))
                .add(RealmStoneBrick.getRK(RealmStoneBrick.stone_Brick_9))
                .add(RealmStoneBrick.getRK(RealmStoneBrick.stone_Brick_10))
                .add(RealmStoneBrick.getRK(RealmStoneBrick.stone_Brick_11))
                .add(RealmStoneBrick.getRK(RealmStoneBrick.stone_Brick_11_slab))
                .add(RealmStoneBrick.getRK(RealmStoneBrick.stone_Brick_9_slab))
                .add(RealmStone.getRK(RealmStone.MITHRIL_STONE))
                .add(RealmStone.getRK(RealmStone.MITHRIL_STONE1))
                .add(RealmStone.getRK(RealmStone.MITHRIL_STONE2))
                .add(RealmStone.getRK(RealmStone.MITHRIL_COBBLE))
                .add(RealmStone.getRK(RealmStone.MITHRIL_COBBLE1))
                .add(RealmStone.getRK(RealmStone.MITHRIL_COBBLE2))
                .add(RealmStone.getRK(RealmStone.MITHRIL_COBBLE_SLAB))
                .add(RealmStoneBrick.getRK(RealmStoneBrick.stone_Brick_2_slab))
                .add(RealmStone.getRK(RealmStone.GOLD_COBBLE))
                .add(RealmStone.getRK(RealmStone.DARK_SOUL_COBBLE))
                .add(RealmStone.getRK(RealmStone.MOSS_FORGE))
                .add(RealmStone.getRK(RealmStone.BLACKSTONE1))
                .add(RealmStone.getRK(RealmStone.stone1))
                .add(RealmStone.getRK(RealmStone.stone3))
                .add(RealmStone.getRK(RealmStone.stone2))
                .add(RealmStone.getRK(RealmStone.stone_1))
                .add(RealmStone.getRK(RealmStone.stone_2))
                .add(RealmStone.getRK(RealmStone.stone_3))
                .add(RealmStone.getRK(RealmStone.stone_4))
                .add(RealmStone.getRK(RealmStone.stone_5))
                .add(RealmStone.getRK(RealmStone.stone_age))
                .add(RealmStone.getRK(RealmStone.DARK_STONE_DEEP))
                .add(RealmStone.getRK(RealmStone.DARK_STONE_DEEP_BRICK))
                .add(RealmStone.getRK(RealmStone.DARK_STONE_DEEP_BRICK1))
                .add(RealmStone.getRK(RealmStone.stone_brick_m))
                .add(RealmStone.getRK(RealmStone.stone_brick_m1))
                .add(RealmBlocks.getRK(RealmBlocks.DEEP_SILVER_STONE))
                .add(RealmBlocks.getRK(RealmBlocks.DEEP_SILVER_STONE1))
                .add(RealmStone.getRK(RealmStone.LAVA_STONE))
                .add(RealmStone.getRK(RealmStone.stone));







       tag(BlockTags.MINEABLE_WITH_AXE)
               .add(Realm_logs.getRK(Realm_logs.silverleaf_log))
               .add(Realm_logs.getRK(Realm_logs.clanoak_log))
               .add(Realm_logs.getRK(Realm_logs.forgebloom_log))
               .add(Realm_logs.getRK(Realm_logs.LUMINA_OAK_LOG))
               .add(Realm_logs.getRK(Realm_logs.ELMWOOD_LOG))
               .add(Realm_logs.getRK(Realm_logs.VAELROOT_LOG))
               .add(Realm_logs.getRK(Realm_logs.SKYROOT_LOG))
               .add(Realm_logs.getRK(Realm_logs.BRAMBLEGROVE_LOG))
               .add(Realm_logs.getRK(Realm_logs.OBANT_LOG))
               .add(Realm_logs.getRK(Realm_logs.FOXGLOVE_LOG))
               .add(Realm_logs.getRK(Realm_logs.ESWELL_BIRCH_LEAVES))
               .add(Realm_logs.getRK(Realm_logs.CORRUPT_BEECH_LEAVES))
               .add(Realm_logs.getRK(Realm_logs.BLUE_SPRUCE_LOG))
               .add(Realm_logs.getRK(Realm_logs.RED_WOOD_LOG))
               .add(Realm_logs.getRK(Realm_logs.ESWELL_BIRCH_FENCE))
               .add(Realm_logs.getRK(Realm_logs.ESWELL_BIRCH_WALL))
               .add(Realm_logs.getRK(Realm_logs.WINTER_OAK_wall))
               .add(Realm_logs.getRK(Realm_logs.WINTER_OAK_FENCE))
               .add(Realm_logs.getRK(Realm_logs.BURN_BIRCH_SLAB))
               .add(Realm_logs.getRK(Realm_logs.ALDER_LOG))
               .add(Realm_logs.getRK(Realm_logs.SPUS_LOG))
               .add(Realm_logs.getRK(Realm_logs.URBAN_LOG))
               .add(Realm_logs.getRK(Realm_logs.VEIL_WOOD_LOG))
               .add(Realm_logs.getRK(Realm_logs.ESWELL_BIRCH_LOG))
               .add(Realm_logs.getRK(Realm_logs.LIGHT_BIRCH_LOG))
               .add(Realm_logs.getRK(Realm_logs.DARK_SOUL_LOG))
               .add(Realm_logs.getRK(Realm_logs.MITHRIL_LOG))
               .add(Realm_logs.getRK(Realm_logs.MITHRIL_LEAVES))
               .add(Realm_logs.getRK(Realm_logs.ESWELL_LEAVES))
               .add(Realm_logs.getRK(Realm_logs.GOLDEN_PINE_LOG))
               .add(Realm_logs.getRK(Realm_logs.DARK_SOUL_LEAVES))
               .add(Realm_logs.getRK(Realm_logs.BLOOD_OAK_LOG))
               .add(Realm_logs.getRK(Realm_logs.CRYSTAL_OAK_LOG))
               .add(Realm_logs.getRK(Realm_logs.BURN_BIRCH_LOG))
               .add(Realm_logs.getRK(Realm_logs.ASH_OAK_LOG))
               .add(Realm_logs.getRK(Realm_logs.GOLD_SHADOW_LOG))
               .add(Realm_logs.getRK(Realm_logs.EMBERIAR_LOG))
               .add(Realm_logs.getRK(Realm_logs.MISTWOOD_LOG))
               .add(Realm_logs.getRK(Realm_logs.DEEPCORE_LOG))
               .add(Realm_logs.getRK(Realm_logs.SHADOW_BIRCH_LOG))
               .add(Realm_logs.getRK(Realm_logs.SHADOW_birch_LEAVES))
               .add(Realm_logs.getRK(Realm_logs.GRIM_BIRCH_LOG))
               .add(Realm_logs.getRK(Realm_logs.moonroot_log))
               .add(Realm_logs.getRK(Realm_logs.ANGEL_BIRCH_LOG));




       tag(BlockTags.FENCES)
               .add(RealmLimestone.getRK(RealmLimestone.weather_mithril_limestone_fence))
               .add(RealmLimestone.getRK(RealmLimestone.aged_mithril_limestone_brick_fence))
               .add(Realm_logs.getRK(Realm_logs.deepcore_fence))
               .add(Realm_logs.getRK(Realm_logs.FOXGLOVE_FENCE1))
               .add(Realm_logs.getRK(Realm_logs.FOXGLOVE_FENCE))
               .add(RealmStone.getRK(RealmStone.LAVA_STONE_FENCE))
               .add(Realm_logs.getRK(Realm_logs.ESWELL_BIRCH_FENCE))
               .add(Realm_logs.getRK(Realm_logs.WINTER_OAK_FENCE))
               .add(Realm_logs.getRK(Realm_logs.BURN_BIRCH_fence))
               .add(Realm_logs.getRK(Realm_logs.SHADOW_PINE_FENCE))
               .add(RealmGranite.getRK(RealmGranite.granite5_fence))
               .add(RealmLimestone.getRK(RealmLimestone.light_limestone2_2))
               .add(RealmGranite.getRK(RealmGranite.granite2_2))
               .add(RealmChalk.getRK(RealmChalk.chalk4_s1))
               .add(Realm_logs.getRK(Realm_logs.SUN_OAK_FENCE));













       tag(BlockTags.MOOSHROOMS_SPAWNABLE_ON)
               .add(RealmMushroom.getRK(RealmMushroom.gowwisp))
               .add(RealmMushroom.getRK(RealmMushroom.crystalcliff))
               .add(RealmMushroom.getRK(RealmMushroom.rootfern))
               .add(RealmMushroom.getRK(RealmMushroom.murrow))
               .add(RealmMushroom.getRK(RealmMushroom.deepgill))
               .add(RealmMushroom.getRK(RealmMushroom.starspore))
               .add(RealmMushroom.getRK(RealmMushroom.mistbloom))
               .add(RealmMushroom.getRK(RealmMushroom.orebloom))
               .add(RealmMushroom.getRK(RealmMushroom.dark_soul_mushroom))
               .add(RealmMushroom.getRK(RealmMushroom.marshmoon_mushroom))
               .add(RealmMushroom.getRK(RealmMushroom.poss_mushroom))
               .add(RealmMushroom.getRK(RealmMushroom.silver_mushroom))
               .add(RealmMushroom.getRK(RealmMushroom.mithril_mushroom))
               .add(RealmMushroom.getRK(RealmMushroom.angel_mushroom));












                  tag(BlockTags.LOGS)
                          .add(Realm_logs.getRK(Realm_logs.silverpine_log))
                          .add(Realm_logs.getRK(Realm_logs.silverleaf_log))
                          .add(Realm_logs.getRK(Realm_logs.kingroot_log))
                          .add(Realm_logs.getRK(Realm_logs.durroot_log))
                          .add(Realm_logs.getRK(Realm_logs.dark_shadow_log))
                          .add(Realm_logs.getRK(Realm_logs.vlark_log))
                          .add(Realm_logs.getRK(Realm_logs.VAELROOT_MOLD_LOG))
                          .add(Realm_logs.getRK(Realm_logs.peakroot_log))
                          .add(Realm_logs.getRK(Realm_logs.goldleaf_log))
                          .add(Realm_logs.getRK(Realm_logs.chapel_log))
                          .add(Realm_logs.getRK(Realm_logs.oak_bew_log))
                          .add(Realm_logs.getRK(Realm_logs.starfall_pine_log))
                          .add(Realm_logs.getRK(Realm_logs.starfall_log))
                          .add(Realm_logs.getRK(Realm_logs.prismoot_lOG))
                          .add(Realm_logs.getRK(Realm_logs.moonbloom_LOG))
                          .add(Realm_logs.getRK(Realm_logs.fealith_LOG))
                          .add(Realm_logs.getRK(Realm_logs.ithildor_LOG))
                          .add(Realm_logs.getRK(Realm_logs.WEATHER_LIGHT_BIRCH_LOG))
                          .add(Realm_logs.getRK(Realm_logs.WEATHER_FOXGLOVE_LOG))
                          .add(Realm_logs.getRK(Realm_logs.weather_elderwell_LOG))
                          .add(Realm_logs.getRK(Realm_logs.elderwell_LOG))
                          .add(Realm_logs.getRK(Realm_logs.ancient_oak_log))
                          .add(Realm_logs.getRK(Realm_logs.CORRUPT_BEECH_LOG))
                          .add(Realm_logs.getRK(Realm_logs.MAPLEHAVEN_LOG))
                          .add(Realm_logs.getRK(Realm_logs.WILLOW_BLOOM_LOG))
                          .add(Realm_logs.getRK(Realm_logs.sorcerers_OAK_LOG))
                          .add(Realm_logs.getRK(Realm_logs.SILVER_OAK_LOG))
                          .add(Realm_logs.getRK(Realm_logs.BURN_BIRCH_SLAB))
                          .add(Realm_logs.getRK(Realm_logs.ASH_BIRCH_LOG))
                          .add(Realm_logs.getRK(Realm_logs.HOLLOW_ELbER_LOG))
                          .add(Realm_logs.getRK(Realm_logs.WINTER_BIRCH_LOG))
                          .add(Realm_logs.getRK(Realm_logs.SHADOW_EYE_PINE_LOG))
              .add(Realm_logs.getRK(Realm_logs.SHADOW_PINE_LOG))
              .add(Realm_logs.getRK(Realm_logs.ALDER_LOG))
              .add(Realm_logs.getRK(Realm_logs.ESWELL_BIRCH_LOG))
              .add(Realm_logs.getRK(Realm_logs.LIGHT_BIRCH_LOG))
              .add(Realm_logs.getRK(Realm_logs.MOONSHADE_BIRCH_LOG))
              .add(Realm_logs.getRK(Realm_logs.THUNDER_OAK_LOG))
              .add(Realm_logs.getRK(Realm_logs.VEIL_WOOD_LOG))
              .add(Realm_logs.getRK(Realm_logs.BLOOD_OAK_LOG))
              .add(Realm_logs.getRK(Realm_logs.SUN_OAK_LOG))
              .add(Realm_logs.getRK(Realm_logs.GOLDEN_PINE_LOG))
              .add(Realm_logs.getRK(Realm_logs.MITHRIL_LOG))
              .add(Realm_logs.getRK(Realm_logs.MOSS_OAK_LOG))
              .add(Realm_logs.getRK(Realm_logs.CRYSTAL_OAK_LOG))
              .add(Realm_logs.getRK(Realm_logs.WHITE_OAK_LOG))
              .add(Realm_logs.getRK(Realm_logs.DARK_SOUL_LOG))
              .add(Realm_logs.getRK(Realm_logs.WINTER_OAK_LOG))
              .add(Realm_logs.getRK(Realm_logs.ASH_OAK_LOG))
              .add(Realm_logs.getRK(Realm_logs.ANGEL_BIRCH_LOG))
              .add(Realm_logs.getRK(Realm_logs.BURN_BIRCH_LOG))
              .add(Realm_logs.getRK(Realm_logs.DARK_SOUL_LOG_CHAIN))
              .add(Realm_logs.getRK(Realm_logs.ORG_WILLOW_LOG))
              .add(Realm_logs.getRK(Realm_logs.STARBLOOM_LOG))
              .add(Realm_logs.getRK(Realm_logs.WHITE_PINE_LOG));




      tag(BlockTags.GRASS_BLOCKS)
              .add(RealmBlocks.getRK(RealmBlocks.LIGHT_ORG_BLOCK))
              .add(RealmBlocks.getRK(RealmBlocks.LIGHT_GRAY_BLOCK))
              .add(RealmBlocks.getRK(RealmBlocks.DARK_GLOM_BLOCK))
              .add(RealmBlocks.getRK(RealmBlocks.DARK_GLOW_BLOCK))
              .add(RealmBlocks.getRK(RealmBlocks.DARK_GREEN_BLOCK))
              .add(RealmBlocks.getRK(RealmBlocks.LIGHT_YELLOW_BLOCK))
              .add(RealmBlocks.getRK(RealmBlocks.ASH_BLOCK))
              .add(RealmBlocks.getRK(RealmBlocks.silver_BLOCK))
              .add(RealmBlocks.getRK(RealmBlocks.MITHRIL_BLOCK));



      tag(RealmTags.BLOCK.fantasy_grass)
              .add(RealmBlocks.getRK(RealmBlocks.LIGHT_ORG_BLOCK))
              .add(RealmBlocks.getRK(RealmBlocks.LIGHT_GRAY_BLOCK))
              .add(RealmBlocks.getRK(RealmBlocks.DARK_GLOM_BLOCK))
              .add(RealmBlocks.getRK(RealmBlocks.DARK_GLOW_BLOCK))
              .add(RealmBlocks.getRK(RealmBlocks.DARK_GREEN_BLOCK))
              .add(RealmBlocks.getRK(RealmBlocks.LIGHT_YELLOW_BLOCK))
              .add(RealmBlocks.getRK(RealmBlocks.MITHRIL_BLOCK))
              .add(RealmBlocks.getRK(RealmBlocks.ASH_BLOCK))
              .add(RealmBlocks.getRK(RealmBlocks.silver_BLOCK));




      tag(RealmTags.BLOCK.evil)
              .add(RealmBlocks.getRK(RealmBlocks.evil_wool))
              .add(RealmStone.getRK(RealmStone.gorvask_stone));





      tag(RealmTags.BLOCK.fantasy_wool)
              .add(RealmBlocks.getRK(RealmBlocks.hearthwool))
              .add(RealmBlocks.getRK(RealmBlocks.hearthwool_stair))
              .add(RealmBlocks.getRK(RealmBlocks.caverwool_stair))
              .add(RealmBlocks.getRK(RealmBlocks.cavernwool))
              .add(RealmBlocks.getRK(RealmBlocks.runefleece_stair))
              .add(RealmBlocks.getRK(RealmBlocks.ironfleece))
              .add(RealmBlocks.getRK(RealmBlocks.dark_under_wool))
              .add(RealmBlocks.getRK(RealmBlocks.woolforge_wool))
              .add(RealmBlocks.getRK(RealmBlocks.elder_wool))
              .add(RealmBlocks.getRK(RealmBlocks.epic_wool))
              .add(RealmBlocks.getRK(RealmBlocks.mithril_wool))
              .add(RealmBlocks.getRK(RealmBlocks.moss_wool));





      tag(BlockTags.STAIRS)
              .add(Realm_logs.getRK(Realm_logs.ancient_oak_stair))
              .add(RealmBlocks.getRK(RealmBlocks.hearthwool_stair))
              .add(RealmBlocks.getRK(RealmBlocks.caverwool_stair))
              .add(RealmBlocks.getRK(RealmBlocks.runefleece_stair))
              .add(RealmBlocks.getRK(RealmBlocks.ironfleece_stair))
              .add(RealmStone.getRK(RealmStone.dark_stone4_stair))
              .add(Realm_logs.getRK(Realm_logs.FOXGLOVE_STAIR1))
              .add(Realm_logs.getRK(Realm_logs.FOXGLOVE_STAIR))
              .add(RealmBlocks.getRK(RealmBlocks.dark_star_wool_stair))
              .add(RealmBlocks.getRK(RealmBlocks.silverfleece_wool_stair))
              .add(RealmBlocks.getRK(RealmBlocks.woolforge_wool_stair))
              .add(RealmBlocks.getRK(RealmBlocks.elder_wool_stair))
              .add(Realm_logs.getRK(Realm_logs.DARK_SOUL_STAIRS));









                  tag(BlockTags.PLANKS)
                          .add(Realm_logs.getRK(Realm_logs.FOXGLOVE_PLANK1))
                          .add(Realm_logs.getRK(Realm_logs.FOXGLOVE_PLANK))
                          .add(Realm_logs.getRK(Realm_logs.BURN_BIRCH_PLANKS))
                          .add(Realm_logs.getRK(Realm_logs.SHADOW_PINE_PLANKS))
              .add(Realm_logs.getRK(Realm_logs.WINTER_OAK_PLANKS))
              .add(Realm_logs.getRK(Realm_logs.SUN_OAK_PLANKS))
              .add(Realm_logs.getRK(Realm_logs.DARK_SOUL_PLANKS));









                  tag(RealmTags.BLOCK.vine);

































                    tag(BlockTags.CROPS)
                .add(RealmBlocks.getRK(RealmBlocks.BRIGHT_SILVER))
                .add(RealmBlocks.getRK(RealmBlocks.DARK_SOUL_WHEAT))
                .add(RealmBlocks.getRK(RealmBlocks.Gold_WHEAT))
                .add(RealmBlocks.getRK(RealmBlocks.GOATFEED_CROP));






















    }
}

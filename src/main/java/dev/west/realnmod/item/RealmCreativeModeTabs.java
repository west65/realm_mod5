package dev.west.realnmod.item;

import dev.west.realnmod.Realm_Mod;
import dev.west.realnmod.block.*;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class RealmCreativeModeTabs {



    public static final CreativeModeTab FOOD = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Realm_Mod.MOD_ID,"food"),
            FabricCreativeModeTab.builder().icon(()-> new ItemStack(RealmBlocks.GOATFEED_CROP))
                    .title(Component.translatable("item.realm_food"))
                    .displayItems((parameters, output) -> {
                       output.accept(RealmItems.GOAT_FEED);
                       output.accept(RealmItems.GOLD_SEEDS);
                       output.accept(RealmItems.Dark_Soul_SEED);
                       output.accept(RealmItems.BRIGHT_SILVER_SEED);
                       output.accept(RealmItems.DARK_APPLE);
                       output.accept(RealmItems.SILVER_APPLE);
                       output.accept(RealmItems.MUSHROOM);









                    }).build());

    public static final CreativeModeTab FANTASY = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Realm_Mod.MOD_ID,"fantasy"),
            FabricCreativeModeTab.builder().icon(()-> new ItemStack(RealmBlocks.MITHRIL_GLOW))
                    .title(Component.translatable("item.realm_fantasy"))
                    .displayItems((parameters, output) -> {
                        output.accept(RealmBlocks.MITHRIL_GLOW);
                        output.accept(RealmBlocks.DARK_SOUL_GLOW);
                        output.accept(RealmBlocks.GOLD_LIGHT_GLOW);
                        output.accept(RealmBlocks.RUDY_CRYSTAL);
                        output.accept(RealmBlocks.SMALL_CRYSTAL);
                        output.accept(RealmBlocks.MED1_CRYSTAL);
                        output.accept(RealmBlocks.STARLACE);
                        output.accept(RealmBlocks.AZURITE_crystal);
                        output.accept(RealmBlocks.DEEP_SILVER_STONE);
                        output.accept(RealmBlocks.DEEP_SILVER_STONE1);
                        output.accept(RealmBlocks.GOLD_COINS);
                        output.accept(RealmBlocks.GOLD_COINS1);
                        output.accept(RealmBlocks.ANCIENT_SCROLL);
                        output.accept(RealmBlocks.ANCIENT_SCROLLS1);
                        output.accept(RealmBlocks.ANCIENT_MAP);
                        output.accept(RealmBlocks.bluedrip_berry);
                        output.accept(RealmBlocks.glow_berry);
                        output.accept(RealmBlocks.RUBY_STONE);
                        output.accept(RealmBlocks.blue_mushroom);
                        output.accept(RealmBlocks.light_mushroom);
                        output.accept(RealmBlocks.crystal_mushroom);
                        output.accept(RealmBlocks.blue_aged_weed);
                        output.accept(RealmBlocks.large_crystal_flower);
                        output.accept(RealmBlocks.moon_bloom);
                        output.accept(RealmBlocks.shadow_mushroom);
                        output.accept(RealmBlocks.starpetal_mushroom);
                        output.accept(RealmBlocks.skybloom_mushroom);
                        output.accept(RealmBlocks.crystal_pile);
                        output.accept(RealmBlocks.crystal_pile1);
                        output.accept(RealmBlocks.iron_bloom);
                        output.accept(RealmBlocks.emberthorn);
                        output.accept(RealmBlocks.bloodthorn);
                        output.accept(RealmBlocks.blackroot);
                        output.accept(RealmBlocks.ironcap);
                        output.accept(RealmBlocks.gleamrock);
                        output.accept(RealmBlocks.goldfire_gem);
                        output.accept(RealmBlocks.silvaris);
                        output.accept(RealmBlocks.lythiel_stone);
                        output.accept(RealmBlocks.everglow_stone);
                        output.accept(RealmBlocks.faeberry);
                        output.accept(RealmBlocks.mistberry);
                        output.accept(RealmBlocks.oreflower);
                        output.accept(RealmBlocks.duraglow);
                        output.accept(RealmBlocks.WYRMTHORN);
                        output.accept(RealmBlocks.ASTRAL);
                        output.accept(RealmBlocks.GREENLEAF_BERRY);
                        output.accept(RealmBlocks.DEWCAP);
                        output.accept(RealmBlocks.RUNECAP);
                        output.accept(RealmBlocks.RUNCAP);
                        output.accept(RealmBlocks.DARKCAP);
                        output.accept(RealmBlocks.FORGECAP);
                        output.accept(RealmBlocks.GRAVECAP);
                        output.accept(RealmBlocks.ironmoss);
                        output.accept(RealmBlocks.ironspore);
                        output.accept(RealmBlocks.deeprose);
                        output.accept(RealmBlocks.silverbell);
                        output.accept(RealmBlocks.mooncup);
                        output.accept(RealmBlocks.dreammoss);
                        output.accept(RealmBlocks.goldveil);
                        output.accept(RealmBlocks.norrot);
                        output.accept(RealmBlocks.ash_ice_block);
                        output.accept(RealmBlocks.brown_ash_block);
















                    }).build());

    public static final CreativeModeTab pillar = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Realm_Mod.MOD_ID,"pillar"),
            FabricCreativeModeTab.builder().icon(()-> new ItemStack(RealmBlocks.LIGHT_MITHRIL_PILLAR_LOG))
                    .title(Component.translatable("item.realm.pillar"))
                    .displayItems((parameters, output) -> {
                        output.accept(RealmBlocks.LIGHT_MITHRIL_PILLAR_LOG);
                        output.accept(RealmBlocks.CRYSTAL_PILLAR_LOG);
                        output.accept(RealmBlocks.DARK_PILLAR_LOG);
                        output.accept(RealmBlocks.DARK_PILLAR1_LOG);
                        output.accept(RealmBlocks.PILLAR_LOG);
                        output.accept(RealmBlocks.PILLAR1_LOG);
                        output.accept(RealmBlocks.DESERT_PILLAR_LOG);
                        output.accept(RealmBlocks.PILLAR_1_LOG);
                        output.accept(RealmBlocks.MITHRILSPIRE_LOG);
                        output.accept(RealmBlocks.HAMMERPEAK_LOG);
                        output.accept(RealmBlocks.silverleaf_pillar_LOG);
                        output.accept(RealmBlocks.oathstone_pillar_LOG);
                        output.accept(RealmBlocks.stonewardon_pillar_LOG);
                        output.accept(RealmBlocks.stonefather_pillar_LOG);
                        output.accept(RealmBlocks.mithirlwatch_pillar_LOG);
                        output.accept(RealmBlocks.hammerhall_pillar_LOG);
                        output.accept(RealmBlocks.red_rod_pillar_LOG);
                        output.accept(RealmBlocks.mithril_rod_pillar_LOG);
                        output.accept(RealmBlocks.mithril_pillar_LOG);
                        output.accept(RealmBlocks.mithril_pillar1_LOG);
                        output.accept(RealmBlocks.aged_mithril_pillar_log);











                    }).build());


    public static final CreativeModeTab crate = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Realm_Mod.MOD_ID,"crate"),
            FabricCreativeModeTab.builder().icon(()-> new ItemStack(RealmBlocks.CRATE_LOG))
                    .title(Component.translatable("item.realm.crate"))
                    .displayItems((parameters, output) -> {
                        output.accept(RealmBlocks.CRATE_LOG);
                        output.accept(RealmBlocks.CRATE1_LOG);
                        output.accept(RealmBlocks.rudy_crate);
                        output.accept(RealmBlocks.light_crystal_crate);
                        output.accept(RealmBlocks.work_bench);
                        output.accept(RealmBlocks.starshard_crate);
                        output.accept(RealmBlocks.small_starshard_crate);
                        output.accept(RealmBlocks.small_light_crystal_crate);
                        output.accept(RealmBlocks.small1_light_crystal_crate);
                        output.accept(RealmBlocks.small2_light_crystal_crate);
                        output.accept(RealmBlocks.slim_light_crystal_crate);
                        output.accept(RealmBlocks.ironcrysl_crate);
                        output.accept(RealmBlocks.khrot_crystal_crate);
                        output.accept(RealmBlocks.aurora_crystal_crate);











                    }).build());

    public static final CreativeModeTab bench = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Realm_Mod.MOD_ID,"bench"),
            FabricCreativeModeTab.builder().icon(()-> new ItemStack(RealmBlocks.bench))
                    .title(Component.translatable("item.realm.crate"))
                    .displayItems((parameters, output) -> {
                        output.accept(RealmBlocks.bench);












                    }).build());


    public static final CreativeModeTab wool = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Realm_Mod.MOD_ID,"wool"),
            FabricCreativeModeTab.builder().icon(()-> new ItemStack(RealmBlocks.evil_wool))
                    .title(Component.translatable("item.realm.wool"))
                    .displayItems((parameters, output) -> {
                        output.accept(RealmBlocks.evil_wool);
                        output.accept(RealmBlocks.moss_wool);
                        output.accept(RealmBlocks.mithril_wool);
                        output.accept(RealmBlocks.epic_wool);
                        output.accept(RealmBlocks.epic_wool_slab);
                        output.accept(RealmBlocks.elder_wool);
                        output.accept(RealmBlocks.elder_wool_slab);
                        output.accept(RealmBlocks.elder_wool_stair);
                        output.accept(RealmBlocks.elder_wool_wall);
                        output.accept(RealmBlocks.woolforge_wool);
                        output.accept(RealmBlocks.woolforge_wool_slab);
                        output.accept(RealmBlocks.woolforge_wool_stair);
                        output.accept(RealmBlocks.silverfleece_wool);
                        output.accept(RealmBlocks.silverfleece_wool_slab);
                        output.accept(RealmBlocks.silverfleece_wool_stair);
                        output.accept(RealmBlocks.silverfleece_wool_wall);
                        output.accept(RealmBlocks.dark_star_wool);
                        output.accept(RealmBlocks.dark_star_wool_slab);
                        output.accept(RealmBlocks.dark_star_wool_stair);
                        output.accept(RealmBlocks.dark_under_wool);
                        output.accept(RealmBlocks.ironfleece);
                        output.accept(RealmBlocks.ironfleece_stair);
                        output.accept(RealmBlocks.runefleece);
                        output.accept(RealmBlocks.runefleece_stair);
                        output.accept(RealmBlocks.cavernwool);
                        output.accept(RealmBlocks.caverwool_stair);
                        output.accept(RealmBlocks.hearthwool);
                        output.accept(RealmBlocks.hearthwool_stair);











                    }).build());

    public static final CreativeModeTab grass = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Realm_Mod.MOD_ID,"grass"),
            FabricCreativeModeTab.builder().icon(()-> new ItemStack(RealmBlocks.MITHRIL_BLOCK))
                    .title(Component.translatable("item.realm.grass"))
                    .displayItems((parameters, output) -> {
                        output.accept(RealmBlocks.MITHRIL_BLOCK);
                        output.accept(RealmBlocks.silver_BLOCK);
                        output.accept(RealmBlocks.ASH_BLOCK);
                        output.accept(RealmBlocks.LIGHT_YELLOW_BLOCK);
                        output.accept(RealmBlocks.DARK_GREEN_BLOCK);
                        output.accept(RealmBlocks.DARK_GLOW_BLOCK);
                        output.accept(RealmBlocks.DARK_GLOM_BLOCK);
                        output.accept(RealmBlocks.LIGHT_GRAY_BLOCK);
                        output.accept(RealmBlocks.LIGHT_ORG_BLOCK);
                        output.accept(RealmBlocks.cloudveil_grass_block);
                        output.accept(RealmBlocks.starroot_grass_block);
                        output.accept(RealmBlocks.hillgrass_block);
                        output.accept(RealmBlocks.silverstalk_block);
                        output.accept(RealmBlocks.ravenstalk_block);
                        output.accept(RealmBlocks.crystalreed_block);
                        output.accept(RealmBlocks.mist_dirt);
                        output.accept(RealmBlocks.moonway);
                        output.accept(RealmBlocks.windpath);
                        output.accept(RealmBlocks.ash_path);
                        output.accept(RealmBlocks.grayvale);
                        output.accept(RealmBlocks.mistroot_way);
                        output.accept(RealmBlocks.shadow_walk);
                        output.accept(RealmBlocks.brook_way);
                        output.accept(RealmBlocks.echo_trail);












                    }).build());

    public static final CreativeModeTab MUSHROOM = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Realm_Mod.MOD_ID,"mushroom"),
            FabricCreativeModeTab.builder().icon(()-> new ItemStack(RealmMushroom.angel_mushroom))
                    .title(Component.translatable("item.realm_mushroom"))
                    .displayItems((parameters, output) -> {
                        output.accept(RealmMushroom.angel_mushroom);
                        output.accept(RealmMushroom.marshmoon_mushroom);
                        output.accept(RealmMushroom.dark_soul_mushroom);
                        output.accept(RealmMushroom.poss_mushroom);
                        output.accept(RealmMushroom.silver_mushroom);
                        output.accept(RealmMushroom.mithril_mushroom);
                        output.accept(RealmMushroom.small_MUSHROOM);
                        output.accept(RealmMushroom.med_MUSHROOM);
                        output.accept(RealmMushroom.DEAD_MUSHROOM);
                        output.accept(RealmMushroom.orebloom);
                        output.accept(RealmMushroom.mistbloom);
                        output.accept(RealmMushroom.starspore);
                        output.accept(RealmMushroom.deepgill);
                        output.accept(RealmMushroom.murrow);
                        output.accept(RealmMushroom.rootfern);
                        output.accept(RealmMushroom.crystalcliff);
                        output.accept(RealmMushroom.gowwisp);










                    }).build());

    public static final CreativeModeTab STONE_BRICK = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Realm_Mod.MOD_ID,"stone_brick"),
            FabricCreativeModeTab.builder().icon(()-> new ItemStack(RealmStoneBrick.stone_Brick))
                    .title(Component.translatable("item.realm_stone_brick"))
                    .displayItems((parameters, output) -> {
                        output.accept(RealmStoneBrick.stone_Brick);
                        output.accept(RealmStoneBrick.stone_Brick1);
                        output.accept(RealmStoneBrick.stone_Brick2);
                        output.accept(RealmStoneBrick.stone_Brick_2_slab);
                        output.accept(RealmStoneBrick.stone_Brick2_1);
                        output.accept(RealmStoneBrick.stone_Brick2_2);
                        output.accept(RealmStoneBrick.stone_Brick_1);
                        output.accept(RealmStoneBrick.stone_Brick_2);
                        output.accept(RealmStoneBrick.stone_Brick_3);
                        output.accept(RealmStoneBrick.stone_Brick_4);
                        output.accept(RealmStoneBrick.stone_Brick_5);
                        output.accept(RealmStoneBrick.stone_Brick_6);
                        output.accept(RealmStoneBrick.stone_Brick_7);
                        output.accept(RealmStoneBrick.stone_Brick_8);
                        output.accept(RealmStoneBrick.stone_Brick_9);
                        output.accept(RealmStoneBrick.stone_Brick_10);
                        output.accept(RealmStoneBrick.stone_Brick_11);
                        output.accept(RealmStoneBrick.stone_Brick_11_slab);









                    }).build());


    public static final CreativeModeTab STONE = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Realm_Mod.MOD_ID,"stone"),
            FabricCreativeModeTab.builder().icon(()-> new ItemStack(RealmStone.stone))
                    .title(Component.translatable("item.realm_stone"))
                    .displayItems((parameters, output) -> {
                        output.accept(RealmStone.muddy_granite);
                        output.accept(RealmStone.muddy_granite_slab);
                        output.accept(RealmStone.muddy_granite_wall);
                        output.accept(RealmStone.mugearite_rock);
                        output.accept(RealmStone.mugearite_rock_c);
                        output.accept(RealmStone.deep_age_stone);
                        output.accept(RealmStone.gloomrock_stone);
                        output.accept(RealmStone.cloudpeak);
                        output.accept(RealmStone.coldpeak);
                        output.accept(RealmStone.stonepeak);
                        output.accept(RealmStone.gorvask_stone);
                        output.accept(RealmStone.AGED_LIGHT_STONE);
                        output.accept(RealmStone.AGED_STONE);
                        output.accept(RealmStone.AGED_STONE_SLAB);
                        output.accept(RealmStone.AGED_STONE_1);
                        output.accept(RealmStone.AGED_STONE_BRICK);
                        output.accept(RealmStone.AGED_STONE_BRICK1);
                        output.accept(RealmStone.AGED_STONE_BRICK2);
                        output.accept(RealmStone.aged_weather_stone);
                        output.accept(RealmStone.aged_weather_stone_brick);
                        output.accept(RealmStone.WHITE_STONE_1);
                        output.accept(RealmStone.WHITE_STONE);
                        output.accept(RealmStone.stone_block);
                        output.accept(RealmStone.aged_limestone_c);
                        output.accept(RealmStone.red_stone);
                        output.accept(RealmStone.red_stone1);
                        output.accept(RealmStone.red_weather_stone_brick);
                        output.accept(RealmStone.red_weather_stone);
                        output.accept(RealmStone.weather_red_stone);
                        output.accept(RealmStone.weather_red_stone_brick);
                        output.accept(RealmStone.light_red_stone);
                        output.accept(RealmStone.stone_age);
                        output.accept(RealmStone.stone_brick_m);
                        output.accept(RealmStone.stone_brick_m1);
                        output.accept(RealmStone.stone_brick4);
                        output.accept(RealmStone.stone_brick5);
                        output.accept(RealmStone.stone1);
                        output.accept(RealmStone.stone2);
                        output.accept(RealmStone.stone3);
                        output.accept(RealmStone.MITHRIL_STONE);
                        output.accept(RealmStone.MITHRIL_STONE1);
                        output.accept(RealmStone.MITHRIL_STONE2);
                        output.accept(RealmStone.MITHRIL_STONE_SLAB);
                        output.accept(RealmStone.MITHRIL_COBBLE);
                        output.accept(RealmStone.MITHRIL_COBBLE1);
                        output.accept(RealmStone.MITHRIL_COBBLE2);
                        output.accept(RealmStone.MITHRIL_COBBLE_SLAB);
                        output.accept(RealmStone.MITHRIL_COBBLE1_SLAB);
                        output.accept(RealmStone.MOSS_FORGE);
                        output.accept(RealmStone.GOLD_COBBLE);
                        output.accept(RealmStone.DARK_SOUL_COBBLE);
                        output.accept(RealmStone.DARK_SOUL_STONE_RUNE);
                        output.accept(RealmStone.BLACKSTONE1);
                        output.accept(RealmStone.BLACKSTONE2);
                        output.accept(RealmStone.BLACK_STONE_BLOCK);
                        output.accept(RealmStone.BLACKSTONE1_STAIR);
                        output.accept(RealmStone.stone);
                        output.accept(RealmStone.stone_1);
                        output.accept(RealmStone.stone_2);
                        output.accept(RealmStone.stone_3);
                        output.accept(RealmStone.stone_4);
                        output.accept(RealmStone.stone_5);
                        output.accept(RealmStone.blackstone);
                        output.accept(RealmStone.dark_red_stone);
                        output.accept(RealmStone.dark_red_rock);
                        output.accept(RealmStone.dark_stone);
                        output.accept(RealmStone.dark_stone1);
                        output.accept(RealmStone.dark_stone2);
                        output.accept(RealmStone.dark_stone4);
                        output.accept(RealmStone.dark_stone4_slab);
                        output.accept(RealmStone.dark_stone4_stair);
                        output.accept(RealmStone.dark_stone4_wall);
                        output.accept(RealmStone.deep_stone2);
                        output.accept(RealmStone.dark_stone_slab);
                        output.accept(RealmStone.dark_brick);
                        output.accept(RealmStone.dark_weather_stone);
                        output.accept(RealmStone.black_weather_stone_brick);
                        output.accept(RealmStone.black_weather_stone);
                        output.accept(RealmStone.dark_rock);
                        output.accept(RealmStone.dark_rock1);
                        output.accept(RealmStone.dark_rock2);
                        output.accept(RealmStone.dark_rock2_c);
                        output.accept(RealmStone.DARK_STONE_DEEP);
                        output.accept(RealmStone.DARK_STONE_evil);
                        output.accept(RealmStone.DARK_STONE_DEEP_BRICK);
                        output.accept(RealmStone.DARK_STONE_DEEP_BRICK1);
                        output.accept(RealmStone.rock_stone);
                        output.accept(RealmStone.rock_stone1);
                        output.accept(RealmStone.rock_stone_s);
                        output.accept(RealmStone.deep_stone);
                        output.accept(RealmStone.dark_stonebrick);
                        output.accept(RealmStone.deep_stone1);
                        output.accept(RealmStone.STONE_ROCK);
                        output.accept(RealmStone.STONE_ROCK1);
                        output.accept(RealmStone.STONE_ROCK2);
                        output.accept(RealmStone.STONE_ROCK2_SLAB);
                        output.accept(RealmStone.STONE_ROCK2_WALL);
                        output.accept(RealmStone.STONE_ROCK2_1);
                        output.accept(RealmStone.STONE_ROCK_n);
                        output.accept(RealmStone.STONE_ROCK_n1);
                        output.accept(RealmStone.STONE_DEEP_ROCK);
                        output.accept(RealmStone.STONE_DEEP_ROCK1);
                        output.accept(RealmStone.STONEBRICK);
                        output.accept(RealmStone.deep_black_stone);
                        output.accept(RealmStone.LAVA_STONE);
                        output.accept(RealmStone.LAVA_STONE_SLAB);
                        output.accept(RealmStone.LAVA_STONE_FENCE);
                        output.accept(RealmStone.LAVA_STONE_1);
                        output.accept(RealmStone.weather_andesite_stone);
                        output.accept(RealmStone.weather_andesite_stone_rock);
                        output.accept(RealmStone.light_andesite_stone_rock);
                        output.accept(RealmStone.light_andesite_stone);
                        output.accept(RealmStone.weather_red_light_andesite_stone);
                        output.accept(RealmStone.weather_red_light_andesite_stone_rock);
                        output.accept(RealmStone.weather_aged_stone);
                        output.accept(RealmStone.weather_aged_stone_brick);
                        output.accept(RealmStone.weather_aged_stone_rock_slab);
                        output.accept(RealmStone.worm_aged_stone_rock);
                        output.accept(RealmStone.worm_aged_stone);
                        output.accept(RealmStone.worm_aged_stone_brick);
                        output.accept(RealmStone.worm_light_andesite_stone);
                        output.accept(RealmStone.worm_light_andesite_stone_rock);
                        output.accept(RealmStone.weather_andesite_stone_brick);
                        output.accept(RealmStone.weather_dark_limestone);
                        output.accept(RealmStone.weather_dark_limestone_slab);
                        output.accept(RealmStone.weather_dark_limestone_rock);
                        output.accept(RealmStone.weather_dark_limestone_stone);
                        output.accept(RealmStone.weather_dark_limestone_stone_brick);
                        output.accept(RealmStone.red_aged_limestone);
                        output.accept(RealmStone.red_aged_limestone_slab);
                        output.accept(RealmStone.red_weather_limestone);
                        output.accept(RealmStone.red_weather_limestone_slab);
                        output.accept(RealmStone.red_weather_limestone_wall);
                        output.accept(RealmStone.weather_stone_rock);
                        output.accept(RealmStone.dark_steel);
                        output.accept(RealmStone.dark_stone_steel);
                        output.accept(RealmStone.dark_stone_red);
                        output.accept(RealmStone.stormstone);
                        output.accept(RealmStone.stonecrest);
                        output.accept(RealmStone.stonefall);









                    }).build());








    public static final CreativeModeTab ITEM = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Realm_Mod.MOD_ID,"item"),
            FabricCreativeModeTab.builder().icon(()-> new ItemStack(RealmItems.BLACKIRON))
                    .title(Component.translatable("item.realm_Item"))
                    .displayItems((parameters, output) -> {
                        output.accept(RealmItems.AURORA_INGOT);
                        output.accept(RealmItems.BLACKIRON);
                        output.accept(RealmItems.MITHRIL_INGOT);
                        output.accept(RealmItems.SILVER_INGOT);
                        output.accept(RealmItems.SUN_INGOT);
                        output.accept(RealmItems.GRIZZ_INGOT);
                        output.accept(RealmItems.BLAZE_INGOT);
                        output.accept(RealmItems.MAGIC_INGOT);
                        output.accept(RealmItems.MARINE_INGOT);
                        output.accept(RealmItems.DARK_INGOT);
                        output.accept(RealmItems.UBLESE_INGOT);
                        output.accept(RealmItems.TIN_INGOT);
                        output.accept(RealmItems.CRUPT_INGOT);
                        output.accept(RealmItems.MITHRIL_RUNE_1);
                        output.accept(RealmItems.FIRE_RUNE);
                        output.accept(RealmItems.BLACK_RUNE_EVIL);
                        output.accept(RealmItems.SILVER_RUNE_1);
                        output.accept(RealmItems.BLACK_STEEL);
                        output.accept(RealmItems.moon_steel_ingot);
                        output.accept(RealmItems.embercrystal_ingot);
                        output.accept(RealmItems.evermetal_ingot);
                        output.accept(RealmItems.thaumite_ingot);
                        output.accept(RealmItems.void_crystal_ingot);
                        output.accept(RealmItems.manacite_ingot);
                        output.accept(RealmItems.mancite_ingot);
                        output.accept(RealmItems.nightiron_ingot);
                        output.accept(RealmItems.eclipse_iron_ingot);











                    }).build());





    public static final CreativeModeTab limestone = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Realm_Mod.MOD_ID,"limestone"),
            FabricCreativeModeTab.builder().icon(()-> new ItemStack(RealmLimestone.red_limestone))
                    .title(Component.translatable("item.realm_limestone"))
                    .displayItems((parameters, output) -> {
                        output.accept(RealmLimestone.light_age_limestone);
                        output.accept(RealmLimestone.age_wet_stone_limestone);
                        output.accept(RealmLimestone.dark_limestone_black);
                        output.accept(RealmLimestone.dark_limestone_red);
                        output.accept(RealmLimestone.dark_limestone_red_wall);
                        output.accept(RealmLimestone.dark_limestone_red_slab);
                        output.accept(RealmLimestone.dark_limestone_red_age);
                        output.accept(RealmLimestone.dark_limestone_red_age_wall);
                        output.accept(RealmLimestone.dark_limestone_red_age_slab);
                        output.accept(RealmLimestone.dark_limestone_red_age_c);
                        output.accept(RealmLimestone.green_limestone);
                        output.accept(RealmLimestone.green_limestone_c);
                        output.accept(RealmLimestone.green_limestone_wall);
                        output.accept(RealmLimestone.green_limestone_slab);
                        output.accept(RealmLimestone.age_green_limestone);
                        output.accept(RealmLimestone.age_green_light_limestone);
                        output.accept(RealmLimestone.red_limestone);
                        output.accept(RealmLimestone.red_limestone1);
                        output.accept(RealmLimestone.red_limestone2);
                        output.accept(RealmLimestone.red_limestone3);
                        output.accept(RealmLimestone.light_limestone);
                        output.accept(RealmLimestone.light_limestone1);
                        output.accept(RealmLimestone.light_limestone2);
                        output.accept(RealmLimestone.light_limestone2_1);
                        output.accept(RealmLimestone.light_limestone2_2);
                        output.accept(RealmLimestone.light_lime_PIKE);
                        output.accept(RealmLimestone.limestone);
                        output.accept(RealmLimestone.limestone1);
                        output.accept(RealmLimestone.limestone2);
                        output.accept(RealmLimestone.limestone3);
                        output.accept(RealmLimestone.limestone4);
                        output.accept(RealmLimestone.limestone5);
                        output.accept(RealmLimestone.limestone6);
                        output.accept(RealmLimestone.limestone7);
                        output.accept(RealmLimestone.limestone8);
                        output.accept(RealmLimestone.limestone9);
                        output.accept(RealmLimestone.aged_limestone);
                        output.accept(RealmLimestone.aged_limestone1);
                        output.accept(RealmLimestone.aged_limestone2);
                        output.accept(RealmLimestone.aged_limestone3);
                        output.accept(RealmLimestone.aged_limestone4);
                        output.accept(RealmLimestone.aged_limestone5);
                        output.accept(RealmLimestone.aged_limestone_3);
                        output.accept(RealmLimestone.aged_limestone_brick);
                        output.accept(RealmLimestone.aged_limestone_brick1);
                        output.accept(RealmLimestone.aged_limestone_brick2);
                        output.accept(RealmLimestone.aged_limestone_brick3);
                        output.accept(RealmLimestone.aged_limestone_block);
                        output.accept(RealmLimestone.aged_limestone_spike);
                        output.accept(RealmLimestone.aged_limestone_small);
                        output.accept(RealmLimestone.light_limestone_1);
                        output.accept(RealmLimestone.old_limestone1);
                        output.accept(RealmLimestone.old_limestone);
                        output.accept(RealmLimestone.old_limestone_wall);
                        output.accept(RealmLimestone.old_limestone2);
                        output.accept(RealmLimestone.old_limestone_wet);
                        output.accept(RealmLimestone.old_limestone_wet_wall);
                        output.accept(RealmLimestone.old_limestone_wet_slab);
                        output.accept(RealmLimestone.old_limemithirl_wet);
                        output.accept(RealmLimestone.old_limemithirl_wet_wall);
                        output.accept(RealmLimestone.old_limemithirl_wet_slab);
                        output.accept(RealmLimestone.weather_limestone_brick);
                        output.accept(RealmLimestone.weather_limestone_stone_c);
                        output.accept(RealmLimestone.aged_wet_limestone_stone);
                        output.accept(RealmLimestone.aged_wet_limestone_stone_c);
                        output.accept(RealmLimestone.aged_wet_limestone_stone_wall);
                        output.accept(RealmLimestone.aged_wet_limestone_stone_brick);
                        output.accept(RealmLimestone.aged_red_limestone_stone);
                        output.accept(RealmLimestone.aged_weather_red_limestone_stone);
                        output.accept(RealmLimestone.old_mithril_limestone);
                        output.accept(RealmLimestone.aged_mithril_limestone);
                        output.accept(RealmLimestone.aged_mithril_limestone_c);
                        output.accept(RealmLimestone.aged_mithril_limestone_brick);
                        output.accept(RealmLimestone.aged_mithril_limestone_brick_slab);
                        output.accept(RealmLimestone.aged_mithril_limestone_brick_fence);
                        output.accept(RealmLimestone.weather_mithril_limestone);
                        output.accept(RealmLimestone.weather_mithril_limestone_slab);
                        output.accept(RealmLimestone.weather_mithril_limestone_fence);
                        output.accept(RealmLimestone.weather_mithril_limestone_wall);
                        output.accept(RealmLimestone.dark_limestone_yellow);
                        output.accept(RealmLimestone.weather_dark_limestone_yellow);
                        output.accept(RealmLimestone.weather_dark_limestone_yellow_slab);
                        output.accept(RealmLimestone.aged_dark_limestone_yellow);
                        output.accept(RealmLimestone.aged_dark_limestone_yellow_wall);
                        output.accept(RealmLimestone.aged_dark_limestone_yellow_slab);










                    }).build());



    public static final CreativeModeTab GRANITE = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Realm_Mod.MOD_ID,"granite"),
            FabricCreativeModeTab.builder().icon(()-> new ItemStack(RealmGranite.granite_rock))
                    .title(Component.translatable("item.realm_granite"))
                    .displayItems((parameters, output) -> {
                       output.accept(RealmGranite.granite_rock);
                       output.accept(RealmGranite.granite_rock1);
                       output.accept(RealmGranite.granite_rock2);
                       output.accept(RealmGranite.granite2_2);
                       output.accept(RealmGranite.granite2_1);
                       output.accept(RealmGranite.granite);
                       output.accept(RealmGranite.granite1);
                       output.accept(RealmGranite.granite2);
                       output.accept(RealmGranite.granite3);
                       output.accept(RealmGranite.granite4);
                       output.accept(RealmGranite.granite5);
                       output.accept(RealmGranite.granite6);
                       output.accept(RealmGranite.granite5_fence);
                       output.accept(RealmGranite.Granite5_slab);
                       output.accept(RealmGranite.weather_granite_stone);
                       output.accept(RealmGranite.weather_granite_rock);
                       output.accept(RealmGranite.granite_stone_rock);
                       output.accept(RealmGranite.granite_stone_rock_slab);








                    }).build());


    public static final CreativeModeTab chalk = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Realm_Mod.MOD_ID,"chalk"),
            FabricCreativeModeTab.builder().icon(()-> new ItemStack(RealmChalk.chalk))
                    .title(Component.translatable("item.realm_chalk"))
                    .displayItems((parameters, output) -> {
                        output.accept(RealmChalk.chalk_hollow);
                        output.accept(RealmChalk.chalk_hollow_wall);
                        output.accept(RealmChalk.chalk_hollow_slab);
                        output.accept(RealmChalk.dark_chalk);
                        output.accept(RealmChalk.dark_chalk_wall);
                        output.accept(RealmChalk.dark_chalk_slab);
                        output.accept(RealmChalk.chalk_field);
                        output.accept(RealmChalk.chalk_field_c);
                        output.accept(RealmChalk.chalk_field_wall);
                        output.accept(RealmChalk.moon_chalk);
                        output.accept(RealmChalk.highchalk);
                        output.accept(RealmChalk.chalk);
                        output.accept(RealmChalk.chalk1);
                        output.accept(RealmChalk.chalk2);
                        output.accept(RealmChalk.chalk3);
                        output.accept(RealmChalk.chalk4);
                        output.accept(RealmChalk.chalk5);
                        output.accept(RealmChalk.chalk6);
                        output.accept(RealmChalk.chalk4_s);
                        output.accept(RealmChalk.chalk4_s1);
                        output.accept(RealmChalk.chalk1_2);
                        output.accept(RealmChalk.chalk_3);
                        output.accept(RealmChalk.chalk1_3);
                        output.accept(RealmChalk.chalk0_3);
                        output.accept(RealmChalk.aged_chalk_brick);
                        output.accept(RealmChalk.aged_chalk);
                        output.accept(RealmChalk.aged_chalk_weather_stone);
                        output.accept(RealmChalk.aged_chalk_slab);
                        output.accept(RealmChalk.aged_chalk_wall);
                        output.accept(RealmChalk.aged_chalk_stone);
                        output.accept(RealmChalk.aged_chalk_stone_rock);
                        output.accept(RealmChalk.aged_chalk_stone_rock_slab);
                        output.accept(RealmChalk.aged_chalk_rock);









                    }).build());

    public static final CreativeModeTab slate = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Realm_Mod.MOD_ID,"slate"),
            FabricCreativeModeTab.builder().icon(()-> new ItemStack(RealmSlate.slate))
                    .title(Component.translatable("item.realm_slate"))
                    .displayItems((parameters, output) -> {
                        output.accept(RealmSlate.slate);
                        output.accept(RealmSlate.age_slate);
                        output.accept(RealmSlate.slate_slab);
                        output.accept(RealmSlate.slate_wall);
                        output.accept(RealmSlate.slate_c);








                    }).build());

    public static final CreativeModeTab norite = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Realm_Mod.MOD_ID,"norite"),
            FabricCreativeModeTab.builder().icon(()-> new ItemStack(RealmNorite.norite))
                    .title(Component.translatable("item.realm_norite"))
                    .displayItems((parameters, output) -> {
                       output.accept(RealmNorite.norite);
                       output.accept(RealmNorite.norite_slab);
                       output.accept(RealmNorite.norite_wall);
                       output.accept(RealmNorite.norite_c);









                    }).build());

    public static final CreativeModeTab siltstone = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Realm_Mod.MOD_ID,"siltstone"),
            FabricCreativeModeTab.builder().icon(()-> new ItemStack(RealmSiltstone.siltstone))
                    .title(Component.translatable("item.realm_siltstone"))
                    .displayItems((parameters, output) -> {
                        output.accept(RealmSiltstone.siltstone);
                        output.accept(RealmSiltstone.siltstone_slab);
                        output.accept(RealmSiltstone.siltstone_wall);
                        output.accept(RealmSiltstone.siltstone_c);
                        output.accept(RealmSiltstone.siltstone_age);
                        output.accept(RealmSiltstone.weather_siltstone);
                        output.accept(RealmSiltstone.weather_siltstone_wall);
                        output.accept(RealmSiltstone.weather_siltstone_slab);
                        output.accept(RealmSiltstone.weather_siltstone_c);









                    }).build());



    public static final CreativeModeTab DESERT = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Realm_Mod.MOD_ID,"desert"),
            FabricCreativeModeTab.builder().icon(()-> new ItemStack(RealmDesert.desert_stone))
                    .title(Component.translatable("item.realm_desert"))
                    .displayItems((parameters, output) -> {
                        output.accept(RealmDesert.desert_stone);
                        output.accept(RealmDesert.desert_stone1);
                        output.accept(RealmDesert.desert_stone2);
                        output.accept(RealmDesert.desert_stone3);
                        output.accept(RealmDesert.desert_stone4);
                        output.accept(RealmDesert.desert_stone_rock);
                        output.accept(RealmDesert.desert_stone_rock1);
                        output.accept(RealmDesert.desert_rock);
                        output.accept(RealmDesert.desert_rock1);
                        output.accept(RealmDesert.desert_rock2);
                        output.accept(RealmDesert.desert_rock1_c);
                        output.accept(RealmDesert.desert_rock2_c);










                    }).build());

    public static final CreativeModeTab rhyolite = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Realm_Mod.MOD_ID,"rhyolite"),
            FabricCreativeModeTab.builder().icon(()-> new ItemStack(RealmRhyolite.rhyolite))
                    .title(Component.translatable("item.realm_rhyolite"))
                    .displayItems((parameters, output) -> {
                        output.accept(RealmRhyolite.rhyolite);
                        output.accept(RealmRhyolite.rhyolite1);
                        output.accept(RealmRhyolite.rhyolite1_c);
                        output.accept(RealmRhyolite.rhyolite_rock);
                        output.accept(RealmRhyolite.rhyolite_ash_stone);
                        output.accept(RealmRhyolite.rhyolite_weather_stone);
                        output.accept(RealmRhyolite.rhyolite_age_wet);











                    }).build());


    public static final CreativeModeTab RUNES = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Realm_Mod.MOD_ID,"runes"),
            FabricCreativeModeTab.builder().icon(()-> new ItemStack(Realm_Ruins.MITHRIL_RUNE))
                    .title(Component.translatable("item.realm_runes"))
                    .displayItems((parameters, output) -> {
                        output.accept(Realm_Ruins.MITHRIL_RUNE);
                        output.accept(Realm_Ruins.MITHRIL_RUNE1);
                        output.accept(Realm_Ruins.SILVER_RUNE);
                        output.accept(Realm_Ruins.DARK_RUNE);
                        output.accept(Realm_Ruins.DARK_RUNE1);
                        output.accept(Realm_Ruins.EVIL_RUNE);
                        output.accept(Realm_Ruins.EVIL_RUNE1);
                        output.accept(Realm_Ruins.DARK_EVIL_RUNE);
                        output.accept(Realm_Ruins.STONE_RUNE);
                        output.accept(Realm_Ruins.DEEP_STONE_RUNE);
                       output.accept(Realm_Ruins.LIGHT_BIRCH_LOG_RUNE);
                       output.accept(Realm_Ruins.BIRCH_LOG_RUNE);
                       output.accept(Realm_Ruins.DEEPSLATE_RUNE);
                       output.accept(Realm_Ruins.DEEPSLATE_RUNE1);
                       output.accept(Realm_Ruins.DEEPSLATE_RUNE2);
                       output.accept(RealmBlocks.PILLAR1_rune_LOG);
                       output.accept(RealmBlocks.PILLAR2_rune_LOG);









                    }).build());


    public static final CreativeModeTab TUFF = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Realm_Mod.MOD_ID,"tuff"),
            FabricCreativeModeTab.builder().icon(()-> new ItemStack(RealmTuff.tuff_brick))
                    .title(Component.translatable("item.realm_tuff"))
                    .displayItems((parameters, output) -> {
                        output.accept(RealmTuff.tuff_brick);
                        output.accept(RealmTuff.tuff_brick1);
                        output.accept(RealmTuff.tuff_brick2);
                        output.accept(RealmTuff.tuff_brick3);
                        output.accept(RealmTuff.tuff_brick4);
                        output.accept(RealmTuff.tuff1);
                        output.accept(RealmTuff.tuff2);
                        output.accept(RealmTuff.tuff3);









                    }).build());



    public static final CreativeModeTab ORE = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Realm_Mod.MOD_ID,"ore"),
            FabricCreativeModeTab.builder().icon(()-> new ItemStack(RealmBlocks.MITHRIL_ORE))
                    .title(Component.translatable("item.realm_ore"))
                    .displayItems((parameters, output) -> {
                      output.accept(RealmBlocks.MITHRIL_ORE);
                      output.accept(RealmBlocks.ANORITE_BLOCK);
                      output.accept(RealmBlocks.ANORITE);
                      output.accept(RealmBlocks.BLACKIRON_SHARDS_BLOCK);
                      output.accept(RealmBlocks.EVIL_SHARDS);
                      output.accept(RealmBlocks.SILVER_ORE);
                      output.accept(RealmBlocks.MITHRIL_SHARDS);
                      output.accept(RealmBlocks.LARGE_MITHRIL_SHARDS);
                      output.accept(RealmBlocks.MED_MITHRIL_SHARDS);
                      output.accept(RealmBlocks.BLACK_POSS_SHARDS);
                      output.accept(RealmBlocks.VORYN_SHARDS);
                      output.accept(RealmBlocks.SUN_ORE);
                      output.accept(RealmBlocks.BLACKIRON_ORE);
                      output.accept(RealmBlocks.GRIZZ_ORE);
                      output.accept(RealmBlocks.UBLESE_ORE);
                      output.accept(RealmBlocks.TIN_ORE);
                      output.accept(RealmBlocks.CRUPT_ORE);
                      output.accept(RealmBlocks.BLACK_steel_ORE);
                      output.accept(RealmBlocks.SYLVARITE);
                      output.accept(RealmBlocks.SYLVARITE_BLOCK);
                      output.accept(RealmBlocks.glizz_BLOCK);
                      output.accept(RealmBlocks.RAMMER_BLOCK);
                      output.accept(RealmBlocks.BEIGE_BLOCK);
                      output.accept(RealmBlocks.AURORA_BLOCK);
                      output.accept(RealmBlocks.AURORA_crystal);
                      output.accept(RealmBlocks.CRYSTAlTA_BLOCK);
                      output.accept(RealmBlocks.crystalta_crystal);
                      output.accept(RealmBlocks.BERYLUV);
                      output.accept(RealmBlocks.QUARTZON);
                      output.accept(RealmBlocks.DAZZLING_CRYSTAL);
                      output.accept(RealmBlocks.KHROT_BLOCK);
                      output.accept(RealmBlocks.khrot_crystal);
                      output.accept(RealmBlocks.ruby_pile);
                      output.accept(RealmBlocks.crystal_pile);
                      output.accept(RealmBlocks.MOON_STEEL_ORE);
                      output.accept(RealmBlocks.embercrystal_ORE);
                      output.accept(RealmBlocks.evermetal_ORE);
                      output.accept(RealmBlocks.THAUMITE_ORE);
                      output.accept(RealmBlocks.VOID_CRYSTAL_ORE);
                      output.accept(RealmBlocks.manacite_ORE);
                      output.accept(RealmBlocks.mancite_ORE);
                      output.accept(RealmBlocks.nightiron_ORE);
                      output.accept(RealmBlocks.eclipse_iron_ORE);








                    }).build());

    public static final CreativeModeTab LOG = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(Realm_Mod.MOD_ID,"log"),
            FabricCreativeModeTab.builder().icon(()-> new ItemStack(Realm_logs.WHITE_PINE_LOG))
                    .title(Component.translatable("item.realm_logs"))
                    .displayItems((parameters, output) -> {
                        output.accept(Realm_logs.silverpine_log);
                        output.accept(Realm_logs.silverleaf_log);
                        output.accept(Realm_logs.dark_shadow_log);
                        output.accept(Realm_logs.BRAMBLEGROVE_LOG);
                        output.accept(Realm_logs.OBANT_LOG);
                        output.accept(Realm_logs.FOXGLOVE_LOG);
                        output.accept(Realm_logs.FOXGLOVE_PLANK);
                        output.accept(Realm_logs.FOXGLOVE_PLANK1);
                        output.accept(Realm_logs.FOXGLOVE_FENCE);
                        output.accept(Realm_logs.FOXGLOVE_FENCE1);
                        output.accept(Realm_logs.FOXGLOVE_STAIR1);
                        output.accept(Realm_logs.FOXGLOVE_STAIR);
                        output.accept(Realm_logs.CORRUPT_BEECH_LOG);
                        output.accept(Realm_logs.CORRUPT_BEECH_LEAVES);
                        output.accept(Realm_logs.MAPLEHAVEN_LOG);
                        output.accept(Realm_logs.WILLOW_BLOOM_LOG);
                        output.accept(Realm_logs.sorcerers_OAK_LOG);
                        output.accept(Realm_logs.SILVER_OAK_LOG);
                        output.accept(Realm_logs.URBAN_LOG);
                        output.accept(Realm_logs.SPUS_LOG);
                        output.accept(Realm_logs.GRIM_BIRCH_LOG);
                        output.accept(Realm_logs.BLUE_SPRUCE_LOG);
                        output.accept(Realm_logs.WHITE_PINE_LOG);
                        output.accept(Realm_logs.RED_WOOD_LOG);
                        output.accept(Realm_logs.MOSS_OAK_LOG);
                        output.accept(Realm_logs.MITHRIL_LOG);
                        output.accept(Realm_logs.CRYSTAL_OAK_LOG);
                        output.accept(Realm_logs.WHITE_OAK_LOG);
                        output.accept(Realm_logs.ALDER_LOG);
                        output.accept(Realm_logs.DARK_SOUL_LOG);
                        output.accept(Realm_logs.LIGHT_BIRCH_LOG);
                        output.accept(Realm_logs.ESWELL_BIRCH_LOG);
                        output.accept(Realm_logs.ESWELL_LEAVES);
                        output.accept(Realm_logs.ESWELL_BIRCH_LEAVES);
                        output.accept(Realm_logs.ESWELL_BIRCH_PLANKS);
                        output.accept(Realm_logs.ESWELL_BIRCH_WALL);
                        output.accept(Realm_logs.ESWELL_BIRCH_FENCE);
                        output.accept(Realm_logs.ELMWOOD_LOG);
                        output.accept(Realm_logs.GOLD_SHADOW_LOG);
                        output.accept(Realm_logs.VEIL_WOOD_LOG);
                        output.accept(Realm_logs.DARK_SOUL_PLANKS);
                        output.accept(Realm_logs.DARK_SOUL_STAIRS);
                        output.accept(Realm_logs.SUN_OAK_LOG);
                        output.accept(Realm_logs.SUN_OAK_PLANKS);
                        output.accept(Realm_logs.SUN_OAK_FENCE);
                        output.accept(Realm_logs.BLOOD_OAK_LOG);
                        output.accept(Realm_logs.BLOOD_oak_LEAVES);
                        output.accept(Realm_logs.WINTER_OAK_PLANKS);
                        output.accept(Realm_logs.WINTER_OAK_FENCE);
                        output.accept(Realm_logs.WINTER_OAK_wall);
                        output.accept(Realm_logs.WINTER_OAK_LOG);
                        output.accept(Realm_logs.ASH_OAK_LOG);
                        output.accept(Realm_logs.ASH_BIRCH_LOG);
                        output.accept(Realm_logs.WINTER_OAK_LEAVES);
                        output.accept(Realm_logs.DARK_SOUL_LEAVES);
                        output.accept(Realm_logs.SUN_OAK_LEAVES);
                        output.accept(Realm_logs.MITHRIL_LEAVES);
                        output.accept(Realm_logs.WHITE_PINE_LEAVES);
                        output.accept(Realm_logs.WINTER_BIRCH_LOG);
                        output.accept(Realm_logs.HOLLOW_ELbER_LOG);
                        output.accept(Realm_logs.ANGEL_BIRCH_LOG);
                        output.accept(Realm_logs.BURN_BIRCH_LOG);
                        output.accept(Realm_logs.BURN_BIRCH_PLANKS);
                        output.accept(Realm_logs.BURN_BIRCH_fence);
                        output.accept(Realm_logs.BURN_BIRCH_WALL);
                        output.accept(Realm_logs.BURN_BIRCH_SLAB);
                        output.accept(Realm_logs.THUNDER_OAK_LOG);
                        output.accept(Realm_logs.ORG_WILLOW_LOG);
                        output.accept(Realm_logs.STARBLOOM_LOG);
                        output.accept(Realm_logs.MOONSHADE_BIRCH_LOG);
                        output.accept(Realm_logs.SHADOW_BIRCH_LOG);
                        output.accept(Realm_logs.SHADOW_birch_LEAVES);
                        output.accept(Realm_logs.SHADOW_PINE_LOG);
                        output.accept(Realm_logs.SHADOW_PINE_PLANKS);
                        output.accept(Realm_logs.SHADOW_PINE_FENCE);
                        output.accept(Realm_logs.SHADOW_EYE_PINE_LOG);
                        output.accept(Realm_logs.DARK_SOUL_LOG_CHAIN);
                        output.accept(Realm_logs.EMBERIAR_LOG);
                        output.accept(Realm_logs.MISTWOOD_LOG);
                        output.accept(Realm_logs.DEEPCORE_LOG);
                        output.accept(Realm_logs.deepcore_planks);
                        output.accept(Realm_logs.deepcore_stair);
                        output.accept(Realm_logs.deepcore_fence);
                        output.accept(Realm_logs.moonroot_log);
                        output.accept(Realm_logs.ancient_oak_plank);
                        output.accept(Realm_logs.ancient_oak_stair);
                        output.accept(Realm_logs.ancient_oak_log);
                        output.accept(Realm_logs.elderwell_LOG);
                        output.accept(Realm_logs.weather_elderwell_LOG);
                        output.accept(Realm_logs.WEATHER_FOXGLOVE_LOG);
                        output.accept(Realm_logs.WEATHER_LIGHT_BIRCH_LOG);
                        output.accept(Realm_logs.SKYROOT_LOG);
                        output.accept(Realm_logs.VAELROOT_LOG);
                        output.accept(Realm_logs.VAELROOT_MOLD_LOG);
                        output.accept(Realm_logs.LUMINA_OAK_LOG);
                        output.accept(Realm_logs.ithildor_LOG);
                        output.accept(Realm_logs.fealith_LOG);
                        output.accept(Realm_logs.moonbloom_LOG);
                        output.accept(Realm_logs.prismoot_lOG);
                        output.accept(Realm_logs.starfall_log);
                        output.accept(Realm_logs.starfall_pine_log);
                        output.accept(Realm_logs.oak_bew_log);
                        output.accept(Realm_logs.chapel_log);
                        output.accept(Realm_logs.goldleaf_log);
                        output.accept(Realm_logs.peakroot_log);
                        output.accept(Realm_logs.vlark_log);
                        output.accept(Realm_logs.durroot_log);
                        output.accept(Realm_logs.kingroot_log);
                        output.accept(Realm_logs.forgebloom_log);
                        output.accept(Realm_logs.clanoak_log);









                    }).build());


    public static void registerCreativeModeTabs() {
        Realm_Mod.LOGGER.info("Registering Creative Mode Tabs for " + Realm_Mod.MOD_ID);
    }
}


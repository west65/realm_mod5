package dev.west.realnmod.block;

import dev.west.realnmod.Realm_Mod;
import dev.west.realnmod.block.custom.*;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.Function;

public class RealmBlocks {

    public static final Block GOATFEED_CROP = registerBlockWithoutBlockItem("goatfeed_crop",
            properties -> new GoatFeedCropBlock(properties.randomTicks().instabreak()
                    .sound(SoundType.CROP).noCollision().pushReaction(PushReaction.POPPED)));
    public static final Block Gold_WHEAT = registerBlockWithoutBlockItem("gold_wheat",
            properties -> new GoldCropBlock(properties.randomTicks().instabreak()
                    .sound(SoundType.CROP).noCollision().pushReaction(PushReaction.POPPED)));
    public static final Block DARK_SOUL_WHEAT = registerBlockWithoutBlockItem("dark_soul_wheat",
            properties -> new DarkSoulWheatCropBlock(properties.randomTicks().instabreak()
                    .sound(SoundType.CROP).noCollision().pushReaction(PushReaction.POPPED)));
    public static final Block BRIGHT_SILVER = registerBlockWithoutBlockItem("bright_silver",
            properties -> new BrightCropBlock(properties.randomTicks().instabreak()
                    .sound(SoundType.CROP).noCollision().pushReaction(PushReaction.POPPED)));

    //fantasy ore
    public static final Block MITHRIL_GLOW = registerBlock("mithril_glow",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE).lightLevel(statex-> 12)));
    public static final Block DARK_SOUL_GLOW = registerBlock("dark_soul_glow",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE).lightLevel(statex-> 9)));
    public static final Block GOLD_LIGHT_GLOW = registerBlock("gold_light_glow",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE).lightLevel(statex-> 14)));

    //ore
    public static final Block BLACKIRON_ORE = registerBlock("blackiron_ore",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block BLACK_steel_ORE = registerBlock("black_steel_ore",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block MITHRIL_ORE = registerBlock("mithril_ore",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block SILVER_ORE = registerBlock("silver_ore",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block SUN_ORE = registerBlock("sun_ore",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block GRIZZ_ORE = registerBlock("grizz_ore",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block UBLESE_ORE = registerBlock("ublese_ore",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block TIN_ORE = registerBlock("tin_ore",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block CRUPT_ORE = registerBlock("crupt_ore",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block MOON_STEEL_ORE = registerBlock("moon_steel_ore",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block embercrystal_ORE = registerBlock("embercrystal_ore",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block evermetal_ORE = registerBlock("evermetal_ore",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block THAUMITE_ORE = registerBlock("thaumite_ore",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block VOID_CRYSTAL_ORE = registerBlock("void_crystal_ore",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block manacite_ORE = registerBlock("manacite_ore",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block mancite_ORE = registerBlock("mancite_ore",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block nightiron_ORE = registerBlock("nightiron_ore",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block eclipse_iron_ORE = registerBlock("eclipse_iron_ore",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));


    public static final Block DEEP_SILVER_STONE = registerBlock("deep_silver_stone",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block DEEP_SILVER_STONE1 = registerBlock("deep_silver_stone1",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));


    //crystals
    public static final Block ANORITE = registerBlock("anorite",
            properties -> new AmethystClusterBlock(7.0f, 10.0f, properties.noOcclusion().lightLevel(statex-> 13).forceSolidOn()));
    public static final Block ANORITE_BLOCK = registerBlock("anorite_block",
            properties -> new Block( properties.noOcclusion().lightLevel(statex-> 15).forceSolidOn()));
    public static final Block BLACKIRON_SHARDS_BLOCK = registerBlock("blackiron_shards_block",
            properties -> new AmethystClusterBlock(7.0f, 10.0f, properties.noOcclusion().lightLevel(statex-> 13).forceSolidOn()));
    public static final Block EVIL_SHARDS = registerBlock("evil_shards",
            properties -> new AmethystClusterBlock(7.0f, 10.0f, properties.noOcclusion().lightLevel(statex-> 13).forceSolidOn()));
    public static final Block MITHRIL_SHARDS = registerBlock("mithril_shards",
            properties -> new AmethystClusterBlock(7.0f, 10.0f, properties.noOcclusion().lightLevel(statex-> 13).forceSolidOn()));
    public static final Block LARGE_MITHRIL_SHARDS = registerBlock("large_mithril_shards",
            properties -> new AmethystClusterBlock(7.0f, 10.0f, properties.noOcclusion().lightLevel(statex-> 13).forceSolidOn()));
    public static final Block MED_MITHRIL_SHARDS = registerBlock("med_mithril_shards",
            properties -> new AmethystClusterBlock(7.0f, 10.0f, properties.noOcclusion().lightLevel(statex-> 13).forceSolidOn()));
    public static final Block BLACK_POSS_SHARDS = registerBlock("black_poss_shards",
            properties -> new AmethystClusterBlock(7.0f, 10.0f, properties.noOcclusion().lightLevel(statex-> 13).forceSolidOn()));
    public static final Block VORYN_SHARDS = registerBlock("voryn_shards",
            properties -> new AmethystClusterBlock(7.0f, 10.0f, properties.noOcclusion().lightLevel(statex-> 13).forceSolidOn()));
    public static final Block RUDY_CRYSTAL = registerBlock("ruby_crystal",
            properties -> new RealmCrystal( properties.noOcclusion().lightLevel(statex-> 13).forceSolidOn()));
    public static final Block SMALL_CRYSTAL = registerBlock("small_crystal",
            properties -> new RealmCrystal( properties.noOcclusion().lightLevel(statex-> 13).forceSolidOn()));
    public static final Block MED1_CRYSTAL = registerBlock("med1_crystal",
            properties -> new RealmCrystal( properties.noOcclusion().lightLevel(statex-> 13).forceSolidOn()));
    public static final Block SYLVARITE = registerBlock("sylvarite",
            properties -> new AmethystClusterBlock(7.0f, 10.0f, properties.noOcclusion().lightLevel(statex-> 17).forceSolidOn()));
    public static final Block SYLVARITE_BLOCK = registerBlock("sylvarite_block",
            properties -> new Block( properties.noOcclusion().lightLevel(statex-> 15).forceSolidOn()));
    public static final Block BERYLUV = registerBlock("beryluv",
            properties -> new AmethystClusterBlock(7.0f, 10.0f, properties.noOcclusion().lightLevel(statex-> 17).forceSolidOn()));
    public static final Block QUARTZON = registerBlock("quartzon",
            properties -> new AmethystClusterBlock(7.0f, 10.0f, properties.noOcclusion().lightLevel(statex-> 17).forceSolidOn()));
    public static final Block DAZZLING_CRYSTAL = registerBlock("dazzling_crystal",
            properties -> new AmethystClusterBlock(7.0f, 10.0f, properties.noOcclusion().lightLevel(statex-> 17).forceSolidOn()));
    public static final Block STARLACE = registerBlock("starlace",
            properties -> new RealmCrystal(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE).noOcclusion().lightLevel(statex-> 13).forceSolidOn()));
    public static final Block AZURITE_crystal = registerBlock("azurite_crystal",
            properties -> new RealmCrystal(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE).noOcclusion().lightLevel(statex-> 13).forceSolidOn()));
    public static final Block AURORA_crystal = registerBlock("aurora_crystal",
            properties -> new AmethystClusterBlock(7.0f, 10.0f, properties.noOcclusion().lightLevel(statex-> 13).forceSolidOn()));
    public static final Block crystalta_crystal = registerBlock("crystalta_crystal",
            properties -> new AmethystClusterBlock(7.0f, 10.0f, properties.noOcclusion().lightLevel(statex-> 13).forceSolidOn()));
    public static final Block khrot_crystal = registerBlock("khrot_crystal",
            properties -> new AmethystClusterBlock(7.0f, 10.0f, properties.noOcclusion().lightLevel(statex-> 13).forceSolidOn()));
    public static final Block ruby_pile = registerBlock("ruby_pile",
            properties -> new AmethystClusterBlock(7.0f, 10.0f, properties.noOcclusion().lightLevel(statex-> 13).forceSolidOn()));
    public static final Block crystal_pile = registerBlock("crystal_pile",
            properties -> new AmethystClusterBlock(7.0f, 10.0f, properties.noOcclusion().lightLevel(statex-> 13).forceSolidOn()));
    public static final Block crystal_pile1 = registerBlock("crystal_pile1",
            properties -> new AmethystClusterBlock(7.0f, 10.0f, properties.noOcclusion().lightLevel(statex-> 13).forceSolidOn()));




    //crystal blocks
    public static final Block glizz_BLOCK = registerBlock("glizz_block",
            properties -> new Block( properties.noOcclusion().lightLevel(statex-> 15).forceSolidOn()));
    public static final Block RAMMER_BLOCK = registerBlock("rammer_block",
            properties -> new Block( properties.noOcclusion().lightLevel(statex-> 15).forceSolidOn()));
    public static final Block BEIGE_BLOCK = registerBlock("beige_block",
            properties -> new Block( properties.noOcclusion().lightLevel(statex-> 15).forceSolidOn()));
    public static final Block AURORA_BLOCK = registerBlock("aurora_block",
            properties -> new Block( properties.noOcclusion().lightLevel(statex-> 13).forceSolidOn()));
    public static final Block CRYSTAlTA_BLOCK = registerBlock("crystalta_block",
            properties -> new Block( properties.noOcclusion().lightLevel(statex-> 13).forceSolidOn()));
    public static final Block KHROT_BLOCK = registerBlock("khrot_block",
            properties -> new Block( properties.noOcclusion().lightLevel(statex-> 13).forceSolidOn()));
    public static final Block RUBY_STONE = registerBlock("ruby_stone",
            properties -> new Block( properties.noOcclusion().lightLevel(statex-> 13).forceSolidOn()));

      //pillars
    public static final Block LIGHT_MITHRIL_PILLAR_LOG = registerBlock("light_mithril_pillar_log",
            properties -> new RotatedPillarBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block CRYSTAL_PILLAR_LOG = registerBlock("crystal_pillar_log",
            properties -> new RotatedPillarBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block DARK_PILLAR_LOG = registerBlock("dark_pillar_log",
            properties -> new RotatedPillarBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block DARK_PILLAR1_LOG = registerBlock("dark_pillar1_log",
            properties -> new RotatedPillarBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block PILLAR_LOG = registerBlock("pillar_log",
            properties -> new RotatedPillarBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block PILLAR1_LOG = registerBlock("pillar1_log",
            properties -> new RotatedPillarBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block DESERT_PILLAR_LOG = registerBlock("desert_pillar_log",
            properties -> new RotatedPillarBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block PILLAR_1_LOG = registerBlock("pillar_1_log",
            properties -> new RotatedPillarBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block MITHRILSPIRE_LOG = registerBlock("mithrilspire_log",
            properties -> new RotatedPillarBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block HAMMERPEAK_LOG = registerBlock("hammerpeak_log",
            properties -> new RotatedPillarBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block silverleaf_pillar_LOG = registerBlock("silverleaf_pillar_log",
            properties -> new RotatedPillarBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block oathstone_pillar_LOG = registerBlock("oathstone_pillar_log",
            properties -> new RotatedPillarBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block stonewardon_pillar_LOG = registerBlock("stonewardon_pillar_log",
            properties -> new RotatedPillarBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block stonefather_pillar_LOG = registerBlock("stonefather_pillar_log",
            properties -> new RotatedPillarBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block mithirlwatch_pillar_LOG = registerBlock("mithirlwatch_pillar_log",
            properties -> new RotatedPillarBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block hammerhall_pillar_LOG = registerBlock("hammerhall_pillar_log",
            properties -> new RotatedPillarBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block red_rod_pillar_LOG = registerBlock("red_rod_pillar_log",
            properties -> new RotatedPillarBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block mithril_rod_pillar_LOG = registerBlock("mithril_rod_pillar_log",
            properties -> new RotatedPillarBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block mithril_pillar_LOG = registerBlock("mithril_pillar_log",
            properties -> new RotatedPillarBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block mithril_pillar1_LOG = registerBlock("mithril_pillar1_log",
            properties -> new RotatedPillarBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block aged_mithril_pillar_log = registerBlock("aged_mithril_pillar_log",
            properties -> new RotatedPillarBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));




    //crate
    public static final Block CRATE_LOG = registerBlock("crate_log",
            properties -> new RotatedPillarBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD)));
    public static final Block CRATE1_LOG = registerBlock("crate1_log",
            properties -> new RotatedPillarBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD)));
    public static final Block rudy_crate = registerBlock("rudy_crate",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD).noOcclusion().lightLevel(statex-> 10)));
    public static final Block light_crystal_crate = registerBlock( "light_crystal_crate",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD).noOcclusion().lightLevel(statex-> 9)));
    public static final Block work_bench = registerBlock( "work_bench",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD).noOcclusion()));
    public static final Block starshard_crate = registerBlock( "starshard_crate",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD).noOcclusion()));
    public static final Block small_starshard_crate = registerBlock( "small_starshard_crate",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD).noOcclusion()));
    public static final Block small_light_crystal_crate = registerBlock( "small_light_crystal_crate",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD).noOcclusion().lightLevel(statex-> 9)));
    public static final Block small1_light_crystal_crate = registerBlock( "small1_light_crystal_crate",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD).noOcclusion().lightLevel(statex-> 9)));
    public static final Block small2_light_crystal_crate = registerBlock( "small2_light_crystal_crate",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD).noOcclusion().lightLevel(statex-> 9)));
    public static final Block slim_light_crystal_crate = registerBlock( "slim_light_crystal_crate",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD).noOcclusion().lightLevel(statex-> 9)));
    public static final Block ironcrysl_crate = registerBlock("ironcryst_crate",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD).noOcclusion().lightLevel(statex-> 9)));
    public static final Block khrot_crystal_crate = registerBlock("khrot_crystal_crate",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD).noOcclusion().lightLevel(statex-> 9)));
    public static final Block aurora_crystal_crate = registerBlock("aurora_crystal_crate",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD).noOcclusion().lightLevel(statex-> 12)));

    //rune
    public static final Block PILLAR1_rune_LOG = registerBlock("pillar1_rune_log",
            properties -> new RotatedPillarBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final Block PILLAR2_rune_LOG = registerBlock("pillar2_rune_log",
            properties -> new RotatedPillarBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.STONE)));






    //evil_ice
    public static final Block ash_ice_block = registerBlock("ash_ice_block",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.PACKED_MUD)));
    public static final Block brown_ash_block = registerBlock("brown_ash_block",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.PACKED_MUD)));




    //benches
    public static final Block bench = registerBlock("bench",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD).noOcclusion()));











    //grass
    public static final Block MITHRIL_BLOCK = registerBlock("mithril_block",
            properties -> new GrassBlock(properties.strength(1.0F).mapColor(MapColor.PLANT).lightLevel(statex-> 13).requiresCorrectToolForDrops()));
    public static final Block silver_BLOCK = registerBlock("silver_block",
            properties -> new GrassBlock(properties.strength(1.0F).mapColor(MapColor.PLANT).lightLevel(statex-> 13).requiresCorrectToolForDrops()));
    public static final Block ASH_BLOCK = registerBlock("ash_block",
            properties -> new GrassBlock(properties.strength(1.0F).mapColor(MapColor.PLANT).lightLevel(statex-> 6).requiresCorrectToolForDrops()));
    public static final Block LIGHT_YELLOW_BLOCK = registerBlock("light_yellow_block",
            properties -> new GrassBlock(properties.strength(1.0F).mapColor(MapColor.PLANT).lightLevel(statex-> 13).requiresCorrectToolForDrops()));
    public static final Block DARK_GREEN_BLOCK = registerBlock("dark_green_block",
            properties -> new GrassBlock(properties.strength(1.0F).mapColor(MapColor.PLANT).lightLevel(statex-> 6).requiresCorrectToolForDrops()));
    public static final Block DARK_GLOW_BLOCK = registerBlock("dark_glow_block",
            properties -> new GrassBlock(properties.strength(1.0F).mapColor(MapColor.COLOR_LIGHT_GREEN).lightLevel(statex-> 6).requiresCorrectToolForDrops()));
    public static final Block DARK_GLOM_BLOCK = registerBlock("dark_glom_block",
            properties -> new GrassBlock(properties.strength(1.0F).mapColor(MapColor.COLOR_GREEN).lightLevel(statex-> 8).requiresCorrectToolForDrops()));
    public static final Block LIGHT_GRAY_BLOCK = registerBlock("light_gray_block",
            properties -> new GrassBlock(properties.strength(1.0F).mapColor(MapColor.COLOR_GRAY).lightLevel(statex-> 8).requiresCorrectToolForDrops()));
    public static final Block LIGHT_ORG_BLOCK = registerBlock("light_org_block",
            properties -> new GrassBlock(properties.strength(1.0F).mapColor(MapColor.COLOR_GRAY).lightLevel(statex-> 10).requiresCorrectToolForDrops()));
    public static final Block cloudveil_grass_block = registerBlock("cloudveil_grass_block",
            properties -> new GrassBlock(properties.strength(1.0F).mapColor(MapColor.COLOR_GRAY).lightLevel(statex-> 10).requiresCorrectToolForDrops()));
    public static final Block starroot_grass_block = registerBlock("starroot_grass_block",
            properties -> new GrassBlock(properties.strength(1.0F).mapColor(MapColor.COLOR_GRAY).lightLevel(statex-> 5).requiresCorrectToolForDrops()));
    public static final Block hillgrass_block = registerBlock("hillgrass_block",
            properties -> new GrassBlock(properties.strength(1.0F).mapColor(MapColor.COLOR_GRAY).requiresCorrectToolForDrops()));
    public static final Block silverstalk_block = registerBlock("silverstalk_block",
            properties -> new GrassBlock(properties.strength(1.0F).mapColor(MapColor.COLOR_GRAY).requiresCorrectToolForDrops().lightLevel(statex-> 9).requiresCorrectToolForDrops()));
    public static final Block ravenstalk_block = registerBlock("ravenstalk_block",
            properties -> new GrassBlock(properties.strength(1.0F).mapColor(MapColor.COLOR_GRAY).requiresCorrectToolForDrops().lightLevel(statex-> 6).requiresCorrectToolForDrops()));
    public static final Block crystalreed_block = registerBlock("crystalreed_block",
            properties -> new GrassBlock(properties.strength(1.0F).mapColor(MapColor.COLOR_GRAY).requiresCorrectToolForDrops().lightLevel(statex-> 4).requiresCorrectToolForDrops()));

    //wool
    public static final Block evil_wool = registerBlock("evil_wool",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));
    public static final Block moss_wool = registerBlock("moss_wool",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));
    public static final Block mithril_wool = registerBlock("mithril_wool",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));
    public static final Block epic_wool = registerBlock("epic_wool",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));
    public static final Block epic_wool_slab = registerBlock("epic_wool_slab",
            properties -> new SlabBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));
    public static final Block elder_wool = registerBlock("elder_wool",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));
    public static final Block elder_wool_stair = registerBlock("elder_wool_stair",
            properties -> new StairBlock(RealmBlocks.elder_wool.defaultBlockState(),
                    properties.strength(3f).requiresCorrectToolForDrops()));
    public static final Block elder_wool_slab = registerBlock("elder_wool_slab",
            properties -> new SlabBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));
    public static final Block elder_wool_wall = registerBlock("elder_wool_wall",
            properties -> new WallBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));
    public static final Block woolforge_wool = registerBlock("woolforge_wool",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));
    public static final Block woolforge_wool_slab = registerBlock("woolforge_wool_slab",
            properties -> new SlabBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));
    public static final Block woolforge_wool_stair = registerBlock("woolforge_wool_stair",
            properties -> new StairBlock(RealmBlocks.woolforge_wool.defaultBlockState(),
                    properties.strength(3f).requiresCorrectToolForDrops()));
    public static final Block silverfleece_wool = registerBlock("silverfleece_wool",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));
    public static final Block silverfleece_wool_slab = registerBlock("silverfleece_wool_slab",
            properties -> new SlabBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));
    public static final Block silverfleece_wool_stair = registerBlock("silverfleece_wool_stair",
            properties -> new StairBlock(RealmBlocks.silverfleece_wool.defaultBlockState(),
                    properties.strength(3f).requiresCorrectToolForDrops()));
    public static final Block silverfleece_wool_wall = registerBlock("silverfleece_wool_wall",
            properties -> new WallBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));
    public static final Block dark_star_wool = registerBlock("dark_star_wool",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));
    public static final Block dark_star_wool_slab = registerBlock("dark_star_wool_slab",
            properties -> new SlabBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));
    public static final Block dark_star_wool_stair = registerBlock("dark_star_wool_stair",
            properties -> new StairBlock(RealmBlocks.dark_star_wool.defaultBlockState(),
                    properties.strength(3f).requiresCorrectToolForDrops()));
    public static final Block dark_under_wool = registerBlock("dark_under_wool",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));
    public static final Block ironfleece = registerBlock("ironfleece",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));
    public static final Block ironfleece_stair = registerBlock("ironfleece_stair",
            properties -> new StairBlock(RealmBlocks.ironfleece.defaultBlockState(),
                    properties.strength(3f).requiresCorrectToolForDrops()));
    public static final Block runefleece = registerBlock("runefleece",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));
    public static final Block runefleece_stair = registerBlock("runefleece_stair",
            properties -> new StairBlock(RealmBlocks.runefleece.defaultBlockState(),
                    properties.strength(3f).requiresCorrectToolForDrops()));
    public static final Block cavernwool = registerBlock("cavernwool",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));
    public static final Block caverwool_stair = registerBlock("caverwool_stair",
            properties -> new StairBlock(RealmBlocks.cavernwool.defaultBlockState(),
                    properties.strength(3f).requiresCorrectToolForDrops()));
    public static final Block hearthwool = registerBlock("hearthwool",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOL)));
    public static final Block hearthwool_stair = registerBlock("hearthwool_stair",
            properties -> new StairBlock(RealmBlocks.hearthwool.defaultBlockState(),
                    properties.strength(3f).requiresCorrectToolForDrops()));


    //coins
    public static final Block GOLD_COINS = registerBlock("gold_coins",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.COPPER)));
    public static final Block GOLD_COINS1 = registerBlock("gold_coins1",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.COPPER)));



    //scrolls
    public static final Block ANCIENT_SCROLL = registerBlock("ancient_scroll",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.COBWEB)));
    public static final Block ANCIENT_SCROLLS1 = registerBlock("ancient_scrolls1",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.COBWEB)));
    public static final Block ANCIENT_MAP = registerBlock("ancient_map",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.COBWEB)));

    //plants
    public static final Block bluedrip_berry = registerBlock("bluedrip_berry",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.GRASS).noCollision()));
    public static final Block glow_berry = registerBlock("glow_berry",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.GRASS).noCollision().lightLevel(statex-> 8)));
    public static final Block blue_mushroom = registerBlock("blue_mushroom",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision()));
    public static final Block light_mushroom = registerBlock("light_mushroom",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision().lightLevel(statex-> 7)));
    public static final Block crystal_mushroom = registerBlock("crystal_mushroom",
            properties -> new Block( properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision().lightLevel(statex-> 7)));
    public static final Block blue_aged_weed = registerBlock("blue_aged_weed",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision().lightLevel(statex-> 7)));
    public static final Block large_crystal_flower = registerBlock("large_crystal_flower",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision().lightLevel(statex-> 7)));
    public static final Block moon_bloom = registerBlock("moon_bloom",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision().lightLevel(statex-> 7)));
    public static final Block shadow_mushroom = registerBlock("shadow_mushroom",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision()));
    public static final Block starpetal_mushroom = registerBlock("starpetal_mushroom",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision().lightLevel(statex-> 9)));
    public static final Block skybloom_mushroom = registerBlock("skybloom_mushroom",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision().lightLevel(statex-> 10)));
    public static final Block iron_bloom = registerBlock("iron_bloom",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision().lightLevel(statex-> 10)));
    public static final Block emberthorn = registerBlock("emberthorn",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision().lightLevel(statex-> 10)));
    public static final Block bloodthorn = registerBlock("bloodthorn",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision().lightLevel(statex-> 10)));
    public static final Block blackroot = registerBlock("blackroot",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision().lightLevel(statex-> 10)));
    public static final Block ironcap = registerBlock("ironcap",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision().lightLevel(statex-> 10)));
    public static final Block faeberry = registerBlock("faeberry",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision().lightLevel(statex-> 10)));
    public static final Block mistberry = registerBlock("mistberry",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision().lightLevel(statex-> 13)));
    public static final Block oreflower = registerBlock("oreflower",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision().lightLevel(statex-> 13)));
    public static final Block WYRMTHORN = registerBlock("wyrmthorn",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision().lightLevel(statex-> 8)));
    public static final Block ASTRAL = registerBlock("astral",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision()));
    public static final Block GREENLEAF_BERRY = registerBlock("greenleaf_berry",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision()));
    public static final Block DEWCAP = registerBlock("dewcap",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision()));
    public static final Block RUNECAP = registerBlock("runecap",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision()));
    public static final Block RUNCAP = registerBlock("runcap",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision().lightLevel(statex-> 10)));
    public static final Block DARKCAP = registerBlock("darkcap",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision().lightLevel(statex-> 10)));
    public static final Block FORGECAP = registerBlock("forgecap",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision().lightLevel(statex-> 10)));
    public static final Block GRAVECAP = registerBlock("gravecap",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision().lightLevel(statex-> 10)));
    public static final Block ironmoss = registerBlock("ironmoss",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision()));
    public static final Block ironspore = registerBlock("ironspore",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision().lightLevel(statex-> 13)));
    public static final Block deeprose = registerBlock("deeprose",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision().lightLevel(statex-> 6)));
    public static final Block silverbell = registerBlock("silverbell",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision().lightLevel(statex-> 6)));
    public static final Block mooncup = registerBlock("mooncup",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision().lightLevel(statex-> 6)));
    public static final Block dreammoss = registerBlock("dreammoss",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision().lightLevel(statex-> 6)));
    public static final Block goldveil = registerBlock("goldveil",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision().lightLevel(statex-> 8)));
    public static final Block norrot = registerBlock("norrot",
            properties -> new Block(properties.strength(1.0F).noOcclusion()
                    .requiresCorrectToolForDrops().sound(SoundType.MOSS).noCollision().lightLevel(statex-> 3)));



    //fantasy path
    public static final Block mist_dirt = registerBlock("mist_dirt",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.GRASS)));
    public static final Block moonway = registerBlock("moonway",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.GRASS)));
    public static final Block windpath = registerBlock("windpath",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.GRASS)));
    public static final Block ash_path = registerBlock("ash_path",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.GRASS)));
    public static final Block grayvale = registerBlock("grayvale",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.GRAVEL)));
    public static final Block mistroot_way = registerBlock("mistroot_way",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.GRAVEL)));
    public static final Block shadow_walk = registerBlock("shadow_walk",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.GRAVEL)));
    public static final Block brook_way = registerBlock("brook_way",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.GRAVEL)));
    public static final Block echo_trail = registerBlock("echo_trail",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.GRAVEL)));


    //glowstone
    public static final Block gleamrock = registerBlock("gleamrock",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.GLASS).lightLevel(statex-> 10)));
    public static final Block goldfire_gem = registerBlock("goldfire_gem",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.GLASS).lightLevel(statex-> 10)));
    public static final Block silvaris = registerBlock("silvaris",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.GLASS).lightLevel(statex-> 10)));
    public static final Block lythiel_stone = registerBlock("lythiel_stone",
            properties -> new Block(properties.strength(1.0F)
                    .lightLevel(statex-> 10).sound(SoundType.GLASS).lightLevel(statex-> 14)));
    public static final Block everglow_stone = registerBlock("everglow_stone",
            properties -> new Block(properties.strength(1.0F)
                    .lightLevel(statex-> 10).sound(SoundType.GLASS).lightLevel(statex-> 9)));
    public static final Block duraglow = registerBlock("duraglow",
            properties -> new Block(properties.strength(1.0F)
                    .lightLevel(statex-> 10).sound(SoundType.GLASS).lightLevel(statex-> 15)));



    public static ResourceKey<Block> getRK(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }



    private static Block registerBlockWithoutBlockItem(String name, Function<BlockBehaviour.Properties, Block> function) {
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(Realm_Mod.MOD_ID, name), function.apply(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Realm_Mod.MOD_ID, name)))));
    }




    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of()
                .setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Realm_Mod.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(Realm_Mod.MOD_ID, name), toRegister);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Realm_Mod.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Realm_Mod.MOD_ID, name)))));
    }

    public static void registerModBlocks() {
        Realm_Mod.LOGGER.info("Registering Mod Blocks for " + Realm_Mod.MOD_ID);
    }
}



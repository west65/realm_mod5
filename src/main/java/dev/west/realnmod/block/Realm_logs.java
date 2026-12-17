package dev.west.realnmod.block;

import dev.west.realnmod.Realm_Mod;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.sounds.AmbientLeavesBlockSoundPlayer;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.Function;

public class Realm_logs {



    public static final Block MAPLEHAVEN_LOG = registerBlock("maplehaven_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block WILLOW_BLOOM_LOG = registerBlock("willow_bloom_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block sorcerers_OAK_LOG = registerBlock("sorcerers_oak_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block SILVER_OAK_LOG = registerBlock("silver_oak_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block BLUE_SPRUCE_LOG = registerBlock("blue_spruce_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block WHITE_PINE_LOG = registerBlock("white_pine_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MOSS_OAK_LOG = registerBlock("moss_oak_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MITHRIL_LOG = registerBlock("mithril_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block GOLDEN_PINE_LOG = registerBlock("golden_pine_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block CRYSTAL_OAK_LOG = registerBlock("crystal_oak_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block WHITE_OAK_LOG = registerBlock("white_oak_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block DARK_SOUL_LOG = registerBlock("dark_soul_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block SUN_OAK_LOG = registerBlock("sun_oak_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block BLOOD_OAK_LOG = registerBlock("blood_oak_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block DARK_SOUL_PLANKS = registerBlock("dark_soul_planks",
            properties -> new Block(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block DARK_SOUL_STAIRS = registerBlock("dark_soul_stairs",
            properties -> new StairBlock(Realm_logs.DARK_SOUL_PLANKS.defaultBlockState(),
                    properties.strength(3f).requiresCorrectToolForDrops()));
    public static final Block SUN_OAK_PLANKS = registerBlock("sun_oak_planks",
            properties -> new Block(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block SUN_OAK_FENCE = registerBlock("sun_oak_fence",
            properties -> new FenceBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block WINTER_OAK_PLANKS = registerBlock("winter_oak_planks",
            properties -> new Block(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block WINTER_OAK_LOG = registerBlock("winter_oak_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block ASH_OAK_LOG = registerBlock("ash_oak_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block WINTER_OAK_LEAVES = registerBlock("winter_oak_leaves",
            properties -> new UntintedParticleLeavesBlock(0.01f, ParticleTypes.CHERRY_LEAVES, AmbientLeavesBlockSoundPlayer.noAmbientSound(),
                    properties.mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.AZALEA_LEAVES)
                            .noOcclusion().isValidSpawn(Blocks::ocelotOrParrot).isSuffocating(Blocks::never)
                            .ignitedByLava().pushReaction(PushReaction.POPPED).isRedstoneConductor(Blocks::never)));
    public static final Block DARK_SOUL_LEAVES = registerBlock("dark_soul_leaves",
            properties -> new UntintedParticleLeavesBlock(0.01f, ParticleTypes.CHERRY_LEAVES, AmbientLeavesBlockSoundPlayer.noAmbientSound(),
                    properties.mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.AZALEA_LEAVES)
                            .noOcclusion().isValidSpawn(Blocks::ocelotOrParrot).isSuffocating(Blocks::never)
                            .ignitedByLava().pushReaction(PushReaction.POPPED).isRedstoneConductor(Blocks::never)));
    public static final Block SUN_OAK_LEAVES = registerBlock("sun_oak_leaves",
            properties -> new UntintedParticleLeavesBlock(0.01f, ParticleTypes.CHERRY_LEAVES, AmbientLeavesBlockSoundPlayer.noAmbientSound(),
                    properties.mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.AZALEA_LEAVES)
                            .noOcclusion().isValidSpawn(Blocks::ocelotOrParrot).isSuffocating(Blocks::never)
                            .ignitedByLava().pushReaction(PushReaction.POPPED).isRedstoneConductor(Blocks::never)));
    public static final Block MITHRIL_LEAVES = registerBlock("mithril_leaves",
            properties -> new UntintedParticleLeavesBlock(0.01f, ParticleTypes.CHERRY_LEAVES, AmbientLeavesBlockSoundPlayer.noAmbientSound(),
                    properties.mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.AZALEA_LEAVES)
                            .noOcclusion().isValidSpawn(Blocks::ocelotOrParrot).isSuffocating(Blocks::never)
                            .ignitedByLava().pushReaction(PushReaction.POPPED).isRedstoneConductor(Blocks::never)));
    public static final Block WHITE_PINE_LEAVES = registerBlock("white_pine_leaves",
            properties -> new UntintedParticleLeavesBlock(0.01f, ParticleTypes.CHERRY_LEAVES, AmbientLeavesBlockSoundPlayer.noAmbientSound(),
                    properties.mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.AZALEA_LEAVES)
                            .noOcclusion().isValidSpawn(Blocks::ocelotOrParrot).isSuffocating(Blocks::never)
                            .ignitedByLava().pushReaction(PushReaction.POPPED).isRedstoneConductor(Blocks::never)));
    public static final Block ANGEL_BIRCH_LOG = registerBlock("angel_birch_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block BURN_BIRCH_LOG = registerBlock("burn_birch_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block BURN_BIRCH_PLANKS = registerBlock("burn_birch_planks",
            properties -> new Block(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block BURN_BIRCH_WALL = registerBlock("burn_birch_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block BURN_BIRCH_SLAB = registerBlock("burn_birch_slab",
            properties -> new SlabBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block BURN_BIRCH_fence = registerBlock("burn_birch_fence",
            properties -> new FenceBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block THUNDER_OAK_LOG = registerBlock("thunder_oak_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MOONSHADE_BIRCH_LOG = registerBlock("moonshade_birch_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block LIGHT_BIRCH_LOG = registerBlock("light_birch_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block GRIM_BIRCH_LOG = registerBlock("grim_birch_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block SPUS_LOG = registerBlock("spus_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block URBAN_LOG = registerBlock("urban_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block ESWELL_BIRCH_LOG = registerBlock("eswell_birch_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block GOLD_SHADOW_LOG = registerBlock("gold_shadow_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block VEIL_WOOD_LOG = registerBlock("veil_wood_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block EMBERIAR_LOG = registerBlock("emberiar_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block MISTWOOD_LOG = registerBlock("mistwood_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block DEEPCORE_LOG = registerBlock("deepcore_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block SHADOW_BIRCH_LOG = registerBlock("shadow_birch_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block DARK_SOUL_LOG_CHAIN = registerBlock("dark_soul_log_chain",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block ORG_WILLOW_LOG = registerBlock("org_willow_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block STARBLOOM_LOG = registerBlock("starbloom_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block ALDER_LOG = registerBlock("alder_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block SHADOW_PINE_LOG = registerBlock("shadow_pine_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block RED_WOOD_LOG = registerBlock("red_wood_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block SHADOW_PINE_PLANKS = registerBlock("shadow_pine_planks",
            properties -> new Block(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block SHADOW_PINE_FENCE = registerBlock("shadow_pine_fence",
            properties -> new FenceBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block SHADOW_EYE_PINE_LOG = registerBlock("shadow_eye_pine_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block WINTER_BIRCH_LOG = registerBlock("winter_birch_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block HOLLOW_ELbER_LOG = registerBlock("hollow_elber_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block ESWELL_LEAVES = registerBlock("eswell_leaves",
            properties -> new UntintedParticleLeavesBlock(0.01f, ParticleTypes.CHERRY_LEAVES, AmbientLeavesBlockSoundPlayer.noAmbientSound(),
                    properties.mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.AZALEA_LEAVES)
                            .noOcclusion().isValidSpawn(Blocks::ocelotOrParrot).isSuffocating(Blocks::never)
                            .ignitedByLava().pushReaction(PushReaction.POPPED).isRedstoneConductor(Blocks::never)));
    public static final Block SHADOW_birch_LEAVES = registerBlock("shadow_birch_leaves",
            properties -> new UntintedParticleLeavesBlock(0.01f, ParticleTypes.CHERRY_LEAVES, AmbientLeavesBlockSoundPlayer.noAmbientSound(),
                    properties.mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.AZALEA_LEAVES)
                            .noOcclusion().isValidSpawn(Blocks::ocelotOrParrot).isSuffocating(Blocks::never)
                            .ignitedByLava().pushReaction(PushReaction.POPPED).isRedstoneConductor(Blocks::never)));
    public static final Block BLOOD_oak_LEAVES = registerBlock("blood_oak_leaves",
            properties -> new UntintedParticleLeavesBlock(0.01f, ParticleTypes.CHERRY_LEAVES, AmbientLeavesBlockSoundPlayer.noAmbientSound(),
                    properties.mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.AZALEA_LEAVES)
                            .noOcclusion().isValidSpawn(Blocks::ocelotOrParrot).isSuffocating(Blocks::never)
                            .ignitedByLava().pushReaction(PushReaction.POPPED).isRedstoneConductor(Blocks::never)));
    public static final Block ASH_BIRCH_LOG = registerBlock("ash_birch_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block WINTER_OAK_FENCE = registerBlock("winter_oak_fence",
            properties -> new FenceBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block WINTER_OAK_wall = registerBlock("winter_oak_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block ESWELL_BIRCH_PLANKS = registerBlock("eswell_birch_planks",
            properties -> new Block(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block ESWELL_BIRCH_WALL = registerBlock("eswell_birch_wall",
            properties -> new WallBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block ESWELL_BIRCH_FENCE = registerBlock("eswell_birch_fence",
            properties -> new FenceBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block CORRUPT_BEECH_LOG = registerBlock("corrupt_beech_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block CORRUPT_BEECH_LEAVES = registerBlock("corrupt_beech_leaves",
            properties -> new UntintedParticleLeavesBlock(0.01f, ParticleTypes.ORANGE_POPLAR_LEAVES, AmbientLeavesBlockSoundPlayer.noAmbientSound(),
                    properties.mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.AZALEA_LEAVES)
            .noOcclusion().isValidSpawn(Blocks::ocelotOrParrot).isSuffocating(Blocks::never)
            .ignitedByLava().pushReaction(PushReaction.POPPED).isRedstoneConductor(Blocks::never)));
    public static final Block ESWELL_BIRCH_LEAVES = registerBlock("eswell_birch_leaves",
            properties -> new UntintedParticleLeavesBlock(0.01f, ParticleTypes.ORANGE_POPLAR_LEAVES, AmbientLeavesBlockSoundPlayer.noAmbientSound(),
                    properties.mapColor(MapColor.PLANT).strength(0.2F).randomTicks().sound(SoundType.AZALEA_LEAVES)
                            .noOcclusion().isValidSpawn(Blocks::ocelotOrParrot).isSuffocating(Blocks::never)
                            .ignitedByLava().pushReaction(PushReaction.POPPED).isRedstoneConductor(Blocks::never)));
    public static final Block FOXGLOVE_LOG = registerBlock("foxglove_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block OBANT_LOG = registerBlock("obant_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block BRAMBLEGROVE_LOG = registerBlock("bramblegrove_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block moonroot_log = registerBlock("moonroot_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block FOXGLOVE_PLANK = registerBlock("foxglove_plank",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD)));
    public static final Block FOXGLOVE_FENCE = registerBlock("foxglove_fence",
            properties -> new FenceBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD)));
    public static final Block FOXGLOVE_STAIR = registerBlock("foxglove_stair",
            properties -> new StairBlock(Realm_logs.FOXGLOVE_PLANK.defaultBlockState(),
            properties.strength(3f).requiresCorrectToolForDrops()));
    public static final Block FOXGLOVE_PLANK1 = registerBlock("foxglove_plank1",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD)));
    public static final Block FOXGLOVE_FENCE1 = registerBlock("foxglove_fence1",
            properties -> new FenceBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD)));
    public static final Block FOXGLOVE_STAIR1 = registerBlock("foxglove_stair1",
            properties -> new StairBlock(Realm_logs.FOXGLOVE_PLANK1.defaultBlockState(),
                    properties.strength(3f).requiresCorrectToolForDrops()));
    public static final Block ancient_oak_plank = registerBlock("ancient_oak_plank",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD)));
    public static final Block ancient_oak_stair = registerBlock("ancient_oak_stair",
            properties -> new StairBlock(Realm_logs.ancient_oak_plank.defaultBlockState(),
                    properties.strength(3f).requiresCorrectToolForDrops()));
    public static final Block ancient_oak_log = registerBlock("ancient_oak_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block deepcore_planks = registerBlock("deepcore_planks",
            properties -> new Block(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD)));
    public static final Block deepcore_stair = registerBlock("deepcore_stair",
            properties -> new StairBlock(Realm_logs.deepcore_planks.defaultBlockState(),
                    properties.strength(3f).requiresCorrectToolForDrops()));
    public static final Block deepcore_fence = registerBlock("deepcore_fence",
            properties -> new FenceBlock(properties.strength(1.0F)
                    .requiresCorrectToolForDrops().sound(SoundType.WOOD)));
    public static final Block elderwell_LOG = registerBlock("elderwell_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block weather_elderwell_LOG = registerBlock("weather_elderwell_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block WEATHER_FOXGLOVE_LOG = registerBlock("weather_foxglove_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block WEATHER_LIGHT_BIRCH_LOG = registerBlock("weather_light_birch_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block SKYROOT_LOG = registerBlock("skyroot_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block VAELROOT_LOG = registerBlock("vaelroot_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block VAELROOT_MOLD_LOG = registerBlock("vaelroot_mold_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block ELMWOOD_LOG = registerBlock("elmwood_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block LUMINA_OAK_LOG = registerBlock("lumina_oak_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block ithildor_LOG = registerBlock("ithildor_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block fealith_LOG = registerBlock("fealith_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block moonbloom_LOG = registerBlock("moonbloom_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block prismoot_lOG = registerBlock("prismoot_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block starfall_log = registerBlock("starfall_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block starfall_pine_log = registerBlock("starfall_pine_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block oak_bew_log = registerBlock("oak_bew_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block chapel_log = registerBlock("chapel_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block goldleaf_log = registerBlock("goldleaf_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block peakroot_log = registerBlock("peakroot_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block vlark_log = registerBlock("vlark_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block dark_shadow_log = registerBlock("dark_shadow_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block durroot_log = registerBlock("durroot_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block kingroot_log = registerBlock("kingroot_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block forgebloom_log = registerBlock("forgebloom_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block clanoak_log = registerBlock("clanoak_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block silverleaf_log = registerBlock("silverleaf_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));
    public static final Block silverpine_log = registerBlock("silverpine_log",
            properties -> new RotatedPillarBlock(properties.mapColor(MapColor.WOOD).strength(2f)
                    .sound(SoundType.WOOD).ignitedByLava()));




    public static ResourceKey<Block> getRK(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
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

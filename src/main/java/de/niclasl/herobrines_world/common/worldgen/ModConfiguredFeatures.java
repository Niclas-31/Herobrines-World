package de.niclasl.herobrines_world.common.worldgen;

import de.niclasl.herobrines_world.HerobrinesWorld;
import de.niclasl.herobrines_world.common.registries.blocks.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

import java.util.List;

public class ModConfiguredFeatures {
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_ASH_SMALL = registerKey("ore_ash_small");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_ASH = registerKey("ore_ash");

    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_FROZEN_HEART_SMALL = registerKey("ore_frozen_heart_small");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_FROZEN_HEART = registerKey("ore_frozen_heart");

    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_GREEN_SMALL = registerKey("ore_green_small");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_GREEN = registerKey("ore_green");

    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_HEROBRINE_SMALL = registerKey("ore_herobrine_small");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_HEROBRINE_MEDIUM = registerKey("ore_herobrine_medium");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_HEROBRINE_LARGE = registerKey("ore_herobrine_large");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_HEROBRINE_BURIED = registerKey("ore_herobrine_buried");

    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_PLATIN = registerKey("ore_platin");

    public static final ResourceKey<ConfiguredFeature<?, ?>> CURSED_STONE_KEY = registerKey("cursed_stone");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ABYSSAL_BLOCK_KEY = registerKey("abyssal_block");

    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        RuleTest stoneReplaceables = new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES);
        RuleTest deepslateReplaceables = new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);

        List<OreConfiguration.TargetBlockState> overworldAshOres = List.of(
                OreConfiguration.target(stoneReplaceables, ModBlocks.ASH_ORE.get().defaultBlockState()),
                OreConfiguration.target(deepslateReplaceables, ModBlocks.DEEPSLATE_ASH_ORE.get().defaultBlockState()));
        List<OreConfiguration.TargetBlockState> overworldFrozenHeartOres = List.of(
                OreConfiguration.target(stoneReplaceables, ModBlocks.FROZEN_HEART_ORE.get().defaultBlockState()),
                OreConfiguration.target(deepslateReplaceables, ModBlocks.DEEPSLATE_FROZEN_HEART_ORE.get().defaultBlockState()));
        List<OreConfiguration.TargetBlockState> overworldGreenOres = List.of(
                OreConfiguration.target(stoneReplaceables, ModBlocks.GREEN_ORE.get().defaultBlockState()),
                OreConfiguration.target(deepslateReplaceables, ModBlocks.DEEPSLATE_GREEN_ORE.get().defaultBlockState()));
        List<OreConfiguration.TargetBlockState> overworldHerobrineOres = List.of(
                OreConfiguration.target(stoneReplaceables, ModBlocks.HEROBRINE_ORE.get().defaultBlockState()),
                OreConfiguration.target(deepslateReplaceables, ModBlocks.DEEPSLATE_HEROBRINE_ORE.get().defaultBlockState()));
        List<OreConfiguration.TargetBlockState> overworldPlatinOres = List.of(
                OreConfiguration.target(stoneReplaceables, ModBlocks.PLATINE_ORE.get().defaultBlockState()),
                OreConfiguration.target(deepslateReplaceables, ModBlocks.DEEPSLATE_PLATIN_ORE.get().defaultBlockState())
        );
        List<OreConfiguration.TargetBlockState> overworldCursedStone = List.of(
                OreConfiguration.target(stoneReplaceables, ModBlocks.CURSED_STONE.get().defaultBlockState()));
        List<OreConfiguration.TargetBlockState> overworldAbyssalBlock = List.of(
                OreConfiguration.target(stoneReplaceables, ModBlocks.ABYSSAL_BLOCK.get().defaultBlockState()));

        register(context, ORE_ASH_SMALL, new OreConfiguration(overworldAshOres, 9));
        register(context, ORE_ASH, new OreConfiguration(overworldAshOres, 4));

        register(context, ORE_FROZEN_HEART_SMALL, new OreConfiguration(overworldFrozenHeartOres, 9));
        register(context, ORE_FROZEN_HEART, new OreConfiguration(overworldFrozenHeartOres, 4));

        register(context, ORE_GREEN_SMALL, new OreConfiguration(overworldGreenOres, 9));
        register(context, ORE_GREEN, new OreConfiguration(overworldGreenOres, 4));

        register(context, ORE_HEROBRINE_SMALL, new OreConfiguration(overworldHerobrineOres, 4, 0.5F));
        register(context, ORE_HEROBRINE_MEDIUM, new OreConfiguration(overworldHerobrineOres, 8, 0.5F));
        register(context, ORE_HEROBRINE_LARGE, new OreConfiguration(overworldHerobrineOres, 12, 0.7F));
        register(context, ORE_HEROBRINE_BURIED, new OreConfiguration(overworldHerobrineOres, 8, 1.0F));

        register(context, ORE_PLATIN, new OreConfiguration(overworldPlatinOres, 10));

        register(context, CURSED_STONE_KEY, new OreConfiguration(overworldCursedStone, 7));
        register(context, ABYSSAL_BLOCK_KEY, new OreConfiguration(overworldAbyssalBlock, 10));
    }

    public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, Identifier.fromNamespaceAndPath(HerobrinesWorld.MOD_ID, name));
    }

    private static void register(BootstrapContext<ConfiguredFeature<?, ?>> context,
                                 ResourceKey<ConfiguredFeature<?, ?>> key, OreConfiguration configuration) {
        context.register(key, new ConfiguredFeature<>(Feature.ORE, configuration));
    }
}
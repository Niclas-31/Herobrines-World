package de.niclasl.herobrines_world.common.structure;

import de.niclasl.herobrines_world.HerobrinesWorld;
import de.niclasl.herobrines_world.common.structure.set.AshDesertPyramid;
import de.niclasl.herobrines_world.common.structure.set.CursedWell;
import de.niclasl.herobrines_world.common.structure.set.Entity303Temple;
import de.niclasl.herobrines_world.common.structure.set.HerobrineTemple;
import de.niclasl.herobrines_world.common.util.ModTags;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.structure.Structure;

public class ModStructures {
    public static final ResourceKey<Structure> ASH_DESERT_PYRAMID = createKey("ash_desert_pyramid");
    public static final ResourceKey<Structure> CURSED_WELL = createKey("cursed_well");
    public static final ResourceKey<Structure> HEROBRINE_TEMPLE = createKey("herobrine_temple");
    public static final ResourceKey<Structure> ENTITY_303_TEMPLE = createKey("entity_303_temple");

    private static ResourceKey<Structure> createKey(String name) {
        return ResourceKey.create(Registries.STRUCTURE, Identifier.fromNamespaceAndPath(HerobrinesWorld.MOD_ID, name));
    }

    public static void bootstrap(BootstrapContext<Structure> context) {
        HolderGetter<Biome> holdergetter = context.lookup(Registries.BIOME);
        context.register(
                ASH_DESERT_PYRAMID,
                new AshDesertPyramid(new Structure.StructureSettings(holdergetter.getOrThrow(ModTags.Biomes.HAS_ASH_DESERT_PYRAMID)))
        );
        context.register(
                CURSED_WELL,
                new CursedWell(new Structure.StructureSettings(holdergetter.getOrThrow(ModTags.Biomes.HAS_CURSED_WELL)))
        );
        context.register(
                HEROBRINE_TEMPLE,
                new HerobrineTemple(new Structure.StructureSettings(holdergetter.getOrThrow(ModTags.Biomes.HAS_HEROBRINE_TEMPLE)))
        );
        context.register(
                ENTITY_303_TEMPLE,
                new Entity303Temple(new Structure.StructureSettings(holdergetter.getOrThrow(ModTags.Biomes.HAS_ENTITY_303_TEMPLE)))
        );
    }
}
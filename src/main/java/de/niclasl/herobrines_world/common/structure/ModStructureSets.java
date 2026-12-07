package de.niclasl.herobrines_world.common.structure;

import de.niclasl.herobrines_world.HerobrinesWorld;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadType;

public class ModStructureSets {
    public static final ResourceKey<StructureSet> ASH_DESERT_PYRAMIDS = register("ash_desert_pyramids");
    public static final ResourceKey<StructureSet> CURSED_WELL = register("cursed_well");
    public static final ResourceKey<StructureSet> HEROBRINE_TEMPLE = register("herobrine_temple");
    public static final ResourceKey<StructureSet> ENTITY_303_TEMPLE = register("entity_303_temple");

    private static ResourceKey<StructureSet> register(String name) {
        return ResourceKey.create(Registries.STRUCTURE_SET, Identifier.fromNamespaceAndPath(HerobrinesWorld.MOD_ID, name));
    }

    public static void bootstrap(BootstrapContext<StructureSet> context) {
        HolderGetter<Structure> structures = context.lookup(Registries.STRUCTURE);
        context.register(ASH_DESERT_PYRAMIDS, new StructureSet(structures.getOrThrow(ModStructures.ASH_DESERT_PYRAMID), new RandomSpreadStructurePlacement(32, 8, RandomSpreadType.LINEAR, 14357617)));
        context.register(CURSED_WELL, new StructureSet(structures.getOrThrow(ModStructures.CURSED_WELL), new RandomSpreadStructurePlacement(32, 8, RandomSpreadType.LINEAR, 323292870)));
        context.register(HEROBRINE_TEMPLE, new StructureSet(structures.getOrThrow(ModStructures.HEROBRINE_TEMPLE), new RandomSpreadStructurePlacement(48, 16, RandomSpreadType.TRIANGULAR, 43581790)));
        context.register(ENTITY_303_TEMPLE, new StructureSet(structures.getOrThrow(ModStructures.ENTITY_303_TEMPLE), new RandomSpreadStructurePlacement(48, 16, RandomSpreadType.TRIANGULAR, 14301666)));
    }
}
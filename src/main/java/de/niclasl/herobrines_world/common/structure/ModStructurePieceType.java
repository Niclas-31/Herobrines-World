package de.niclasl.herobrines_world.common.structure;

import de.niclasl.herobrines_world.HerobrinesWorld;
import de.niclasl.herobrines_world.common.structure.set.AshDesertPyramidPiece;
import de.niclasl.herobrines_world.common.structure.set.CursedWellPiece;
import de.niclasl.herobrines_world.common.structure.set.Entity303TemplePiece;
import de.niclasl.herobrines_world.common.structure.set.HerobrineTemplePiece;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModStructurePieceType {
    public static final DeferredRegister<StructurePieceType> STRUCTURE_PIECES =
            DeferredRegister.create(BuiltInRegistries.STRUCTURE_PIECE, HerobrinesWorld.MOD_ID);

    public static final Supplier<StructurePieceType> ASH_DESERT_PYRAMID_PIECE = STRUCTURE_PIECES.register(
            "ash_desert_pyramid",
            () -> (StructurePieceType.ContextlessType) AshDesertPyramidPiece::new);
    public static final Supplier<StructurePieceType> CURSED_WELL_PIECE = STRUCTURE_PIECES.register(
            "cursed_well",
            () -> (StructurePieceType.ContextlessType) CursedWellPiece::new);
    public static final Supplier<StructurePieceType> HEROBRINE_TEMPLE_PIECE = STRUCTURE_PIECES.register(
            "herobrine_temple",
            () -> (StructurePieceType.ContextlessType) HerobrineTemplePiece::new);
    public static final Supplier<StructurePieceType> ENTITY_303_TEMPLE = STRUCTURE_PIECES.register(
            "entity_303_temple",
            () -> (StructurePieceType.ContextlessType) Entity303TemplePiece::new);

    public static void register(IEventBus bus) {
        STRUCTURE_PIECES.register(bus);
    }
}
package de.niclasl.herobrines_world.common.structure.set;

import de.niclasl.herobrines_world.common.structure.ModStructurePieceType;
import de.niclasl.herobrines_world.common.structure.boss.HWStructureTypes;
import de.niclasl.herobrines_world_api.registry.HWRegistries;
import de.niclasl.herobrines_world_api.structure.StructureAPI;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.ScatteredFeaturePiece;

public class HerobrineTemplePiece extends ScatteredFeaturePiece {

    public HerobrineTemplePiece(int west, int north) {
        super(ModStructurePieceType.HEROBRINE_TEMPLE_PIECE.get(), west, 64, north, 47, 14, 47, Direction.SOUTH);
    }

    public HerobrineTemplePiece(CompoundTag tag) {
        super(ModStructurePieceType.HEROBRINE_TEMPLE_PIECE.get(), tag);
    }

    @Override
    public void postProcess(
            WorldGenLevel level,
            StructureManager structureManager,
            ChunkGenerator chunkGenerator,
            RandomSource randomSource,
            BoundingBox bounds,
            ChunkPos chunkPos,
            BlockPos blockPos
    ) {
        StructureAPI api = HWRegistries.structures();

        api.spawnStructure(
                level,
                HWStructureTypes.HEROBRINE_TEMPLE.structureId(),
                blockPos,
                bounds
        );
    }
}
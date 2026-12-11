package de.niclasl.herobrines_world.common.structure.set;

import com.mojang.serialization.MapCodec;
import de.niclasl.herobrines_world.common.structure.ModStructureType;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import org.jspecify.annotations.NonNull;

import java.util.Optional;

public class CursedWell extends Structure {
    public static final MapCodec<CursedWell> CODEC = simpleCodec(CursedWell::new);

    public CursedWell(StructureSettings settings) {
        super(settings);
    }

    @Override
    protected Optional<GenerationStub> findGenerationPoint(GenerationContext context) {
        ChunkPos chunkPos = context.chunkPos();

        int west = chunkPos.getMinBlockX();
        int north = chunkPos.getMinBlockZ();

        int floor = getMeanFirstOccupiedHeight(
                context,
                west,
                5,
                north,
                5
        );

        return onTopOfChunkCenter(
                context,
                Heightmap.Types.WORLD_SURFACE_WG,
                builder -> builder.addPiece(
                        new CursedWellPiece(west, floor + 1, north)
                )
        );
    }

    @Override
    public @NonNull StructureType<?> type() {
        return ModStructureType.CURSED_WELL.get();
    }
}
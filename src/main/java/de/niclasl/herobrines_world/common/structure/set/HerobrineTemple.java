package de.niclasl.herobrines_world.common.structure.set;

import com.mojang.serialization.MapCodec;
import de.niclasl.herobrines_world.common.structure.ModStructureType;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;

import java.util.Optional;

public class HerobrineTemple extends Structure {
    public static final MapCodec<HerobrineTemple> CODEC = simpleCodec(HerobrineTemple::new);

    public HerobrineTemple(StructureSettings settings) {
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
                47,
                north,
                47
        );

        return onTopOfChunkCenter(
                context,
                Heightmap.Types.WORLD_SURFACE_WG,
                builder -> builder.addPiece(
                        new HerobrineTemplePiece(west, floor + 1, north)
                )
        );
    }

    @Override
    public StructureType<?> type() {
        return ModStructureType.HEROBRINE_TEMPLE.get();
    }
}
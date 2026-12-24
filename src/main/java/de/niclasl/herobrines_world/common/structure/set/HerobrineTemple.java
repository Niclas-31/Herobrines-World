package de.niclasl.herobrines_world.common.structure.set;

import com.mojang.serialization.MapCodec;
import de.niclasl.herobrines_world.common.structure.ModStructureType;
import de.niclasl.herobrines_world.common.structure.boss.HWStructureTypes;
import de.niclasl.voxapi.herobrines_world.structure.StructureDefinition;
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

        StructureDefinition definition = HWStructureTypes.HEROBRINE_TEMPLE;

        if (!definition.enabled()) {
            return Optional.empty();
        }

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
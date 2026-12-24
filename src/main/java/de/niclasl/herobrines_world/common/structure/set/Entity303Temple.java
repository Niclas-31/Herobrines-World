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

public class Entity303Temple extends Structure {
    public static final MapCodec<Entity303Temple> CODEC = simpleCodec(Entity303Temple::new);

    public Entity303Temple(StructureSettings settings) {
        super(settings);
    }

    @Override
    protected Optional<GenerationStub> findGenerationPoint(GenerationContext context) {
        ChunkPos chunkPos = context.chunkPos();

        int west = chunkPos.getMinBlockX();
        int north = chunkPos.getMinBlockZ();

        StructureDefinition definition = HWStructureTypes.ENTITY_303_TEMPLE;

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
                        new Entity303TemplePiece(west, floor + 1, north)
                )
        );
    }

    @Override
    public StructureType<?> type() {
        return ModStructureType.ENTITY_303_TEMPLE.get();
    }
}
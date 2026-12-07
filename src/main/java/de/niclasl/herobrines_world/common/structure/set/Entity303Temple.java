package de.niclasl.herobrines_world.common.structure.set;

import com.mojang.serialization.MapCodec;
import de.niclasl.herobrines_world.common.structure.ModStructureType;
import net.minecraft.world.level.levelgen.structure.SinglePieceStructure;
import net.minecraft.world.level.levelgen.structure.StructureType;

public class Entity303Temple extends SinglePieceStructure {
    public static final MapCodec<Entity303Temple> CODEC = simpleCodec(Entity303Temple::new);

    public Entity303Temple(StructureSettings settings) {
        super((_, west, north) -> new Entity303TemplePiece(west, north), 47, 47, settings);
    }

    @Override
    public StructureType<?> type() {
        return ModStructureType.ENTITY_303_TEMPLE.get();
    }
}
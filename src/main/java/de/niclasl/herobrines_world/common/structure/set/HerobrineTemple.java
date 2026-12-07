package de.niclasl.herobrines_world.common.structure.set;

import com.mojang.serialization.MapCodec;
import de.niclasl.herobrines_world.common.structure.ModStructureType;
import net.minecraft.world.level.levelgen.structure.SinglePieceStructure;
import net.minecraft.world.level.levelgen.structure.StructureType;

public class HerobrineTemple extends SinglePieceStructure {
    public static final MapCodec<HerobrineTemple> CODEC = simpleCodec(HerobrineTemple::new);

    public HerobrineTemple(StructureSettings settings) {
        super((_, west, north) -> new HerobrineTemplePiece(west, north), 47, 47, settings);
    }

    @Override
    public StructureType<?> type() {
        return ModStructureType.HEROBRINE_TEMPLE.get();
    }
}
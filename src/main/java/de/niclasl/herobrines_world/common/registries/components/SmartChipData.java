package de.niclasl.herobrines_world.common.registries.components;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public record SmartChipData(int range, int speed) {
    public static final SmartChipData DEFAULT = new SmartChipData(4, 0);

    public static final Codec<SmartChipData> CODEC =
            RecordCodecBuilder.create(instance ->
                    instance.group(
                            Codec.INT.fieldOf("range").forGetter(SmartChipData::range),
                            Codec.INT.fieldOf("speed").forGetter(SmartChipData::speed)
                    ).apply(instance, SmartChipData::new)
            );
}
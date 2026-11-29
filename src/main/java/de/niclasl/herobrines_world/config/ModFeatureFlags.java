package de.niclasl.herobrines_world.config;

import de.niclasl.herobrines_world.HerobrinesWorld;
import net.minecraft.resources.Identifier;
import net.minecraft.world.flag.FeatureFlag;
import net.minecraft.world.flag.FeatureFlags;

public class ModFeatureFlags {
    public static final FeatureFlag EXPERIMENTAL = FeatureFlags.REGISTRY.getFlag(
            Identifier.fromNamespaceAndPath(HerobrinesWorld.MOD_ID, "experimental")
    );
}
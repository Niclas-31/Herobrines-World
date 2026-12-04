package de.niclasl.herobrines_world.common.boss.entity.type;

import de.niclasl.herobrines_world.HerobrinesWorld;
import de.niclasl.herobrines_world_api.boss.BossType;
import de.niclasl.herobrines_world_api.registry.HWRegistries;
import net.minecraft.resources.Identifier;

public class BossTypeImpl {

    public static final BossType HEROBRINE_BOSS = new BossType("Herobrine Boss");
    public static final BossType ENTITY_303 = new BossType("Entity 303");

    public static void register() {
        registerBossTypes(id("herobrine_boss"), HEROBRINE_BOSS);
        registerBossTypes(id("entity_303"), ENTITY_303);
    }

    public static void registerBossTypes(Identifier id, BossType type) {
        if (HWRegistries.BOSS_TYPES.contains(id)) {
            throw new IllegalStateException("Boss Type with id " + id + " already exists");
        }

        HWRegistries.BOSS_TYPES.register(id, type);
    }

    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(HerobrinesWorld.MOD_ID, path);
    }
}
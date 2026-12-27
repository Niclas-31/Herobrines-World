package de.niclasl.herobrines_world.common.leaderboard;

import de.niclasl.herobrines_world.HerobrinesWorld;
import de.niclasl.herobrines_world.common.leaderboard.season.type.*;
import de.niclasl.voxapi.herobrines_world.leaderboard.RewardType;
import de.niclasl.voxapi.registry.VoxRegistry;
import net.minecraft.resources.Identifier;

public class RewardTypeImpl {
    public static final VoxRegistry<RewardType> REWARD_TYPES = new VoxRegistry<>();

    public static final RewardType SOULS = new SoulsRewardType();
    public static final RewardType XP = new XpRewardType();

    public static void register() {
        registerRewardType(id("souls"), SOULS);
        registerRewardType(id("xp"), XP);
    }

    public static void registerRewardType(Identifier id, RewardType mode) {
        for (RewardType existing : REWARD_TYPES.values()) {

            if (existing.id().equals(id)) {
                throw new IllegalStateException("RewardType with id " + id + " already exists");
            }

            if (existing.priority() == mode.priority()) {
                throw new IllegalStateException(
                        "Duplicate RewardType priority "
                                + mode.priority()
                                + " between "
                                + existing.id()
                                + " and "
                                + mode.id()
                );
            }
        }

        REWARD_TYPES.register(id, mode);
    }

    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(HerobrinesWorld.MOD_ID, path);
    }
}
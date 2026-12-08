package de.niclasl.herobrines_world.common.boss;

import de.niclasl.herobrines_world_api.boss.BossFightState;
import de.niclasl.herobrines_world_api.structure.BossArena;
import net.minecraft.world.level.ServerLevelAccessor;

import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;

public class BossFightManager {

    private static final Map<ServerLevelAccessor, BossFightManager> MANAGERS = new WeakHashMap<>();

    private final BossArenaStorage storage;

    private BossFightState state;

    private BossFightManager(BossArenaStorage storage) {
        this.storage = storage;
        this.state = storage.getState();
    }

    public static BossFightManager get(ServerLevelAccessor level) {
        return MANAGERS.computeIfAbsent(level, ignored -> {
            BossArenaStorage storage = level.getLevel().getServer().getDataStorage()
                    .computeIfAbsent(BossArenaStorage.TYPE);

            return new BossFightManager(storage);
        });
    }

    public Map<UUID, BossArena> getArenas() {
        return storage.getArenas();
    }

    public void setArena(UUID structureId, BossArena arena) {
        storage.setArena(structureId, arena);
    }

    public BossFightState getState() {
        return state;
    }

    public void setState(BossFightState state) {
        this.state = state;
        storage.setState(state);
    }

    public void startFight(UUID structureId) {
        if (!storage.getArena(structureId).isActive()) {
            return;
        }

        state = BossFightState.ACTIVE;
    }

    public void endFight() {
        state = BossFightState.NOT_STARTED;
    }
}
package de.niclasl.herobrines_world.common.boss;

import de.niclasl.voxapi.herobrines_world.boss.Boss;
import de.niclasl.voxapi.herobrines_world.boss.BossContext;
import de.niclasl.voxapi.herobrines_world.structure.BossArena;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;

public class BossFightManager {

    private static final Map<ServerLevelAccessor, BossFightManager> MANAGERS = new WeakHashMap<>();

    private final BossArenaStorage storage;

    private BossFightManager(BossArenaStorage storage) {
        this.storage = storage;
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

    public void endFight(Boss boss, ServerLevel level) {
        BossContext context = boss.getContext();

        if (context == null) {
            return;
        }

        UUID structureId = boss.getArenaID();
        BossArena arena = storage.getArena(structureId);

        if (arena == null) {
            return;
        }

        openEntrance(level, arena.entrancePositions());
    }

    public void closeEntrance(ServerLevel level, List<BlockPos> positions) {
        for (BlockPos pos : positions) {
            int chunkX = pos.getX() >> 4;
            int chunkZ = pos.getZ() >> 4;

            if (!level.hasChunk(chunkX, chunkZ)) {
                continue;
            }

            level.setBlock(pos, Blocks.BARRIER.defaultBlockState(), 3);
        }
    }

    public void openEntrance(ServerLevel level, List<BlockPos> positions) {
        for (BlockPos pos : positions) {
            int chunkX = pos.getX() >> 4;
            int chunkZ = pos.getZ() >> 4;

            if (!level.hasChunk(chunkX, chunkZ)) {
                continue;
            }

            level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
        }
    }
}
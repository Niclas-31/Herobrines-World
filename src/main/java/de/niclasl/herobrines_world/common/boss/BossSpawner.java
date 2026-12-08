package de.niclasl.herobrines_world.common.boss;

import de.niclasl.herobrines_world_api.boss.*;
import de.niclasl.herobrines_world_api.event.BossSpawnEvent;
import de.niclasl.herobrines_world_api.registry.HWRegistries;
import de.niclasl.herobrines_world_api.structure.BossArena;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.neoforge.common.NeoForge;

import java.util.Map;
import java.util.UUID;

public class BossSpawner {

    public static void spawn(ServerLevel level, BlockPos pos, Identifier bossId) {
        BossFactory factory = HWRegistries.BOSSES.get(bossId);

        if (factory == null) {
            throw new IllegalStateException(
                    "Unknown boss: " + bossId
            );
        }

        IBoss boss = factory.create(level);

        if (!(boss instanceof Boss actualBoss)) {
            throw new IllegalStateException(
                    "Registered boss is not a Boss: " + bossId
            );
        }

        actualBoss.setPos(pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5);

        BossArenaStorage storage = BossArenaStorage.get(level);

        Map.Entry<UUID, BossArena> entry = storage.getArenas()
                .entrySet()
                .stream()
                .filter(arena -> arena.getValue().contains(pos))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException(
                        "No boss arena found at " + pos
                ));

        UUID structureId = entry.getKey();
        BossArena arena = entry.getValue();

        BossContext bossContext = new BossContext(level, actualBoss, BossFightState.STARTING);

        BossFightManager manager = BossFightManager.get(level);

        actualBoss.setContext(bossContext);
        actualBoss.setArenaID(structureId);
        actualBoss.setHealth(1.0F);

        level.addFreshEntity(actualBoss);

        manager.closeEntrance(level, arena.entrancePositions());

        NeoForge.EVENT_BUS.post(new BossSpawnEvent(level, pos, actualBoss.getBossType(), actualBoss));
    }
}
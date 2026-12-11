package de.niclasl.herobrines_world.common.event;

import de.niclasl.herobrines_world.HerobrinesWorld;
import de.niclasl.herobrines_world.common.boss.BossArenaStorage;
import de.niclasl.herobrines_world.common.leaderboard.season.SeasonRewardStorage;
import de.niclasl.herobrines_world.common.network.message.SavedDataSyncMessage;
import de.niclasl.herobrines_world.common.util.variables.MapVariables;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;

@EventBusSubscriber(modid = HerobrinesWorld.MOD_ID)
public class SaveEvents {

    @SubscribeEvent
    public static void onWorldTick(LevelTickEvent.Post event) {
        if (!(event.getLevel() instanceof ServerLevel level)) return;

        MinecraftServer server = level.getServer();

        BossArenaStorage arena = server.getDataStorage().computeIfAbsent(BossArenaStorage.TYPE);

        if (arena.isDirty()) {
            server.getDataStorage().saveAndJoin();
            arena.setDirty(false);
        }

        SeasonRewardStorage reward = server.getDataStorage().computeIfAbsent(SeasonRewardStorage.TYPE);

        if (reward.isDirty()) {
            server.getDataStorage().saveAndJoin();
            reward.setDirty(false);
        }

        MapVariables map = server.getDataStorage().computeIfAbsent(MapVariables.TYPE);

        if (map.isDirty()) {
            server.getDataStorage().saveAndJoin();
            PacketDistributor.sendToAllPlayers(new SavedDataSyncMessage(map));
            map.setDirty(false);
        }
    }
}
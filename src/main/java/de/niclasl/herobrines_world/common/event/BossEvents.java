package de.niclasl.herobrines_world.common.event;

import de.niclasl.herobrines_world.HerobrinesWorld;
import de.niclasl.herobrines_world.common.boss.BossFightManager;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;

@EventBusSubscriber(modid = HerobrinesWorld.MOD_ID)
public class BossEvents {

    @SubscribeEvent
    public static void onBlockBreak(BreakBlockEvent event) {
        if (!(event.getPlayer() instanceof ServerPlayer player)) {
            return;
        }

        ServerLevel level = player.level();
        BossFightManager bossManager = BossFightManager.get(level);

        BlockPos pos = event.getPos();

        boolean insideArena = bossManager.getArenas()
                .values()
                .stream()
                .anyMatch(arena -> arena.contains(pos));

        if (insideArena) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onBlockPlace(BlockEvent.EntityPlaceEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {
            return;
        }

        ServerLevel level = player.level();
        BossFightManager bossManager = BossFightManager.get(level);

        BlockPos pos = event.getPos();

        boolean insideArena = bossManager.getArenas()
                .values()
                .stream()
                .anyMatch(arena -> arena.contains(pos));

        if (insideArena) {
            event.setCanceled(true);
        }
    }
}
package de.niclasl.herobrines_world.common.network.message;

import de.niclasl.herobrines_world.HerobrinesWorld;
import de.niclasl.herobrines_world.client.cache.ClientCache;
import de.niclasl.herobrines_world.client.screen.SeasonBreakScreen;
import de.niclasl.herobrines_world.client.screen.SoulLeaderboardScreen;
import de.niclasl.herobrines_world.common.leaderboard.season.SeasonManager;
import de.niclasl.voxapi.herobrines_world.leaderboard.LeaderboardEntry;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public record SyncLeaderboardPacket(List<LeaderboardEntry> entries) implements CustomPacketPayload {

    public static final Type<SyncLeaderboardPacket> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath(HerobrinesWorld.MOD_ID, "sync_leaderboard"));

    public static final StreamCodec<FriendlyByteBuf, SyncLeaderboardPacket> STREAM_CODEC = StreamCodec.of(
            SyncLeaderboardPacket::encode,
            SyncLeaderboardPacket::decode
    );

    private static void encode(FriendlyByteBuf buf, SyncLeaderboardPacket msg) {
        buf.writeInt(msg.entries.size());

        for (LeaderboardEntry entry : msg.entries) {
            buf.writeUUID(entry.uuid());
            buf.writeUtf(entry.playerName());
            buf.writeInt(entry.value());
            buf.writeInt(entry.value1());
        }
    }

    private static SyncLeaderboardPacket decode(FriendlyByteBuf buf) {
        int size = buf.readInt();

        List<LeaderboardEntry> entries = new ArrayList<>();

        for (int i = 0; i < size; i++) {

            UUID player = buf.readUUID();
            String playerName = buf.readUtf();
            int value = buf.readInt();
            int level = buf.readInt();

            entries.add(new LeaderboardEntry(player, playerName, value, level));
        }

        return new SyncLeaderboardPacket(entries);
    }

    public static void handle(SyncLeaderboardPacket msg, IPayloadContext ctx) {
        if (ctx.flow().isClientbound()) {
            ctx.enqueueWork(() -> {
                Minecraft mc = Minecraft.getInstance();

                if (mc.player == null) return;

                boolean seasonActive = SeasonManager.isSeasonActive();
                UUID uuid = mc.player.getUUID();

                boolean claimed = ClientCache.isClaimed(uuid);

                if (seasonActive) {
                    mc.gui.setScreen(new SoulLeaderboardScreen(msg.entries()));
                    return;
                }

                if (claimed) {
                    mc.gui.setScreen(new SeasonBreakScreen());
                } else {
                    mc.gui.setScreen(new SoulLeaderboardScreen(msg.entries()));
                }
            });
        }
    }

    @Override
    public @NonNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
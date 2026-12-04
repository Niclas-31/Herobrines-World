package de.niclasl.herobrines_world.common.network.message;

import de.niclasl.herobrines_world.HerobrinesWorld;
import de.niclasl.herobrines_world.common.registries.components.ModDataComponents;
import de.niclasl.herobrines_world.common.registries.components.SmartChipData;
import de.niclasl.herobrines_world.common.registries.items.custom.SmartChip;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import org.jspecify.annotations.NonNull;

public record SyncChipPacket(int range, int speed, int keepAmount) implements CustomPacketPayload {

    public static final Type<SyncChipPacket> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath(HerobrinesWorld.MOD_ID, "sync_chip"));

    public static final StreamCodec<RegistryFriendlyByteBuf, SyncChipPacket> STREAM_CODEC = StreamCodec.of(
            SyncChipPacket::encode,
            SyncChipPacket::decode
    );

    private static void encode(RegistryFriendlyByteBuf buf, SyncChipPacket msg) {
        buf.writeInt(msg.range());
        buf.writeInt(msg.speed());

        buf.writeInt(msg.keepAmount());
    }

    private static SyncChipPacket decode(RegistryFriendlyByteBuf buf) {
        int range = buf.readInt();
        int speed = buf.readInt();
        int keepAmount = buf.readInt();
        return new SyncChipPacket(range, speed, keepAmount);
    }

    @Override
    public @NonNull Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(SyncChipPacket msg, IPayloadContext ctx) {
        ctx.enqueueWork(() -> {
            ServerPlayer player = (ServerPlayer) ctx.player();

            ItemStack stack = player.getMainHandItem();

            if (!(stack.getItem() instanceof SmartChip)) return;

            SmartChipData.Transfer oldTransfer = stack.getOrDefault(ModDataComponents.TRANSFER.get(), SmartChipData.Transfer.DEFAULT);

            stack.set(ModDataComponents.TRANSFER.get(),
                    new SmartChipData.Transfer(
                            msg.range(),
                            oldTransfer.pos(),
                            oldTransfer.dim(),
                            msg.speed(),
                            msg.keepAmount()
                    )
            );
        });
    }
}
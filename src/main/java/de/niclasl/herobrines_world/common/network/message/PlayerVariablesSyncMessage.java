package de.niclasl.herobrines_world.common.network.message;

import de.niclasl.herobrines_world.HerobrinesWorld;
import de.niclasl.herobrines_world.common.util.variables.ModVariables;
import de.niclasl.herobrines_world.common.util.variables.PlayerVariables;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.TagValueOutput;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import org.jetbrains.annotations.NotNull;

public record PlayerVariablesSyncMessage(PlayerVariables data) implements CustomPacketPayload {

    public static final Type<PlayerVariablesSyncMessage> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath(HerobrinesWorld.MOD_ID, "player_variables_sync"));

    public static final StreamCodec<RegistryFriendlyByteBuf, PlayerVariablesSyncMessage> STREAM_CODEC = StreamCodec.of(
            PlayerVariablesSyncMessage::encode,
            PlayerVariablesSyncMessage::decode
    );

    private static void encode(RegistryFriendlyByteBuf buf, PlayerVariablesSyncMessage msg) {
        TagValueOutput output = TagValueOutput.createWithoutContext(ProblemReporter.DISCARDING);
        msg.data.serialize(output);
        buf.writeNbt(output.buildResult());
    }

    private static PlayerVariablesSyncMessage decode(RegistryFriendlyByteBuf buf) {
        PlayerVariablesSyncMessage message = new PlayerVariablesSyncMessage(new PlayerVariables());
        CompoundTag tag = buf.readNbt();
        if (tag == null) tag = new CompoundTag();
        message.data.deserialize(TagValueInput.create(ProblemReporter.DISCARDING, buf.registryAccess(), tag));

        return message;
    }

    @Override
    public @NotNull Type<PlayerVariablesSyncMessage> type() {
        return TYPE;
    }

    public static void handle(final PlayerVariablesSyncMessage message, final IPayloadContext context) {
        if (message.data != null) {
            context.enqueueWork(() -> {
                TagValueOutput output = TagValueOutput.createWithContext(ProblemReporter.DISCARDING, context.player().registryAccess());
                message.data.serialize(output);
                context.player().getData(ModVariables.PLAYER_VARIABLES).deserialize(TagValueInput.create(ProblemReporter.DISCARDING, context.player().registryAccess(), output.buildResult()));
            });
        }
    }
}
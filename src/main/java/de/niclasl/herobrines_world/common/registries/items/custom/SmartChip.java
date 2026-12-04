package de.niclasl.herobrines_world.common.registries.items.custom;

import de.niclasl.herobrines_world.common.registries.menus.SmartChipMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.NonNull;

public class SmartChip extends Item {
    public SmartChip(Properties properties) {
        super(properties);
    }

    @Override
    public @NonNull InteractionResult use(@NonNull Level level, @NonNull Player player, @NonNull InteractionHand hand) {
        if (level.isClientSide()) {
            return InteractionResult.SUCCESS;
        }

        if (hand == InteractionHand.OFF_HAND) return InteractionResult.FAIL;

        player.awardStat(Stats.ITEM_USED.get(this));

        player.openMenu(new SimpleMenuProvider(
                (id, inv, _) -> new SmartChipMenu(id, inv.player.getMainHandItem()),
                Component.translatable("item.herobrines_world.smart_chip")
        ));

        return InteractionResult.CONSUME;
    }
}
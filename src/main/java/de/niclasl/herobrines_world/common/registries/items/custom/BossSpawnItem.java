package de.niclasl.herobrines_world.common.registries.items.custom;

import de.niclasl.herobrines_world.common.registries.blocks.properties.BossFragmentType;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

public class BossSpawnItem extends Item {

    private BossFragmentType bossFragmentType;

    public BossSpawnItem(Properties properties) {
        super(properties);
    }

    public void setBossFragmentType(BossFragmentType bossFragmentType) {
        this.bossFragmentType = bossFragmentType;
    }

    public Identifier getBossId() {
        return bossFragmentType.getBossId();
    }
}
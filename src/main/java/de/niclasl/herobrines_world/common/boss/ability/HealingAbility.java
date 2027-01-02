package de.niclasl.herobrines_world.common.boss.ability;

import de.niclasl.herobrines_world.HerobrinesWorld;
import de.niclasl.voxapi.herobrines_world.argument.types.NumberArgument;
import de.niclasl.voxapi.herobrines_world.boss.BossAbility;
import de.niclasl.voxapi.herobrines_world.boss.BossContext;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import org.jetbrains.annotations.NotNull;

public class HealingAbility extends BossAbility {

  private static final int CHARGE_TIME = 60;
  private static final int COOLDOWN = 600;

  public HealingAbility() {
    super("healing");
  }

  @Override
  public <I extends NumberArgument<?>> void execute(BossContext context, I amount, EntityType<?>... entities) {
    var boss = context.getBoss();

    if (boss == null || !boss.isAlive()) {
      context.setHealing(false);
      context.setHealChargeTicks(0);
      return;
    }

    if (context.isHealing()) {
      int remaining = context.getHealChargeTicks() - 1;
      context.setHealChargeTicks(remaining);

      if (remaining <= 0) {
        float healAmount = boss.getMaxHealth() * (amount.getValue().floatValue() / 100.0F);

        boss.heal(healAmount);

        context.setHealing(false);
        context.setHealChargeTicks(0);
        context.setHealCooldown(COOLDOWN);
      }

      return;
    }

    if (context.getHealCooldown() > 0) {
      return;
    }

    if (boss.getHealth() >= boss.getMaxHealth()) {
      return;
    }

    context.setHealing(true);
    context.setHealChargeTicks(CHARGE_TIME);
  }

  @Override
  public @NotNull Identifier id() {
    return Identifier.fromNamespaceAndPath(HerobrinesWorld.MOD_ID, "healing");
  }
}
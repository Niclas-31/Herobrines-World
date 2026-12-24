package de.niclasl.herobrines_world.common.boss.ability;

import de.niclasl.herobrines_world.HerobrinesWorld;
import de.niclasl.voxapi.herobrines_world.boss.Ability;
import de.niclasl.voxapi.herobrines_world.boss.BossAbility;
import de.niclasl.voxapi.registry.VoxRegistry;
import net.minecraft.resources.Identifier;

public class AbilityImpl {
    public static final VoxRegistry<Ability> ABILITIES = new VoxRegistry<>();

    public static final BossAbility SUMMON = new SummonAbility();
    public static final BossAbility FIREBALL = new FireballAbility();
    public static final BossAbility HEALING = new HealingAbility();

    public static void register() {
        registerAbility(id("summon"), SUMMON);
        registerAbility(id("fireball"), FIREBALL);
        registerAbility(id("health"), HEALING);
    }

    public static void registerAbility(Identifier id, Ability ability) {
        for (Ability existing : ABILITIES.values()) {
            if (existing.id().equals(id)) {
                throw new IllegalStateException("Ability with id " + id + " already exists");
            }
        }

        ABILITIES.register(id, ability);
    }

    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(HerobrinesWorld.MOD_ID, path);
    }
}
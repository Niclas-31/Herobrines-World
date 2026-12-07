package de.niclasl.herobrines_world.common.event;

import de.niclasl.herobrines_world.HerobrinesWorld;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.AddPackFindersEvent;

@EventBusSubscriber(modid = HerobrinesWorld.MOD_ID)
public class ModEvents {

    @SubscribeEvent
    public static void onAddPackFinders(AddPackFindersEvent event) {
        if (event.getPackType() == PackType.SERVER_DATA) {
            event.addPackFinders(
                    Identifier.fromNamespaceAndPath(HerobrinesWorld.MOD_ID, "datapacks/experimental_pack"),
                    PackType.SERVER_DATA,
                    Component.literal("Experimental Pack"),
                    PackSource.FEATURE,
                    false,
                    Pack.Position.TOP
            );
        }
    }
}
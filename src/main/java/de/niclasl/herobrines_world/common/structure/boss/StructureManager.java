package de.niclasl.herobrines_world.common.structure.boss;

import de.niclasl.herobrines_world_api.event.StructureLoadEvent;
import de.niclasl.herobrines_world_api.registry.HWRegistries;
import de.niclasl.herobrines_world_api.structure.StructureAPI;
import de.niclasl.herobrines_world_api.structure.StructureDefinition;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.ServerLevelAccessor;
import net.neoforged.neoforge.common.NeoForge;

public class StructureManager implements StructureAPI {

    @Override
    public void spawnStructure(ServerLevelAccessor level, Identifier id, BlockPos pos) {
        StructureDefinition definition = HWRegistries.STRUCTURES.get(id);

        if(definition == null || !definition.enabled()) {
            return;
        }

        NeoForge.EVENT_BUS.post(new StructureLoadEvent.Pre(id, pos));

        boolean loaded = StructureLoader.load(level, definition, pos);

        if (loaded) {
            NeoForge.EVENT_BUS.post(new StructureLoadEvent.Post(id, pos));
        }
    }
}
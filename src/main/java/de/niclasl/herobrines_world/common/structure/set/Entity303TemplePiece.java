package de.niclasl.herobrines_world.common.structure.set;

import de.niclasl.herobrines_world.HerobrinesWorld;
import de.niclasl.herobrines_world.common.boss.BossFightManager;
import de.niclasl.herobrines_world.common.structure.ModStructurePieceType;
import de.niclasl.herobrines_world_api.event.StructureLoadEvent;
import de.niclasl.herobrines_world_api.structure.BossArena;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.UUIDUtil;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.*;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.ScatteredFeaturePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.neoforged.neoforge.common.NeoForge;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;

public class Entity303TemplePiece extends ScatteredFeaturePiece {

    private static final String TEMPLATE_PATH =
            "/data/herobrines_world/structures/entity_303_temple.nbt";

    private static volatile List<Entity303TemplePiece.TemplateBlock> cachedBlocks;
    private static volatile List<BlockPos> cachedMarkerPositions;

    private final UUID structureId;
    private boolean preEventFired;
    private boolean postEventFired;
    private final Set<Long> processedChunks = new HashSet<>();

    public Entity303TemplePiece(int west, int north) {
        super(
                ModStructurePieceType.ENTITY_303_TEMPLE.get(),
                west, 64, north,
                47, 14, 47,
                Direction.SOUTH
        );

        this.structureId = UUID.randomUUID();
    }

    public Entity303TemplePiece(CompoundTag tag) {
        super(ModStructurePieceType.ENTITY_303_TEMPLE.get(), tag);

        this.structureId = tag.read("StructureId", UUIDUtil.CODEC).orElseThrow();
        this.preEventFired = tag.getBooleanOr("PreEventFired", false);
        this.postEventFired = tag.getBooleanOr("PostEventFired", false);

        long[] chunks = tag.getLongArray("ProcessedChunks").orElse(new long[0]);

        for (long chunk : chunks) {
            processedChunks.add(chunk);
        }
    }

    @Override
    protected void addAdditionalSaveData(StructurePieceSerializationContext context, CompoundTag tag) {
        super.addAdditionalSaveData(context, tag);

        tag.store("StructureId", UUIDUtil.CODEC, structureId);
        tag.putBoolean("PreEventFired", preEventFired);
        tag.putBoolean("PostEventFired", postEventFired);

        long[] chunks = processedChunks.stream()
                .mapToLong(Long::longValue)
                .toArray();

        tag.putLongArray("ProcessedChunks", chunks);
    }

    @Override
    public void postProcess(
            WorldGenLevel level,
            StructureManager structureManager,
            ChunkGenerator generator,
            RandomSource random,
            BoundingBox boundingBox,
            ChunkPos chunkPos,
            BlockPos referencePos
    ) {
        BlockPos structurePos = getWorldPos(0, 0, 0);

        if (!preEventFired) {
            NeoForge.EVENT_BUS.post(new StructureLoadEvent.Pre(structureId, structurePos));

            preEventFired = true;
        }

        List<Entity303TemplePiece.TemplateBlock> blocks = getTemplateBlocks(level);

        for (Entity303TemplePiece.TemplateBlock block : blocks) {
            placeBlock(
                    level,
                    block.state(),
                    block.x(),
                    block.y(),
                    block.z(),
                    boundingBox
            );
        }

        processedChunks.add(chunkPos.pack());

        if (!postEventFired && isFullyProcessed()) {
            registerArena(level);

            NeoForge.EVENT_BUS.post(new StructureLoadEvent.Post(structureId, structurePos));

            postEventFired = true;
        }
    }

    private boolean isFullyProcessed() {
        BoundingBox bounds = getBoundingBox();

        int minChunkX = bounds.minX() >> 4;
        int maxChunkX = bounds.maxX() >> 4;

        int minChunkZ = bounds.minZ() >> 4;
        int maxChunkZ = bounds.maxZ() >> 4;

        int expectedChunks = (maxChunkX - minChunkX + 1) * (maxChunkZ - minChunkZ + 1);

        return processedChunks.size() >= expectedChunks;
    }

    private static List<Entity303TemplePiece.TemplateBlock> getTemplateBlocks(WorldGenLevel level) {
        if (cachedBlocks != null) {
            return cachedBlocks;
        }

        synchronized (HerobrineTemplePiece.class) {
            if (cachedBlocks != null) {
                return cachedBlocks;
            }

            try (InputStream input =
                         HerobrinesWorld.class.getResourceAsStream(TEMPLATE_PATH)) {

                if (input == null) {
                    throw new IllegalStateException(
                            "Could not find structure: " + TEMPLATE_PATH
                    );
                }

                CompoundTag root = NbtIo.readCompressed(
                        input,
                        NbtAccounter.unlimitedHeap()
                );

                ListTag entities = root.getListOrEmpty("entities");

                List<BlockPos> markerPositions = new ArrayList<>();

                for (int i = 0; i < entities.size(); i++) {
                    CompoundTag entity = entities.getCompoundOrEmpty(i);
                    CompoundTag nbt = entity.getCompoundOrEmpty("nbt");

                    if (!nbt.getString("id").orElse("").equals("minecraft:marker")) {
                        continue;
                    }

                    int[] blockPos = entity.getIntArray("blockPos")
                            .orElseThrow();

                    if (blockPos.length != 3) {
                        continue;
                    }

                    markerPositions.add(
                            new BlockPos(
                                    blockPos[0],
                                    blockPos[1],
                                    blockPos[2]
                            )
                    );
                }

                cachedMarkerPositions = List.copyOf(markerPositions);

                ListTag palette = root.getListOrEmpty("palette");
                ListTag blocks = root.getListOrEmpty("blocks");

                HolderLookup<Block> blockLookup =
                        level.registryAccess().lookupOrThrow(Registries.BLOCK);

                List<BlockState> states = new ArrayList<>();

                for (int i = 0; i < palette.size(); i++) {
                    states.add(
                            NbtUtils.readBlockState(
                                    blockLookup,
                                    palette.getCompoundOrEmpty(i)
                            )
                    );
                }

                List<Entity303TemplePiece.TemplateBlock> result = new ArrayList<>(blocks.size());

                for (int i = 0; i < blocks.size(); i++) {
                    CompoundTag block = blocks.getCompoundOrEmpty(i);

                    int[] pos = block.getIntArray("pos")
                            .orElseThrow();

                    int stateIndex = block.getIntOr("state", -1);

                    if (pos.length != 3 ||
                            stateIndex < 0 ||
                            stateIndex >= states.size()) {
                        continue;
                    }

                    result.add(new Entity303TemplePiece.TemplateBlock(
                            pos[0],
                            pos[1],
                            pos[2],
                            states.get(stateIndex)
                    ));
                }

                cachedBlocks = List.copyOf(result);

                return cachedBlocks;

            } catch (IOException exception) {
                throw new IllegalStateException(
                        "Failed to load Herobrine Temple NBT",
                        exception
                );
            }
        }
    }

    private void registerArena(WorldGenLevel level) {
        List<BlockPos> worldMarkers = cachedMarkerPositions.stream()
                .map(pos -> getWorldPos(
                        pos.getX(),
                        pos.getY(),
                        pos.getZ()
                ).immutable())
                .toList();

        BossArena arena = new BossArena(getBoundingBox(), worldMarkers);

        BossFightManager manager = BossFightManager.get(level);
        manager.setArena(structureId, arena);
    }

    private record TemplateBlock(
            int x,
            int y,
            int z,
            BlockState state
    ) {}
}
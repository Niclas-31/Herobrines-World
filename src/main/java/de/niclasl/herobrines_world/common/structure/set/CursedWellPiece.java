package de.niclasl.herobrines_world.common.structure.set;

import de.niclasl.herobrines_world.common.structure.ModStructurePieceType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.WeatheringCopperChainBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.WallSide;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.ScatteredFeaturePiece;
import org.jspecify.annotations.NonNull;

public class CursedWellPiece extends ScatteredFeaturePiece {

    private static final float MOSSIFY_PERCENT = 0.2F;

    public CursedWellPiece(int west, int floor, int north) {
        super(ModStructurePieceType.CURSED_WELL_PIECE.get(), west, floor, north, 5, 46, 5, Direction.SOUTH);
    }

    public CursedWellPiece(CompoundTag tag) {
        super(ModStructurePieceType.CURSED_WELL_PIECE.get(), tag);
    }

    @Override
    public void postProcess(
            @NonNull WorldGenLevel level,
            @NonNull StructureManager manager,
            @NonNull ChunkGenerator generator,
            @NonNull RandomSource random,
            @NonNull BoundingBox box,
            @NonNull ChunkPos chunkPos,
            @NonNull BlockPos blockPos
    ) {
        if (this.updateHeightPositionToLowestGroundHeight(level, -42)) {

            this.placeBlock(
                    level,
                    Blocks.GOLD_BLOCK.defaultBlockState(),
                    0, 45, 0,
                    box
            );

            this.generateMossyWall(
                    level,
                    box,
                    random,
                    0, 4,
                    0, 0,
                    0, 4
            );

            this.generateMossyWall(
                    level,
                    box,
                    random,
                    1, 3,
                    1, 42,
                    0, 0
            );

            this.generateMossyWall(
                    level,
                    box,
                    random,
                    1, 3,
                    1, 42,
                    4, 4
            );

            this.generateMossyWall(
                    level,
                    box,
                    random,
                    0, 0,
                    1, 42,
                    1, 3
            );

            this.generateMossyWall(
                    level,
                    box,
                    random,
                    4, 4,
                    1, 42,
                    1, 3
            );

            this.generateMossyWall(
                    level,
                    box,
                    random,
                    0, 0,
                    1, 40,
                    0, 0
            );

            this.generateMossyWall(
                    level,
                    box,
                    random,
                    4, 4,
                    1, 40,
                    0, 0
            );

            this.generateMossyWall(
                    level,
                    box,
                    random,
                    0, 0,
                    1, 40,
                    4, 4
            );

            this.generateMossyWall(
                    level,
                    box,
                    random,
                    4, 4,
                    1, 40,
                    4, 4
            );

            this.generateBox(
                    level,
                    box,
                    1, 1, 1,
                    3, 42, 3,
                    Blocks.AIR.defaultBlockState(),
                    Blocks.AIR.defaultBlockState(),
                    false
            );

            BlockState wall = Blocks.STONE_BRICK_WALL.defaultBlockState()
                    .setValue(WallBlock.UP, true);

            BlockState wall_north = Blocks.STONE_BRICK_WALL.defaultBlockState()
                    .setValue(WallBlock.NORTH, WallSide.LOW)
                    .setValue(WallBlock.WEST, WallSide.NONE)
                    .setValue(WallBlock.EAST, WallSide.NONE)
                    .setValue(WallBlock.SOUTH, WallSide.NONE)
                    .setValue(WallBlock.UP, true);

            BlockState wall_south = Blocks.STONE_BRICK_WALL.defaultBlockState()
                    .setValue(WallBlock.SOUTH, WallSide.LOW)
                    .setValue(WallBlock.NORTH, WallSide.NONE)
                    .setValue(WallBlock.WEST, WallSide.NONE)
                    .setValue(WallBlock.EAST, WallSide.NONE)
                    .setValue(WallBlock.UP, true);

            BlockState wall_north_south = Blocks.STONE_BRICK_WALL.defaultBlockState()
                    .setValue(WallBlock.SOUTH, WallSide.LOW)
                    .setValue(WallBlock.NORTH, WallSide.LOW)
                    .setValue(WallBlock.EAST, WallSide.NONE)
                    .setValue(WallBlock.WEST, WallSide.NONE)
                    .setValue(WallBlock.UP, false);

            BlockState wall_west_east = Blocks.STONE_BRICK_WALL.defaultBlockState()
                    .setValue(WallBlock.WEST, WallSide.LOW)
                    .setValue(WallBlock.EAST, WallSide.LOW)
                    .setValue(WallBlock.NORTH, WallSide.NONE)
                    .setValue(WallBlock.SOUTH, WallSide.NONE)
                    .setValue(WallBlock.UP, false);

            BlockState wall_west = Blocks.STONE_BRICK_WALL.defaultBlockState()
                    .setValue(WallBlock.WEST, WallSide.LOW)
                    .setValue(WallBlock.SOUTH, WallSide.NONE)
                    .setValue(WallBlock.EAST, WallSide.NONE)
                    .setValue(WallBlock.NORTH, WallSide.NONE)
                    .setValue(WallBlock.UP, true);

            BlockState wall_east = Blocks.STONE_BRICK_WALL.defaultBlockState()
                    .setValue(WallBlock.EAST, WallSide.LOW)
                    .setValue(WallBlock.WEST, WallSide.NONE)
                    .setValue(WallBlock.NORTH, WallSide.NONE)
                    .setValue(WallBlock.SOUTH, WallSide.NONE)
                    .setValue(WallBlock.UP, true);

            this.generateMossyStoneBrickWall(
                    level,
                    box,
                    random,
                    2, 2,
                    43, 44,
                    0, 0,
                    wall
            );

            this.generateMossyStoneBrickWall(
                    level,
                    box,
                    random,
                    0, 0,
                    43, 44,
                    2, 2,
                    wall
            );

            this.generateMossyStoneBrickWall(
                    level,
                    box,
                    random,
                    4, 4,
                    43, 44,
                    2, 2,
                    wall
            );

            this.generateMossyStoneBrickWall(
                    level,
                    box,
                    random,
                    2, 2,
                    43, 44,
                    4, 4,
                    wall
            );

            this.generateMossyStoneBrickWall(
                    level,
                    box,
                    random,
                    2, 2,
                    45, 45,
                    0, 0,
                    wall_north
            );

            this.generateMossyStoneBrickWall(
                    level,
                    box,
                    random,
                    2, 2,
                    45, 45,
                    1, 1,
                    wall_north_south
            );

            this.generateMossyStoneBrickWall(
                    level,
                    box,
                    random,
                    0, 0,
                    45, 45,
                    2, 2,
                    wall_east
            );

            this.generateMossyStoneBrickWall(
                    level,
                    box,
                    random,
                    1, 1,
                    45, 45,
                    2, 2,
                    wall_west_east
            );

            this.generateMossyStoneBrickWall(
                    level,
                    box,
                    random,
                    2, 2,
                    45, 45,
                    4, 4,
                    wall_south
            );

            this.generateMossyStoneBrickWall(
                    level,
                    box,
                    random,
                    2, 2,
                    45, 45,
                    3, 3,
                    wall_north_south
            );

            this.generateMossyStoneBrickWall(
                    level,
                    box,
                    random,
                    4, 4,
                    45, 45,
                    2, 2,
                    wall_west
            );

            this.generateMossyStoneBrickWall(
                    level,
                    box,
                    random,
                    3, 3,
                    45, 45,
                    2, 2,
                    wall_west_east
            );

            this.placeBlock(
                    level,
                    getMossifiedStoneBricksState(random, Blocks.STONE_BRICKS.defaultBlockState()),
                    2, 45, 2,
                    box
            );

            this.generateBox(
                    level,
                    box,
                    1, 1, 1,
                    3, 1, 3,
                    Blocks.WATER.defaultBlockState(),
                    Blocks.WATER.defaultBlockState(),
                    false
            );

            this.generateBox(
                    level,
                    box,
                    2, 42, 2,
                    2, 44, 2,
                    Blocks.COPPER_CHAIN.weathering().oxidized().defaultBlockState()
                            .setValue(WeatheringCopperChainBlock.AXIS, Direction.Axis.Y),
                    Blocks.COPPER_CHAIN.weathering().oxidized().defaultBlockState()
                            .setValue(WeatheringCopperChainBlock.AXIS, Direction.Axis.Y),
                    false
            );

            this.placeBlock(
                    level,
                    Blocks.WATER_CAULDRON.defaultBlockState()
                            .setValue(LayeredCauldronBlock.LEVEL, 2),
                    2, 41, 2,
                    box
            );
        }
    }

    private void generateMossyWall(
            WorldGenLevel level,
            BoundingBox box,
            RandomSource random,
            int minX, int maxX,
            int minY, int maxY,
            int minZ, int maxZ
    ) {
        for (int x = minX; x <= maxX; x++) {
            for (int y = minY; y <= maxY; y++) {
                for (int z = minZ; z <= maxZ; z++) {

                    BlockState state = getMossifiedCobblestoneState(random, Blocks.COBBLESTONE.defaultBlockState());

                    this.placeBlock(level, state, x, y, z, box);
                }
            }
        }
    }

    private void generateMossyStoneBrickWall(
            WorldGenLevel level,
            BoundingBox box,
            RandomSource random,
            int minX, int maxX,
            int minY, int maxY,
            int minZ, int maxZ,
            BlockState blockState
    ) {
        for (int x = minX; x <= maxX; x++) {
            for (int y = minY; y <= maxY; y++) {
                for (int z = minZ; z <= maxZ; z++) {

                    BlockState state = getMossifiedStoneBrickWallState(random, blockState);

                    this.placeBlock(level, state, x, y, z, box);
                }
            }
        }
    }

    private BlockState getMossifiedCobblestoneState(RandomSource random, BlockState state) {
        if (random.nextFloat() < MOSSIFY_PERCENT) {
            return Blocks.MOSSY_COBBLESTONE.defaultBlockState();
        }

        return state;
    }

    private BlockState getMossifiedStoneBrickWallState(RandomSource random, BlockState state) {
        if (random.nextFloat() < MOSSIFY_PERCENT) {
            return Blocks.MOSSY_STONE_BRICK_WALL.defaultBlockState()
                    .setValue(WallBlock.NORTH, state.getValue(WallBlock.NORTH))
                    .setValue(WallBlock.SOUTH, state.getValue(WallBlock.SOUTH))
                    .setValue(WallBlock.EAST, state.getValue(WallBlock.EAST))
                    .setValue(WallBlock.WEST, state.getValue(WallBlock.WEST))
                    .setValue(WallBlock.UP, state.getValue(WallBlock.UP))
                    .setValue(WallBlock.WATERLOGGED, state.getValue(WallBlock.WATERLOGGED));
        }

        return state;
    }

    private BlockState getMossifiedStoneBricksState(RandomSource random, BlockState state) {
        if (random.nextFloat() < MOSSIFY_PERCENT) {
            return Blocks.MOSSY_STONE_BRICKS.defaultBlockState();
        }

        return state;
    }
}
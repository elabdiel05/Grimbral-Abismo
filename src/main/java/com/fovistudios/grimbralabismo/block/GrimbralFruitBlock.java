package com.fovistudios.grimbralabismo.block;

import java.util.function.Supplier;
import net.minecraft.item.Item;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.Fertilizable;
import net.minecraft.block.HorizontalFacingBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import org.jetbrains.annotations.Nullable;

public class GrimbralFruitBlock extends HorizontalFacingBlock implements Fertilizable {
    public static final MapCodec<GrimbralFruitBlock> CODEC = createCodec(GrimbralFruitBlock::new);
    public static final int MAX_AGE = 3;
    public static final IntProperty AGE = Properties.AGE_3;

    private static final VoxelShape[] NORTH_SHAPES = {
        Block.createCuboidShape(6, 8, 0, 10, 15, 5),
        Block.createCuboidShape(5, 6, 0, 11, 15, 7),
        Block.createCuboidShape(4, 4, 0, 12, 15, 8),
        Block.createCuboidShape(4, 2, 0, 12, 15, 9)
    };
    private static final VoxelShape[] SOUTH_SHAPES = {
        Block.createCuboidShape(6, 8, 11, 10, 15, 16),
        Block.createCuboidShape(5, 6, 9,  11, 15, 16),
        Block.createCuboidShape(4, 4, 8,  12, 15, 16),
        Block.createCuboidShape(4, 2, 7,  12, 15, 16)
    };
    private static final VoxelShape[] WEST_SHAPES = {
        Block.createCuboidShape(0, 8, 6, 5, 15, 10),
        Block.createCuboidShape(0, 6, 5, 7, 15, 11),
        Block.createCuboidShape(0, 4, 4, 8, 15, 12),
        Block.createCuboidShape(0, 2, 4, 9, 15, 12)
    };
    private static final VoxelShape[] EAST_SHAPES = {
        Block.createCuboidShape(11, 8, 6, 16, 15, 10),
        Block.createCuboidShape(9,  6, 5, 16, 15, 11),
        Block.createCuboidShape(8,  4, 4, 16, 15, 12),
        Block.createCuboidShape(7,  2, 4, 16, 15, 12)
    };

    public GrimbralFruitBlock(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState(this.stateManager.getDefaultState()
            .with(FACING, Direction.NORTH)
            .with(AGE, 0));
    }

    public GrimbralFruitBlock(Settings settings, Supplier<Item> seedSupplier) {
        this(settings);
    }
    @Override
    protected MapCodec<? extends HorizontalFacingBlock> getCodec() {
        return CODEC;
    }

    @Override
    protected boolean hasRandomTicks(BlockState state) {
        return state.get(AGE) < MAX_AGE;
    }

    @Override
    protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        if (random.nextInt(5) == 0) {
            int age = state.get(AGE);
            if (age < MAX_AGE) {
                world.setBlockState(pos, state.with(AGE, age + 1), Block.NOTIFY_LISTENERS);
            }
        }
    }

    @Override
    protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
        BlockState tronco = world.getBlockState(pos.offset(state.get(FACING)));
        return tronco.isOf(GrimbralBlocks.TRONCO_GRIMBRAL) || tronco.isOf(GrimbralBlocks.TRONCO_PODRIDO);
    }

    @Override
    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        int i = state.get(AGE);
        return switch (state.get(FACING)) {
            case SOUTH -> SOUTH_SHAPES[i];
            case WEST  -> WEST_SHAPES[i];
            case EAST  -> EAST_SHAPES[i];
            default    -> NORTH_SHAPES[i];
        };
    }

    @Nullable
    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        BlockState state = this.getDefaultState();
        WorldView world = ctx.getWorld();
        BlockPos pos = ctx.getBlockPos();

        for (Direction dir : ctx.getPlacementDirections()) {
            if (dir.getAxis().isHorizontal()) {
                state = state.with(FACING, dir);
                if (state.canPlaceAt(world, pos)) {
                    return state;
                }
            }
        }
        return null;
    }

    @Override
    protected BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState,
                                                   WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        if (direction == state.get(FACING) && !state.canPlaceAt(world, pos)) {
            return Blocks.AIR.getDefaultState();
        }
        return super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
    }

    @Override
    public boolean isFertilizable(WorldView world, BlockPos pos, BlockState state) {
        return state.get(AGE) < MAX_AGE;
    }

    @Override
    public boolean canGrow(World world, Random random, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public void grow(ServerWorld world, Random random, BlockPos pos, BlockState state) {
        world.setBlockState(pos, state.with(AGE, Math.min(MAX_AGE, state.get(AGE) + 1)), Block.NOTIFY_LISTENERS);
    }

    public int getMaxAge() {
        return MAX_AGE;
    }

    public boolean isMature(BlockState state) {
        return state.get(AGE) >= MAX_AGE;
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(FACING, AGE);
    }

    @Override
    protected boolean canPathfindThrough(BlockState state, NavigationType type) {
        return false;
    }
}
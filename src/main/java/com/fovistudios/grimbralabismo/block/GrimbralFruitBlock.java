package com.fovistudios.grimbralabismo.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShapeContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;

import java.util.function.Supplier;

public class GrimbralFruitBlock extends Block {
    public static final IntProperty AGE = IntProperty.of("age", 0, 3);
    private static final VoxelShape SHAPE = Block.createCuboidShape(4, 6, 4, 12, 16, 12);
    private final Supplier<Item> dropItem;
    private final Supplier<Item> seedItem;

    public GrimbralFruitBlock(Settings settings, Supplier<Item> dropItem, Supplier<Item> seedItem) {
        super(settings);
        this.dropItem = dropItem;
        this.seedItem = seedItem;
        this.setDefaultState(this.stateManager.getDefaultState().with(AGE, 0));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(AGE);
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return SHAPE;
    }

    @Override
    public boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
        BlockState above = world.getBlockState(pos.up());
        return !above.isAir() && (
                above.isIn(BlockTags.LEAVES)
                        || above.isIn(BlockTags.LOGS)
                        || above.isOf(GrimbralBlocks.HOJAS_SANGUINEAS)
                        || above.isOf(GrimbralBlocks.HOJAS_CENIZA)
                        || above.isOf(GrimbralBlocks.TRONCO_GRIMBRAL)
                        || above.isOf(GrimbralBlocks.TRONCO_PODRIDO)
        );
    }

    @Override
    protected BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        if (direction == Direction.UP && !canPlaceAt(state, world, pos)) {
            return Blocks.AIR.getDefaultState();
        }
        return super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
    }

    @Override
    protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        int age = state.get(AGE);
        if (age < 3 && random.nextInt(5) == 0) {
            world.setBlockState(pos, state.with(AGE, age + 1), Block.NOTIFY_LISTENERS);
        }
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        int age = state.get(AGE);
        if (age == 3) {
            if (!world.isClient) {
                dropStack(world, pos, new ItemStack(dropItem.get(), 1));
                world.playSound(null, pos, SoundEvents.BLOCK_SWEET_BERRY_BUSH_PICK_BERRIES, SoundCategory.BLOCKS, 1.0f, 0.8f + world.random.nextFloat() * 0.4f);
                world.setBlockState(pos, state.with(AGE, 0), Block.NOTIFY_LISTENERS);
            }
            return ActionResult.SUCCESS;
        }
        return ActionResult.PASS;
    }

    @Override
    public BlockState onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) {
        if (!world.isClient && !player.getAbilities().creativeMode) {
            dropStack(world, pos, new ItemStack(seedItem.get(), 1));
            if (state.get(AGE) == 3) {
                dropStack(world, pos, new ItemStack(dropItem.get(), 1));
            }
        }
        return super.onBreak(world, pos, state, player);
    }
}
package com.fovistudios.grimbralabismo.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RootsBlock;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;

public class RaicesSanguineasBlock extends RootsBlock {
    private static final TagKey<Block> ACID_RESISTANT =
            TagKey.of(RegistryKeys.BLOCK, Identifier.of("grimbralabismo", "acid_resistant"));

    public RaicesSanguineasBlock(Settings settings) {
        super(settings);
    }

    @Override
    protected boolean hasRandomTicks(BlockState state) {
        return true;
    }

    @Override
    protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
        return !floor.isAir() && floor.getFluidState().isEmpty();
    }

    @Override
    protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        if (random.nextFloat() > 0.08f) return;

        int dx = random.nextInt(3) - 1;
        int dy = random.nextInt(3) - 1;
        int dz = random.nextInt(3) - 1;
        if (dx == 0 && dy == 0 && dz == 0) return;

        BlockPos target = pos.add(dx, dy, dz);
        if (!world.isChunkLoaded(target.getX() >> 4, target.getZ() >> 4)) return;

        BlockState targetState = world.getBlockState(target);
        if (canBeReplacedByRoots(world, target, targetState)) {
            world.setBlockState(target, this.getDefaultState());
        }
    }

    public static boolean canBeReplacedByRoots(BlockView world, BlockPos pos, BlockState state) {
        if (state.isAir() || !state.getFluidState().isEmpty()) return false;
        if (state.getBlock() instanceof YunqueDilitioBlock
                || state.isOf(Blocks.REINFORCED_DEEPSLATE)
                || state.isIn(ACID_RESISTANT)
                || state.isOf(GrimbralBlocks.RAICES_SANGUINEAS)
                || state.isOf(GrimbralBlocks.TIERRA_SANGRE)
                || state.isOf(GrimbralBlocks.TIERRA_CENIZA)
                || state.isOf(GrimbralBlocks.VENAS_GRIMBRAL)
                || state.isOf(GrimbralBlocks.BLOQUE_DILITIO)
                || state.isOf(GrimbralBlocks.CRISTAL_DILITIO)
                || state.isOf(GrimbralBlocks.ROCA_ANTI_ACIDO)) {
            return false;
        }
        if (state.hasBlockEntity()) return false;
        return state.getHardness(world, pos) >= 0.0f;
    }
}
package com.fovistudios.grimbralabismo.block;

import net.minecraft.block.BlockState;
import net.minecraft.block.SaplingBlock;
import net.minecraft.block.SaplingGenerator;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;

public class GrimbralSaplingBlock extends SaplingBlock {
    public GrimbralSaplingBlock(SaplingGenerator generator, Settings settings) {
        super(generator, settings);
    }

    @Override
    protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
        return floor.isOf(GrimbralBlocks.TIERRA_SANGRE)
                || floor.isOf(GrimbralBlocks.TIERRA_CENIZA)
                || floor.isIn(BlockTags.DIRT);
    }
}

package com.fovistudios.grimbralabismo.world;

import com.fovistudios.grimbralabismo.block.GrimbralBlocks;
import com.mojang.serialization.Codec;
import net.minecraft.block.AmethystClusterBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.util.FeatureContext;

public class CristalDilitioFeature extends Feature<DefaultFeatureConfig> {
    public CristalDilitioFeature(Codec<DefaultFeatureConfig> codec) {
        super(codec);
    }

    @Override
    public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
        StructureWorldAccess world = context.getWorld();
        BlockPos origin = context.getOrigin();
        Random random = context.getRandom();
        Direction[] dirs = Direction.values();
        int placed = 0;
        BlockPos.Mutable mutable = new BlockPos.Mutable();
        BlockPos.Mutable soporte = new BlockPos.Mutable();

        for (int intento = 0; intento < 32 && placed < 4; intento++) {
            int dx = intento == 0 ? 0 : random.nextInt(9) - 4;
            int dy = intento == 0 ? 0 : random.nextInt(9) - 4;
            int dz = intento == 0 ? 0 : random.nextInt(9) - 4;
            mutable.set(origin, dx, dy, dz);
            if (world.isOutOfHeightLimit(mutable)) continue;

            BlockState current = world.getBlockState(mutable);
            boolean aguaQuieta = current.isOf(Blocks.WATER) && current.getFluidState().isStill();
            if (!current.isAir() && !aguaQuieta) continue;

            int start = random.nextInt(dirs.length);
            for (int k = 0; k < dirs.length; k++) {
                Direction dir = dirs[(start + k) % dirs.length];
                soporte.set(mutable, dir);
                if (world.getBlockState(soporte).isSideSolidFullSquare(world, soporte, dir.getOpposite())) {
                    BlockState cristal = GrimbralBlocks.CRISTAL_DILITIO.getDefaultState()
                        .with(AmethystClusterBlock.FACING, dir.getOpposite())
                        .with(AmethystClusterBlock.WATERLOGGED, aguaQuieta);
                    world.setBlockState(mutable, cristal, Block.NOTIFY_LISTENERS);
                    placed++;
                    break;
                }
            }
        }
        return placed > 0;
    }
}
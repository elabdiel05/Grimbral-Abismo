package com.fovistudios.grimbralabismo.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;

import java.util.function.Supplier;

public class ColganteSeedItem extends Item {
    private final Supplier<Block> cropBlock;

    public ColganteSeedItem(Supplier<Block> cropBlock, Settings settings) {
        super(settings);
        this.cropBlock = cropBlock;
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        if (context.getSide() != Direction.DOWN) return ActionResult.PASS;

        World world = context.getWorld();
        BlockPos target = context.getBlockPos().down();
        if (!world.getBlockState(target).isReplaceable()) return ActionResult.PASS;

        BlockState cropState = cropBlock.get().getDefaultState();
        if (!cropState.canPlaceAt(world, target)) return ActionResult.PASS;

        if (!world.isClient) {
            world.setBlockState(target, cropState, Block.NOTIFY_ALL);
            world.playSound(null, target, SoundEvents.BLOCK_GRASS_PLACE, SoundCategory.BLOCKS, 1.0f, 1.0f);
            if (context.getPlayer() != null && !context.getPlayer().getAbilities().creativeMode) {
                context.getStack().decrement(1);
            }
        }
        return ActionResult.success(world.isClient);
    }
}
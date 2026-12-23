package com.fovistudios.grimbralabismo.block;

import com.fovistudios.grimbralabismo.effect.GrimbralStatusEffects;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class AcidoBlock extends Block {
    private static final VoxelShape SHAPE = Block.createCuboidShape(0, 0, 0, 16, 12, 16);

    public AcidoBlock(Settings settings) {
        super(settings);
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return net.minecraft.util.shape.VoxelShapes.empty();
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return SHAPE;
    }

    @Override
    public void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity) {
        if (world.isClient) return;

        if (entity instanceof ItemEntity item) {
            item.discard();
            world.playSound(null, pos, SoundEvents.BLOCK_LAVA_EXTINGUISH, SoundCategory.BLOCKS, 0.5f, 1.8f);
        } else if (entity instanceof LivingEntity living) {
            if (!living.hasStatusEffect(GrimbralStatusEffects.ACIDO)) {
                living.addStatusEffect(new StatusEffectInstance(GrimbralStatusEffects.ACIDO, 100, 0));
            }
            if (!living.hasStatusEffect(GrimbralStatusEffects.RADIACION)) {
                living.addStatusEffect(new StatusEffectInstance(GrimbralStatusEffects.RADIACION, 160, 0));
            }
        }
    }
}
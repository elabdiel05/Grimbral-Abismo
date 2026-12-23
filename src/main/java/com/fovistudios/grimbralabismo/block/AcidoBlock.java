package com.fovistudios.grimbralabismo.block;

import com.fovistudios.grimbralabismo.effect.GrimbralStatusEffects;
import net.minecraft.block.BlockState;
import net.minecraft.block.FluidBlock;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FlowableFluid;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import org.jetbrains.annotations.Nullable;

public class AcidoBlock extends FluidBlock {
    public AcidoBlock(FlowableFluid fluid, Settings settings) {
        super(fluid, settings);
    }

    @Override
    public ItemStack tryDrainFluid(@Nullable PlayerEntity player, WorldAccess world, BlockPos pos, BlockState state) {
        return ItemStack.EMPTY;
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
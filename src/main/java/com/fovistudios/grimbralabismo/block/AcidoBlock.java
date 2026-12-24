package com.fovistudios.grimbralabismo.block;

import com.fovistudios.grimbralabismo.effect.GrimbralStatusEffects;
import net.minecraft.block.BlockState;
import net.minecraft.block.FluidBlock;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.fluid.FlowableFluid;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class AcidoBlock extends FluidBlock {
    public AcidoBlock(FlowableFluid fluid, Settings settings) {
        super(fluid, settings);
    }

    @Override
    protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity) {
        super.onEntityCollision(state, world, pos, entity);
        if (!world.isClient() && entity instanceof LivingEntity living) {
            StatusEffectInstance currentAcido = living.getStatusEffect(GrimbralStatusEffects.ACIDO);
            if (currentAcido == null || currentAcido.getDuration() <= 10) {
                living.addStatusEffect(new StatusEffectInstance(GrimbralStatusEffects.ACIDO, 100, 0));
            }
        }
    }
}

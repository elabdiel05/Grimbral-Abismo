package com.fovistudios.grimbralabismo.block;

import com.fovistudios.grimbralabismo.effect.GrimbralStatusEffects;
import net.minecraft.block.BlockState;
import net.minecraft.block.FluidBlock;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FlowableFluid;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.Map;
import java.util.WeakHashMap;

public class AcidoBlock extends FluidBlock {
    private static final Map<LivingEntity, Long> LAST_ACID_HIT = new WeakHashMap<>();

    public AcidoBlock(FlowableFluid fluid, Settings settings) {
        super(fluid, settings);
    }

    @Override
    protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity) {
        super.onEntityCollision(state, world, pos, entity);
        if (world.isClient() || !(entity instanceof LivingEntity living)) return;
        if (living instanceof PlayerEntity p && (p.isCreative() || p.isSpectator())) return;

        StatusEffectInstance current = living.getStatusEffect(GrimbralStatusEffects.ACIDO);
        if (current == null || current.getDuration() < 590) {
            living.addStatusEffect(new StatusEffectInstance(GrimbralStatusEffects.ACIDO, 600, 0));
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 160, 0));
            living.addStatusEffect(new StatusEffectInstance(GrimbralStatusEffects.SANGRADO, -1, 0, false, true));
        }

        long now = world.getTime();
        Long last = LAST_ACID_HIT.get(living);
        if (last == null || now - last >= 10L || now < last) {
            LAST_ACID_HIT.put(living, now);
            if (living.timeUntilRegen <= 10) {
                living.timeUntilRegen = 0;
            }
            living.damage(living.getDamageSources().magic(), 1.0f);
        }
    }
}
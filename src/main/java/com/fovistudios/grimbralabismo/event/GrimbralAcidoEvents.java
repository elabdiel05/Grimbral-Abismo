package com.fovistudios.grimbralabismo.event;

import com.fovistudios.grimbralabismo.block.GrimbralBlocks;
import com.fovistudios.grimbralabismo.effect.GrimbralStatusEffects;
import com.fovistudios.grimbralabismo.fluid.GrimbralFluids;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;

public class GrimbralAcidoEvents {
    public static void init() {
        UseItemCallback.EVENT.register((player, world, hand) -> {
            ItemStack stack = player.getStackInHand(hand);
            if (!stack.isOf(Items.BUCKET)) return TypedActionResult.pass(stack);

            Vec3d start = player.getEyePos();
            Vec3d end = start.add(player.getRotationVec(1.0f).multiply(player.getBlockInteractionRange()));
            BlockHitResult hit = world.raycast(new RaycastContext(
                    start, end, RaycastContext.ShapeType.OUTLINE, RaycastContext.FluidHandling.ANY, player
            ));
            if (hit.getType() != HitResult.Type.BLOCK) return TypedActionResult.pass(stack);

            FluidState fs = world.getFluidState(hit.getBlockPos());
            boolean isAcid = world.getBlockState(hit.getBlockPos()).isOf(GrimbralBlocks.ACIDO)
                    || fs.isOf(GrimbralFluids.STILL_ACIDO)
                    || fs.isOf(GrimbralFluids.FLOWING_ACIDO);
            if (!isAcid) return TypedActionResult.pass(stack);

            if (!world.isClient) {
                if (!player.getAbilities().creativeMode) {
                    stack.decrement(1);
                }
                player.addStatusEffect(new StatusEffectInstance(GrimbralStatusEffects.SANGRADO, 160, 0));
                player.addStatusEffect(new StatusEffectInstance(GrimbralStatusEffects.ACIDO, 160, 1));
                player.addStatusEffect(new StatusEffectInstance(GrimbralStatusEffects.RADIACION, 240, 0));
                world.playSound(null, player.getBlockPos(), SoundEvents.ENTITY_ITEM_BREAK, SoundCategory.PLAYERS, 1.0f, 0.7f);
                world.playSound(null, player.getBlockPos(), SoundEvents.BLOCK_LAVA_EXTINGUISH, SoundCategory.BLOCKS, 1.0f, 1.4f);
            }
            return TypedActionResult.success(stack, world.isClient());
        });
    }
}
package com.fovistudios.grimbralabismo.event;

import com.fovistudios.grimbralabismo.block.GrimbralBlocks;
import com.fovistudios.grimbralabismo.effect.GrimbralStatusEffects;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;

public class GrimbralAcidoEvents {
    public static void init() {
        UseBlockCallback.EVENT.register((player, world, hand, hitResult) -> {
            ItemStack stack = player.getStackInHand(hand);
            if (!stack.isOf(Items.BUCKET)) return ActionResult.PASS;

            if (world.getBlockState(hitResult.getBlockPos()).isOf(GrimbralBlocks.ACIDO)) {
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
                return ActionResult.SUCCESS;
            }
            return ActionResult.PASS;
        });
    }
}
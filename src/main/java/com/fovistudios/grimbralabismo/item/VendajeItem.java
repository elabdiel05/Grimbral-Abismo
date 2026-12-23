package com.fovistudios.grimbralabismo.item;

import com.fovistudios.grimbralabismo.effect.GrimbralStatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class VendajeItem extends Item {
    public VendajeItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (user.hasStatusEffect(GrimbralStatusEffects.SANGRADO)) {
            if (!world.isClient) {
                user.removeStatusEffect(GrimbralStatusEffects.SANGRADO);
                user.heal(2.0f);
                world.playSound(null, user.getX(), user.getY(), user.getZ(),
                        SoundEvents.ITEM_ARMOR_EQUIP_LEATHER.value(), SoundCategory.PLAYERS, 0.8f, 1.2f);
                if (!user.getAbilities().creativeMode) {
                    stack.decrement(1);
                }
            }
            return TypedActionResult.success(stack, world.isClient());
        }
        return TypedActionResult.pass(stack);
    }
}
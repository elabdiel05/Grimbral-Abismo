package com.fovistudios.grimbralabismo.item;

import com.fovistudios.grimbralabismo.GrimbralAbismoMod;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;

public class CorazonAbismoItem extends Item {
    public static final Identifier CORAZON_HEALTH_ID = Identifier.of(GrimbralAbismoMod.MOD_ID, "corazon_abismo_vida");
    public static final String CORAZON_TAG = "grimbral_corazon_abismo_activo";

    public static final FoodComponent FOOD = new FoodComponent.Builder()
            .nutrition(10)
            .saturationModifier(1.2f)
            .alwaysEdible()
            .build();

    public CorazonAbismoItem(Settings settings) {
        super(settings);
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
        ItemStack result = super.finishUsing(stack, world, user);
        if (!world.isClient && user instanceof ServerPlayerEntity player) {
            player.addCommandTag(CORAZON_TAG);
            applyPermanentBuffs(player, true);
            world.playSound(null, player.getBlockPos(), SoundEvents.UI_TOAST_CHALLENGE_COMPLETE, SoundCategory.PLAYERS, 0.8f, 1.0f);
        }
        return result;
    }

    public static void applyPermanentBuffs(ServerPlayerEntity player, boolean healBonus) {
        EntityAttributeInstance maxHealth = player.getAttributeInstance(EntityAttributes.GENERIC_MAX_HEALTH);
        if (maxHealth != null && !maxHealth.hasModifier(CORAZON_HEALTH_ID)) {
            maxHealth.addPersistentModifier(new EntityAttributeModifier(
                    CORAZON_HEALTH_ID, 20.0, EntityAttributeModifier.Operation.ADD_VALUE
            ));
        }
        if (healBonus) {
            player.heal(20.0f);
        }
        player.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, StatusEffectInstance.INFINITE, 0, false, false, true));
        player.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, StatusEffectInstance.INFINITE, 1, false, false, true));
    }
}
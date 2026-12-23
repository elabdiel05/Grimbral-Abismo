package com.fovistudios.grimbralabismo.effect;

import com.fovistudios.grimbralabismo.GrimbralAbismoMod;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public class GrimbralStatusEffects {
    public static final RegistryEntry<StatusEffect> SANGRADO = register("sangrado",
            new StatusEffect(StatusEffectCategory.HARMFUL, 0x9B111E) {
                @Override
                public boolean canApplyUpdateEffect(int duration, int amplifier) {
                    int interval = 40 >> amplifier;
                    return interval <= 0 || duration % interval == 0;
                }

                @Override
                public boolean applyUpdateEffect(LivingEntity entity, int amplifier) {
                    entity.damage(entity.getDamageSources().magic(), 1.0f + amplifier * 0.5f);
                    return true;
                }
            });

    public static final RegistryEntry<StatusEffect> ACIDO = register("acido",
            new StatusEffect(StatusEffectCategory.HARMFUL, 0x39FF14) {
                @Override
                public boolean canApplyUpdateEffect(int duration, int amplifier) {
                    int interval = 20 >> amplifier;
                    return interval <= 0 || duration % interval == 0;
                }

                @Override
                public boolean applyUpdateEffect(LivingEntity entity, int amplifier) {
                    entity.damage(entity.getDamageSources().magic(), 1.5f + amplifier);
                    if (entity instanceof PlayerEntity player) {
                        for (EquipmentSlot slot : new EquipmentSlot[]{
                                EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
                            ItemStack stack = player.getEquippedStack(slot);
                            if (!stack.isEmpty() && stack.isDamageable()) {
                                stack.damage(1, player, slot);
                            }
                        }
                    }
                    return true;
                }
            });

    public static final RegistryEntry<StatusEffect> RADIACION = register("radiacion",
            new StatusEffect(StatusEffectCategory.HARMFUL, 0x7CFC00) {
                @Override
                public boolean canApplyUpdateEffect(int duration, int amplifier) {
                    int interval = 60 >> amplifier;
                    return interval <= 0 || duration % interval == 0;
                }

                @Override
                public boolean applyUpdateEffect(LivingEntity entity, int amplifier) {
                    entity.damage(entity.getDamageSources().wither(), 1.0f + amplifier * 0.5f);
                    if (entity instanceof PlayerEntity player) {
                        player.addExhaustion(0.5f * (amplifier + 1));
                    }
                    return true;
                }
            });

    public static final RegistryEntry<StatusEffect> LIGAMENTO_ALMA = register("ligamento_alma",
            new StatusEffect(StatusEffectCategory.BENEFICIAL, 0xB84DFF) {});

    private static RegistryEntry<StatusEffect> register(String name, StatusEffect effect) {
        return Registry.registerReference(Registries.STATUS_EFFECT, Identifier.of(GrimbralAbismoMod.MOD_ID, name), effect);
    }

    public static void init() {
    }
}
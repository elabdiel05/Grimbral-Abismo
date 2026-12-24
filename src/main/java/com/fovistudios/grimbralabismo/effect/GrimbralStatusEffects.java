package com.fovistudios.grimbralabismo.effect;

import com.fovistudios.grimbralabismo.GrimbralAbismoMod;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public final class GrimbralStatusEffects {
    public static final RegistryEntry<StatusEffect> SANGRADO = registerEffect("sangrado",
            new DamageTickEffect(StatusEffectCategory.HARMFUL, 0xC41630, 1.5f, 30));

    public static final RegistryEntry<StatusEffect> ACIDO = registerEffect("acido",
            new DamageTickEffect(StatusEffectCategory.HARMFUL, 0x6EDB2F, 2.0f, 20));

    public static final RegistryEntry<StatusEffect> RADIACION = registerEffect("radiacion",
            new DamageTickEffect(StatusEffectCategory.HARMFUL, 0x9FF542, 1.0f, 40));

    public static final RegistryEntry<StatusEffect> LIGAMENTO_ALMA = registerEffect("ligamento_alma",
            new StatusEffect(StatusEffectCategory.BENEFICIAL, 0xE63C5A) {});

    private static RegistryEntry<StatusEffect> registerEffect(String name, StatusEffect effect) {
        return Registry.registerReference(
                Registries.STATUS_EFFECT,
                Identifier.of(GrimbralAbismoMod.MOD_ID, name),
                effect
        );
    }

    public static void register() {
    }

    private static class DamageTickEffect extends StatusEffect {
        private final float damage;
        private final int intervalTicks;

        protected DamageTickEffect(StatusEffectCategory category, int color, float damage, int intervalTicks) {
            super(category, color);
            this.damage = damage;
            this.intervalTicks = intervalTicks;
        }

        @Override
        public boolean canApplyUpdateEffect(int duration, int amplifier) {
            int step = Math.max(8, this.intervalTicks >> amplifier);
            return duration % step == 0;
        }

        @Override
        public boolean applyUpdateEffect(LivingEntity entity, int amplifier) {
            if (!entity.getWorld().isClient()) {
                entity.damage(entity.getDamageSources().magic(), this.damage + amplifier * 0.5f);
            }
            return true;
        }
    }
}

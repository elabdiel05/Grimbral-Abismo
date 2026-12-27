package com.fovistudios.grimbralabismo.effect;

import com.fovistudios.grimbralabismo.GrimbralAbismoMod;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.AttributeContainer;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

import java.util.Map;
import java.util.WeakHashMap;

public final class GrimbralStatusEffects {
    public static final Identifier SANGRADO_MAX_HEALTH_ID =
            Identifier.of(GrimbralAbismoMod.MOD_ID, "sangrado_max_health_loss");
    private static final Map<LivingEntity, Long> LAST_BLEED_TICK = new WeakHashMap<>();

    public static final RegistryEntry<StatusEffect> SANGRADO = registerEffect("sangrado",
            new SangradoEffect(StatusEffectCategory.HARMFUL, 0xC41630));

    public static final RegistryEntry<StatusEffect> ACIDO = registerEffect("acido",
            new DamageTickEffect(StatusEffectCategory.HARMFUL, 0x6EDB2F, 1.0f, 40));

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

    public static void clearBleedingMaxHealthLoss(LivingEntity entity) {
        LAST_BLEED_TICK.remove(entity);
        EntityAttributeInstance attr = entity.getAttributeInstance(EntityAttributes.GENERIC_MAX_HEALTH);
        if (attr != null) {
            attr.removeModifier(SANGRADO_MAX_HEALTH_ID);
            if (entity.getHealth() > entity.getMaxHealth()) {
                entity.setHealth(entity.getMaxHealth());
            }
        }
    }

    private static class SangradoEffect extends StatusEffect {
        protected SangradoEffect(StatusEffectCategory category, int color) {
            super(category, color);
        }

        @Override
        public boolean canApplyUpdateEffect(int duration, int amplifier) {
            return duration == -1 || duration % 200 == 0;
        }

        @Override
        public boolean applyUpdateEffect(LivingEntity entity, int amplifier) {
            if (!entity.getWorld().isClient()) {
                long now = entity.getWorld().getTime();
                Long last = LAST_BLEED_TICK.get(entity);
                if (last != null && now >= last && now - last < 200L) {
                    return true;
                }
                LAST_BLEED_TICK.put(entity, now);

                EntityAttributeInstance maxHealthAttr = entity.getAttributeInstance(EntityAttributes.GENERIC_MAX_HEALTH);
                if (maxHealthAttr != null) {
                    EntityAttributeModifier existing = maxHealthAttr.getModifier(SANGRADO_MAX_HEALTH_ID);
                    double currentLoss = existing != null ? existing.value() : 0.0;
                    double stepLoss = -(2.0 + amplifier * 1.0);
                    double nextLoss = Math.max(-16.0, currentLoss + stepLoss);
                    maxHealthAttr.removeModifier(SANGRADO_MAX_HEALTH_ID);
                    maxHealthAttr.addTemporaryModifier(new EntityAttributeModifier(
                            SANGRADO_MAX_HEALTH_ID,
                            nextLoss,
                            EntityAttributeModifier.Operation.ADD_VALUE
                    ));
                }
                entity.damage(entity.getDamageSources().magic(), 2.0f);
            }
            return true;
        }

        @Override
        public void onRemoved(AttributeContainer attributeContainer) {
            super.onRemoved(attributeContainer);
        }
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
            return duration == -1 || duration % step == 0;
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
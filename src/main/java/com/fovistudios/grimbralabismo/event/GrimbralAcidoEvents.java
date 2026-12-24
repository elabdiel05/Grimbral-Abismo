package com.fovistudios.grimbralabismo.event;

import com.fovistudios.grimbralabismo.effect.GrimbralStatusEffects;
import com.fovistudios.grimbralabismo.item.GrimbralItems;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.server.network.ServerPlayerEntity;

public final class GrimbralAcidoEvents {
    private static int tickCounter = 0;

    public static void register() {
        ServerPlayerEvents.COPY_FROM.register((oldPlayer, newPlayer, alive) -> {
            if (!alive && oldPlayer.hasStatusEffect(GrimbralStatusEffects.LIGAMENTO_ALMA)) {
                newPlayer.getInventory().clone(oldPlayer.getInventory());
            }
        });

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            tickCounter++;
            if (tickCounter % 20 != 0) return;
            for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
                if (hasFullBloodArmor(player)) {
                    player.removeStatusEffect(GrimbralStatusEffects.SANGRADO);
                    player.removeStatusEffect(GrimbralStatusEffects.RADIACION);
                    player.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 60, 0, true, false));
                }
            }
        });
    }

    public static boolean hasFullBloodArmor(ServerPlayerEntity player) {
        return player.getEquippedStack(EquipmentSlot.HEAD).isOf(GrimbralItems.CASCO_SANGRE)
                && player.getEquippedStack(EquipmentSlot.CHEST).isOf(GrimbralItems.PETO_SANGRE)
                && player.getEquippedStack(EquipmentSlot.LEGS).isOf(GrimbralItems.GREBAS_SANGRE)
                && player.getEquippedStack(EquipmentSlot.FEET).isOf(GrimbralItems.BOTAS_SANGRE);
    }
}

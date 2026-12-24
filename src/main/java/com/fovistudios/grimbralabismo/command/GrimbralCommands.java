package com.fovistudios.grimbralabismo.command;

import com.fovistudios.grimbralabismo.effect.GrimbralStatusEffects;
import com.fovistudios.grimbralabismo.item.GrimbralItems;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;

public final class GrimbralCommands {
    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(CommandManager.literal("grimbral")
                        .requires(src -> src.hasPermissionLevel(2))
                        .then(CommandManager.literal("kit").executes(ctx -> {
                            ServerPlayerEntity player = ctx.getSource().getPlayerOrThrow();
                            player.getInventory().offerOrDrop(new ItemStack(GrimbralItems.YUNQUE_DILITIO));
                            player.getInventory().offerOrDrop(new ItemStack(GrimbralItems.BLOQUE_DILITIO, 8));
                            player.getInventory().offerOrDrop(new ItemStack(GrimbralItems.PLANTILLA_SANGRE_COAGULADA, 4));
                            player.getInventory().offerOrDrop(new ItemStack(GrimbralItems.PLANTILLA_DILITIO, 5));
                            player.getInventory().offerOrDrop(new ItemStack(GrimbralItems.LINGOTE_COAGULADO, 8));
                            player.getInventory().offerOrDrop(new ItemStack(GrimbralItems.LINGOTE_DILITIO, 8));
                            player.getInventory().offerOrDrop(new ItemStack(Items.DIAMOND_HELMET));
                            player.getInventory().offerOrDrop(new ItemStack(Items.DIAMOND_CHESTPLATE));
                            player.getInventory().offerOrDrop(new ItemStack(Items.DIAMOND_LEGGINGS));
                            player.getInventory().offerOrDrop(new ItemStack(Items.DIAMOND_BOOTS));
                            player.getInventory().offerOrDrop(new ItemStack(Items.DIAMOND_SWORD));
                            player.getInventory().offerOrDrop(new ItemStack(GrimbralItems.BROTE_GRIMBRAL, 4));
                            player.getInventory().offerOrDrop(new ItemStack(GrimbralItems.BROTE_PODRIDO, 4));
                            player.getInventory().offerOrDrop(new ItemStack(GrimbralItems.CUBETA_ACIDO));
                            player.getInventory().offerOrDrop(new ItemStack(GrimbralItems.VENDAJE, 8));
                            player.getInventory().offerOrDrop(new ItemStack(GrimbralItems.MANZANA_SANGRIENTA, 8));
                            ctx.getSource().sendFeedback(() -> Text.literal("Kit de prueba de Grimbral entregado."), false);
                            return 1;
                        }))
                        .then(CommandManager.literal("efectos").executes(ctx -> {
                            ServerPlayerEntity player = ctx.getSource().getPlayerOrThrow();
                            player.removeStatusEffect(GrimbralStatusEffects.SANGRADO);
                            player.removeStatusEffect(GrimbralStatusEffects.ACIDO);
                            player.removeStatusEffect(GrimbralStatusEffects.RADIACION);
                            ctx.getSource().sendFeedback(() -> Text.literal("Efectos negativos de Grimbral limpiados."), false);
                            return 1;
                        }))
                )
        );
    }
}

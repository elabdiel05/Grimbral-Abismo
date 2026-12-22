package com.fovistudios.grimbralabismo.command;

import com.fovistudios.grimbralabismo.world.GrimbralWorldGen;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.world.World;

public class GrimbralCommands {
    public static void init() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(CommandManager.literal("grimbralabismo")
                    .requires(source -> source.hasPermissionLevel(2))
                    .then(CommandManager.literal("info").executes(ctx -> {
                        ctx.getSource().sendFeedback(() -> Text.literal(
                                "Grimbral Abismo | Centro: (" + GrimbralWorldGen.centerX + ", " + GrimbralWorldGen.centerZ + ")"
                                        + " Radio: " + GrimbralWorldGen.radius
                                        + " | Altar Corazon: (" + GrimbralWorldGen.getAltarX() + ", -195, " + GrimbralWorldGen.getAltarZ() + ")"
                                        + " | Lab Hundido: (" + GrimbralWorldGen.getLabX() + ", -195, " + GrimbralWorldGen.getLabZ() + ")"
                        ), false);
                        return 1;
                    }))
                    .then(CommandManager.literal("centro")
                            .then(CommandManager.argument("x", IntegerArgumentType.integer())
                                    .then(CommandManager.argument("z", IntegerArgumentType.integer())
                                            .then(CommandManager.argument("radio", IntegerArgumentType.integer(128, 2500))
                                                    .executes(ctx -> {
                                                        int x = IntegerArgumentType.getInteger(ctx, "x");
                                                        int z = IntegerArgumentType.getInteger(ctx, "z");
                                                        int r = IntegerArgumentType.getInteger(ctx, "radio");
                                                        GrimbralWorldGen.updateConfig(ctx.getSource().getServer(), x, z, r);
                                                        ctx.getSource().sendFeedback(() -> Text.literal(
                                                                "Centro movido a (" + x + ", " + z + ") con radio " + r + ". Explora esa zona para generar el abismo."
                                                        ), true);
                                                        return 1;
                                                    })))))
                    .then(CommandManager.literal("abrir_hueco").executes(ctx -> {
                        ServerWorld overworld = ctx.getSource().getServer().getWorld(World.OVERWORLD);
                        if (overworld != null) {
                            GrimbralWorldGen.carveEntryHole(overworld);
                            ctx.getSource().sendFeedback(() -> Text.literal(
                                    "Hueco en bedrock abierto en (" + GrimbralWorldGen.centerX + ", -64, " + GrimbralWorldGen.centerZ + ")."
                            ), true);
                        }
                        return 1;
                    }))
                    .then(CommandManager.literal("tp").executes(ctx -> {
                        ServerPlayerEntity player = ctx.getSource().getPlayer();
                        ServerWorld overworld = ctx.getSource().getServer().getWorld(World.OVERWORLD);
                        if (player != null && overworld != null) {
                            player.teleport(overworld, GrimbralWorldGen.centerX + 0.5, -185.0, GrimbralWorldGen.centerZ + 0.5, player.getYaw(), player.getPitch());
                            ctx.getSource().sendFeedback(() -> Text.literal("Teletransportado al centro del Abismo Grimbral."), false);
                        }
                        return 1;
                    }))
            );
        });
    }
}
package com.fovistudios.grimbralabismo;

import com.fovistudios.grimbralabismo.block.GrimbralBlocks;
import com.fovistudios.grimbralabismo.command.GrimbralCommands;
import com.fovistudios.grimbralabismo.effect.GrimbralStatusEffects;
import com.fovistudios.grimbralabismo.event.GrimbralAcidoEvents;
import com.fovistudios.grimbralabismo.fluid.GrimbralFluids;
import com.fovistudios.grimbralabismo.item.CorazonAbismoItem;
import com.fovistudios.grimbralabismo.item.GrimbralArmorMaterials;
import com.fovistudios.grimbralabismo.item.GrimbralItems;
import com.fovistudios.grimbralabismo.network.YunqueDilitioRenamePayload;
import com.fovistudios.grimbralabismo.screen.GrimbralScreenHandlers;
import com.fovistudios.grimbralabismo.screen.YunqueDilitioScreenHandler;
import com.fovistudios.grimbralabismo.world.GrimbralWorldGen;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GrimbralAbismoMod implements ModInitializer {
    public static final String MOD_ID = "grimbralabismo";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final ItemGroup GRIMBRAL_GROUP = Registry.register(
            Registries.ITEM_GROUP,
            Identifier.of(MOD_ID, "grimbral_tab"),
            FabricItemGroup.builder()
                    .displayName(Text.literal("Grimbral: El Abismo"))
                    .icon(() -> new ItemStack(GrimbralItems.FRAGMENTO_CORAZON))
                    .entries((displayContext, entries) -> {
                        for (Block block : GrimbralBlocks.ALL_BLOCKS) {
                            entries.add(block);
                        }
                        for (Item item : GrimbralItems.ALL_ITEMS) {
                            entries.add(item);
                        }
                    })
                    .build()
    );

    @Override
    public void onInitialize() {
        GrimbralArmorMaterials.init();
        GrimbralStatusEffects.init();
        GrimbralFluids.init();
        GrimbralItems.init();
        GrimbralBlocks.init();
        GrimbralScreenHandlers.init();
        GrimbralAcidoEvents.init();
        GrimbralWorldGen.init();
        GrimbralCommands.init();

        PayloadTypeRegistry.playC2S().register(YunqueDilitioRenamePayload.ID, YunqueDilitioRenamePayload.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(YunqueDilitioRenamePayload.ID, (payload, context) ->
                context.server().execute(() -> {
                    if (context.player().currentScreenHandler instanceof YunqueDilitioScreenHandler handler) {
                        handler.setItemName(payload.name());
                    }
                })
        );

        // Mantener inventario con Ligamento de Alma y persistir Corazón del Abismo al morir
        ServerPlayerEvents.COPY_FROM.register((oldPlayer, newPlayer, alive) -> {
            if (!alive && oldPlayer.hasStatusEffect(GrimbralStatusEffects.LIGAMENTO_ALMA)) {
                newPlayer.getInventory().clone(oldPlayer.getInventory());
                newPlayer.experienceLevel = oldPlayer.experienceLevel;
                newPlayer.totalExperience = oldPlayer.totalExperience;
                newPlayer.experienceProgress = oldPlayer.experienceProgress;
                newPlayer.setScore(oldPlayer.getScore());
            }
            if (oldPlayer.getCommandTags().contains(CorazonAbismoItem.CORAZON_TAG)) {
                newPlayer.addCommandTag(CorazonAbismoItem.CORAZON_TAG);
            }
        });

        ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, alive) -> {
            if (newPlayer.getCommandTags().contains(CorazonAbismoItem.CORAZON_TAG)) {
                CorazonAbismoItem.applyPermanentBuffs(newPlayer, true);
            }
        });

        LOGGER.info("Grimbral: El Abismo cargado correctamente (MC 1.21.1, min_y=-256).");
    }
}
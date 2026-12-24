package com.fovistudios.grimbralabismo;

import com.fovistudios.grimbralabismo.block.GrimbralBlocks;
import com.fovistudios.grimbralabismo.command.GrimbralCommands;
import com.fovistudios.grimbralabismo.effect.GrimbralStatusEffects;
import com.fovistudios.grimbralabismo.event.GrimbralAcidoEvents;
import com.fovistudios.grimbralabismo.fluid.GrimbralFluids;
import com.fovistudios.grimbralabismo.item.GrimbralItems;
import com.fovistudios.grimbralabismo.network.YunqueDilitioRenamePayload;
import com.fovistudios.grimbralabismo.screen.GrimbralScreenHandlers;
import com.fovistudios.grimbralabismo.world.GrimbralWorldGen;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GrimbralAbismoMod implements ModInitializer {
    public static final String MOD_ID = "grimbralabismo";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        GrimbralStatusEffects.register();
        GrimbralFluids.register();
        GrimbralBlocks.register();
        GrimbralItems.register();
        GrimbralScreenHandlers.register();
        YunqueDilitioRenamePayload.register();
        GrimbralItems.registerItemGroup();
        GrimbralWorldGen.register();
        GrimbralAcidoEvents.register();
        GrimbralCommands.register();
        LOGGER.info("Grimbral: El Abismo cargado correctamente (FoviStudios).");
    }
}

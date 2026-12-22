package com.fovistudios.grimbralabismo;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GrimbralAbismoMod implements ModInitializer {
    public static final String MOD_ID = "grimbralabismo";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Grimbral: El Abismo cargado correctamente (MC 1.21.1, min_y=-256).");
    }
}
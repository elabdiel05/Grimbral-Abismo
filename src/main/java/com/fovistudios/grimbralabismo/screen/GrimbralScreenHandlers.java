package com.fovistudios.grimbralabismo.screen;

import com.fovistudios.grimbralabismo.GrimbralAbismoMod;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;

public final class GrimbralScreenHandlers {
    public static final ScreenHandlerType<YunqueDilitioScreenHandler> YUNQUE_DILITIO = Registry.register(
            Registries.SCREEN_HANDLER,
            Identifier.of(GrimbralAbismoMod.MOD_ID, "yunque_dilitio"),
            new ScreenHandlerType<>(YunqueDilitioScreenHandler::new, FeatureFlags.VANILLA_FEATURES)
    );

    public static void register() {
    }
}

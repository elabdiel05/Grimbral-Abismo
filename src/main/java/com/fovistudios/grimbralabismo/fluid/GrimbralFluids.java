package com.fovistudios.grimbralabismo.fluid;

import com.fovistudios.grimbralabismo.GrimbralAbismoMod;
import net.minecraft.fluid.FlowableFluid;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class GrimbralFluids {
    public static final FlowableFluid STILL_ACIDO = Registry.register(
            Registries.FLUID,
            Identifier.of(GrimbralAbismoMod.MOD_ID, "acido"),
            new AcidoFluid.Still()
    );

    public static final FlowableFluid FLOWING_ACIDO = Registry.register(
            Registries.FLUID,
            Identifier.of(GrimbralAbismoMod.MOD_ID, "acido_flowing"),
            new AcidoFluid.Flowing()
    );

    public static void register() {
    }
}

package com.fovistudios.grimbralabismo.fluid;

import com.fovistudios.grimbralabismo.GrimbralAbismoMod;
import net.minecraft.fluid.FlowableFluid;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class GrimbralFluids {
    public static FlowableFluid STILL_ACIDO;
    public static FlowableFluid FLOWING_ACIDO;

    public static void init() {
        STILL_ACIDO = Registry.register(
                Registries.FLUID,
                Identifier.of(GrimbralAbismoMod.MOD_ID, "acido"),
                new AcidoFluid.Still()
        );
        FLOWING_ACIDO = Registry.register(
                Registries.FLUID,
                Identifier.of(GrimbralAbismoMod.MOD_ID, "acido_flowing"),
                new AcidoFluid.Flowing()
        );
    }
}
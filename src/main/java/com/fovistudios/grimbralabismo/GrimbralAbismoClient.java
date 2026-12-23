package com.fovistudios.grimbralabismo;

import com.fovistudios.grimbralabismo.block.GrimbralBlocks;
import com.fovistudios.grimbralabismo.client.screen.YunqueDilitioScreen;
import com.fovistudios.grimbralabismo.fluid.GrimbralFluids;
import com.fovistudios.grimbralabismo.screen.GrimbralScreenHandlers;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandlerRegistry;
import net.fabricmc.fabric.api.client.render.fluid.v1.SimpleFluidRenderHandler;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.Identifier;

public class GrimbralAbismoClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockRenderLayerMap.INSTANCE.putBlock(GrimbralBlocks.HOJAS_SANGUINEAS, RenderLayer.getCutoutMipped());
        BlockRenderLayerMap.INSTANCE.putBlock(GrimbralBlocks.HOJAS_CENIZA, RenderLayer.getCutoutMipped());
        BlockRenderLayerMap.INSTANCE.putBlock(GrimbralBlocks.BROTE_GRIMBRAL, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(GrimbralBlocks.BROTE_PODRIDO, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(GrimbralBlocks.CRISTAL_DILITIO, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(GrimbralBlocks.ALTAR_CORAZON, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(GrimbralBlocks.CULTIVO_MANZANA_SANGRIENTA, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(GrimbralBlocks.CULTIVO_ARANDANO_OSCURO, RenderLayer.getCutout());

        FluidRenderHandlerRegistry.INSTANCE.register(
                GrimbralFluids.STILL_ACIDO,
                GrimbralFluids.FLOWING_ACIDO,
                new SimpleFluidRenderHandler(
                        Identifier.of("minecraft", "block/water_still"),
                        Identifier.of("minecraft", "block/water_flow"),
                        0x39FF14
                )
        );
        BlockRenderLayerMap.INSTANCE.putFluids(
                RenderLayer.getTranslucent(),
                GrimbralFluids.STILL_ACIDO,
                GrimbralFluids.FLOWING_ACIDO
        );

        HandledScreens.register(GrimbralScreenHandlers.YUNQUE_DILITIO, YunqueDilitioScreen::new);
    }
}
package com.fovistudios.grimbralabismo;

import com.fovistudios.grimbralabismo.block.GrimbralBlocks;
import com.fovistudios.grimbralabismo.client.model.SangreCoaguladaArmorRenderer;
import com.fovistudios.grimbralabismo.client.screen.YunqueDilitioScreen;
import com.fovistudios.grimbralabismo.fluid.GrimbralFluids;
import com.fovistudios.grimbralabismo.item.GrimbralItems;
import com.fovistudios.grimbralabismo.screen.GrimbralScreenHandlers;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandlerRegistry;
import net.fabricmc.fabric.api.client.render.fluid.v1.SimpleFluidRenderHandler;
import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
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
        BlockRenderLayerMap.INSTANCE.putBlock(GrimbralBlocks.RAICES_SANGUINEAS, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(GrimbralBlocks.CULTIVO_MANZANA_SANGRIENTA, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(GrimbralBlocks.CULTIVO_ARANDANO_OSCURO, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(GrimbralBlocks.YUNQUE_DILITIO, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(GrimbralBlocks.YUNQUE_DILITIO_AGRIETADO, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(GrimbralBlocks.YUNQUE_DILITIO_MUY_AGRIETADO, RenderLayer.getCutout());

        BlockRenderLayerMap.INSTANCE.putFluids(
                RenderLayer.getTranslucent(),
                GrimbralFluids.STILL_ACIDO,
                GrimbralFluids.FLOWING_ACIDO
        );

        FluidRenderHandlerRegistry.INSTANCE.register(
                GrimbralFluids.STILL_ACIDO,
                GrimbralFluids.FLOWING_ACIDO,
                new SimpleFluidRenderHandler(
                        Identifier.of(GrimbralAbismoMod.MOD_ID, "block/acido_still"),
                        Identifier.of(GrimbralAbismoMod.MOD_ID, "block/acido_flow"),
                        0xFFFFFF
                )
        );

        HandledScreens.register(GrimbralScreenHandlers.YUNQUE_DILITIO, YunqueDilitioScreen::new);

        ArmorRenderer.register(
                new SangreCoaguladaArmorRenderer(),
                GrimbralItems.CASCO_SANGRE,
                GrimbralItems.PETO_SANGRE,
                GrimbralItems.GREBAS_SANGRE,
                GrimbralItems.BOTAS_SANGRE
        );
    }
}

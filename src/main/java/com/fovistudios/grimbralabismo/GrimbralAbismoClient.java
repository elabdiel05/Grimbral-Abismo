package com.fovistudios.grimbralabismo;

import com.fovistudios.grimbralabismo.block.GrimbralBlocks;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.render.RenderLayer;

public class GrimbralAbismoClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockRenderLayerMap.INSTANCE.putBlock(GrimbralBlocks.HOJAS_SANGUINEAS, RenderLayer.getCutoutMipped());
        BlockRenderLayerMap.INSTANCE.putBlock(GrimbralBlocks.HOJAS_CENIZA, RenderLayer.getCutoutMipped());
        BlockRenderLayerMap.INSTANCE.putBlock(GrimbralBlocks.BROTE_GRIMBRAL, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(GrimbralBlocks.BROTE_PODRIDO, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(GrimbralBlocks.CRISTAL_DILITIO, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(GrimbralBlocks.ALTAR_CORAZON, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(GrimbralBlocks.FRAGMENTO_CORAZON_BLOQUE, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(GrimbralBlocks.CULTIVO_MANZANA_SANGRIENTA, RenderLayer.getCutout());
        BlockRenderLayerMap.INSTANCE.putBlock(GrimbralBlocks.CULTIVO_ARANDANO_OSCURO, RenderLayer.getCutout());
    }
}
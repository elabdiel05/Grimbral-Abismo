package com.fovistudios.grimbralabismo.client.model;

import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;

public final class SangreCoaguladaArmorModelData {
    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData root = modelData.getRoot();

        // Pechera pesada + esternón + 4 pares de costillas 3D + columna vertebral trasera
        ModelPartData body = root.addChild("body",
                ModelPartBuilder.create().uv(16, 16).cuboid(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new Dilation(0.65F)),
                ModelTransform.NONE);

        body.addChild("sternum",
                ModelPartBuilder.create().uv(20, 20).cuboid(-1.0F, 1.0F, -3.15F, 2.0F, 7.5F, 1.0F),
                ModelTransform.NONE);

        float[] ribY = {1.5F, 3.6F, 5.7F, 7.8F};
        for (int i = 0; i < ribY.length; i++) {
            float y = ribY[i];
            body.addChild("rib_front_r_" + i,
                    ModelPartBuilder.create().uv(20, 21 + i).cuboid(-4.6F, y, -3.35F, 3.6F, 1.1F, 1.1F),
                    ModelTransform.NONE);
            body.addChild("rib_front_l_" + i,
                    ModelPartBuilder.create().uv(25, 21 + i).cuboid(1.0F, y, -3.35F, 3.6F, 1.1F, 1.1F),
                    ModelTransform.NONE);
            body.addChild("rib_side_r_" + i,
                    ModelPartBuilder.create().uv(16, 21 + i).cuboid(-4.95F, y, -2.5F, 1.0F, 1.1F, 5.2F),
                    ModelTransform.NONE);
            body.addChild("rib_side_l_" + i,
                    ModelPartBuilder.create().uv(28, 21 + i).cuboid(3.95F, y, -2.5F, 1.0F, 1.1F, 5.2F),
                    ModelTransform.NONE);
        }

        for (int v = 0; v < 6; v++) {
            body.addChild("vertebra_" + v,
                    ModelPartBuilder.create().uv(35, 20 + v).cuboid(-1.1F, 0.8F + v * 1.65F, 2.35F, 2.2F, 1.15F, 1.15F),
                    ModelTransform.NONE);
        }

        root.addChild("right_arm",
                ModelPartBuilder.create().uv(40, 16).cuboid(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new Dilation(0.55F))
                        .uv(40, 16).cuboid(-4.2F, -3.0F, -2.8F, 5.6F, 3.4F, 5.6F),
                ModelTransform.pivot(-5.0F, 2.0F, 0.0F));
        root.addChild("left_arm",
                ModelPartBuilder.create().uv(40, 16).mirrored().cuboid(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new Dilation(0.55F))
                        .uv(40, 16).mirrored().cuboid(-1.4F, -3.0F, -2.8F, 5.6F, 3.4F, 5.6F),
                ModelTransform.pivot(5.0F, 2.0F, 0.0F));

        root.addChild("head",
                ModelPartBuilder.create().uv(0, 0).cuboid(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new Dilation(0.75F))
                        .uv(8, 0).cuboid(-1.0F, -9.8F, -4.6F, 2.0F, 2.4F, 9.2F)
                        .uv(0, 8).cuboid(-5.3F, -10.4F, -1.5F, 1.5F, 4.2F, 1.5F)
                        .uv(0, 8).cuboid(3.8F, -10.4F, -1.5F, 1.5F, 4.2F, 1.5F),
                ModelTransform.NONE);

        root.addChild("hat", ModelPartBuilder.create(), ModelTransform.NONE);
        root.addChild("right_leg",
                ModelPartBuilder.create().uv(0, 16).cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new Dilation(0.5F))
                        .uv(0, 22).cuboid(-1.6F, 4.4F, -2.9F, 3.2F, 2.4F, 1.1F),
                ModelTransform.pivot(-1.9F, 12.0F, 0.0F));
        root.addChild("left_leg",
                ModelPartBuilder.create().uv(0, 16).mirrored().cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new Dilation(0.5F))
                        .uv(0, 22).mirrored().cuboid(-1.6F, 4.4F, -2.9F, 3.2F, 2.4F, 1.1F),
                ModelTransform.pivot(1.9F, 12.0F, 0.0F));

        return TexturedModelData.of(modelData, 64, 32);
    }

    public static TexturedModelData getInnerTexturedModelData() {
        ModelData modelData = new ModelData();
        ModelPartData root = modelData.getRoot();
        root.addChild("head", ModelPartBuilder.create(), ModelTransform.NONE);
        root.addChild("hat", ModelPartBuilder.create(), ModelTransform.NONE);
        root.addChild("body",
                ModelPartBuilder.create().uv(16, 16).cuboid(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new Dilation(0.5F)),
                ModelTransform.NONE);
        root.addChild("right_arm", ModelPartBuilder.create(), ModelTransform.pivot(-5.0F, 2.0F, 0.0F));
        root.addChild("left_arm", ModelPartBuilder.create(), ModelTransform.pivot(5.0F, 2.0F, 0.0F));
        root.addChild("right_leg",
                ModelPartBuilder.create().uv(0, 16).cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new Dilation(0.45F)),
                ModelTransform.pivot(-1.9F, 12.0F, 0.0F));
        root.addChild("left_leg",
                ModelPartBuilder.create().uv(0, 16).mirrored().cuboid(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, new Dilation(0.45F)),
                ModelTransform.pivot(1.9F, 12.0F, 0.0F));
        return TexturedModelData.of(modelData, 64, 32);
    }
}

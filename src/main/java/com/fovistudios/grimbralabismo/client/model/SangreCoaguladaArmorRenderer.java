package com.fovistudios.grimbralabismo.client.model;

import com.fovistudios.grimbralabismo.GrimbralAbismoMod;
import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;

public class SangreCoaguladaArmorRenderer implements ArmorRenderer {
    private static final Identifier LAYER_1 = Identifier.of(GrimbralAbismoMod.MOD_ID, "textures/models/armor/sangre_coagulada_layer_1.png");
    private static final Identifier LAYER_1_VEINS = Identifier.of(GrimbralAbismoMod.MOD_ID, "textures/models/armor/sangre_coagulada_layer_1_veins.png");
    private static final Identifier LAYER_2 = Identifier.of(GrimbralAbismoMod.MOD_ID, "textures/models/armor/sangre_coagulada_layer_2.png");
    private static final Identifier LAYER_2_VEINS = Identifier.of(GrimbralAbismoMod.MOD_ID, "textures/models/armor/sangre_coagulada_layer_2_veins.png");

    private final BipedEntityModel<LivingEntity> outerModel;
    private final BipedEntityModel<LivingEntity> innerModel;

    public SangreCoaguladaArmorRenderer() {
        this.outerModel = new BipedEntityModel<>(SangreCoaguladaArmorModelData.getTexturedModelData().createModel());
        this.innerModel = new BipedEntityModel<>(SangreCoaguladaArmorModelData.getInnerTexturedModelData().createModel());
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider vertexConsumers, ItemStack stack,
                       LivingEntity entity, EquipmentSlot slot, int light, BipedEntityModel<LivingEntity> contextModel) {
        boolean isLegs = (slot == EquipmentSlot.LEGS);
        BipedEntityModel<LivingEntity> model = isLegs ? this.innerModel : this.outerModel;
        Identifier baseTex = isLegs ? LAYER_2 : LAYER_1;
        Identifier veinsTex = isLegs ? LAYER_2_VEINS : LAYER_1_VEINS;

        contextModel.copyBipedStateTo(model);
        model.setVisible(false);

        switch (slot) {
            case HEAD -> {
                model.head.visible = true;
                model.hat.visible = true;
            }
            case CHEST -> {
                model.body.visible = true;
                model.rightArm.visible = true;
                model.leftArm.visible = true;
            }
            case LEGS -> {
                model.body.visible = true;
                model.rightLeg.visible = true;
                model.leftLeg.visible = true;
            }
            case FEET -> {
                model.rightLeg.visible = true;
                model.leftLeg.visible = true;
            }
            default -> {
                return;
            }
        }

        ArmorRenderer.renderPart(matrices, vertexConsumers, light, stack, model, baseTex);
        model.render(matrices, vertexConsumers.getBuffer(RenderLayer.getEyes(veinsTex)),
                LightmapTextureManager.MAX_LIGHT_COORDINATE, OverlayTexture.DEFAULT_UV);
    }
}

package com.fovistudios.grimbralabismo.block;

import com.fovistudios.grimbralabismo.GrimbralAbismoMod;
import com.fovistudios.grimbralabismo.mixin.WoodTypeAccessor;
import net.fabricmc.fabric.api.object.builder.v1.block.type.BlockSetTypeBuilder;
import net.minecraft.block.BlockSetType;
import net.minecraft.block.WoodType;
import net.minecraft.util.Identifier;

public final class GrimbralWoodTypes {
    public static final BlockSetType GRIMBRAL_SET_TYPE = BlockSetTypeBuilder.copyOf(BlockSetType.OAK)
            .register(Identifier.of(GrimbralAbismoMod.MOD_ID, "grimbral"));

    public static final BlockSetType PODRIDO_SET_TYPE = BlockSetTypeBuilder.copyOf(BlockSetType.OAK)
            .register(Identifier.of(GrimbralAbismoMod.MOD_ID, "podrido"));

    // Nombres sin namespace ("grimbral", "podrido") para resolver limpio contra assets/minecraft/textures/entity/signs/
    public static final WoodType GRIMBRAL_WOOD_TYPE = WoodTypeAccessor.grimbral$register(
            new WoodType("grimbral", GRIMBRAL_SET_TYPE));

    public static final WoodType PODRIDO_WOOD_TYPE = WoodTypeAccessor.grimbral$register(
            new WoodType("podrido", PODRIDO_SET_TYPE));

    public static void register() {
    }
}

package com.fovistudios.grimbralabismo.mixin;

import net.minecraft.block.entity.BlockEntityType;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(BlockEntityType.class)
public abstract class GrimbralBlockEntityTypeMixin {
    // Desactivado temporalmente: los bloques LETRERO_* no existen en GrimbralBlocks.
    // Para recuperar el original:
    // git show 9c2b04a:src/main/java/com/fovistudios/grimbralabismo/mixin/GrimbralBlockEntityTypeMixin.java
}

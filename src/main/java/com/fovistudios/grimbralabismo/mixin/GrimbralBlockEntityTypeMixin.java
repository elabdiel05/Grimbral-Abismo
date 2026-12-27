package com.fovistudios.grimbralabismo.mixin;

import com.fovistudios.grimbralabismo.block.GrimbralBlocks;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockEntityType.class)
public abstract class GrimbralBlockEntityTypeMixin {
    @Inject(method = "supports", at = @At("HEAD"), cancellable = true)
    private void grimbral$supportsCustomSigns(BlockState state, CallbackInfoReturnable<Boolean> cir) {
        BlockEntityType<?> self = (BlockEntityType<?>) (Object) this;
        if (self == BlockEntityType.SIGN) {
            if (state.isOf(GrimbralBlocks.LETRERO_GRIMBRAL)
                    || state.isOf(GrimbralBlocks.LETRERO_PARED_GRIMBRAL)
                    || state.isOf(GrimbralBlocks.LETRERO_PODRIDO)
                    || state.isOf(GrimbralBlocks.LETRERO_PARED_PODRIDO)) {
                cir.setReturnValue(true);
            }
        } else if (self == BlockEntityType.HANGING_SIGN) {
            if (state.isOf(GrimbralBlocks.LETRERO_COLGANTE_GRIMBRAL)
                    || state.isOf(GrimbralBlocks.LETRERO_COLGANTE_PARED_GRIMBRAL)
                    || state.isOf(GrimbralBlocks.LETRERO_COLGANTE_PODRIDO)
                    || state.isOf(GrimbralBlocks.LETRERO_COLGANTE_PARED_PODRIDO)) {
                cir.setReturnValue(true);
            }
        }
    }
}

package com.fovistudios.grimbralabismo.mixin;

import com.fovistudios.grimbralabismo.effect.GrimbralStatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntity.class)
public abstract class GrimbralPlayerMixin {
    @Inject(method = "dropInventory", at = @At("HEAD"), cancellable = true)
    private void grimbral$keepInventoryOnSoulBind(CallbackInfo ci) {
        PlayerEntity self = (PlayerEntity) (Object) this;
        if (self.hasStatusEffect(GrimbralStatusEffects.LIGAMENTO_ALMA)) {
            ci.cancel();
        }
    }
}

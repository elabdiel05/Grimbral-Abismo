package com.fovistudios.grimbralabismo.mixin;

import com.fovistudios.grimbralabismo.effect.GrimbralStatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.GameRules;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntity.class)
public abstract class GrimbralPlayerMixin {
    @Inject(method = "dropInventory", at = @At("HEAD"), cancellable = true)
    private void grimbral$keepInventoryWithLigamento(CallbackInfo ci) {
        PlayerEntity self = (PlayerEntity) (Object) this;
        if (!self.getWorld().getGameRules().getBoolean(GameRules.KEEP_INVENTORY)
                && self.hasStatusEffect(GrimbralStatusEffects.LIGAMENTO_ALMA)) {
            ci.cancel();
        }
    }
}
package com.fovistudios.grimbralabismo.screen;

import com.fovistudios.grimbralabismo.block.GrimbralBlocks;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.AnvilScreenHandler;
import net.minecraft.screen.ScreenHandlerContext;

public class YunqueDilitioScreenHandler extends AnvilScreenHandler {
    public YunqueDilitioScreenHandler(int syncId, PlayerInventory inventory, ScreenHandlerContext context) {
        super(syncId, inventory, context);
    }

    @Override
    protected boolean canUse(BlockState state) {
        return state.isOf(GrimbralBlocks.YUNQUE_DILITIO);
    }

    @Override
    public void updateResult() {
        super.updateResult();
        int originalCost = this.getLevelCost();
        if (originalCost > 0) {
            int discounted = Math.max(1, (int) Math.ceil(originalCost * 0.30));
            this.levelCost.set(discounted);
        }
    }
}
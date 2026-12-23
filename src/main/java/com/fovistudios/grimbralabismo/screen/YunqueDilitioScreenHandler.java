package com.fovistudios.grimbralabismo.screen;

import com.fovistudios.grimbralabismo.block.GrimbralBlocks;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.AnvilScreenHandler;
import net.minecraft.screen.Property;
import net.minecraft.screen.ScreenHandlerContext;

import java.lang.reflect.Field;

public class YunqueDilitioScreenHandler extends AnvilScreenHandler {
    private static Field LEVEL_COST_FIELD;

    static {
        try {
            LEVEL_COST_FIELD = AnvilScreenHandler.class.getDeclaredField("levelCost");
            LEVEL_COST_FIELD.setAccessible(true);
        } catch (NoSuchFieldException ignored) {
        }
    }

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
        if (originalCost > 0 && LEVEL_COST_FIELD != null) {
            int discounted = Math.max(1, (int) Math.ceil(originalCost * 0.30));
            try {
                Property prop = (Property) LEVEL_COST_FIELD.get(this);
                prop.set(discounted);
            } catch (IllegalAccessException ignored) {
            }
        }
    }
}
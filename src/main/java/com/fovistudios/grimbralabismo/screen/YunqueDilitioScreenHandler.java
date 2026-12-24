package com.fovistudios.grimbralabismo.screen;

import com.fovistudios.grimbralabismo.block.GrimbralBlocks;
import com.fovistudios.grimbralabismo.item.GrimbralItems;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.CraftingResultInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerContext;
import net.minecraft.screen.slot.Slot;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;

public class YunqueDilitioScreenHandler extends ScreenHandler {
    private final ScreenHandlerContext context;
    private String newItemName = "";

    private final SimpleInventory input = new SimpleInventory(3) {
        @Override
        public void markDirty() {
            super.markDirty();
            YunqueDilitioScreenHandler.this.onContentChanged(this);
        }
    };

    private final CraftingResultInventory output = new CraftingResultInventory();

    public YunqueDilitioScreenHandler(int syncId, PlayerInventory playerInventory) {
        this(syncId, playerInventory, ScreenHandlerContext.EMPTY);
    }

    public YunqueDilitioScreenHandler(int syncId, PlayerInventory playerInventory, ScreenHandlerContext context) {
        super(GrimbralScreenHandlers.YUNQUE_DILITIO, syncId);
        this.context = context;

        // Slot 0: Base (Armadura/Herramienta de Diamante o ítem para renombrar)
        this.addSlot(new Slot(this.input, 0, 26, 48));

        // Slot 1: Lingote (Sangre Coagulada o Dilitio)
        this.addSlot(new Slot(this.input, 1, 62, 48) {
            @Override
            public boolean canInsert(ItemStack stack) {
                return stack.isOf(GrimbralItems.LINGOTE_COAGULADO) || stack.isOf(GrimbralItems.LINGOTE_DILITIO);
            }
        });

        // Slot 2: Plantilla (Plantilla de Sangre Coagulada o Plantilla de Dilitio)
        this.addSlot(new Slot(this.input, 2, 98, 48) {
            @Override
            public boolean canInsert(ItemStack stack) {
                return stack.isOf(GrimbralItems.PLANTILLA_SANGRE_COAGULADA) || stack.isOf(GrimbralItems.PLANTILLA_DILITIO);
            }
        });

        // Slot 3: Output
        this.addSlot(new Slot(this.output, 0, 144, 48) {
            @Override
            public boolean canInsert(ItemStack stack) {
                return false;
            }

            @Override
            public void onTakeItem(PlayerEntity player, ItemStack stack) {
                if (YunqueDilitioScreenHandler.this.isUpgradeRecipe()) {
                    YunqueDilitioScreenHandler.this.decrementSlot(0);
                    YunqueDilitioScreenHandler.this.decrementSlot(1);
                    YunqueDilitioScreenHandler.this.decrementSlot(2);
                } else {
                    YunqueDilitioScreenHandler.this.input.setStack(0, ItemStack.EMPTY);
                }
                YunqueDilitioScreenHandler.this.newItemName = "";
                YunqueDilitioScreenHandler.this.context.run((world, pos) ->
                        world.playSound(null, pos, SoundEvents.BLOCK_ANVIL_USE, SoundCategory.BLOCKS, 1.0f,
                                world.random.nextFloat() * 0.1f + 0.9f)
                );
                YunqueDilitioScreenHandler.this.updateResult();
                super.onTakeItem(player, stack);
            }
        });

        // Player inventory (3 rows)
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                this.addSlot(new Slot(playerInventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }
        // Hotbar
        for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(playerInventory, col, 8 + col * 18, 142));
        }
    }

    private void decrementSlot(int slotIndex) {
        ItemStack stack = this.input.getStack(slotIndex);
        if (!stack.isEmpty()) {
            stack.decrement(1);
            this.input.setStack(slotIndex, stack);
        }
    }

    public void setNewItemName(String name) {
        this.newItemName = (name == null) ? "" : name.trim();
        this.updateResult();
    }

    @Override
    public void onContentChanged(Inventory inventory) {
        super.onContentChanged(inventory);
        if (inventory == this.input) {
            this.updateResult();
        }
    }

    private Item getUpgradeOutput(Item base, Item material, Item template) {
        // Receta oficial: Armadura de Diamante + Lingote de Sangre Coagulada + Plantilla de Sangre Coagulada
        if (material == GrimbralItems.LINGOTE_COAGULADO && template == GrimbralItems.PLANTILLA_SANGRE_COAGULADA) {
            if (base == Items.DIAMOND_HELMET) return GrimbralItems.CASCO_SANGRE;
            if (base == Items.DIAMOND_CHESTPLATE) return GrimbralItems.PETO_SANGRE;
            if (base == Items.DIAMOND_LEGGINGS) return GrimbralItems.GREBAS_SANGRE;
            if (base == Items.DIAMOND_BOOTS) return GrimbralItems.BOTAS_SANGRE;
        }
        // Receta oficial: Herramienta/Espada de Diamante + Lingote de Dilitio + Plantilla de Dilitio
        if (material == GrimbralItems.LINGOTE_DILITIO && template == GrimbralItems.PLANTILLA_DILITIO) {
            if (base == Items.DIAMOND_SWORD) return GrimbralItems.ESPADA_DILITIO;
            if (base == Items.DIAMOND_PICKAXE) return GrimbralItems.PICO_DILITIO;
            if (base == Items.DIAMOND_AXE) return GrimbralItems.HACHA_DILITIO;
            if (base == Items.DIAMOND_SHOVEL) return GrimbralItems.PALA_DILITIO;
            if (base == Items.DIAMOND_HOE) return GrimbralItems.AZADA_DILITIO;
        }
        return null;
    }

    private boolean isUpgradeRecipe() {
        ItemStack base = this.input.getStack(0);
        ItemStack mat = this.input.getStack(1);
        ItemStack tpl = this.input.getStack(2);
        return !base.isEmpty() && !mat.isEmpty() && !tpl.isEmpty()
                && getUpgradeOutput(base.getItem(), mat.getItem(), tpl.getItem()) != null;
    }

    private void updateResult() {
        ItemStack base = this.input.getStack(0);
        ItemStack mat = this.input.getStack(1);
        ItemStack tpl = this.input.getStack(2);

        if (base.isEmpty()) {
            this.output.setStack(0, ItemStack.EMPTY);
            this.sendContentUpdates();
            return;
        }

        Item upgraded = (!mat.isEmpty() && !tpl.isEmpty())
                ? getUpgradeOutput(base.getItem(), mat.getItem(), tpl.getItem())
                : null;

        if (upgraded != null) {
            ItemStack result = base.copyComponentsToNewStack(upgraded, 1);
            if (!this.newItemName.isEmpty()) {
                result.set(DataComponentTypes.CUSTOM_NAME, Text.literal(this.newItemName));
            }
            this.output.setStack(0, result);
        } else if (mat.isEmpty() && tpl.isEmpty() && !this.newItemName.isEmpty()) {
            ItemStack renamed = base.copy();
            String current = base.getName().getString();
            if (!this.newItemName.equals(current)) {
                renamed.set(DataComponentTypes.CUSTOM_NAME, Text.literal(this.newItemName));
                this.output.setStack(0, renamed);
            } else {
                this.output.setStack(0, ItemStack.EMPTY);
            }
        } else {
            this.output.setStack(0, ItemStack.EMPTY);
        }
        this.sendContentUpdates();
    }

    @Override
    public boolean canUse(PlayerEntity player) {
        return canUse(this.context, player, GrimbralBlocks.YUNQUE_DILITIO);
    }

    @Override
    public void onClosed(PlayerEntity player) {
        super.onClosed(player);
        this.context.run((world, pos) -> this.dropInventory(player, this.input));
    }

    @Override
    public ItemStack quickMove(PlayerEntity player, int slotIndex) {
        ItemStack newStack = ItemStack.EMPTY;
        Slot slot = this.slots.get(slotIndex);
        if (slot != null && slot.hasStack()) {
            ItemStack original = slot.getStack();
            newStack = original.copy();
            if (slotIndex == 3) {
                if (!this.insertItem(original, 4, 40, true)) {
                    return ItemStack.EMPTY;
                }
                slot.onQuickTransfer(original, newStack);
            } else if (slotIndex < 3) {
                if (!this.insertItem(original, 4, 40, true)) {
                    return ItemStack.EMPTY;
                }
            } else {
                if (original.isOf(GrimbralItems.LINGOTE_COAGULADO) || original.isOf(GrimbralItems.LINGOTE_DILITIO)) {
                    if (!this.insertItem(original, 1, 2, false)) return ItemStack.EMPTY;
                } else if (original.isOf(GrimbralItems.PLANTILLA_SANGRE_COAGULADA) || original.isOf(GrimbralItems.PLANTILLA_DILITIO)) {
                    if (!this.insertItem(original, 2, 3, false)) return ItemStack.EMPTY;
                } else {
                    if (!this.insertItem(original, 0, 1, false)) return ItemStack.EMPTY;
                }
            }
            if (original.isEmpty()) {
                slot.setStack(ItemStack.EMPTY);
            } else {
                slot.markDirty();
            }
            if (original.getCount() == newStack.getCount()) {
                return ItemStack.EMPTY;
            }
            slot.onTakeItem(player, original);
        }
        return newStack;
    }
}

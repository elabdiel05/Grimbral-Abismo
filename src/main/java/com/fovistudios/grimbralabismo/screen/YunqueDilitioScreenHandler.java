package com.fovistudios.grimbralabismo.screen;

import com.fovistudios.grimbralabismo.block.YunqueDilitioBlock;
import com.fovistudios.grimbralabismo.item.GrimbralItems;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.CraftingResultInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.AnvilScreenHandler;
import net.minecraft.screen.Property;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerContext;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.Text;

public class YunqueDilitioScreenHandler extends ScreenHandler {
    private static final double COST_MULTIPLIER = 0.30; // 70% de descuento
    private static final float CRACK_CHANCE = 0.12f;

    private final ScreenHandlerContext context;
    private final Property levelCost = Property.create();
    private String newItemName = "";
    private int repairItemUsage = 0;

    private final SimpleInventory input = new SimpleInventory(3) {
        @Override
        public void markDirty() {
            super.markDirty();
            YunqueDilitioScreenHandler.this.onContentChanged(this);
        }
    };
    private final CraftingResultInventory output = new CraftingResultInventory();

    public YunqueDilitioScreenHandler(int syncId, PlayerInventory inv) {
        this(syncId, inv, ScreenHandlerContext.EMPTY);
    }

    public YunqueDilitioScreenHandler(int syncId, PlayerInventory inv, ScreenHandlerContext context) {
        super(GrimbralScreenHandlers.YUNQUE_DILITIO, syncId);
        this.context = context;
        this.addProperty(this.levelCost);

        this.addSlot(new Slot(this.input, 0, 26, 48));
        this.addSlot(new Slot(this.input, 1, 62, 48));
        this.addSlot(new Slot(this.input, 2, 98, 48) {
            @Override
            public boolean canInsert(ItemStack stack) {
                return stack.isOf(GrimbralItems.PLANTILLA_SANGRE_COAGULADA)
                        || stack.isOf(GrimbralItems.PLANTILLA_DILITIO);
            }
        });

        this.addSlot(new Slot(this.output, 0, 144, 48) {
            @Override
            public boolean canInsert(ItemStack stack) {
                return false;
            }

            @Override
            public boolean canTakeItems(PlayerEntity player) {
                return this.hasStack()
                        && (player.getAbilities().creativeMode
                        || player.experienceLevel >= getLevelCost());
            }

            @Override
            public void onTakeItem(PlayerEntity player, ItemStack stack) {
                int cost = getLevelCost();
                boolean upgrade = isUpgradeRecipe();
                int usedMat = repairItemUsage;

                if (!player.getAbilities().creativeMode && cost > 0) {
                    player.addExperienceLevels(-cost);
                }

                if (upgrade) {
                    decrementSlot(0, 1);
                    decrementSlot(1, 1);
                    decrementSlot(2, 1);
                } else {
                    decrementSlot(0, 1);
                    if (usedMat > 0) {
                        decrementSlot(1, usedMat);
                    } else if (!input.getStack(1).isEmpty()) {
                        decrementSlot(1, 1);
                    }
                }

                newItemName = "";
                repairItemUsage = 0;
                levelCost.set(0);

                context.run((world, pos) -> {
                    BlockState state = world.getBlockState(pos);
                    if (!player.getAbilities().creativeMode
                            && state.getBlock() instanceof YunqueDilitioBlock
                            && player.getRandom().nextFloat() < CRACK_CHANCE) {
                        BlockState next = YunqueDilitioBlock.getNextDamagedState(state);
                        if (next == null) {
                            world.removeBlock(pos, false);
                            world.syncWorldEvent(1029, pos, 0);
                        } else {
                            world.setBlockState(pos, next, Block.NOTIFY_LISTENERS);
                            world.syncWorldEvent(1030, pos, 0);
                        }
                    } else {
                        world.syncWorldEvent(1030, pos, 0);
                    }
                });

                updateResult();
                super.onTakeItem(player, stack);
            }
        });

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                this.addSlot(new Slot(inv, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }
        for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(inv, col, 8 + col * 18, 142));
        }
    }

    public int getLevelCost() {
        return this.levelCost.get();
    }

    private int applyDiscount(int rawCost) {
        return Math.max(1, (int) Math.ceil(rawCost * COST_MULTIPLIER));
    }

    private void decrementSlot(int idx, int amount) {
        ItemStack s = this.input.getStack(idx);
        if (!s.isEmpty()) {
            s.decrement(amount);
            this.input.setStack(idx, s);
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

    private Item getUpgradeOutput(Item base, Item mat, Item tpl) {
        if (mat == GrimbralItems.LINGOTE_COAGULADO && tpl == GrimbralItems.PLANTILLA_SANGRE_COAGULADA) {
            if (base == Items.DIAMOND_HELMET) return GrimbralItems.CASCO_SANGRE;
            if (base == Items.DIAMOND_CHESTPLATE) return GrimbralItems.PETO_SANGRE;
            if (base == Items.DIAMOND_LEGGINGS) return GrimbralItems.GREBAS_SANGRE;
            if (base == Items.DIAMOND_BOOTS) return GrimbralItems.BOTAS_SANGRE;
        }
        if (mat == GrimbralItems.LINGOTE_DILITIO && tpl == GrimbralItems.PLANTILLA_DILITIO) {
            if (base == Items.DIAMOND_SWORD) return GrimbralItems.ESPADA_DILITIO;
            if (base == Items.DIAMOND_PICKAXE) return GrimbralItems.PICO_DILITIO;
            if (base == Items.DIAMOND_AXE) return GrimbralItems.HACHA_DILITIO;
            if (base == Items.DIAMOND_SHOVEL) return GrimbralItems.PALA_DILITIO;
            if (base == Items.DIAMOND_HOE) return GrimbralItems.AZADA_DILITIO;
        }
        return null;
    }

    private boolean isUpgradeRecipe() {
        ItemStack b = input.getStack(0), m = input.getStack(1), t = input.getStack(2);
        return !b.isEmpty() && !m.isEmpty() && !t.isEmpty()
                && getUpgradeOutput(b.getItem(), m.getItem(), t.getItem()) != null;
    }

    private void updateResult() {
        this.repairItemUsage = 0;
        this.levelCost.set(0);
        ItemStack base = input.getStack(0);
        ItemStack second = input.getStack(1);
        ItemStack tpl = input.getStack(2);

        if (base.isEmpty()) {
            this.output.setStack(0, ItemStack.EMPTY);
            sendContentUpdates();
            return;
        }

        Item upgraded = (!second.isEmpty() && !tpl.isEmpty())
                ? getUpgradeOutput(base.getItem(), second.getItem(), tpl.getItem())
                : null;
        if (upgraded != null) {
            ItemStack result = base.copyComponentsToNewStack(upgraded, 1);
            if (!newItemName.isEmpty()) {
                result.set(DataComponentTypes.CUSTOM_NAME, Text.literal(newItemName));
            }
            this.output.setStack(0, result);
            this.levelCost.set(1);
            sendContentUpdates();
            return;
        }

        boolean renamed = !newItemName.isEmpty() && !newItemName.equals(base.getName().getString());
        if (second.isEmpty() && tpl.isEmpty()) {
            if (renamed) {
                ItemStack res = base.copy();
                res.set(DataComponentTypes.CUSTOM_NAME, Text.literal(newItemName));
                this.output.setStack(0, res);
                this.levelCost.set(1);
            } else {
                this.output.setStack(0, ItemStack.EMPTY);
            }
            sendContentUpdates();
            return;
        }

        if (!tpl.isEmpty()) {
            this.output.setStack(0, ItemStack.EMPTY);
            sendContentUpdates();
            return;
        }

        ItemStack result = base.copy();
        int rawCost = base.getOrDefault(DataComponentTypes.REPAIR_COST, 0)
                + second.getOrDefault(DataComponentTypes.REPAIR_COST, 0);
        int workCost = 0;
        boolean changed = false;

        if (result.isDamageable() && result.getItem().canRepair(base, second) && result.getDamage() > 0) {
            int step = Math.max(1, result.getMaxDamage() / 4);
            int used = 0;
            while (result.getDamage() > 0 && used < second.getCount()) {
                result.setDamage(Math.max(0, result.getDamage() - step));
                used++;
                workCost++;
            }
            if (used > 0) {
                this.repairItemUsage = used;
                changed = true;
            }
        } else {
            boolean isBook = second.isOf(Items.ENCHANTED_BOOK);
            boolean sameItem = result.isOf(second.getItem());
            if (!isBook && !sameItem) {
                this.output.setStack(0, ItemStack.EMPTY);
                sendContentUpdates();
                return;
            }

            if (sameItem && result.isDamageable()) {
                int max = result.getMaxDamage();
                int merged = (max - base.getDamage()) + (max - second.getDamage()) + (max * 12 / 100);
                int newDamage = Math.max(0, max - merged);
                if (newDamage < result.getDamage()) {
                    result.setDamage(newDamage);
                    workCost += 2;
                    changed = true;
                }
            }

            boolean baseIsBook = result.isOf(Items.ENCHANTED_BOOK);
            var targetComp = baseIsBook ? DataComponentTypes.STORED_ENCHANTMENTS : DataComponentTypes.ENCHANTMENTS;
            var srcComp = isBook ? DataComponentTypes.STORED_ENCHANTMENTS : DataComponentTypes.ENCHANTMENTS;

            ItemEnchantmentsComponent targetEnchants = result.getOrDefault(targetComp, ItemEnchantmentsComponent.DEFAULT);
            ItemEnchantmentsComponent srcEnchants = second.getOrDefault(srcComp, ItemEnchantmentsComponent.DEFAULT);
            ItemEnchantmentsComponent.Builder builder = new ItemEnchantmentsComponent.Builder(targetEnchants);

            boolean anyAdded = false;
            for (Object2IntMap.Entry<RegistryEntry<Enchantment>> entry : srcEnchants.getEnchantmentEntries()) {
                RegistryEntry<Enchantment> enchEntry = entry.getKey();
                Enchantment ench = enchEntry.value();
                if (!baseIsBook && !ench.isAcceptableItem(result)) continue;

                boolean compatible = true;
                for (RegistryEntry<Enchantment> existing : builder.getEnchantments()) {
                    if (!existing.equals(enchEntry) && !Enchantment.canBeCombined(existing, enchEntry)) {
                        compatible = false;
                        break;
                    }
                }
                if (!compatible) {
                    workCost += 1;
                    continue;
                }

                int cur = builder.getLevel(enchEntry);
                int add = entry.getIntValue();
                int next = (cur == add) ? Math.min(ench.getMaxLevel(), cur + 1) : Math.max(cur, add);
                if (next != cur) {
                    builder.set(enchEntry, next);
                    int anvilCost = Math.max(1, isBook ? ench.getAnvilCost() / 2 : ench.getAnvilCost());
                    workCost += anvilCost * next;
                    anyAdded = true;
                }
            }
            if (anyAdded) {
                result.set(targetComp, builder.build());
                changed = true;
            }
        }

        if (renamed) {
            result.set(DataComponentTypes.CUSTOM_NAME, Text.literal(newItemName));
            workCost += 1;
            changed = true;
        }

        if (!changed) {
            this.output.setStack(0, ItemStack.EMPTY);
            sendContentUpdates();
            return;
        }

        int prior = Math.max(base.getOrDefault(DataComponentTypes.REPAIR_COST, 0),
                second.getOrDefault(DataComponentTypes.REPAIR_COST, 0));
        result.set(DataComponentTypes.REPAIR_COST, AnvilScreenHandler.getNextCost(prior));

        this.output.setStack(0, result);
        this.levelCost.set(applyDiscount(rawCost + workCost));
        sendContentUpdates();
    }

    @Override
    public boolean canUse(PlayerEntity player) {
        return this.context.get((world, pos) ->
                world.getBlockState(pos).getBlock() instanceof YunqueDilitioBlock
                        && player.canInteractWithBlockAt(pos, 4.0), true);
    }

    @Override
    public void onClosed(PlayerEntity player) {
        super.onClosed(player);
        this.context.run((world, pos) -> this.dropInventory(player, this.input));
    }

    @Override
    public ItemStack quickMove(PlayerEntity player, int slotIndex) {
        ItemStack copy = ItemStack.EMPTY;
        Slot slot = this.slots.get(slotIndex);
        if (slot != null && slot.hasStack()) {
            ItemStack orig = slot.getStack();
            copy = orig.copy();
            if (slotIndex == 3) {
                if (!this.insertItem(orig, 4, 40, true)) return ItemStack.EMPTY;
                slot.onQuickTransfer(orig, copy);
            } else if (slotIndex < 3) {
                if (!this.insertItem(orig, 4, 40, true)) return ItemStack.EMPTY;
            } else if (orig.isOf(GrimbralItems.PLANTILLA_SANGRE_COAGULADA) || orig.isOf(GrimbralItems.PLANTILLA_DILITIO)) {
                if (!this.insertItem(orig, 2, 3, false)) return ItemStack.EMPTY;
            } else if (!this.input.getStack(0).isEmpty() && this.input.getStack(1).isEmpty()) {
                if (!this.insertItem(orig, 1, 2, false)) return ItemStack.EMPTY;
            } else {
                if (!this.insertItem(orig, 0, 1, false)) return ItemStack.EMPTY;
            }
            if (orig.isEmpty()) slot.setStack(ItemStack.EMPTY);
            else slot.markDirty();
            if (orig.getCount() == copy.getCount()) return ItemStack.EMPTY;
            slot.onTakeItem(player, orig);
        }
        return copy;
    }
}
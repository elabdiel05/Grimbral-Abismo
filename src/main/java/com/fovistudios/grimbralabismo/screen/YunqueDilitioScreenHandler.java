package com.fovistudios.grimbralabismo.screen;

import com.fovistudios.grimbralabismo.block.GrimbralBlocks;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.CraftingResultInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.recipe.RecipeType;
import net.minecraft.recipe.SmithingRecipe;
import net.minecraft.recipe.input.SmithingRecipeInput;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.Property;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerContext;
import net.minecraft.screen.slot.Slot;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;

import java.util.Optional;

public class YunqueDilitioScreenHandler extends ScreenHandler {
    private final Inventory input = new SimpleInventory(3) {
        @Override
        public void markDirty() {
            super.markDirty();
            YunqueDilitioScreenHandler.this.onContentChanged(this);
        }
    };
    private final CraftingResultInventory output = new CraftingResultInventory();
    private final ScreenHandlerContext context;
    private final Property levelCost = Property.create();
    private final Property isSmithing = Property.create();
    private String newItemName = "";
    private int repairItemUsage = 0;

    public YunqueDilitioScreenHandler(int syncId, PlayerInventory playerInventory) {
        this(syncId, playerInventory, ScreenHandlerContext.EMPTY);
    }

    public YunqueDilitioScreenHandler(int syncId, PlayerInventory playerInventory, ScreenHandlerContext context) {
        super(GrimbralScreenHandlers.YUNQUE_DILITIO, syncId);
        this.context = context;

        // 3 slots de entrada: 0 = Plantilla/Base, 1 = Equipo/Material/Libro, 2 = Lingote (Herrería)
        this.addSlot(new Slot(this.input, 0, 27, 47));
        this.addSlot(new Slot(this.input, 1, 54, 47));
        this.addSlot(new Slot(this.input, 2, 81, 47));

        // Slot 3: resultado
        this.addSlot(new Slot(this.output, 0, 134, 47) {
            @Override
            public boolean canInsert(ItemStack stack) {
                return false;
            }

            @Override
            public boolean canTakeItems(PlayerEntity player) {
                return this.hasStack() && (
                        isSmithing.get() == 1
                                || player.getAbilities().creativeMode
                                || player.experienceLevel >= levelCost.get()
                );
            }

            @Override
            public void onTakeItem(PlayerEntity player, ItemStack stack) {
                if (isSmithing.get() == 1) {
                    input.getStack(0).decrement(1);
                    input.getStack(1).decrement(1);
                    input.getStack(2).decrement(1);
                } else {
                    if (!player.getAbilities().creativeMode && levelCost.get() > 0) {
                        player.addExperienceLevels(-levelCost.get());
                    }
                    input.setStack(0, ItemStack.EMPTY);
                    if (repairItemUsage > 0) {
                        ItemStack s1 = input.getStack(1);
                        if (!s1.isEmpty()) {
                            s1.decrement(repairItemUsage);
                            if (s1.isEmpty()) input.setStack(1, ItemStack.EMPTY);
                        }
                    } else if (!input.getStack(1).isEmpty()) {
                        input.setStack(1, ItemStack.EMPTY);
                    }
                }
                repairItemUsage = 0;
                levelCost.set(0);
                isSmithing.set(0);
                context.run((world, pos) ->
                        world.playSound(null, pos, SoundEvents.BLOCK_ANVIL_USE, SoundCategory.BLOCKS, 1.0f, 1.0f));
                updateResult();
            }
        });

        // Inventario del jugador
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                this.addSlot(new Slot(playerInventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }
        // Hotbar
        for (int col = 0; col < 9; col++) {
            this.addSlot(new Slot(playerInventory, col, 8 + col * 18, 142));
        }

        this.addProperty(this.levelCost);
        this.addProperty(this.isSmithing);
    }

    public int getLevelCost() {
        return this.levelCost.get();
    }

    public boolean isSmithingMode() {
        return this.isSmithing.get() == 1;
    }

    public void setItemName(String name) {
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

    private void updateResult() {
        ItemStack s0 = this.input.getStack(0);
        ItemStack s1 = this.input.getStack(1);
        ItemStack s2 = this.input.getStack(2);
        this.repairItemUsage = 0;

        if (s0.isEmpty()) {
            this.output.setStack(0, ItemStack.EMPTY);
            this.levelCost.set(0);
            this.isSmithing.set(0);
            return;
        }

        // 1) Probar receta de Herrería (3 slots)
        boolean smithingMatched = this.context.get((world, pos) -> {
            SmithingRecipeInput smithingInput = new SmithingRecipeInput(s0, s1, s2);
            Optional<RecipeEntry<SmithingRecipe>> match = world.getRecipeManager()
                    .getFirstMatch(RecipeType.SMITHING, smithingInput, world);
            if (match.isPresent()) {
                ItemStack res = match.get().value().craft(smithingInput, world.getRegistryManager());
                if (!res.isEmpty()) {
                    if (!this.newItemName.isEmpty()) {
                        res.set(DataComponentTypes.CUSTOM_NAME, Text.literal(this.newItemName));
                    }
                    this.output.setStack(0, res);
                    this.levelCost.set(0);
                    this.isSmithing.set(1);
                    return true;
                }
            }
            return false;
        }, false);

        if (smithingMatched) return;

        // 2) Si hay algo en el slot 2 y no era herrería, no combinar en modo yunque
        if (!s2.isEmpty()) {
            this.output.setStack(0, ItemStack.EMPTY);
            this.levelCost.set(0);
            this.isSmithing.set(0);
            return;
        }

        // 3) Modo Yunque con 70% de descuento en XP
        ItemStack result = s0.copy();
        int baseCost = 0;
        boolean changed = false;

        if (!s1.isEmpty()) {
            boolean sourceIsBook = s1.isOf(Items.ENCHANTED_BOOK);
            boolean targetIsBook = s0.isOf(Items.ENCHANTED_BOOK);

            if (s0.isDamageable() && s0.getItem().canRepair(s0, s1)) {
                int dmg = s0.getDamage();
                int step = Math.min(dmg, Math.max(1, s0.getMaxDamage() / 4));
                int used = 0;
                while (step > 0 && used < s1.getCount()) {
                    dmg -= step;
                    used++;
                    baseCost++;
                    step = Math.min(dmg, Math.max(1, s0.getMaxDamage() / 4));
                }
                if (used > 0) {
                    result.setDamage(dmg);
                    this.repairItemUsage = used;
                    changed = true;
                }
            } else if (sourceIsBook || (s0.isDamageable() && s0.isOf(s1.getItem()))) {
                if (!sourceIsBook && s0.isDamageable() && s0.getDamage() > 0) {
                    int remaining0 = s0.getMaxDamage() - s0.getDamage();
                    int remaining1 = s1.getMaxDamage() - s1.getDamage();
                    int bonus = remaining1 + s0.getMaxDamage() * 12 / 100;
                    int newDmg = Math.max(0, s0.getMaxDamage() - (remaining0 + bonus));
                    result.setDamage(newDmg);
                    baseCost += 2;
                    changed = true;
                }

                ItemEnchantmentsComponent targetEnchants = targetIsBook
                        ? result.getOrDefault(DataComponentTypes.STORED_ENCHANTMENTS, ItemEnchantmentsComponent.DEFAULT)
                        : EnchantmentHelper.getEnchantments(result);
                ItemEnchantmentsComponent sourceEnchants = sourceIsBook
                        ? s1.getOrDefault(DataComponentTypes.STORED_ENCHANTMENTS, ItemEnchantmentsComponent.DEFAULT)
                        : EnchantmentHelper.getEnchantments(s1);

                ItemEnchantmentsComponent.Builder builder = new ItemEnchantmentsComponent.Builder(targetEnchants);
                boolean enchantAdded = false;

                for (Object2IntMap.Entry<RegistryEntry<Enchantment>> entry : sourceEnchants.getEnchantmentEntries()) {
                    RegistryEntry<Enchantment> enchEntry = entry.getKey();
                    Enchantment ench = enchEntry.value();
                    int existingLevel = targetEnchants.getLevel(enchEntry);
                    int incomingLevel = entry.getIntValue();
                    int finalLevel = (existingLevel == incomingLevel)
                            ? Math.min(ench.getMaxLevel(), incomingLevel + 1)
                            : Math.max(existingLevel, incomingLevel);

                    if (!targetIsBook && !ench.isAcceptableItem(s0)) continue;

                    boolean compatible = true;
                    for (RegistryEntry<Enchantment> other : targetEnchants.getEnchantments()) {
                        if (!other.equals(enchEntry) && !Enchantment.canBeCombined(other, enchEntry)) {
                            compatible = false;
                            break;
                        }
                    }
                    if (!compatible) continue;

                    if (finalLevel > existingLevel) {
                        builder.set(enchEntry, finalLevel);
                        baseCost += Math.max(1, finalLevel * 2);
                        enchantAdded = true;
                    }
                }

                if (enchantAdded) {
                    if (targetIsBook) {
                        result.set(DataComponentTypes.STORED_ENCHANTMENTS, builder.build());
                    } else {
                        EnchantmentHelper.set(result, builder.build());
                    }
                    changed = true;
                }
            }
        }

        // Renombrado
        String currentName = s0.getName().getString();
        if (!this.newItemName.isEmpty() && !this.newItemName.equals(currentName)) {
            result.set(DataComponentTypes.CUSTOM_NAME, Text.literal(this.newItemName));
            baseCost += 1;
            changed = true;
        } else if (this.newItemName.isEmpty() && s0.contains(DataComponentTypes.CUSTOM_NAME) && s1.isEmpty()) {
            result.remove(DataComponentTypes.CUSTOM_NAME);
            baseCost += 1;
            changed = true;
        }

        if (!changed) {
            this.output.setStack(0, ItemStack.EMPTY);
            this.levelCost.set(0);
            this.isSmithing.set(0);
            return;
        }

        int penalty = s0.getOrDefault(DataComponentTypes.REPAIR_COST, 0);
        int rawCost = Math.max(1, baseCost + penalty);
        int discounted = Math.max(1, (int) Math.ceil(rawCost * 0.30)); // 70% de descuento real
        result.set(DataComponentTypes.REPAIR_COST, Math.min(10, penalty + 1));

        this.output.setStack(0, result);
        this.levelCost.set(discounted);
        this.isSmithing.set(0);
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
        ItemStack copy = ItemStack.EMPTY;
        Slot slot = this.slots.get(slotIndex);
        if (slot != null && slot.hasStack()) {
            ItemStack stack = slot.getStack();
            copy = stack.copy();
            if (slotIndex == 3) {
                if (!this.insertItem(stack, 4, 40, true)) return ItemStack.EMPTY;
                slot.onQuickTransfer(stack, copy);
            } else if (slotIndex < 3) {
                if (!this.insertItem(stack, 4, 40, false)) return ItemStack.EMPTY;
            } else if (!this.insertItem(stack, 0, 3, false)) {
                return ItemStack.EMPTY;
            }

            if (stack.isEmpty()) {
                slot.setStack(ItemStack.EMPTY);
            } else {
                slot.markDirty();
            }
            if (stack.getCount() == copy.getCount()) return ItemStack.EMPTY;
            slot.onTakeItem(player, stack);
        }
        return copy;
    }
}
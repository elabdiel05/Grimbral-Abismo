package com.fovistudios.grimbralabismo.item;

import com.fovistudios.grimbralabismo.GrimbralAbismoMod;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

import java.util.ArrayList;
import java.util.List;

public class GrimbralItems {
    public static final List<Item> ALL_ITEMS = new ArrayList<>();

    public static final Item FRAGMENTO_CORAZON  = register("fragmento_corazon", new Item.Settings().maxCount(1).rarity(Rarity.EPIC));
    public static final Item LINGOTE_DILITIO    = register("lingote_dilitio", new Item.Settings());
    public static final Item PEPITA_SANGUINITA  = register("pepita_sanguinita", new Item.Settings());
    public static final Item LINGOTE_SANGUINITA = register("lingote_sanguinita", new Item.Settings());
    public static final Item LINGOTE_COAGULADO  = register("lingote_coagulado", new Item.Settings());
    public static final Item PLANTILLA_DILITIO  = register("plantilla_dilitio", new Item.Settings());
    public static final Item MOLDE_ARMADURA     = register("molde_armadura", new Item.Settings());

    public static final Item MANZANA_SANGRIENTA         = register("manzana_sangrienta", new Item.Settings());
    public static final Item SEMILLA_MANZANA_SANGRIENTA = register("semilla_manzana_sangrienta", new Item.Settings());
    public static final Item ARANDANO_OSCURO            = register("arandano_oscuro", new Item.Settings());
    public static final Item SEMILLA_ARANDANO_OSCURO    = register("semilla_arandano_oscuro", new Item.Settings());

    private static Item register(String name, Item.Settings settings) {
        Identifier id = Identifier.of(GrimbralAbismoMod.MOD_ID, name);
        Item item = Registry.register(Registries.ITEM, id, new Item(settings));
        ALL_ITEMS.add(item);
        return item;
    }

    public static void init() {
    }
}
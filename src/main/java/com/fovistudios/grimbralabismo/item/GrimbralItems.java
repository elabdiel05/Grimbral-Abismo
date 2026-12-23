package com.fovistudios.grimbralabismo.item;

import com.fovistudios.grimbralabismo.GrimbralAbismoMod;
import com.fovistudios.grimbralabismo.block.GrimbralBlocks;
import com.fovistudios.grimbralabismo.effect.GrimbralStatusEffects;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.AxeItem;
import net.minecraft.item.HoeItem;
import net.minecraft.item.Item;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.ShovelItem;
import net.minecraft.item.SwordItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

import java.util.ArrayList;
import java.util.List;

public class GrimbralItems {
    public static final List<Item> ALL_ITEMS = new ArrayList<>();

    // Manzana Sangrienta -> Ligamento de Alma por 30 minutos (36000 ticks)
    public static final FoodComponent MANZANA_SANGRIENTA_FOOD = new FoodComponent.Builder()
            .nutrition(6)
            .saturationModifier(0.8f)
            .statusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 100, 1), 1.0f)
            .statusEffect(new StatusEffectInstance(GrimbralStatusEffects.LIGAMENTO_ALMA, 36000, 0), 1.0f)
            .alwaysEdible()
            .build();

    // Arándano Oscuro -> Visión Nocturna por 5 minutos (6000 ticks)
    public static final FoodComponent ARANDANO_OSCURO_FOOD = new FoodComponent.Builder()
            .nutrition(4)
            .saturationModifier(0.5f)
            .statusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 6000, 0), 1.0f)
            .alwaysEdible()
            .build();

    // Materiales y reliquias
    public static final Item FRAGMENTO_CORAZON  = register("fragmento_corazon", new CorazonAbismoItem(new Item.Settings().maxCount(1).rarity(Rarity.EPIC).fireproof().food(CorazonAbismoItem.FOOD)));
    public static final Item CORAZON_ROTO       = register("corazon_roto", new Item.Settings().maxCount(1).rarity(Rarity.RARE).fireproof());
    public static final Item GEMA_SANGRE        = register("gema_sangre", new Item.Settings().maxCount(1).rarity(Rarity.EPIC).fireproof());
    public static final Item VENDAJE            = register("vendaje", new VendajeItem(new Item.Settings().maxCount(16)));
    public static final Item FRAGMENTO_DILITIO  = register("fragmento_dilitio", new Item.Settings());
    public static final Item LINGOTE_DILITIO    = register("lingote_dilitio", new Item.Settings());
    public static final Item PEPITA_SANGUINITA  = register("pepita_sanguinita", new Item.Settings());
    public static final Item LINGOTE_SANGUINITA = register("lingote_sanguinita", new Item.Settings());
    public static final Item LINGOTE_COAGULADO  = register("lingote_coagulado", new Item.Settings().fireproof());
    public static final Item PLANTILLA_DILITIO  = register("plantilla_dilitio", new Item.Settings());
    public static final Item MOLDE_ARMADURA     = register("molde_armadura", new Item.Settings());
    public static final Item MOLDE_ESPADA       = register("molde_espada", new Item.Settings());
    public static final Item MOLDE_PICO         = register("molde_pico", new Item.Settings());
    public static final Item MOLDE_HACHA        = register("molde_hacha", new Item.Settings());
    public static final Item MOLDE_PALA         = register("molde_pala", new Item.Settings());
    public static final Item MOLDE_AZADA        = register("molde_azada", new Item.Settings());

    // Frutas y semillas colgantes
    public static final Item MANZANA_SANGRIENTA         = register("manzana_sangrienta", new Item.Settings().food(MANZANA_SANGRIENTA_FOOD));
    public static final Item SEMILLA_MANZANA_SANGRIENTA = register("semilla_manzana_sangrienta", new ColganteSeedItem(() -> GrimbralBlocks.CULTIVO_MANZANA_SANGRIENTA, new Item.Settings()));
    public static final Item ARANDANO_OSCURO            = register("arandano_oscuro", new Item.Settings().food(ARANDANO_OSCURO_FOOD));
    public static final Item SEMILLA_ARANDANO_OSCURO    = register("semilla_arandano_oscuro", new ColganteSeedItem(() -> GrimbralBlocks.CULTIVO_ARANDANO_OSCURO, new Item.Settings()));

    // Herramientas de Dilitio
    public static final Item ESPADA_DILITIO = register("espada_dilitio",
            new SwordItem(GrimbralToolMaterials.DILITIO,
                    new Item.Settings().fireproof().attributeModifiers(
                            SwordItem.createAttributeModifiers(GrimbralToolMaterials.DILITIO, 3, -2.4f))));
    public static final Item PICO_DILITIO = register("pico_dilitio",
            new PickaxeItem(GrimbralToolMaterials.DILITIO,
                    new Item.Settings().fireproof().attributeModifiers(
                            PickaxeItem.createAttributeModifiers(GrimbralToolMaterials.DILITIO, 1.0f, -2.8f))));
    public static final Item HACHA_DILITIO = register("hacha_dilitio",
            new AxeItem(GrimbralToolMaterials.DILITIO,
                    new Item.Settings().fireproof().attributeModifiers(
                            AxeItem.createAttributeModifiers(GrimbralToolMaterials.DILITIO, 5.0f, -3.0f))));
    public static final Item PALA_DILITIO = register("pala_dilitio",
            new ShovelItem(GrimbralToolMaterials.DILITIO,
                    new Item.Settings().fireproof().attributeModifiers(
                            ShovelItem.createAttributeModifiers(GrimbralToolMaterials.DILITIO, 1.5f, -3.0f))));
    public static final Item AZADA_DILITIO = register("azada_dilitio",
            new HoeItem(GrimbralToolMaterials.DILITIO,
                    new Item.Settings().fireproof().attributeModifiers(
                            HoeItem.createAttributeModifiers(GrimbralToolMaterials.DILITIO, -5.0f, 0.0f))));

    // Armadura Coagulada de Sangre
    public static final Item CASCO_SANGRE = register("casco_sangre",
            new ArmorItem(GrimbralArmorMaterials.SANGRE_COAGULADA, ArmorItem.Type.HELMET,
                    new Item.Settings().fireproof().maxDamage(ArmorItem.Type.HELMET.getMaxDamage(42))));
    public static final Item PETO_SANGRE = register("peto_sangre",
            new ArmorItem(GrimbralArmorMaterials.SANGRE_COAGULADA, ArmorItem.Type.CHESTPLATE,
                    new Item.Settings().fireproof().maxDamage(ArmorItem.Type.CHESTPLATE.getMaxDamage(42))));
    public static final Item GREBAS_SANGRE = register("grebas_sangre",
            new ArmorItem(GrimbralArmorMaterials.SANGRE_COAGULADA, ArmorItem.Type.LEGGINGS,
                    new Item.Settings().fireproof().maxDamage(ArmorItem.Type.LEGGINGS.getMaxDamage(42))));
    public static final Item BOTAS_SANGRE = register("botas_sangre",
            new ArmorItem(GrimbralArmorMaterials.SANGRE_COAGULADA, ArmorItem.Type.BOOTS,
                    new Item.Settings().fireproof().maxDamage(ArmorItem.Type.BOOTS.getMaxDamage(42))));

    private static Item register(String name, Item.Settings settings) {
        return register(name, new Item(settings));
    }

    private static Item register(String name, Item item) {
        Identifier id = Identifier.of(GrimbralAbismoMod.MOD_ID, name);
        Item registered = Registry.register(Registries.ITEM, id, item);
        ALL_ITEMS.add(registered);
        return registered;
    }

    public static void init() {
    }
}
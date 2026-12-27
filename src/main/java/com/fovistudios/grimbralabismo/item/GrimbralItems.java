package com.fovistudios.grimbralabismo.item;
import net.minecraft.item.SignItem;
import net.minecraft.item.HangingSignItem;

import com.fovistudios.grimbralabismo.GrimbralAbismoMod;
import com.fovistudios.grimbralabismo.block.GrimbralBlocks;
import com.fovistudios.grimbralabismo.effect.GrimbralStatusEffects;
import com.fovistudios.grimbralabismo.fluid.GrimbralFluids;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.block.Block;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.AxeItem;
import net.minecraft.item.BlockItem;
import net.minecraft.item.BucketItem;
import net.minecraft.item.HoeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.ShovelItem;
import net.minecraft.item.SwordItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

public final class GrimbralItems {
    // BlockItems
    public static final Item YUNQUE_DILITIO = registerBlockItem("yunque_dilitio", GrimbralBlocks.YUNQUE_DILITIO);
    public static final Item YUNQUE_DILITIO_AGRIETADO = registerBlockItem("yunque_dilitio_agrietado", GrimbralBlocks.YUNQUE_DILITIO_AGRIETADO);
    public static final Item YUNQUE_DILITIO_MUY_AGRIETADO = registerBlockItem("yunque_dilitio_muy_agrietado", GrimbralBlocks.YUNQUE_DILITIO_MUY_AGRIETADO);
    public static final Item BLOQUE_DILITIO = registerBlockItem("bloque_dilitio", GrimbralBlocks.BLOQUE_DILITIO);
    public static final Item CRISTAL_DILITIO = registerBlockItem("cristal_dilitio", GrimbralBlocks.CRISTAL_DILITIO);
    public static final Item HIERRO_RECALENTADO = registerBlockItem("hierro_recalentado", GrimbralBlocks.HIERRO_RECALENTADO);
    public static final Item ROCA_ANTI_ACIDO = registerBlockItem("roca_anti_acido", GrimbralBlocks.ROCA_ANTI_ACIDO);
    public static final Item BLOQUE_SANGRE_COAGULADA = registerBlockItem("bloque_sangre_coagulada", GrimbralBlocks.BLOQUE_SANGRE_COAGULADA);
    public static final Item TIERRA_SANGRE = registerBlockItem("tierra_sangre", GrimbralBlocks.TIERRA_SANGRE);
    public static final Item ROCA_SANGUINEA = registerBlockItem("roca_sanguinea", GrimbralBlocks.ROCA_SANGUINEA);
    public static final Item VENAS_GRIMBRAL = registerBlockItem("venas_grimbral", GrimbralBlocks.VENAS_GRIMBRAL);
    public static final Item TRONCO_GRIMBRAL = registerBlockItem("tronco_grimbral", GrimbralBlocks.TRONCO_GRIMBRAL);
    public static final Item TABLONES_GRIMBRAL = registerBlockItem("tablones_grimbral", GrimbralBlocks.TABLONES_GRIMBRAL);
    public static final Item HOJAS_SANGUINEAS = registerBlockItem("hojas_sanguineas", GrimbralBlocks.HOJAS_SANGUINEAS);
    public static final Item BROTE_GRIMBRAL = registerBlockItem("brote_grimbral", GrimbralBlocks.BROTE_GRIMBRAL);
    public static final Item TIERRA_CENIZA = registerBlockItem("tierra_ceniza", GrimbralBlocks.TIERRA_CENIZA);
    public static final Item ROCA_PROFUNDA_GRIMBRAL = registerBlockItem("roca_profunda_grimbral", GrimbralBlocks.ROCA_PROFUNDA_GRIMBRAL);
    public static final Item GRAVA_OSEA = registerBlockItem("grava_osea", GrimbralBlocks.GRAVA_OSEA);
    public static final Item RAICES_SANGUINEAS = registerBlockItem("raices_sanguineas", GrimbralBlocks.RAICES_SANGUINEAS);
    public static final Item TRONCO_PODRIDO = registerBlockItem("tronco_podrido", GrimbralBlocks.TRONCO_PODRIDO);
    public static final Item TABLONES_PODRIDOS = registerBlockItem("tablones_podridos", GrimbralBlocks.TABLONES_PODRIDOS);
    public static final Item HOJAS_CENIZA = registerBlockItem("hojas_ceniza", GrimbralBlocks.HOJAS_CENIZA);
    public static final Item BROTE_PODRIDO = registerBlockItem("brote_podrido", GrimbralBlocks.BROTE_PODRIDO);
    public static final Item LADRILLO_GRIMBRAL_OSCURO = registerBlockItem("ladrillo_grimbral_oscuro", GrimbralBlocks.LADRILLO_GRIMBRAL_OSCURO);
    public static final Item BALDOSA_GRIMBRAL = registerBlockItem("baldosa_grimbral", GrimbralBlocks.BALDOSA_GRIMBRAL);

    // Acid bucket
    public static final Item CUBETA_ACIDO = registerItem("cubeta_acido",
            new BucketItem(GrimbralFluids.STILL_ACIDO, new Item.Settings().recipeRemainder(Items.BUCKET).maxCount(1)));

    // Smithing Templates (NO molds!)
    public static final Item PLANTILLA_SANGRE_COAGULADA = registerItem("plantilla_sangre_coagulada",
            new PlantillaItem(new Item.Settings().rarity(Rarity.RARE), "tooltip.grimbralabismo.plantilla_sangre", Formatting.RED));

    public static final Item PLANTILLA_DILITIO = registerItem("plantilla_dilitio",
            new PlantillaItem(new Item.Settings().rarity(Rarity.RARE), "tooltip.grimbralabismo.plantilla_dilitio", Formatting.GREEN));

    // Materials & Misc
    public static final Item CORAZON_ROTO = registerItem("corazon_roto", new Item(new Item.Settings().rarity(Rarity.UNCOMMON)));
    public static final Item GEMA_SANGRE = registerItem("gema_sangre", new Item(new Item.Settings().rarity(Rarity.RARE)));
    public static final Item FRAGMENTO_CORAZON = registerItem("fragmento_corazon", new CorazonAbismoItem(new Item.Settings().maxCount(16).rarity(Rarity.EPIC)));
    public static final Item VENDAJE = registerItem("vendaje", new VendajeItem(new Item.Settings().maxCount(16)));
    public static final Item FRAGMENTO_DILITIO = registerItem("fragmento_dilitio", new Item(new Item.Settings()));
    public static final Item LINGOTE_DILITIO = registerItem("lingote_dilitio", new Item(new Item.Settings().rarity(Rarity.UNCOMMON)));
    public static final Item PEPITA_SANGUINITA = registerItem("pepita_sanguinita", new Item(new Item.Settings()));
    public static final Item LINGOTE_SANGUINITA = registerItem("lingote_sanguinita", new Item(new Item.Settings()));
    public static final Item LINGOTE_COAGULADO = registerItem("lingote_coagulado", new Item(new Item.Settings().rarity(Rarity.RARE)));

    // Foods & Seeds
    public static final Item MANZANA_SANGRIENTA = registerItem("manzana_sangrienta",
            new Item(new Item.Settings().food(new FoodComponent.Builder()
                    .nutrition(6)
                    .saturationModifier(0.8f)
                    .alwaysEdible()
                    .statusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 200, 0), 1.0f)
                    .statusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 120, 0), 1.0f)
                    .build())));
    public static final Item SEMILLA_MANZANA_SANGRIENTA = registerItem("semilla_manzana_sangrienta",
            new ColganteSeedItem(GrimbralBlocks.CULTIVO_MANZANA_SANGRIENTA, new Item.Settings()));

    public static final Item ARANDANO_OSCURO = registerItem("arandano_oscuro",
            new Item(new Item.Settings().food(new FoodComponent.Builder()
                    .nutrition(4)
                    .saturationModifier(0.5f)
                    .statusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 100, 0), 1.0f)
                    .build())));
    public static final Item SEMILLA_ARANDANO_OSCURO = registerItem("semilla_arandano_oscuro",
            new ColganteSeedItem(GrimbralBlocks.CULTIVO_ARANDANO_OSCURO, new Item.Settings()));

    // Blood Armor (3D Model + Emissive Veins)
    public static final Item CASCO_SANGRE = registerItem("casco_sangre",
            new ArmorItem(GrimbralArmorMaterials.SANGRE_COAGULADA, ArmorItem.Type.HELMET,
                    new Item.Settings().maxDamage(ArmorItem.Type.HELMET.getMaxDamage(42)).rarity(Rarity.EPIC)));
    public static final Item PETO_SANGRE = registerItem("peto_sangre",
            new ArmorItem(GrimbralArmorMaterials.SANGRE_COAGULADA, ArmorItem.Type.CHESTPLATE,
                    new Item.Settings().maxDamage(ArmorItem.Type.CHESTPLATE.getMaxDamage(42)).rarity(Rarity.EPIC)));
    public static final Item GREBAS_SANGRE = registerItem("grebas_sangre",
            new ArmorItem(GrimbralArmorMaterials.SANGRE_COAGULADA, ArmorItem.Type.LEGGINGS,
                    new Item.Settings().maxDamage(ArmorItem.Type.LEGGINGS.getMaxDamage(42)).rarity(Rarity.EPIC)));
    public static final Item BOTAS_SANGRE = registerItem("botas_sangre",
            new ArmorItem(GrimbralArmorMaterials.SANGRE_COAGULADA, ArmorItem.Type.BOOTS,
                    new Item.Settings().maxDamage(ArmorItem.Type.BOOTS.getMaxDamage(42)).rarity(Rarity.EPIC)));

    // Dilithium Arsenal
    public static final Item ESPADA_DILITIO = registerItem("espada_dilitio",
            new SwordItem(GrimbralToolMaterials.DILITIO,
                    new Item.Settings().rarity(Rarity.EPIC)
                            .attributeModifiers(SwordItem.createAttributeModifiers(GrimbralToolMaterials.DILITIO, 5, -2.4f))));
    public static final Item PICO_DILITIO = registerItem("pico_dilitio",
            new PickaxeItem(GrimbralToolMaterials.DILITIO,
                    new Item.Settings().rarity(Rarity.RARE)
                            .attributeModifiers(PickaxeItem.createAttributeModifiers(GrimbralToolMaterials.DILITIO, 1.5f, -2.8f))));
    public static final Item HACHA_DILITIO = registerItem("hacha_dilitio",
            new AxeItem(GrimbralToolMaterials.DILITIO,
                    new Item.Settings().rarity(Rarity.RARE)
                            .attributeModifiers(AxeItem.createAttributeModifiers(GrimbralToolMaterials.DILITIO, 6.0f, -3.0f))));
    public static final Item PALA_DILITIO = registerItem("pala_dilitio",
            new ShovelItem(GrimbralToolMaterials.DILITIO,
                    new Item.Settings().rarity(Rarity.RARE)
                            .attributeModifiers(ShovelItem.createAttributeModifiers(GrimbralToolMaterials.DILITIO, 1.5f, -3.0f))));
    public static final Item AZADA_DILITIO = registerItem("azada_dilitio",
            new HoeItem(GrimbralToolMaterials.DILITIO,
                    new Item.Settings().rarity(Rarity.RARE)
                            .attributeModifiers(HoeItem.createAttributeModifiers(GrimbralToolMaterials.DILITIO, -3.0f, 0.0f))));

    
    // Signs & Hanging Signs
    public static final Item LETRERO_GRIMBRAL = registerItem("letrero_grimbral",
            new SignItem(new Item.Settings().maxCount(16), GrimbralBlocks.LETRERO_GRIMBRAL, GrimbralBlocks.LETRERO_PARED_GRIMBRAL));
    public static final Item LETRERO_COLGANTE_GRIMBRAL = registerItem("letrero_colgante_grimbral",
            new HangingSignItem(GrimbralBlocks.LETRERO_COLGANTE_GRIMBRAL, GrimbralBlocks.LETRERO_COLGANTE_PARED_GRIMBRAL, new Item.Settings().maxCount(16)));
    public static final Item LETRERO_PODRIDO = registerItem("letrero_podrido",
            new SignItem(new Item.Settings().maxCount(16), GrimbralBlocks.LETRERO_PODRIDO, GrimbralBlocks.LETRERO_PARED_PODRIDO));
    public static final Item LETRERO_COLGANTE_PODRIDO = registerItem("letrero_colgante_podrido",
            new HangingSignItem(GrimbralBlocks.LETRERO_COLGANTE_PODRIDO, GrimbralBlocks.LETRERO_COLGANTE_PARED_PODRIDO, new Item.Settings().maxCount(16)));
    private static Item registerBlockItem(String name, Block block) {
        return Registry.register(Registries.ITEM, Identifier.of(GrimbralAbismoMod.MOD_ID, name),
                new BlockItem(block, new Item.Settings()));
    }

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(GrimbralAbismoMod.MOD_ID, name), item);
    }

    public static void register() {
        GrimbralArmorMaterials.register();
    }

    public static void registerItemGroup() {
        Registry.register(
                Registries.ITEM_GROUP,
                Identifier.of(GrimbralAbismoMod.MOD_ID, "main"),
                FabricItemGroup.builder()
                        .icon(() -> new ItemStack(PLANTILLA_SANGRE_COAGULADA))
                        .displayName(Text.translatable("itemGroup.grimbralabismo.main"))
                        .entries((context, entries) -> {
                            entries.add(YUNQUE_DILITIO);
                            entries.add(YUNQUE_DILITIO_AGRIETADO);
                            entries.add(YUNQUE_DILITIO_MUY_AGRIETADO);
                            entries.add(PLANTILLA_SANGRE_COAGULADA);
                            entries.add(PLANTILLA_DILITIO);
                            entries.add(BLOQUE_DILITIO);
                            entries.add(CRISTAL_DILITIO);
                            entries.add(FRAGMENTO_DILITIO);
                            entries.add(LINGOTE_DILITIO);
                            entries.add(HIERRO_RECALENTADO);
                            entries.add(CUBETA_ACIDO);
                            entries.add(ROCA_ANTI_ACIDO);
                            entries.add(BLOQUE_SANGRE_COAGULADA);
                            entries.add(PEPITA_SANGUINITA);
                            entries.add(LINGOTE_SANGUINITA);
                            entries.add(LINGOTE_COAGULADO);
                            entries.add(GEMA_SANGRE);
                            entries.add(CORAZON_ROTO);
                            entries.add(FRAGMENTO_CORAZON);
                            entries.add(VENDAJE);
                            entries.add(CASCO_SANGRE);
                            entries.add(PETO_SANGRE);
                            entries.add(GREBAS_SANGRE);
                            entries.add(BOTAS_SANGRE);
                            entries.add(ESPADA_DILITIO);
                            entries.add(PICO_DILITIO);
                            entries.add(HACHA_DILITIO);
                            entries.add(PALA_DILITIO);
                            entries.add(AZADA_DILITIO);
                            entries.add(TIERRA_SANGRE);
                            entries.add(ROCA_SANGUINEA);
                            entries.add(VENAS_GRIMBRAL);
                            entries.add(TRONCO_GRIMBRAL);
                            entries.add(TABLONES_GRIMBRAL);
                            entries.add(HOJAS_SANGUINEAS);
                            entries.add(BROTE_GRIMBRAL);
                            entries.add(TIERRA_CENIZA);
                            entries.add(ROCA_PROFUNDA_GRIMBRAL);
                            entries.add(GRAVA_OSEA);
                            entries.add(RAICES_SANGUINEAS);
                            entries.add(TRONCO_PODRIDO);
                            entries.add(TABLONES_PODRIDOS);
                            entries.add(HOJAS_CENIZA);
                            entries.add(BROTE_PODRIDO);
                            entries.add(LADRILLO_GRIMBRAL_OSCURO);
                            entries.add(BALDOSA_GRIMBRAL);
                            entries.add(MANZANA_SANGRIENTA);
                            entries.add(SEMILLA_MANZANA_SANGRIENTA);
                            entries.add(ARANDANO_OSCURO);
                            entries.add(SEMILLA_ARANDANO_OSCURO);
                        entries.add(LETRERO_COLGANTE_PODRIDO);
                        entries.add(LETRERO_PODRIDO);
                        entries.add(LETRERO_COLGANTE_GRIMBRAL);
                        entries.add(LETRERO_GRIMBRAL);
                        })
                        .build()
        );
    }
}

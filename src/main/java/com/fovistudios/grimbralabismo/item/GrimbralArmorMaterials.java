package com.fovistudios.grimbralabismo.item;

import com.fovistudios.grimbralabismo.GrimbralAbismoMod;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;

import java.util.EnumMap;
import java.util.List;
import java.util.function.Supplier;

public class GrimbralArmorMaterials {
    public static final RegistryEntry<ArmorMaterial> SANGRE_COAGULADA = register(
            "sangre_coagulada",
            Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                map.put(ArmorItem.Type.BOOTS, 4);
                map.put(ArmorItem.Type.LEGGINGS, 7);
                map.put(ArmorItem.Type.CHESTPLATE, 9);
                map.put(ArmorItem.Type.HELMET, 4);
                map.put(ArmorItem.Type.BODY, 12);
            }),
            18,
            SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE,
            3.5f,
            0.15f,
            () -> Ingredient.ofItems(GrimbralItems.LINGOTE_COAGULADO)
    );

    private static RegistryEntry<ArmorMaterial> register(
            String id,
            EnumMap<ArmorItem.Type, Integer> defense,
            int enchantability,
            RegistryEntry<SoundEvent> equipSound,
            float toughness,
            float knockbackResistance,
            Supplier<Ingredient> repairIngredient
    ) {
        List<ArmorMaterial.Layer> layers = List.of(
                new ArmorMaterial.Layer(Identifier.of(GrimbralAbismoMod.MOD_ID, id))
        );
        return Registry.registerReference(
                Registries.ARMOR_MATERIAL,
                Identifier.of(GrimbralAbismoMod.MOD_ID, id),
                new ArmorMaterial(defense, enchantability, equipSound, repairIngredient, layers, toughness, knockbackResistance)
        );
    }

    public static void init() {
    }
}
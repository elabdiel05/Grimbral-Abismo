package com.fovistudios.grimbralabismo.item;

import com.fovistudios.grimbralabismo.GrimbralAbismoMod;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;

import java.util.EnumMap;
import java.util.List;

public final class GrimbralArmorMaterials {
    public static final RegistryEntry<ArmorMaterial> SANGRE_COAGULADA = Registry.registerReference(
            Registries.ARMOR_MATERIAL,
            Identifier.of(GrimbralAbismoMod.MOD_ID, "sangre_coagulada"),
            new ArmorMaterial(
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                        map.put(ArmorItem.Type.BOOTS, 4);
                        map.put(ArmorItem.Type.LEGGINGS, 7);
                        map.put(ArmorItem.Type.CHESTPLATE, 9);
                        map.put(ArmorItem.Type.HELMET, 4);
                        map.put(ArmorItem.Type.BODY, 11);
                    }),
                    18,
                    SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.ofItems(GrimbralItems.LINGOTE_COAGULADO),
                    List.of(new ArmorMaterial.Layer(Identifier.of(GrimbralAbismoMod.MOD_ID, "sangre_coagulada"))),
                    3.5f,
                    0.15f
            )
    );

    public static void register() {
    }
}

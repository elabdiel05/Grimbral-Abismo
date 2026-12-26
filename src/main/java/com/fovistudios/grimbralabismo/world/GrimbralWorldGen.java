package com.fovistudios.grimbralabismo.world;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.registry.Registry;
import net.minecraft.registry.Registries;

import com.fovistudios.grimbralabismo.GrimbralAbismoMod;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.block.SaplingGenerator;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.PlacedFeature;

import java.util.Optional;

public final class GrimbralWorldGen {
    public static final Feature<DefaultFeatureConfig> CRISTAL_DILITIO_FEATURE =
        Registry.register(
            Registries.FEATURE,
            Identifier.of("grimbralabismo", "cristal_dilitio"),
            new CristalDilitioFeature(DefaultFeatureConfig.CODEC)
        );

    public static final RegistryKey<ConfiguredFeature<?, ?>> ARBOL_GRIMBRAL_KEY = RegistryKey.of(
            RegistryKeys.CONFIGURED_FEATURE, Identifier.of(GrimbralAbismoMod.MOD_ID, "arbol_grimbral"));
    public static final RegistryKey<ConfiguredFeature<?, ?>> ARBOL_PODRIDO_KEY = RegistryKey.of(
            RegistryKeys.CONFIGURED_FEATURE, Identifier.of(GrimbralAbismoMod.MOD_ID, "arbol_podrido"));

    public static final RegistryKey<PlacedFeature> ARBOL_GRIMBRAL_PLACED = RegistryKey.of(
            RegistryKeys.PLACED_FEATURE, Identifier.of(GrimbralAbismoMod.MOD_ID, "arbol_grimbral"));
    public static final RegistryKey<PlacedFeature> ARBOL_PODRIDO_PLACED = RegistryKey.of(
            RegistryKeys.PLACED_FEATURE, Identifier.of(GrimbralAbismoMod.MOD_ID, "arbol_podrido"));
    public static final RegistryKey<PlacedFeature> CRISTAL_DILITIO_PLACED = RegistryKey.of(
            RegistryKeys.PLACED_FEATURE, Identifier.of(GrimbralAbismoMod.MOD_ID, "cristal_dilitio"));
    public static final RegistryKey<PlacedFeature> VENAS_GRIMBRAL_PLACED = RegistryKey.of(
            RegistryKeys.PLACED_FEATURE, Identifier.of(GrimbralAbismoMod.MOD_ID, "venas_grimbral"));

    public static final SaplingGenerator GRIMBRAL_SAPLING_GENERATOR = new SaplingGenerator(
            "grimbralabismo:grimbral",
            Optional.empty(),
            Optional.of(ARBOL_GRIMBRAL_KEY),
            Optional.empty()
    );

    public static final SaplingGenerator PODRIDO_SAPLING_GENERATOR = new SaplingGenerator(
            "grimbralabismo:podrido",
            Optional.empty(),
            Optional.of(ARBOL_PODRIDO_KEY),
            Optional.empty()
    );

    public static void register() {
        BiomeModifications.addFeature(
                BiomeSelectors.foundInOverworld(),
                GenerationStep.Feature.UNDERGROUND_ORES,
                CRISTAL_DILITIO_PLACED
        );
        BiomeModifications.addFeature(
                BiomeSelectors.foundInOverworld(),
                GenerationStep.Feature.UNDERGROUND_ORES,
                VENAS_GRIMBRAL_PLACED
        );
        BiomeModifications.addFeature(
                BiomeSelectors.foundInOverworld(),
                GenerationStep.Feature.VEGETAL_DECORATION,
                ARBOL_GRIMBRAL_PLACED
        );
        BiomeModifications.addFeature(
                BiomeSelectors.foundInOverworld(),
                GenerationStep.Feature.VEGETAL_DECORATION,
                ARBOL_PODRIDO_PLACED
        );
    }
}

package com.fovistudios.grimbralabismo.block;

import com.fovistudios.grimbralabismo.GrimbralAbismoMod;
import com.fovistudios.grimbralabismo.fluid.GrimbralFluids;
import com.fovistudios.grimbralabismo.item.GrimbralItems;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.AmethystClusterBlock;
import net.minecraft.block.Block;
import net.minecraft.block.PillarBlock;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;

public class GrimbralBlocks {
    public static final List<Block> ALL_BLOCKS = new ArrayList<>();

    // --- Bioma de Sangre ---
    public static final Block TIERRA_SANGRE = register("tierra_sangre", props(1.8f, 3.5f, BlockSoundGroup.MUD));
    public static final Block ROCA_SANGUINEA = register("roca_sanguinea", props(5.0f, 10.0f, BlockSoundGroup.DEEPSLATE));
    public static final Block BLOQUE_SANGRE_COAGULADA = register("bloque_sangre_coagulada", props(6.0f, 12.0f, BlockSoundGroup.NETHER_WART));
    public static final Block VENAS_GRIMBRAL = register("venas_grimbral", props(2.5f, 5.0f, BlockSoundGroup.NETHER_WART));
    public static final Block HUESO_SANGUINEO = register("hueso_sanguineo", props(4.0f, 8.0f, BlockSoundGroup.BONE));
    public static final Block TRONCO_GRIMBRAL = register("tronco_grimbral", new PillarBlock(props(4.0f, 6.0f, BlockSoundGroup.NETHER_WOOD)));
    public static final Block TABLONES_GRIMBRAL = register("tablones_grimbral", props(3.5f, 6.0f, BlockSoundGroup.NETHER_WOOD));
    public static final Block HOJAS_SANGUINEAS = register("hojas_sanguineas", props(0.5f, 1.0f, BlockSoundGroup.GRASS).nonOpaque());
    public static final Block BROTE_GRIMBRAL = register("brote_grimbral", props(0.2f, 0.2f, BlockSoundGroup.GRASS).noCollision().nonOpaque());

    // --- Bioma de Corrupcion ---
    public static final Block TIERRA_CENIZA = register("tierra_ceniza", props(1.5f, 3.0f, BlockSoundGroup.GRAVEL));
    public static final Block ROCA_PROFUNDA_GRIMBRAL = register("roca_profunda_grimbral", props(12.0f, 1200.0f, BlockSoundGroup.DEEPSLATE));
    public static final Block GRAVA_OSEA = register("grava_osea", props(1.8f, 3.0f, BlockSoundGroup.BONE));
    public static final Block RAICES_SANGUINEAS = register("raices_sanguineas", props(3.0f, 5.0f, BlockSoundGroup.NETHER_WART));
    public static final Block TRONCO_PODRIDO = register("tronco_podrido", new PillarBlock(props(3.5f, 5.0f, BlockSoundGroup.NETHER_WOOD)));
    public static final Block TABLONES_PODRIDOS = register("tablones_podridos", props(3.0f, 5.0f, BlockSoundGroup.NETHER_WOOD));
    public static final Block HOJAS_CENIZA = register("hojas_ceniza", props(0.5f, 1.0f, BlockSoundGroup.GRASS).nonOpaque());
    public static final Block BROTE_PODRIDO = register("brote_podrido", props(0.2f, 0.2f, BlockSoundGroup.GRASS).noCollision().nonOpaque());

    // --- Ruinas, Dilitio y Altar del Corazon ---
    public static final Block LADRILLO_GRIMBRAL_OSCURO = register("ladrillo_grimbral_oscuro", props(8.0f, 24.0f, BlockSoundGroup.DEEPSLATE_BRICKS));
    public static final Block BALDOSA_GRIMBRAL = register("baldosa_grimbral", props(6.0f, 18.0f, BlockSoundGroup.DEEPSLATE_TILES));
    public static final Block HIERRO_RECALENTADO = register("hierro_recalentado", props(9.0f, 30.0f, BlockSoundGroup.METAL).luminance(s -> 6));
    public static final Block BLOQUE_DILITIO = register("bloque_dilitio", props(8.0f, 20.0f, BlockSoundGroup.AMETHYST_BLOCK).luminance(s -> 12));
    public static final Block ROCA_ANTI_ACIDO = register("roca_anti_acido", props(18.0f, 1800.0f, BlockSoundGroup.DEEPSLATE));
    public static final Block ACIDO = register("acido", new AcidoBlock(
            GrimbralFluids.STILL_ACIDO,
            AbstractBlock.Settings.create()
                    .replaceable()
                    .noCollision()
                    .strength(100.0f)
                    .pistonBehavior(PistonBehavior.DESTROY)
                    .dropsNothing()
                    .liquid()
                    .luminance(s -> 10)
                    .sounds(BlockSoundGroup.SLIME)
    ));
    public static final Block YUNQUE_DILITIO = register("yunque_dilitio", new YunqueDilitioBlock(props(10.0f, 1200.0f, BlockSoundGroup.ANVIL).luminance(s -> 5).nonOpaque()));
    public static final Block CRISTAL_DILITIO = register("cristal_dilitio",
            new AmethystClusterBlock(7.0f, 3.0f, props(3.0f, 6.0f, BlockSoundGroup.AMETHYST_CLUSTER).luminance(s -> 10).nonOpaque()));
    public static final Block ALTAR_CORAZON = register("altar_corazon", props(15.0f, 1200.0f, BlockSoundGroup.DEEPSLATE_BRICKS).luminance(s -> 8).nonOpaque());

    // --- Frutas colgantes (4 fases: age 0..3) ---
    public static final Block CULTIVO_MANZANA_SANGRIENTA = registerBlockOnly("cultivo_manzana_sangrienta",
            new GrimbralFruitBlock(AbstractBlock.Settings.create().noCollision().ticksRandomly().strength(0.2f).sounds(BlockSoundGroup.GRASS).nonOpaque(),
                    () -> GrimbralItems.MANZANA_SANGRIENTA,
                    () -> GrimbralItems.SEMILLA_MANZANA_SANGRIENTA));
    public static final Block CULTIVO_ARANDANO_OSCURO = registerBlockOnly("cultivo_arandano_oscuro",
            new GrimbralFruitBlock(AbstractBlock.Settings.create().noCollision().ticksRandomly().strength(0.2f).sounds(BlockSoundGroup.GRASS).nonOpaque().luminance(s -> s.get(GrimbralFruitBlock.AGE) == 3 ? 6 : 0),
                    () -> GrimbralItems.ARANDANO_OSCURO,
                    () -> GrimbralItems.SEMILLA_ARANDANO_OSCURO));

    private static AbstractBlock.Settings props(float strength, float resistance, BlockSoundGroup sound) {
        return AbstractBlock.Settings.create().strength(strength, resistance).sounds(sound).requiresTool();
    }

    private static Block register(String name, AbstractBlock.Settings settings) {
        return register(name, new Block(settings));
    }

    private static Block register(String name, Block block) {
        Identifier id = Identifier.of(GrimbralAbismoMod.MOD_ID, name);
        Registry.register(Registries.ITEM, id, new BlockItem(block, new Item.Settings()));
        ALL_BLOCKS.add(block);
        return Registry.register(Registries.BLOCK, id, block);
    }

    private static Block registerBlockOnly(String name, Block block) {
        Identifier id = Identifier.of(GrimbralAbismoMod.MOD_ID, name);
        return Registry.register(Registries.BLOCK, id, block);
    }

    public static void init() {
    }
}
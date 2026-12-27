package com.fovistudios.grimbralabismo.block;
import net.minecraft.block.WoodType;
import net.minecraft.block.WallSignBlock;
import net.minecraft.block.WallHangingSignBlock;
import net.minecraft.block.SignBlock;
import net.minecraft.block.HangingSignBlock;
import net.minecraft.block.BlockSetType;
import net.fabricmc.fabric.api.object.builder.v1.block.type.WoodTypeBuilder;
import net.fabricmc.fabric.api.object.builder.v1.block.type.BlockSetTypeBuilder;
import net.minecraft.block.AmethystClusterBlock;

import com.fovistudios.grimbralabismo.GrimbralAbismoMod;
import com.fovistudios.grimbralabismo.fluid.GrimbralFluids;
import com.fovistudios.grimbralabismo.item.GrimbralItems;
import com.fovistudios.grimbralabismo.world.GrimbralWorldGen;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.ColoredFallingBlock;
import net.minecraft.block.LeavesBlock;
import net.minecraft.block.MapColor;
import net.minecraft.block.PillarBlock;
import net.minecraft.block.RootsBlock;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.ColorCode;
import net.minecraft.util.Identifier;

public final class GrimbralBlocks {
    public static final Block YUNQUE_DILITIO = registerBlock("yunque_dilitio",
            new YunqueDilitioBlock(AbstractBlock.Settings.create()
                    .mapColor(MapColor.LIME)
                    .requiresTool()
                    .strength(8.0f, 1200.0f)
                    .sounds(BlockSoundGroup.ANVIL)
                    .luminance(s -> 9)
                    .nonOpaque()
                    .pistonBehavior(PistonBehavior.BLOCK)));
    public static final Block YUNQUE_DILITIO_AGRIETADO = registerBlock("yunque_dilitio_agrietado",
            new YunqueDilitioBlock(AbstractBlock.Settings.create()
                    .mapColor(MapColor.LIME)
                    .requiresTool()
                    .strength(8.0f, 1200.0f)
                    .sounds(BlockSoundGroup.ANVIL)
                    .luminance(s -> 7)
                    .nonOpaque()
                    .pistonBehavior(PistonBehavior.BLOCK)));
    public static final Block YUNQUE_DILITIO_MUY_AGRIETADO = registerBlock("yunque_dilitio_muy_agrietado",
            new YunqueDilitioBlock(AbstractBlock.Settings.create()
                    .mapColor(MapColor.LIME)
                    .requiresTool()
                    .strength(8.0f, 1200.0f)
                    .sounds(BlockSoundGroup.ANVIL)
                    .luminance(s -> 5)
                    .nonOpaque()
                    .pistonBehavior(PistonBehavior.BLOCK)));

    public static final Block BLOQUE_DILITIO = registerBlock("bloque_dilitio",
            new Block(AbstractBlock.Settings.create()
                    .mapColor(MapColor.EMERALD_GREEN)
                    .requiresTool()
                    .strength(6.0f, 12.0f)
                    .sounds(BlockSoundGroup.AMETHYST_BLOCK)
                    .luminance(s -> 11)));

    public static final Block CRISTAL_DILITIO = registerBlock("cristal_dilitio",
            new AmethystClusterBlock(7.0F, 3.0F,
        AbstractBlock.Settings.create()
            .solid()
            .nonOpaque()
            .sounds(BlockSoundGroup.AMETHYST_CLUSTER)
            .strength(1.5F)
            .luminance(state -> 5)
            .pistonBehavior(PistonBehavior.DESTROY)));

    public static final Block HIERRO_RECALENTADO = registerBlock("hierro_recalentado",
            new Block(AbstractBlock.Settings.create()
                    .mapColor(MapColor.ORANGE)
                    .requiresTool()
                    .strength(5.5f, 8.0f)
                    .sounds(BlockSoundGroup.METAL)
                    .luminance(s -> 8)));

    public static final Block ACIDO = registerBlock("acido",
            new AcidoBlock(GrimbralFluids.STILL_ACIDO,
                    AbstractBlock.Settings.copy(Blocks.WATER)
                            .mapColor(MapColor.LIME)
                            .luminance(s -> 9)));

    public static final Block ROCA_ANTI_ACIDO = registerBlock("roca_anti_acido",
            new Block(AbstractBlock.Settings.create()
                    .mapColor(MapColor.DEEPSLATE_GRAY)
                    .requiresTool()
                    .strength(5.0f, 20.0f)
                    .sounds(BlockSoundGroup.BASALT)));

    public static final Block BLOQUE_SANGRE_COAGULADA = registerBlock("bloque_sangre_coagulada",
            new Block(AbstractBlock.Settings.create()
                    .mapColor(MapColor.DARK_RED)
                    .requiresTool()
                    .strength(4.5f, 9.0f)
                    .sounds(BlockSoundGroup.NETHER_WART)
                    .luminance(s -> 5)));

    public static final Block TIERRA_SANGRE = registerBlock("tierra_sangre",
            new Block(AbstractBlock.Settings.create()
                    .mapColor(MapColor.DARK_RED)
                    .strength(0.6f)
                    .sounds(BlockSoundGroup.ROOTED_DIRT)));

    public static final Block ROCA_SANGUINEA = registerBlock("roca_sanguinea",
            new Block(AbstractBlock.Settings.create()
                    .mapColor(MapColor.DARK_CRIMSON)
                    .requiresTool()
                    .strength(2.5f, 6.0f)
                    .sounds(BlockSoundGroup.STONE)));

    public static final Block VENAS_GRIMBRAL = registerBlock("venas_grimbral",
            new Block(AbstractBlock.Settings.create()
                    .mapColor(MapColor.BRIGHT_RED)
                    .requiresTool()
                    .strength(3.8f, 6.0f)
                    .sounds(BlockSoundGroup.NETHER_ORE)
                    .luminance(s -> 6)));

    public static final Block TRONCO_GRIMBRAL = registerBlock("tronco_grimbral",
            new PillarBlock(AbstractBlock.Settings.create()
                    .mapColor(MapColor.DARK_CRIMSON)
                    .strength(2.2f)
                    .sounds(BlockSoundGroup.WOOD)
                    .burnable()));

    public static final Block TABLONES_GRIMBRAL = registerBlock("tablones_grimbral",
            new Block(AbstractBlock.Settings.create()
                    .mapColor(MapColor.DARK_CRIMSON)
                    .strength(2.0f, 3.0f)
                    .sounds(BlockSoundGroup.WOOD)
                    .burnable()));

    public static final Block HOJAS_SANGUINEAS = registerBlock("hojas_sanguineas",
            new LeavesBlock(AbstractBlock.Settings.copy(Blocks.OAK_LEAVES)
                    .mapColor(MapColor.BRIGHT_RED)
                    .luminance(s -> 3)));

    public static final Block BROTE_GRIMBRAL = registerBlock("brote_grimbral",
            new GrimbralSaplingBlock(GrimbralWorldGen.GRIMBRAL_SAPLING_GENERATOR,
                    AbstractBlock.Settings.copy(Blocks.OAK_SAPLING).mapColor(MapColor.BRIGHT_RED)));

    public static final Block TIERRA_CENIZA = registerBlock("tierra_ceniza",
            new Block(AbstractBlock.Settings.create()
                    .mapColor(MapColor.GRAY)
                    .strength(0.55f)
                    .sounds(BlockSoundGroup.GRAVEL)));

    public static final Block ROCA_PROFUNDA_GRIMBRAL = registerBlock("roca_profunda_grimbral",
            new Block(AbstractBlock.Settings.create()
                    .mapColor(MapColor.BLACK)
                    .requiresTool()
                    .strength(4.0f, 8.0f)
                    .sounds(BlockSoundGroup.DEEPSLATE)));

    public static final Block GRAVA_OSEA = registerBlock("grava_osea",
            new ColoredFallingBlock(new ColorCode(0x524858),
                    AbstractBlock.Settings.create()
                            .mapColor(MapColor.STONE_GRAY)
                            .strength(0.7f)
                            .sounds(BlockSoundGroup.GRAVEL)));

    public static final Block RAICES_SANGUINEAS = registerBlock("raices_sanguineas",
            new RaicesSanguineasBlock(AbstractBlock.Settings.copy(Blocks.CRIMSON_ROOTS).mapColor(MapColor.BRIGHT_RED)));

    public static final Block TRONCO_PODRIDO = registerBlock("tronco_podrido",
            new PillarBlock(AbstractBlock.Settings.create()
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .strength(1.8f)
                    .sounds(BlockSoundGroup.WOOD)));

    public static final Block TABLONES_PODRIDOS = registerBlock("tablones_podridos",
            new Block(AbstractBlock.Settings.create()
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .strength(1.8f, 2.5f)
                    .sounds(BlockSoundGroup.WOOD)));

    public static final Block HOJAS_CENIZA = registerBlock("hojas_ceniza",
            new LeavesBlock(AbstractBlock.Settings.copy(Blocks.OAK_LEAVES)
                    .mapColor(MapColor.GRAY)));

    public static final Block BROTE_PODRIDO = registerBlock("brote_podrido",
            new GrimbralSaplingBlock(GrimbralWorldGen.PODRIDO_SAPLING_GENERATOR,
                    AbstractBlock.Settings.copy(Blocks.OAK_SAPLING).mapColor(MapColor.GRAY)));

    public static final Block LADRILLO_GRIMBRAL_OSCURO = registerBlock("ladrillo_grimbral_oscuro",
            new Block(AbstractBlock.Settings.create()
                    .mapColor(MapColor.DEEPSLATE_GRAY)
                    .requiresTool()
                    .strength(3.5f, 9.0f)
                    .sounds(BlockSoundGroup.NETHER_BRICKS)));

    public static final Block BALDOSA_GRIMBRAL = registerBlock("baldosa_grimbral",
            new Block(AbstractBlock.Settings.create()
                    .mapColor(MapColor.DEEPSLATE_GRAY)
                    .requiresTool()
                    .strength(3.2f, 8.0f)
                    .sounds(BlockSoundGroup.POLISHED_DEEPSLATE)));

    public static final Block CULTIVO_MANZANA_SANGRIENTA = registerBlock("cultivo_manzana_sangrienta",
            new GrimbralFruitBlock(AbstractBlock.Settings.copy(Blocks.WHEAT).mapColor(MapColor.BRIGHT_RED),
                    () -> GrimbralItems.SEMILLA_MANZANA_SANGRIENTA));

    public static final Block CULTIVO_ARANDANO_OSCURO = registerBlock("cultivo_arandano_oscuro",
            new GrimbralFruitBlock(AbstractBlock.Settings.copy(Blocks.WHEAT).mapColor(MapColor.PURPLE),
                    () -> GrimbralItems.SEMILLA_ARANDANO_OSCURO));

    
    public static final BlockSetType GRIMBRAL_BLOCK_SET = BlockSetTypeBuilder.copyOf(BlockSetType.OAK)
            .register(Identifier.of(GrimbralAbismoMod.MOD_ID, "grimbral"));
    public static final WoodType GRIMBRAL_WOOD_TYPE = WoodTypeBuilder.copyOf(WoodType.OAK)
            .register(Identifier.of(GrimbralAbismoMod.MOD_ID, "grimbral"), GRIMBRAL_BLOCK_SET);

    public static final BlockSetType PODRIDO_BLOCK_SET = BlockSetTypeBuilder.copyOf(BlockSetType.CRIMSON)
            .register(Identifier.of(GrimbralAbismoMod.MOD_ID, "podrido"));
    public static final WoodType PODRIDO_WOOD_TYPE = WoodTypeBuilder.copyOf(WoodType.CRIMSON)
            .register(Identifier.of(GrimbralAbismoMod.MOD_ID, "podrido"), PODRIDO_BLOCK_SET);

    public static final Block LETRERO_GRIMBRAL = registerBlock("letrero_grimbral",
            new SignBlock(GRIMBRAL_WOOD_TYPE, AbstractBlock.Settings.copy(Blocks.OAK_SIGN).mapColor(MapColor.DARK_CRIMSON)));
    public static final Block LETRERO_PARED_GRIMBRAL = registerBlock("letrero_pared_grimbral",
            new WallSignBlock(GRIMBRAL_WOOD_TYPE, AbstractBlock.Settings.copy(Blocks.OAK_WALL_SIGN).mapColor(MapColor.DARK_CRIMSON)));
    public static final Block LETRERO_COLGANTE_GRIMBRAL = registerBlock("letrero_colgante_grimbral",
            new HangingSignBlock(GRIMBRAL_WOOD_TYPE, AbstractBlock.Settings.copy(Blocks.OAK_HANGING_SIGN).mapColor(MapColor.DARK_CRIMSON)));
    public static final Block LETRERO_COLGANTE_PARED_GRIMBRAL = registerBlock("letrero_colgante_pared_grimbral",
            new WallHangingSignBlock(GRIMBRAL_WOOD_TYPE, AbstractBlock.Settings.copy(Blocks.OAK_WALL_HANGING_SIGN).mapColor(MapColor.DARK_CRIMSON)));

    public static final Block LETRERO_PODRIDO = registerBlock("letrero_podrido",
            new SignBlock(PODRIDO_WOOD_TYPE, AbstractBlock.Settings.copy(Blocks.CRIMSON_SIGN).mapColor(MapColor.TERRACOTTA_GRAY)));
    public static final Block LETRERO_PARED_PODRIDO = registerBlock("letrero_pared_podrido",
            new WallSignBlock(PODRIDO_WOOD_TYPE, AbstractBlock.Settings.copy(Blocks.CRIMSON_WALL_SIGN).mapColor(MapColor.TERRACOTTA_GRAY)));
    public static final Block LETRERO_COLGANTE_PODRIDO = registerBlock("letrero_colgante_podrido",
            new HangingSignBlock(PODRIDO_WOOD_TYPE, AbstractBlock.Settings.copy(Blocks.CRIMSON_HANGING_SIGN).mapColor(MapColor.TERRACOTTA_GRAY)));
    public static final Block LETRERO_COLGANTE_PARED_PODRIDO = registerBlock("letrero_colgante_pared_podrido",
            new WallHangingSignBlock(PODRIDO_WOOD_TYPE, AbstractBlock.Settings.copy(Blocks.CRIMSON_WALL_HANGING_SIGN).mapColor(MapColor.TERRACOTTA_GRAY)));
    private static Block registerBlock(String name, Block block) {
        return Registry.register(Registries.BLOCK, Identifier.of(GrimbralAbismoMod.MOD_ID, name), block);
    }

    public static void register() {
    }
}

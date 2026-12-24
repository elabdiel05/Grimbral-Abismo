package com.fovistudios.grimbralabismo.block;

import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.Registries;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CropBlock;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;

import java.util.function.Supplier;

public class GrimbralFruitBlock extends CropBlock {
    public static final MapCodec<GrimbralFruitBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            createSettingsCodec(),
            Registries.ITEM.getCodec().fieldOf("seed").forGetter(block -> block.seedSupplier.get())
    ).apply(instance, (settings, item) -> new GrimbralFruitBlock(settings, () -> item)));

    public static final IntProperty AGE = Properties.AGE_3;
    private final Supplier<Item> seedSupplier;

    public GrimbralFruitBlock(Settings settings, Supplier<Item> seedSupplier) {
        super(settings);
        this.seedSupplier = seedSupplier;
    }

    @Override
    public MapCodec<? extends CropBlock> getCodec() {
        return CODEC;
    }

    @Override
    protected IntProperty getAgeProperty() {
        return AGE;
    }

    @Override
    public int getMaxAge() {
        return 3;
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(AGE);
    }

    @Override
    protected ItemConvertible getSeedsItem() {
        return this.seedSupplier.get();
    }

    @Override
    protected boolean canPlantOnTop(BlockState floor, BlockView world, BlockPos pos) {
        return floor.isOf(Blocks.FARMLAND)
                || floor.isOf(GrimbralBlocks.TIERRA_SANGRE)
                || floor.isOf(GrimbralBlocks.TIERRA_CENIZA)
                || floor.isIn(BlockTags.DIRT);
    }
}

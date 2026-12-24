package com.fovistudios.grimbralabismo.item;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.List;

public class PlantillaItem extends Item {
    private final String tooltipKey;
    private final Formatting color;

    public PlantillaItem(Settings settings, String tooltipKey, Formatting color) {
        super(settings);
        this.tooltipKey = tooltipKey;
        this.color = color;
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        tooltip.add(Text.translatable(this.tooltipKey).formatted(this.color));
    }
}

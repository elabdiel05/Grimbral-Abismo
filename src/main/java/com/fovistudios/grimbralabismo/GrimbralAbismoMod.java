package com.fovistudios.grimbralabismo;

import com.fovistudios.grimbralabismo.block.GrimbralBlocks;
import com.fovistudios.grimbralabismo.command.GrimbralCommands;
import com.fovistudios.grimbralabismo.item.GrimbralArmorMaterials;
import com.fovistudios.grimbralabismo.effect.GrimbralStatusEffects;
import com.fovistudios.grimbralabismo.event.GrimbralAcidoEvents;
import com.fovistudios.grimbralabismo.item.GrimbralItems;
import com.fovistudios.grimbralabismo.world.GrimbralWorldGen;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GrimbralAbismoMod implements ModInitializer {
    public static final String MOD_ID = "grimbralabismo";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final ItemGroup GRIMBRAL_GROUP = Registry.register(
            Registries.ITEM_GROUP,
            Identifier.of(MOD_ID, "grimbral_tab"),
            FabricItemGroup.builder()
                    .displayName(Text.literal("Grimbral: El Abismo"))
                    .icon(() -> new ItemStack(GrimbralItems.FRAGMENTO_CORAZON))
                    .entries((displayContext, entries) -> {
                        for (Block block : GrimbralBlocks.ALL_BLOCKS) {
                            entries.add(block);
                        }
                        for (Item item : GrimbralItems.ALL_ITEMS) {
                            entries.add(item);
                        }
                    })
                    .build()
    );

    @Override
    public void onInitialize() {
        GrimbralArmorMaterials.init();
        GrimbralStatusEffects.init();
        GrimbralAcidoEvents.init();
        GrimbralItems.init();
        GrimbralBlocks.init();
        GrimbralWorldGen.init();
        GrimbralCommands.init();
        LOGGER.info("Grimbral: El Abismo cargado correctamente (MC 1.21.1, min_y=-256).");
    }
}
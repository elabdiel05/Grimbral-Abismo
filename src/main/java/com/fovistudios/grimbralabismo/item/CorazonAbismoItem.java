package com.fovistudios.grimbralabismo.item;

import com.fovistudios.grimbralabismo.GrimbralAbismoMod;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

import java.util.List;

public class CorazonAbismoItem extends Item {
    public static final Identifier CORAZON_HP_ID =
            Identifier.of(GrimbralAbismoMod.MOD_ID, "corazon_abismo_vida_extra");

    public CorazonAbismoItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient()) {
            MinecraftServer server = world.getServer();
            if (server != null) {
                for (ServerPlayerEntity target : server.getPlayerManager().getPlayerList()) {
                    EntityAttributeInstance attr = target.getAttributeInstance(EntityAttributes.GENERIC_MAX_HEALTH);
                    if (attr != null) {
                        EntityAttributeModifier prev = attr.getModifier(CORAZON_HP_ID);
                        double nextBonus = Math.min(40.0, (prev != null ? prev.value() : 0.0) + 20.0);
                        attr.removeModifier(CORAZON_HP_ID);
                        attr.addTemporaryModifier(new EntityAttributeModifier(
                                CORAZON_HP_ID,
                                nextBonus,
                                EntityAttributeModifier.Operation.ADD_VALUE
                        ));
                    }
                    target.addStatusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, -1, 0, false, true));
                    target.heal(20.0f);
                    world.playSound(null, target.getBlockPos(), SoundEvents.ENTITY_WARDEN_HEARTBEAT, SoundCategory.PLAYERS, 1.0f, 1.0f);
                }
            }
            user.getItemCooldownManager().set(this, 200);
            if (!user.getAbilities().creativeMode) {
                stack.decrement(1);
            }
        }
        return TypedActionResult.success(stack, world.isClient());
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        tooltip.add(Text.translatable("tooltip.grimbralabismo.corazon_abismo").formatted(Formatting.LIGHT_PURPLE));
    }
}
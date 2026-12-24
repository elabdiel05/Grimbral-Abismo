package com.fovistudios.grimbralabismo.network;

import com.fovistudios.grimbralabismo.GrimbralAbismoMod;
import com.fovistudios.grimbralabismo.screen.YunqueDilitioScreenHandler;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record YunqueDilitioRenamePayload(String name) implements CustomPayload {
    public static final CustomPayload.Id<YunqueDilitioRenamePayload> ID =
            new CustomPayload.Id<>(Identifier.of(GrimbralAbismoMod.MOD_ID, "yunque_rename"));

    public static final PacketCodec<RegistryByteBuf, YunqueDilitioRenamePayload> CODEC =
            PacketCodec.tuple(PacketCodecs.STRING, YunqueDilitioRenamePayload::name, YunqueDilitioRenamePayload::new);

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }

    public static void register() {
        PayloadTypeRegistry.playC2S().register(ID, CODEC);
        ServerPlayNetworking.registerGlobalReceiver(ID, (payload, context) ->
                context.server().execute(() -> {
                    if (context.player().currentScreenHandler instanceof YunqueDilitioScreenHandler handler) {
                        handler.setNewItemName(payload.name());
                    }
                })
        );
    }
}

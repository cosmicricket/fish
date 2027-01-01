package com.example.guitarfish;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

// tells the players watching an animal to flash it blue
public record Flash(int id) implements CustomPacketPayload {
    static final CustomPacketPayload.Type<Flash> TYPE =
            new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath("guitarfish", "flash"));
    static final StreamCodec<ByteBuf, Flash> CODEC = ByteBufCodecs.VAR_INT.map(Flash::new, Flash::id);

    @Override
    public CustomPacketPayload.Type<Flash> type() { return TYPE; }
}

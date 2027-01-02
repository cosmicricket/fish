package com.example.guitarfish;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

// a scroll of the glass builder's air distance, sent to the server
public record GlassReach(int step) implements CustomPacketPayload {
    static final CustomPacketPayload.Type<GlassReach> TYPE =
            new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath("guitarfish", "glass_reach"));
    static final StreamCodec<ByteBuf, GlassReach> CODEC = ByteBufCodecs.VAR_INT.map(GlassReach::new, GlassReach::step);

    @Override
    public CustomPacketPayload.Type<GlassReach> type() { return TYPE; }
}

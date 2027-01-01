package com.example.guitarfish;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.neoforge.event.AddPackFindersEvent;

// Lays the natural crown of thorns colours over Hybrid Aquatic's texture.
class StarfishPack {
    static void add(AddPackFindersEvent event) {
        event.addPackFinders(ResourceLocation.fromNamespaceAndPath(GuitarfishMod.ID, "resourcepacks/starfish"),
                PackType.CLIENT_RESOURCES, Component.literal("Natural Starfish and Crustaceans"), PackSource.BUILT_IN, true, Pack.Position.TOP);
    }
}

package com.example.guitarfish;

import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;

// The salmon, trout, cod, gars, puffers, tigerfish and turtles
class NewFish {
    record Kind(String id, float width, float height, int eggBase, int eggSpots, float scale) {
        boolean turtle() { return id.endsWith("turtle"); }
    }

    static final Kind[] KINDS = {
            new Kind("sockeye_salmon", 0.29F, 0.37F, 0xA82A26, 0x56744E, 0.73F),
            new Kind("male_sockeye_salmon", 0.26F, 0.32F, 0xC4201E, 0x467A48, 0.89F),
            new Kind("coho_salmon", 0.34F, 0.43F, 0x34565C, 0xB28086, 1.04F),
            new Kind("chinook_salmon", 0.39F, 0.50F, 0x304642, 0x9AA096, 1.20F),
            new Kind("atlantic_salmon", 0.37F, 0.48F, 0x324656, 0xB2BCC2, 1.14F),
            new Kind("rainbow_trout", 0.17F, 0.21F, 0x4A5E42, 0xCC5C70, 0.51F),
            new Kind("steelhead", 0.21F, 0.27F, 0x3A5664, 0xBC9AA2, 0.64F),
            new Kind("cutthroat_trout", 0.08F, 0.09F, 0x585C34, 0xD64220, 0.22F),
            new Kind("lake_trout", 0.21F, 0.27F, 0x34403C, 0xB8BEA2, 0.64F),
            new Kind("arctic_char", 0.11F, 0.13F, 0x2E4246, 0xD65430, 0.32F),
            new Kind("grayling", 0.20F, 0.25F, 0x5A5C74, 0xC46A48, 0.60F),
            new Kind("sea_trout", 0.32F, 0.40F, 0x404C44, 0xAEB2A2, 0.96F),
            new Kind("golden_dorado", 0.30F, 0.38F, 0xD6A428, 0xE27020, 0.90F),
            new Kind("brycon_hilarii", 0.24F, 0.30F, 0x3A4228, 0xB64422, 0.72F),
            new Kind("atlantic_cod", 0.38F, 0.43F, 0x6C5A32, 0xC4BA98, 1.40F),
            new Kind("haddock", 0.30F, 0.34F, 0x52545E, 0xC8CACC, 1.10F),
            new Kind("pollock", 0.34F, 0.38F, 0x2E3A32, 0x88908A, 1.25F),
            new Kind("goliath_tigerfish", 0.48F, 0.72F, 0x96A29C, 0xDE5822, 1.05F),
            new Kind("longnose_gar", 0.30F, 0.38F, 0x90803E, 0x362C18, 1.07F),
            new Kind("spotted_gar", 0.30F, 0.28F, 0x6A4A32, 0x281C14, 0.80F),
            new Kind("dogface_puffer", 0.74F, 0.55F, 0xD6C8B8, 0xC48A48, 0.71F),
            new Kind("fugu", 0.60F, 0.53F, 0x56503A, 0xECE8E0, 0.68F),
            new Kind("green_sea_turtle", 0.92F, 0.32F, 0x584A36, 0xA09A7A, 0.70F),
            new Kind("loggerhead_sea_turtle", 0.98F, 0.33F, 0x804C26, 0xD6A658, 0.74F),
            new Kind("kemps_ridley_sea_turtle", 0.75F, 0.26F, 0x4C504C, 0xE4DEAC, 0.57F),
            new Kind("hawksbill_sea_turtle", 0.83F, 0.28F, 0x86421C, 0xD8AA6C, 0.63F),
            new Kind("olive_ridley_sea_turtle", 0.79F, 0.27F, 0x727238, 0xB2AE70, 0.60F),
            new Kind("leatherback_sea_turtle", 1.56F, 0.53F, 0x2C323E, 0xD6DADE, 1.18F),
            new Kind("baby_sea_turtle", 0.28F, 0.14F, 0x36405A, 0xCECABA, 0.14F),
            new Kind("thornback_ray", 0.70F, 0.20F, 0xFFFFFF, 0xFFFFFF, 1.20F),
            new Kind("black_diamond_ray", 0.70F, 0.20F, 0x1D1C20, 0xECEAE0, 1.00F),
            // reef fish on Hybrid Aquatic body shapes, with their own egg pictures (white = no tint)
            new Kind("emperor_angelfish", 0.40F, 0.35F, 0xFFFFFF, 0xFFFFFF, 1.00F),
            new Kind("copperband_butterflyfish", 0.34F, 0.30F, 0xFFFFFF, 0xFFFFFF, 0.85F),
            new Kind("foxface_rabbitfish", 0.36F, 0.32F, 0xFFFFFF, 0xFFFFFF, 0.90F),
            new Kind("sailfin_tang", 0.40F, 0.35F, 0xFFFFFF, 0xFFFFFF, 1.00F),
            new Kind("moorish_idol", 0.38F, 0.33F, 0xFFFFFF, 0xFFFFFF, 0.95F),
            new Kind("garibaldi", 0.41F, 0.41F, 0xFFFFFF, 0xFFFFFF, 1.35F),
            new Kind("napoleon_wrasse", 0.90F, 0.72F, 0xFFFFFF, 0xFFFFFF, 1.80F),
            new Kind("blue_green_chromis", 0.30F, 0.25F, 0xFFFFFF, 0xFFFFFF, 1.10F),
            new Kind("blue_chromis", 0.30F, 0.25F, 0xFFFFFF, 0xFFFFFF, 1.10F),
            new Kind("pink_anthias", 0.32F, 0.27F, 0xFFFFFF, 0xFFFFFF, 1.15F),
            new Kind("cabezon", 0.60F, 0.40F, 0xFFFFFF, 0xFFFFFF, 1.50F),
            new Kind("flying_gurnard", 0.55F, 0.35F, 0xFFFFFF, 0xFFFFFF, 1.30F),
            new Kind("tidepool_sculpin", 0.35F, 0.22F, 0xFFFFFF, 0xFFFFFF, 0.70F),
            new Kind("banggai_cardinalfish", 0.30F, 0.30F, 0xFFFFFF, 0xFFFFFF, 1.00F),
            new Kind("firefish", 0.30F, 0.25F, 0xFFFFFF, 0xFFFFFF, 1.00F),
            new Kind("royal_gramma", 0.35F, 0.30F, 0xFFFFFF, 0xFFFFFF, 1.00F),
            new Kind("pajama_cardinalfish", 0.30F, 0.30F, 0xFFFFFF, 0xFFFFFF, 1.00F),
            new Kind("lamprey", 0.40F, 0.22F, 0xFFFFFF, 0xFFFFFF, 1.00F),
            new Kind("blue_ribbon_eel", 0.58F, 0.30F, 0xFFFFFF, 0xFFFFFF, 1.00F),
            new Kind("zebra_moray", 0.58F, 0.30F, 0xFFFFFF, 0xFFFFFF, 1.00F)
    };

    static final Map<Kind, DeferredHolder<EntityType<?>, EntityType<Swimmer>>> TYPES = new LinkedHashMap<>();

    static void register(IEventBus bus) {
        for (Kind kind : KINDS) {
            EntityType.EntityFactory<Swimmer> factory = kind.turtle() ? SwimTurtle::new
                    : kind.id().equals("blue_ribbon_eel") || kind.id().equals("zebra_moray") ? Eel::new
                    : ReefFish.body(kind.id()) != null ? ReefFish::new : Swimmer::new;
            DeferredHolder<EntityType<?>, EntityType<Swimmer>> type = GuitarfishMod.ENTITIES.register(kind.id(),
                    () -> EntityType.Builder.of(factory, MobCategory.WATER_AMBIENT)
                            .sized(kind.width(), kind.height()).build(kind.id()));
            GuitarfishMod.ITEMS.register(kind.id() + "_spawn_egg",
                    () -> new DeferredSpawnEggItem(type, kind.eggBase(), kind.eggSpots(), new net.minecraft.world.item.Item.Properties()));
            TYPES.put(kind, type);
        }
        bus.addListener((EntityAttributeCreationEvent e) ->
                TYPES.forEach((kind, type) -> e.put(type.get(), (ReefFish.body(kind.id()) != null
                        ? ReefFish.attributes(kind.id()) : Guitarfish.createAttributes()).build())));
    }
}

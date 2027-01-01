package com.example.guitarfish;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;

// Hybrid Aquatic's corydoras at a little over half their size, and their plecos brought down too
class SmallCory {
    private static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath(GuitarfishMod.ID, "small_cory");

    static void join(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide() || !(event.getEntity() instanceof LivingEntity living)) return;
        var type = BuiltInRegistries.ENTITY_TYPE.getKey(living.getType());
        if (!type.getNamespace().equals("hybrid_aquatic") || !type.getPath().equals("corydora") && !type.getPath().equals("pleco")) return;
        AttributeInstance scale = living.getAttribute(Attributes.SCALE);
        // on top of whatever size it has been given, and only once
        if (scale != null) {
            scale.addOrReplacePermanentModifier(new AttributeModifier(ID, type.getPath().equals("pleco") ? -0.35D : -0.25D, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
        }
    }
}

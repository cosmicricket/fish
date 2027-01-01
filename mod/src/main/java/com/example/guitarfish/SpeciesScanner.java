package com.example.guitarfish;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

// hold it and look at an animal from any mod to read what it is
class SpeciesScanner extends ToolItem {
    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity holder, int slot, boolean selected) {
        if (level.isClientSide || !selected || level.getGameTime() % 4 != 0 || !(holder instanceof ServerPlayer player)) return;
        if (aimed(player, e -> e instanceof Mob) instanceof Mob mob) tell(player, name(mob));
    }

    // a click writes it into the chat to keep
    @Override
    void left(ServerPlayer player, ItemStack stack) {
        if (!(aimed(player, e -> e instanceof Mob) instanceof Mob mob)) return;
        String mod = BuiltInRegistries.ENTITY_TYPE.getKey(mob.getType()).getNamespace();
        player.sendSystemMessage(Component.literal(name(mob)).withStyle(net.minecraft.ChatFormatting.AQUA)
                .append(Component.literal("  (" + mod + ")").withStyle(net.minecraft.ChatFormatting.GRAY)));
    }

    private static String name(Mob mob) {
        String species = HybridVariants.species(mob);
        return mob.hasCustomName() ? mob.getName().getString() + ", " + species : species;
    }

    @Override
    String help() { return "Look at an animal to name it. Left click: save the name to chat."; }
}

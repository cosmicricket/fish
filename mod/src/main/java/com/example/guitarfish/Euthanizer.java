package com.example.guitarfish;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;

// left click: the animal is killed at once, even one that cannot take damage
class Euthanizer extends ToolItem {
    @Override
    void left(ServerPlayer player, ItemStack stack) {
        if (!(aimed(player, e -> e instanceof Mob) instanceof Mob mob) || !mob.isAlive()) return;
        if (mob.distanceToSqr(player) > 30.0D * 30.0D) return;
        String name = mob.getName().getString();
        StunStick.release(mob);
        PenLeash.free(mob);
        mob.kill();
        tell(player, "Put down " + name);
    }

    @Override
    String help() { return "Left click: kills the animal at once."; }
}

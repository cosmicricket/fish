package com.example.guitarfish;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.event.entity.living.MobDespawnEvent;

// left click: nothing within 20 blocks will despawn or take damage
class KeeperBell extends ToolItem {
    @Override
    void left(ServerPlayer player, ItemStack stack) {
        var near = player.level().getEntitiesOfClass(Mob.class, player.getBoundingBox().inflate(20.0D),
                m -> m.distanceToSqr(player) <= 400.0D);
        near.forEach(mob -> {
            if (mob.getPersistentData().contains(StunStick.HELD)) mob.getPersistentData().putBoolean(StunStick.HELD, true);
            mob.setPersistenceRequired();
            mob.setInvulnerable(true);
            Peace.calm(mob);
        });
        player.playNotifySound(SoundEvents.BELL_BLOCK, net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 1.2F);
        player.sendSystemMessage(Component.literal("Set " + near.size() + " animals within 20 blocks to never despawn, take damage or attack")
                .withStyle(net.minecraft.ChatFormatting.GREEN));
    }

    // right click: freeze and protect everything within 32 blocks; right click again to let them all go
    @Override
    void right(ServerPlayer player, ItemStack stack) {
        var around = player.level().getEntitiesOfClass(Mob.class, player.getBoundingBox().inflate(48.0D));
        var held = around.stream().filter(m -> m.getPersistentData().contains(StunStick.HELD)).toList();
        if (!held.isEmpty()) {
            held.forEach(StunStick::release);
            tell(player, "Unfroze " + held.size());
            return;
        }
        int count = 0;
        // every animal around, in view or not, behind glass or not
        for (Mob mob : around) {
            if (!mob.isAlive() || mob.distanceToSqr(player) > RANGE * RANGE) continue;
            mob.getPersistentData().putBoolean(StunStick.HELD, mob.isInvulnerable());
            mob.setInvulnerable(true);
            StunStick.freeze(mob);
            count++;
        }
        tell(player, "Froze " + count);
    }

    // nothing the bell is holding can despawn
    static void despawn(MobDespawnEvent event) {
        if (event.getEntity().getPersistentData().contains(StunStick.HELD)) event.setResult(MobDespawnEvent.Result.DENY);
    }

    @Override
    String help() { return "Left click: protect everything within 20 blocks for good. Right click: freeze everything within 32 blocks, again to unfreeze."; }
}

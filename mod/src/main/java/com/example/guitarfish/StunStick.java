package com.example.guitarfish;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;

// Left click freezes a mob where it is, right click lets it go. Long reach, no damage.
public class StunStick extends ToolItem {
    private static final String KEY = "guitarfish_stun";
    static final String HELD = "guitarfish_held";      // frozen by the bell; holds whether it was invulnerable before

    static DeferredItem<StunStick> ITEM;
    static DeferredHolder<EntityType<?>, EntityType<StunBolt>> BOLT;

    static void register(IEventBus bus) {
        ITEM = GuitarfishMod.ITEMS.register("stun_stick", StunStick::new);
        BOLT = GuitarfishMod.ENTITIES.register("stun_bolt", () -> EntityType.Builder.<StunBolt>of(StunBolt::new, MobCategory.MISC)
                .sized(0.3F, 0.3F).clientTrackingRange(4).updateInterval(5).build("stun_bolt"));
        bus.addListener((BuildCreativeModeTabContentsEvent e) -> {
            if (e.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) e.accept(ITEM.get());
        });
        net.neoforged.neoforge.common.NeoForge.EVENT_BUS.addListener(StunStick::hold);
    }

    static boolean frozen(Mob mob) { return mob.getPersistentData().contains(KEY); }

    static void freeze(Mob mob) {
        var data = mob.getPersistentData();
        if (!data.contains(KEY)) {
            var held = new CompoundTag();
            held.putDouble("x", mob.getX());
            held.putDouble("y", mob.getY());
            held.putDouble("z", mob.getZ());
            held.putFloat("yaw", mob.getYRot());
            held.putBoolean("noai", mob.isNoAi());
            data.put(KEY, held);
            mob.setNoAi(true);
            mob.setDeltaMovement(Vec3.ZERO);
        }
        PacketDistributor.sendToPlayersTrackingEntity(mob, new Flash(mob.getId()));
        mob.playSound(SoundEvents.AMETHYST_BLOCK_CHIME, 1.0F, 1.6F);
    }

    static void release(Mob mob) {
        var data = mob.getPersistentData();
        if (data.contains(HELD)) {                 // the bell's protection ends with the freeze
            mob.setInvulnerable(data.getBoolean(HELD));
            data.remove(HELD);
        }
        if (!data.contains(KEY)) return;
        mob.setNoAi(data.getCompound(KEY).getBoolean("noai"));
        data.remove(KEY);
        mob.playSound(SoundEvents.AMETHYST_BLOCK_CHIME, 1.0F, 0.8F);
    }

    // still used by the old bolt
    static void toggle(net.minecraft.world.entity.Entity target) {
        if (target instanceof Mob mob && !mob.level().isClientSide) {
            if (frozen(mob)) release(mob); else freeze(mob);
        }
    }

    @Override
    void left(ServerPlayer player, ItemStack stack) {
        if (aimed(player, e -> e instanceof Mob) instanceof Mob mob) freeze(mob);
    }

    @Override
    void right(ServerPlayer player, ItemStack stack) {
        if (aimed(player, e -> e instanceof Mob m && frozen(m)) instanceof Mob mob) release(mob);
    }

    @Override
    String help() { return "Left click: freeze. Right click: unfreeze."; }

    // some animals move themselves even without AI, so a frozen one is kept on its spot
    private static void hold(EntityTickEvent.Post event) {
        if (!(event.getEntity() instanceof Mob mob) || mob.level().isClientSide) return;
        var data = mob.getPersistentData();
        if (!data.contains(KEY)) return;
        var held = data.getCompound(KEY);
        double x = held.getDouble("x"), y = held.getDouble("y"), z = held.getDouble("z");
        // moved a long way on purpose, by a teleport: hold it at the new place
        if (mob.distanceToSqr(x, y, z) > 4.0D) {
            held.putDouble("x", mob.getX());
            held.putDouble("y", mob.getY());
            held.putDouble("z", mob.getZ());
            return;
        }
        float yaw = held.getFloat("yaw");
        mob.setPos(x, y, z);
        mob.setDeltaMovement(Vec3.ZERO);
        mob.setYRot(yaw);
        mob.yBodyRot = yaw;
        mob.yHeadRot = yaw;
        mob.setXRot(0.0F);
    }
}

package com.example.guitarfish;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;

// Tap a mob to freeze it where it is, or hold use to draw and shoot a bolt that does the same.
// A second tap or bolt lets it go. Nothing is hurt or pushed.
public class StunStick extends Item {
    private static final String KEY = "guitarfish_stun";

    static DeferredItem<StunStick> ITEM;
    static DeferredHolder<EntityType<?>, EntityType<StunBolt>> BOLT;

    StunStick(Properties properties) { super(properties); }

    static void register(IEventBus bus) {
        ITEM = GuitarfishMod.ITEMS.register("stun_stick", () -> new StunStick(new Item.Properties().stacksTo(1)));
        BOLT = GuitarfishMod.ENTITIES.register("stun_bolt", () -> EntityType.Builder.<StunBolt>of(StunBolt::new, MobCategory.MISC)
                .sized(0.3F, 0.3F).clientTrackingRange(4).updateInterval(5).build("stun_bolt"));
        bus.addListener((BuildCreativeModeTabContentsEvent e) -> {
            if (e.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) e.accept(ITEM.get());
        });
        net.neoforged.neoforge.common.NeoForge.EVENT_BUS.addListener(StunStick::hold);
    }

    // freeze a mob, or let a frozen one go
    static void toggle(Entity target) {
        if (!(target instanceof Mob mob) || mob.level().isClientSide) return;
        var data = mob.getPersistentData();
        if (data.contains(KEY)) {
            mob.setNoAi(data.getCompound(KEY).getBoolean("noai"));
            data.remove(KEY);
        } else {
            var held = new net.minecraft.nbt.CompoundTag();
            held.putDouble("x", mob.getX());
            held.putDouble("y", mob.getY());
            held.putDouble("z", mob.getZ());
            held.putFloat("yaw", mob.getYRot());
            held.putBoolean("noai", mob.isNoAi());
            data.put(KEY, held);
            mob.setNoAi(true);
            mob.setDeltaMovement(Vec3.ZERO);
        }
        mob.playSound(net.minecraft.sounds.SoundEvents.AMETHYST_BLOCK_CHIME, 1.0F, data.contains(KEY) ? 1.6F : 0.8F);
    }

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

    // the tap: returning true stops the usual attack, so there is no damage or knockback
    @Override
    public boolean onLeftClickEntity(ItemStack stack, Player player, Entity entity) {
        toggle(entity);
        return true;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        player.startUsingItem(hand);
        return InteractionResultHolder.consume(player.getItemInHand(hand));
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) { return UseAnim.BOW; }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity user) { return 72000; }

    @Override
    public void releaseUsing(ItemStack stack, Level level, LivingEntity user, int timeLeft) {
        float power = BowItem.getPowerForTime(getUseDuration(stack, user) - timeLeft);
        if (power < 0.1F || level.isClientSide) return;
        StunBolt bolt = new StunBolt(BOLT.get(), user, level);
        bolt.shootFromRotation(user, user.getXRot(), user.getYRot(), 0.0F, power * 3.0F, 0.0F);
        level.addFreshEntity(bolt);
    }
}

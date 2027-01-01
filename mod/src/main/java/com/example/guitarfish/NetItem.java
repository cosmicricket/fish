package com.example.guitarfish;

import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

// Carries up to ten animals from any mod. Let out again, they never despawn and cannot be hurt.
class NetItem extends ToolItem {
    private static final int HOLDS = 10;
    private static final String SAFE = "guitarfish_safe";

    // netted animals take no damage, except from players and from kill commands or the euthanizer
    static void protect(net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent event) {
        if (!event.getEntity().getPersistentData().getBoolean(SAFE)) return;
        if (event.getSource().getEntity() instanceof net.minecraft.world.entity.player.Player) return;
        if (event.getSource().is(net.minecraft.tags.DamageTypeTags.BYPASSES_INVULNERABILITY)) return;
        event.setCanceled(true);
    }

    private static ListTag inside(ItemStack stack) {
        return stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getList("mobs", Tag.TAG_COMPOUND);
    }

    private static void keep(ItemStack stack, ListTag mobs) {
        CompoundTag tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        tag.put("mobs", mobs);
        CustomData.set(DataComponents.CUSTOM_DATA, stack, tag);
    }

    @Override
    void left(ServerPlayer player, ItemStack stack) {
        if (!(aimed(player, e -> e instanceof Mob) instanceof Mob mob) || !mob.isAlive()) return;
        ListTag mobs = inside(stack);
        if (mobs.size() >= HOLDS) {
            tell(player, "The net is full");
            return;
        }
        mob.stopRiding();
        mob.ejectPassengers();
        StunStick.release(mob);
        PenLeash.free(mob);
        CompoundTag saved = new CompoundTag();
        if (!mob.save(saved)) return;
        mobs.add(saved);
        keep(stack, mobs);
        String name = mob.getName().getString();
        mob.discard();
        player.playNotifySound(SoundEvents.ITEM_PICKUP, net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 0.8F);
        tell(player, "Netted " + name + " (" + mobs.size() + "/" + HOLDS + ")");
    }

    @Override
    void right(ServerPlayer player, ItemStack stack) {
        ListTag mobs = inside(stack);
        if (mobs.isEmpty()) {
            tell(player, "The net is empty");
            return;
        }
        BlockHitResult hit = block(player);
        Vec3 at = hit != null
                ? Vec3.atBottomCenterOf(hit.getBlockPos().relative(hit.getDirection()))
                : player.getEyePosition().add(player.getViewVector(1.0F).scale(4.0D));
        ListTag left = new ListTag();
        int out = 0;
        for (int i = 0; i < mobs.size(); i++) {
            CompoundTag saved = mobs.getCompound(i);
            Entity made = EntityType.create(saved, player.level()).orElse(null);
            if (made == null) {
                left.add(saved);
                continue;
            }
            made.moveTo(at.x, at.y, at.z, made.getYRot(), 0.0F);
            made.getPersistentData().putBoolean(SAFE, true);
            if (made instanceof Mob mob) {
                mob.setPersistenceRequired();
                Peace.calm(mob);
            }
            if (player.serverLevel().addFreshEntity(made)) out++; else left.add(saved);
        }
        keep(stack, left);
        player.playNotifySound(SoundEvents.BUCKET_EMPTY_FISH, net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 1.0F);
        tell(player, "Let out " + out);
    }

    @Override
    public boolean isFoil(ItemStack stack) { return !inside(stack).isEmpty(); }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, java.util.List<net.minecraft.network.chat.Component> lines,
            net.minecraft.world.item.TooltipFlag flag) {
        super.appendHoverText(stack, context, lines, flag);
        lines.add(net.minecraft.network.chat.Component.literal("Holding " + inside(stack).size() + "/" + HOLDS));
    }

    @Override
    String help() { return "Left click: net an animal. Right click: let them all out."; }
}

package com.example.guitarfish;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

// Pens one animal inside a box drawn between two blocks. No barrier blocks needed.
class PenLeash extends ToolItem {
    private static final String KEY = "guitarfish_pen";
    private static final Map<UUID, UUID> CHOSEN = new HashMap<>();
    private static final Map<UUID, BlockPos> CORNER = new HashMap<>();

    @Override
    void left(ServerPlayer player, ItemStack stack) {
        UUID who = player.getUUID();
        if (!CHOSEN.containsKey(who) || player.isShiftKeyDown()) {
            if (aimed(player, e -> e instanceof Mob) instanceof Mob mob) {
                CHOSEN.put(who, mob.getUUID());
                CORNER.remove(who);
                player.playNotifySound(SoundEvents.LEASH_KNOT_PLACE, net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 1.0F);
                tell(player, "Picked " + mob.getName().getString() + ". Left click the first corner.");
            }
            return;
        }
        BlockPos corner = corner(player);
        if (corner != null) {
            CORNER.put(who, corner);
            tell(player, "First corner set. Right click the opposite corner.");
        }
    }

    @Override
    void right(ServerPlayer player, ItemStack stack) {
        UUID who = player.getUUID();
        UUID chosen = CHOSEN.get(who);
        BlockPos first = CORNER.get(who);
        if (chosen == null) {
            if (aimed(player, e -> e instanceof Mob m && m.getPersistentData().contains(KEY)) instanceof Mob mob) {
                free(mob);
                tell(player, mob.getName().getString() + " is off the leash");
            } else {
                tell(player, "Left click an animal first");
            }
            return;
        }
        BlockPos second = corner(player);
        if (first == null || second == null) {
            tell(player, "Left click the first corner");
            return;
        }
        Entity found = player.serverLevel().getEntity(chosen);
        CHOSEN.remove(who);
        CORNER.remove(who);
        if (!(found instanceof Mob mob)) {
            tell(player, "That animal is gone");
            return;
        }
        CompoundTag pen = new CompoundTag();
        pen.putInt("x0", Math.min(first.getX(), second.getX()));
        pen.putInt("y0", Math.min(first.getY(), second.getY()));
        pen.putInt("z0", Math.min(first.getZ(), second.getZ()));
        pen.putInt("x1", Math.max(first.getX(), second.getX()) + 1);
        pen.putInt("y1", Math.max(first.getY(), second.getY()) + 1);
        pen.putInt("z1", Math.max(first.getZ(), second.getZ()) + 1);
        pen.putString("dim", mob.level().dimension().location().toString());
        mob.getPersistentData().put(KEY, pen);
        mob.setPersistenceRequired();
        AABB box = box(pen);
        if (!box.contains(mob.position())) {
            Vec3 middle = box.getCenter();
            mob.stopRiding();
            mob.moveTo(middle.x, Math.max(box.minY, middle.y - mob.getBbHeight() / 2.0F), middle.z, mob.getYRot(), 0.0F);
            mob.setDeltaMovement(Vec3.ZERO);
        }
        player.playNotifySound(SoundEvents.LEASH_KNOT_PLACE, net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 1.4F);
        tell(player, mob.getName().getString() + " is penned");
    }

    // a full block means the space against the face clicked; glass, backdrops and the like mean their own space
    private static BlockPos corner(ServerPlayer player) {
        BlockHitResult hit = block(player);
        if (hit == null) return null;
        BlockPos pos = hit.getBlockPos();
        return player.level().getBlockState(pos).isSolidRender(player.level(), pos) ? pos.relative(hit.getDirection()) : pos;
    }

    private static AABB box(CompoundTag pen) {
        return new AABB(pen.getInt("x0"), pen.getInt("y0"), pen.getInt("z0"), pen.getInt("x1"), pen.getInt("y1"), pen.getInt("z1"));
    }

    static void free(Mob mob) { mob.getPersistentData().remove(KEY); }

    static void hold(EntityTickEvent.Post event) {
        if (!(event.getEntity() instanceof Mob mob) || mob.level().isClientSide) return;
        if (!mob.getPersistentData().contains(KEY)) return;
        CompoundTag pen = mob.getPersistentData().getCompound(KEY);
        if (!pen.getString("dim").equals(mob.level().dimension().location().toString())) return;
        AABB box = box(pen);
        double half = mob.getBbWidth() / 2.0D;
        double x = within(mob.getX(), box.minX + half, box.maxX - half);
        double z = within(mob.getZ(), box.minZ + half, box.maxZ - half);
        double y = mob.getY() < box.minY ? box.minY : Math.min(mob.getY(), Math.max(box.minY, box.maxY - mob.getBbHeight()));
        boolean offX = x != mob.getX(), offY = y != mob.getY(), offZ = z != mob.getZ();
        if (!offX && !offY && !offZ) return;
        Vec3 v = mob.getDeltaMovement();
        mob.getNavigation().stop();
        mob.moveTo(x, y, z, mob.getYRot() + (offX || offZ ? 180.0F : 0.0F), mob.getXRot());
        mob.setDeltaMovement(offX ? -v.x * 0.5D : v.x, offY ? 0.0D : v.y, offZ ? -v.z * 0.5D : v.z);
    }

    private static double within(double v, double low, double high) {
        return low > high ? (low + high) / 2.0D : Math.max(low, Math.min(high, v));
    }

    @Override
    String help() { return "Left click an animal, left click a corner, right click the other corner. Right click a penned animal to free it."; }
}

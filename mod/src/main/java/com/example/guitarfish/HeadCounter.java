package com.example.guitarfish;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

class HeadCounter extends ToolItem {
    @Override
    void left(ServerPlayer player, ItemStack stack) {
        List<Mob> near = player.level().getEntitiesOfClass(Mob.class, player.getBoundingBox().inflate(20.0D),
                m -> m.distanceToSqr(player) <= 400.0D);
        report(player, near, "within 20 blocks");
    }

    private static final int MOST = 3_000_000;

    @Override
    void right(ServerPlayer player, ItemStack stack) {
        Level level = player.level();
        BlockPos start = null;
        boolean wet = false;
        if (aimed(player, e -> e instanceof Mob) instanceof Mob mob) {
            start = mob.blockPosition();
            wet = !level.getFluidState(start).isEmpty();
        }
        if (!wet) {
            // follow the line of sight through the glass to the first water
            Vec3 eye = player.getEyePosition(), look = player.getViewVector(1.0F);
            for (double d = 0.0D; d <= RANGE; d += 0.2D) {
                BlockPos pos = BlockPos.containing(eye.add(look.scale(d)));
                if (!level.getFluidState(pos).isEmpty()) {
                    start = pos;
                    wet = true;
                    break;
                }
            }
        }
        if (start == null) {
            BlockHitResult hit = block(player);
            if (hit != null) start = hit.getBlockPos().relative(hit.getDirection());
        }
        if (start == null) return;

        // a tank of water is followed every way through its water, a dry pen sideways and down
        Direction[] ways = wet ? Direction.values()
                : new Direction[] { Direction.DOWN, Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST };
        LongOpenHashSet space = new LongOpenHashSet();
        LongArrayFIFOQueue queue = new LongArrayFIFOQueue();
        space.add(start.asLong());
        queue.enqueue(start.asLong());
        AABB around = new AABB(start);
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos(), next = new BlockPos.MutableBlockPos();
        int minX = start.getX(), minY = start.getY(), minZ = start.getZ(), maxX = minX, maxY = minY, maxZ = minZ;
        while (!queue.isEmpty()) {
            pos.set(queue.dequeueLong());
            BlockState state = level.getBlockState(pos);
            for (Direction d : ways) {
                next.setWithOffset(pos, d);
                if (space.contains(next.asLong()) || level.isOutsideBuildHeight(next) || !level.isLoaded(next)) continue;
                BlockState there = level.getBlockState(next);
                boolean into = wet ? !there.getFluidState().isEmpty() : TankFill.open(there);
                if (!into || TankFill.blocked(state, there, d)) continue;
                space.add(next.asLong());
                queue.enqueue(next.asLong());
                minX = Math.min(minX, next.getX());
                minY = Math.min(minY, next.getY());
                minZ = Math.min(minZ, next.getZ());
                maxX = Math.max(maxX, next.getX());
                maxY = Math.max(maxY, next.getY());
                maxZ = Math.max(maxZ, next.getZ());
            }
            if (space.size() > MOST) {
                tell(player, "That space is not closed in. Left click counts around you.");
                return;
            }
        }
        around = new AABB(minX, minY, minZ, maxX + 1, maxY + 1, maxZ + 1).inflate(1.0D);
        report(player, level.getEntitiesOfClass(Mob.class, around, m ->
                space.contains(BlockPos.containing(m.getX(), m.getY() + 0.05D, m.getZ()).asLong())
                || space.contains(BlockPos.containing(m.getX(), m.getY() + m.getBbHeight() / 2.0F, m.getZ()).asLong())
                || space.contains(BlockPos.containing(m.getX(), m.getY() - 0.9D, m.getZ()).asLong())), "in this tank");
    }

    private static void report(ServerPlayer player, List<Mob> mobs, String where) {
        Map<String, Integer> counts = new TreeMap<>();
        for (Mob mob : mobs) counts.merge(mob.getName().getString(), 1, Integer::sum);
        player.sendSystemMessage(Component.literal(mobs.size() + " animals " + where)
                .withStyle(net.minecraft.ChatFormatting.AQUA));
        counts.forEach((name, n) -> player.sendSystemMessage(Component.literal("  " + n + " x " + name)));
    }

    @Override
    String help() { return "Left click: count around you. Right click: count one tank."; }
}

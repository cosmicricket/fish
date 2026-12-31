package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

// Part of the glass itself: no creature may pass over a glass wall, at any height near it,
// even when the tank is open on top.
class StayIn {
    private static final int LOOK_DOWN = 6;

    static void init() { NeoForge.EVENT_BUS.addListener(StayIn::tick); }

    private static void tick(EntityTickEvent.Post event) {
        // every creature, from this mod or any other; only players can get across
        if (!(event.getEntity() instanceof LivingEntity mob) || mob instanceof Player) return;
        Level level = mob.level();
        if (level.isClientSide || mob.isPassenger()) return;

        double dx = mob.getX() - mob.xo, dz = mob.getZ() - mob.zo;
        if (dx * dx + dz * dz > 2.25D) return;            // teleported, not swimming
        int x0 = Mth.floor(mob.xo), z0 = Mth.floor(mob.zo), x1 = Mth.floor(mob.getX()), z1 = Mth.floor(mob.getZ());
        int y = Mth.floor(mob.getY());
        boolean stopX = x1 != x0 && walled(level, x0, y, z0, x1 > x0 ? Direction.EAST : Direction.WEST);
        boolean stopZ = z1 != z0 && walled(level, stopX ? x0 : x1, y, z0, z1 > z0 ? Direction.SOUTH : Direction.NORTH);
        if (!stopX && !stopZ) return;
        Vec3 v = mob.getDeltaMovement();
        mob.setPos(stopX ? mob.xo : mob.getX(), mob.getY(), stopZ ? mob.zo : mob.getZ());
        mob.setDeltaMovement(stopX ? -v.x * 0.5D : v.x, v.y, stopZ ? -v.z * 0.5D : v.z);
        mob.setYRot(mob.getYRot() + 180.0F);
    }

    // is there glass on the boundary leading this way, level with the animal or below it
    private static boolean walled(Level level, int x, int y, int z, Direction way) {
        BlockPos.MutableBlockPos here = new BlockPos.MutableBlockPos(), next = new BlockPos.MutableBlockPos();
        for (int down = 0; down <= LOOK_DOWN; down++) {
            here.set(x, y - down, z);
            next.setWithOffset(here, way);
            BlockState a = level.getBlockState(here), b = level.getBlockState(next);
            if (wall(a, way) || wall(b, way.getOpposite())) return true;
            // solid ground underneath: whatever is further down belongs to another tank
            if (a.isSolidRender(level, here)) return false;
        }
        return false;
    }

    private static boolean wall(BlockState state, Direction side) {
        if (state.getBlock() instanceof TankGlassBlock) return !state.getValue(PipeBlock.PROPERTY_BY_DIRECTION.get(side));
        if (state.getBlock() instanceof ThinGlassBlock || state.getBlock() instanceof FramedGlassBlock) {
            return state.getValue(PipeBlock.PROPERTY_BY_DIRECTION.get(side));
        }
        return false;
    }
}

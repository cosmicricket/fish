package com.example.guitarfish;

import java.util.EnumSet;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

// looks for a surface in some direction, swims to it and holds on for a while
class OctopusClingGoal extends Goal {
    private final GiantOctopus octopus;
    private Direction side;
    private Vec3 spot;
    private int time, next;

    OctopusClingGoal(GiantOctopus octopus) {
        this.octopus = octopus;
        setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        next = 60 + octopus.getRandom().nextInt(100);
    }

    // half the animal's size measured toward that side
    private double half(Direction d) {
        return d.getAxis().isVertical() ? octopus.getBbHeight() / 2.0D : octopus.getBbWidth() / 2.0D;
    }

    private Vec3 centre() { return octopus.position().add(0.0D, octopus.getBbHeight() / 2.0D, 0.0D); }

    private BlockHitResult look(Direction d, double reach) {
        Vec3 from = centre();
        Vec3 to = from.add(d.getStepX() * reach, d.getStepY() * reach, d.getStepZ() * reach);
        return octopus.level().clip(new ClipContext(from, to, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, octopus));
    }

    @Override
    public boolean canUse() {
        if (octopus.tickCount < next || !octopus.isInWater()) return false;
        next = octopus.tickCount + 20;
        Direction d = Direction.from3DDataValue(octopus.getRandom().nextInt(6));
        BlockHitResult hit = look(d, 8.0D);
        if (hit.getType() == HitResult.Type.MISS || hit.getDirection() != d.getOpposite()) return false;
        side = d;
        double back = half(d) + 0.01D;
        spot = hit.getLocation().subtract(d.getStepX() * back, d.getStepY() * back, d.getStepZ() * back);
        return true;
    }

    @Override
    public void start() {
        time = 0;
        octopus.getNavigation().stop();
    }

    @Override
    public boolean canContinueToUse() {
        if (!octopus.isInWater() || octopus.hurtTime > 0) return false;
        if (octopus.cling() == null) return time < 200;
        return time > 0 && look(side, half(side) + 0.25D).getType() != HitResult.Type.MISS;
    }

    @Override
    public boolean requiresUpdateEveryTick() { return true; }

    @Override
    public void tick() {
        if (octopus.cling() != null) {
            time--;
            return;
        }
        time++;
        if (centre().distanceToSqr(spot) < 0.36D) {
            octopus.setPos(spot.x, spot.y - octopus.getBbHeight() / 2.0D, spot.z);
            octopus.setDeltaMovement(Vec3.ZERO);
            octopus.setCling(side);
            // fifteen to forty seconds on the spot
            time = 900 + octopus.getRandom().nextInt(1200);
        } else {
            octopus.getMoveControl().setWantedPosition(spot.x, spot.y - octopus.getBbHeight() / 2.0D, spot.z, 1.0D);
        }
    }

    @Override
    public void stop() {
        if (octopus.cling() != null) {
            octopus.setDeltaMovement(-side.getStepX() * 0.1D, -side.getStepY() * 0.1D, -side.getStepZ() * 0.1D);
            octopus.setCling(null);
        }
        next = octopus.tickCount + 100 + octopus.getRandom().nextInt(200);
    }
}

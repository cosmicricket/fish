package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

// The walking shark: hugs the bed in water, breathes air, and crawls about on its fins on land
public class EpauletteShark extends Guitarfish {
    private float way;
    private int wayTime, restTime, dryTime, climbTime;

    public EpauletteShark(EntityType<? extends EpauletteShark> type, Level level) { super(type, level); }

    @Override
    protected boolean staysOnBottom() { return true; }

    @Override
    protected void registerGoals() {
        registerFloorGoals(1600);
    }

    // never runs out of breath out of water
    @Override
    protected void handleAirSupply(int air) {
        setAirSupply(getMaxAirSupply());
    }

    @Override
    public void aiStep() {
        // the vanilla fish only flops when it thinks it has just landed
        if (!isInWater()) verticalCollision = false;
        super.aiStep();
        if (level().isClientSide || isNoAi() || isPassenger()) return;
        if (isInWater()) {
            dryTime = 0;
            climbOut();
        } else {
            walk();
        }
    }

    private void walk() {
        dryTime++;
        if (climbTime > 0) {
            climbTime--;
        } else if (--wayTime <= 0) {
            wayTime = 60 + random.nextInt(160);
            way = getYRot() + (random.nextFloat() - 0.5F) * 150.0F;
            if (random.nextInt(3) == 0) restTime = 60 + random.nextInt(140);
            // after a while ashore it heads back to the nearest water
            BlockPos water = dryTime > 600 ? nearestWater() : null;
            if (water != null) {
                way = (float) (Mth.atan2(water.getZ() + 0.5D - getZ(), water.getX() + 0.5D - getX()) * Mth.RAD_TO_DEG) - 90.0F;
                restTime = 0;
            }
        }
        if (horizontalCollision && climbTime <= 0 && onGround()) way += 90.0F;
        float yaw = Mth.approachDegrees(getYRot(), way, 3.0F);
        setYRot(yaw);
        yBodyRot = yaw;
        yHeadRot = yaw;
        if (restTime > 0) {
            restTime--;
            return;
        }
        float r = yaw * Mth.DEG_TO_RAD;
        setDeltaMovement(-Mth.sin(r) * 0.04D, getDeltaMovement().y, Mth.cos(r) * 0.04D);
    }

    // now and then, at a low bank that is not tank glass, it hauls itself out
    private void climbOut() {
        if (climbTime <= 0) {
            if (tickCount % 100 != 0 || random.nextInt(6) != 0) return;
            float r = getYRot() * Mth.DEG_TO_RAD;
            BlockPos bank = BlockPos.containing(getX() - Mth.sin(r) * 1.2D, getY() + 0.2D, getZ() + Mth.cos(r) * 1.2D);
            var state = level().getBlockState(bank);
            if (state.getBlock() instanceof TankGlassBlock || state.getCollisionShape(level(), bank).isEmpty()
                    || !level().getBlockState(bank.above()).isAir()) return;
            climbTime = 60;
            way = getYRot();
        }
        climbTime--;
        float r = way * Mth.DEG_TO_RAD;
        setDeltaMovement(new Vec3(-Mth.sin(r) * 0.04D, 0.08D, Mth.cos(r) * 0.04D));
    }

    private BlockPos nearestWater() {
        BlockPos from = blockPosition(), best = null;
        for (BlockPos at : BlockPos.betweenClosed(from.offset(-10, -3, -10), from.offset(10, 1, 10))) {
            if (level().getFluidState(at).is(FluidTags.WATER) && (best == null || at.distSqr(from) < best.distSqr(from))) {
                best = at.immutable();
            }
        }
        return best;
    }
}

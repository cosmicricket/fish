package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.IronBarsBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

// Holds onto one face of solid rock at a time and creeps in straight lines: along a floor, or
// straight up and down a wall. It rounds corners a hair at a time, so it never steps or hops.
public class Chiton extends Guitarfish {
    private static final EntityDataAccessor<Integer> FACE =
            SynchedEntityData.defineId(Chiton.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> HEADING =
            SynchedEntityData.defineId(Chiton.class, EntityDataSerializers.INT);
    private int creep;

    // the renderer eases between faces with these
    final org.joml.Quaternionf shownTurn = new org.joml.Quaternionf();
    final org.joml.Vector3f shownShift = new org.joml.Vector3f();
    float shownAt = -1.0F;

    public Chiton(EntityType<? extends Chiton> type, Level level) { super(type, level); }

    protected boolean creeps() { return true; }

    // one in this many ticks starts a new crawl
    protected int creepChance() { return 900; }

    protected boolean climbs() { return true; }

    // chitons, abalone and snails keep to straight up and down on a wall; stars may go sideways
    protected boolean anyWay() { return false; }

    // real chitons and snails sit out of the water at low tide; frogfish and stars do not
    boolean livesOnLand() { return getClass() == Chiton.class; }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(FACE, Direction.DOWN.get3DDataValue());
        builder.define(HEADING, Direction.SOUTH.get3DDataValue());
    }

    // which way the surface being held lies
    Direction face() { return Direction.from3DDataValue(entityData.get(FACE)); }

    Direction heading() { return Direction.from3DDataValue(entityData.get(HEADING)); }

    boolean isClinging() { return face() != Direction.DOWN; }

    private void hold(Direction face, Direction heading) {
        entityData.set(FACE, face.get3DDataValue());
        entityData.set(HEADING, heading.get3DDataValue());
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("crawlFace", entityData.get(FACE));
        tag.putInt("crawlHeading", entityData.get(HEADING));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("crawlFace")) {
            entityData.set(FACE, tag.getInt("crawlFace"));
            entityData.set(HEADING, tag.getInt("crawlHeading"));
        }
    }

    // rock, sand, slabs, stairs and glass; never barriers, fences, plants or thin decor
    static boolean rock(BlockState state, VoxelShape shape) {
        var block = state.getBlock();
        if (state.is(Blocks.BARRIER) || block instanceof FenceBlock || block instanceof WallBlock
                || block instanceof IronBarsBlock || block instanceof FenceGateBlock) return false;
        AABB b = shape.bounds();
        return b.minX <= 0.01D && b.maxX >= 0.99D && b.minZ <= 0.01D && b.maxZ >= 0.99D;
    }

    private boolean touchesRock(AABB box) {
        for (BlockPos pos : BlockPos.betweenClosed(BlockPos.containing(box.minX, box.minY - 0.5D, box.minZ),
                BlockPos.containing(box.maxX, box.maxY, box.maxZ))) {
            BlockState state = level().getBlockState(pos);
            VoxelShape shape = state.getCollisionShape(level(), pos);
            if (shape.isEmpty() || !rock(state, shape)) continue;
            for (AABB part : shape.toAabbs()) {
                if (part.move(pos).intersects(box)) return true;
            }
        }
        return false;
    }

    private boolean rockToward(AABB box, Direction d) {
        return touchesRock(box.move(d.getStepX() * 0.03D, d.getStepY() * 0.03D, d.getStepZ() * 0.03D));
    }

    private boolean free(AABB box) {
        if (!level().noCollision(this, box.deflate(1.0E-4D))) return false;
        return livesOnLand() || level().getFluidState(BlockPos.containing(box.getCenter())).is(FluidTags.WATER);
    }

    private static Vec3 along(Direction d, double amount) {
        return new Vec3(d.getStepX() * amount, d.getStepY() * amount, d.getStepZ() * amount);
    }

    private void shift(Vec3 by) { setPos(getX() + by.x, getY() + by.y, getZ() + by.z); }

    // floors go any of four ways; walls only straight up or down
    private void turn() {
        Direction face = face();
        if (face.getAxis().isVertical()) {
            hold(face, Direction.Plane.HORIZONTAL.getRandomDirection(getRandom()));
        } else if (anyWay()) {
            Direction next = Direction.from3DDataValue(getRandom().nextInt(6));
            while (next.getAxis() == face.getAxis()) next = Direction.from3DDataValue(getRandom().nextInt(6));
            hold(face, next);
        } else {
            hold(face, heading() == Direction.UP ? Direction.DOWN : Direction.UP);
        }
    }

    private void crawl() {
        Direction face = face(), dir = heading();
        if (dir.getAxis() == face.getAxis()) {
            turn();
            return;
        }
        double speed = 0.0035D * (1.0D + 0.6D * Math.sin(tickCount * 0.25D));
        Vec3 step = along(dir, speed);
        AABB next = getBoundingBox().move(step);
        if (!free(next)) {
            // an inside corner: turn up onto the face in front
            if (climbs() && rockToward(getBoundingBox(), dir)) hold(dir, face.getOpposite());
            else turn();
            return;
        }
        // on a floor it goes by what is under its middle, so it does not hang out over an edge
        boolean floorEdge = face == Direction.DOWN && !rockToward(new AABB(next.getCenter().x - 0.04D, next.minY,
                next.getCenter().z - 0.04D, next.getCenter().x + 0.04D, next.maxY, next.getCenter().z + 0.04D), face);
        if (floorEdge && climbs()) {
            Vec3 down = along(dir, getBbWidth() / 2.0D + 0.01D).add(0.0D, -0.03D, 0.0D);
            AABB side = getBoundingBox().move(down);
            if (free(side) && rockToward(side, dir.getOpposite()) && getRandom().nextInt(3) > 0) {
                shift(down);
                hold(dir.getOpposite(), face);
                return;
            }
        }
        // at the top of a wall it draws itself right up onto the ledge
        if (dir == Direction.UP && face.getAxis().isHorizontal() && climbs() && !rockToward(next, face)) {
            Vec3 onto = step.add(along(face, getBbWidth() / 2.0D));
            AABB ledge = getBoundingBox().move(onto);
            if (free(ledge) && rockToward(ledge, Direction.DOWN)) {
                shift(onto);
                hold(Direction.DOWN, face);
                return;
            }
        }
        if (!floorEdge && rockToward(next, face)) {
            shift(step);
            return;
        }
        // an edge: ease round it onto the next face, or turn back
        Vec3 round = step.add(along(face, 0.02D));
        AABB over = getBoundingBox().move(round);
        if (climbs() && free(over) && rockToward(over, dir.getOpposite()) && getRandom().nextInt(3) > 0) {
            shift(round);
            hold(dir.getOpposite(), face);
        } else {
            turn();
        }
    }

    private void creepAbout() {
        Direction face = face();
        if (!rockToward(getBoundingBox(), face)) {
            // nothing to hold: settle straight down
            if (face != Direction.DOWN) hold(Direction.DOWN, Direction.Plane.HORIZONTAL.getRandomDirection(getRandom()));
            double fall = isInWater() ? 0.03D : 0.12D;
            AABB below = getBoundingBox().move(0.0D, -fall, 0.0D);
            if (level().noCollision(this, below)) {
                shift(new Vec3(0.0D, -fall, 0.0D));
                return;
            }
            super.move(net.minecraft.world.entity.MoverType.SELF, new Vec3(0.0D, -fall, 0.0D));
        }
        if (!livesOnLand() && !isInWater()) return;
        if (creep > 0) {
            creep--;
            crawl();
        } else if (creeps() && getRandom().nextInt(isInWater() ? creepChance() : creepChance() * 3) == 0) {
            creep = 60 + getRandom().nextInt(140);
            if (face().getAxis().isVertical() || getRandom().nextBoolean()) turn();
        }
    }

    @Override
    protected void registerGoals() {}

    @Override
    protected boolean plain() { return true; }

    @Override
    protected boolean staysOnBottom() { return false; }

    // it is moved only by its own creeping
    @Override
    public void travel(Vec3 input) {}

    @Override
    public boolean isNoGravity() { return true; }

    @Override
    public void aiStep() {
        resting = true;
        // fish only flop after touching the floor out of water, so a chiton forgets it touched
        if (!isInWater()) {
            verticalCollision = false;
            setOnGround(false);
        }
        setDeltaMovement(Vec3.ZERO);
        super.aiStep();
        if (level().isClientSide || isNoAi()) return;
        setDeltaMovement(Vec3.ZERO);
        creepAbout();
        if (face() == Direction.DOWN) {
            float yaw = heading().toYRot();
            setYRot(yaw);
            yBodyRot = yaw;
            yHeadRot = yaw;
        }
    }

    @Override
    protected void handleAirSupply(int airSupply) {
        if (livesOnLand()) setAirSupply(getMaxAirSupply());
        else super.handleAirSupply(airSupply);
    }

    @Override
    public boolean isPushable() { return false; }
}

package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

// The hitbox is much smaller than the model, so the nose, tail and sides are checked separately
class Body {
    // blocks from the middle to the nose, to the tail tip, and to each side
    static float[] of(Entity e) {
        float[] b = normal(e);
        // follow along when an animal has been resized
        if (e instanceof net.minecraft.world.entity.LivingEntity living) {
            for (int i = 0; i < b.length; i++) b[i] *= living.getScale();
        }
        return b;
    }

    private static float[] normal(Entity e) {
        return switch (BuiltInRegistries.ENTITY_TYPE.getKey(e.getType()).getPath()) {
            case "guitarfish" -> new float[] { 1.44F, 1.69F, 0.41F };
            case "bowmouth" -> new float[] { 1.00F, 1.12F, 0.31F };
            case "alligator_gar" -> new float[] { 1.50F, 1.50F, 0.23F };
            case "sawfish" -> new float[] { 2.12F, 1.88F, 0.38F };
            case "goliath_grouper" -> new float[] { 1.69F, 2.12F, 0.34F };
            case "bat_ray" -> new float[] { 0.38F, 1.05F, 0.36F };
            case "nurse_shark" -> new float[] { 1.36F, 2.09F, 0.30F };
            case "port_jackson_shark" -> new float[] { 0.78F, 1.27F, 0.21F };
            case "lumpsucker" -> new float[] { 0.21F, 0.34F, 0.11F };
            case "trumpetfish" -> new float[] { 0.88F, 1.12F, 0.05F };
            case "pipefish" -> new float[] { 0.45F, 0.55F, 0.03F };
            case "cownose_ray" -> new float[] { 0.38F, 1.05F, 0.36F };
            case "electric_eel" -> new float[] { 0.85F, 2.17F, 0.12F };
            case "paddlefish" -> new float[] { 1.71F, 1.75F, 0.18F };
            case "wels_catfish" -> new float[] { 1.52F, 2.59F, 0.37F };
            case "siphonophore" -> new float[] { 0.30F, 0.30F, 0.30F };
            case "giant_siphonophore" -> new float[] { 0.55F, 0.55F, 0.55F };
            case "tarpon" -> new float[] { 1.11F, 1.87F, 0.15F };
            case "amberjack" -> new float[] { 1.41F, 1.57F, 0.20F };
            case "cobia" -> new float[] { 1.34F, 1.65F, 0.18F };
            case "sturgeon" -> new float[] { 1.21F, 1.81F, 0.20F };
            case "whalefish" -> new float[] { 0.43F, 0.65F, 0.09F };
            case "bichir" -> new float[] { 0.45F, 0.59F, 0.08F };
            case "mossy_chiton" -> new float[] { 0.28F, 0.28F, 0.12F };
            case "black_chiton" -> new float[] { 0.28F, 0.28F, 0.12F };
            case "purple_chiton" -> new float[] { 0.28F, 0.28F, 0.12F };
            case "blue_chiton" -> new float[] { 0.28F, 0.28F, 0.12F };
            case "green_chiton" -> new float[] { 0.28F, 0.28F, 0.12F };
            case "chiton" -> new float[] { 0.28F, 0.28F, 0.10F };
            case "blue_glaucus" -> new float[] { 0.19F, 0.23F, 0.10F };
            case "sand_dollar" -> new float[] { 0.31F, 0.31F, 0.20F };
            case "bleached_sand_dollar" -> new float[] { 0.31F, 0.31F, 0.20F };
            case "red_frogfish" -> new float[] { 0.59F, 0.78F, 0.30F };
            case "yellow_frogfish" -> new float[] { 0.59F, 0.78F, 0.30F };
            case "white_frogfish" -> new float[] { 0.59F, 0.78F, 0.30F };
            case "wobbegong" -> new float[] { 1.56F, 1.66F, 0.38F };
            case "zebra_shark" -> new float[] { 1.63F, 1.96F, 0.25F };
            case "conger_eel" -> new float[] { 2.35F, 2.99F, 0.14F };
            case "porcupinefish" -> new float[] { 0.34F, 0.67F, 0.19F };
            default -> new float[] { 0.3F, 0.3F, 0.2F };
        };
    }

    static boolean solid(Entity e, Vec3 p) {
        BlockPos pos = BlockPos.containing(p);
        VoxelShape shape = e.level().getBlockState(pos).getCollisionShape(e.level(), pos);
        if (shape.isEmpty()) return false;
        Vec3 in = p.subtract(pos.getX(), pos.getY(), pos.getZ());
        return shape.toAabbs().stream().anyMatch(box -> box.contains(in));
    }

    // a point on the body: "along" is toward the nose, "side" is across
    static Vec3 point(Entity e, float yaw, double along, double side) {
        double r = yaw * Mth.DEG_TO_RAD;
        double fx = -Math.sin(r), fz = Math.cos(r);
        return new Vec3(e.getX() + fx * along - fz * side, e.getY() + e.getBbHeight() * 0.5D,
                e.getZ() + fz * along + fx * side);
    }

    // eases the fish away from any wall or glass its body is poking into
    static void keepClear(Entity e) {
        float[] b = of(e);
        double[][] spots = { { b[0], 0 }, { b[0] * 0.5, 0 }, { -b[1], 0 }, { -b[1] * 0.5, 0 },
                { 0, b[2] }, { 0, -b[2] }, { b[0] * 0.6, b[2] }, { b[0] * 0.6, -b[2] } };
        Vec3 push = Vec3.ZERO;
        for (double[] s : spots) {
            Vec3 p = point(e, e.getYRot(), s[0], s[1]);
            if (solid(e, p)) push = push.add(new Vec3(e.getX() - p.x, 0, e.getZ() - p.z).normalize());
        }
        if (push.lengthSqr() < 0.01D) return;
        Vec3 step = push.normalize().scale(0.05D);
        if (!e.level().getFluidState(BlockPos.containing(e.position().add(step))).is(FluidTags.WATER)) return;
        Vec3 v = e.getDeltaMovement();
        double into = v.x * push.x + v.z * push.z;
        if (into < 0) e.setDeltaMovement(v.subtract(push.scale(into / push.lengthSqr())));
        e.move(MoverType.SELF, step);
    }

    // a wall too tall to swim over, just ahead of the nose
    static boolean wallAhead(Entity e) {
        Vec3 p = point(e, e.getYRot(), of(e)[0] + 0.7D, 0);
        return solid(e, p) && solid(e, p.add(0, 1, 0));
    }

    // would turning this way swing the nose or tail into something it is not already in
    static boolean swingsInto(Entity e, float newYaw) {
        float[] b = of(e);
        for (double along : new double[] { b[0], -b[1] }) {
            if (solid(e, point(e, newYaw, along, 0)) && !solid(e, point(e, e.getYRot(), along, 0))) return true;
        }
        return false;
    }
}

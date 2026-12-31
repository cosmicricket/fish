package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

// Tide fish sink and sit on the floor, worst of all in shallow tanks. This holds them up in the water.
class FloatFish {
    static void init() { NeoForge.EVENT_BUS.addListener(FloatFish::tick); }

    private static void tick(EntityTickEvent.Post event) {
        Entity e = event.getEntity();
        if (!(e instanceof WaterAnimal) || e.level().isClientSide || !e.isInWater()) return;
        if (!"tide".equals(BuiltInRegistries.ENTITY_TYPE.getKey(e.getType()).getNamespace())) return;
        Level level = e.level();
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        int x = Mth.floor(e.getX()), z = Mth.floor(e.getZ()), here = Mth.floor(e.getY() + 0.01D);

        // the floor under the fish, if it is close
        double floor = Double.NaN;
        for (int y = here; y >= here - 1; y--) {
            pos.set(x, y, z);
            var shape = level.getBlockState(pos).getCollisionShape(level, pos);
            if (!shape.isEmpty() && y + shape.max(net.minecraft.core.Direction.Axis.Y) <= e.getY() + 0.05D) {
                floor = y + shape.max(net.minecraft.core.Direction.Axis.Y);
                break;
            }
        }
        if (Double.isNaN(floor)) return;

        // how deep the water above that floor is, up to three blocks
        double surface = floor;
        for (int y = Mth.floor(floor + 0.01D); y <= Mth.floor(floor + 0.01D) + 2; y++) {
            pos.set(x, y, z);
            var fluid = level.getFluidState(pos);
            if (!fluid.is(FluidTags.WATER)) break;
            surface = y + fluid.getHeight(level, pos);
        }
        double room = surface - floor - e.getBbHeight();
        if (room <= 0.02D) return;
        double hover = floor + Mth.clamp(room * 0.55D, 0.02D, 0.45D);
        if (e.getY() < hover) {
            Vec3 v = e.getDeltaMovement();
            double lift = Mth.clamp((hover - e.getY()) * 0.15D, 0.008D, 0.035D);
            if (v.y < lift) e.setDeltaMovement(v.x, lift, v.z);
        }
    }
}

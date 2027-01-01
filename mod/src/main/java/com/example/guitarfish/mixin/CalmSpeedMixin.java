package com.example.guitarfish.mixin;

import com.example.guitarfish.Calm;
import com.example.guitarfish.Steady;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

// Shortens each swimming step, so the path and behaviour stay the same and only the speed drops.
@Mixin(Entity.class)
public class CalmSpeedMixin {
    @ModifyVariable(method = "move", at = @At("HEAD"), argsOnly = true, require = 0)
    private Vec3 guitarfishSlower(Vec3 step, MoverType type, Vec3 original) {
        Entity entity = (Entity) (Object) this;
        if (type == MoverType.SELF && entity.isInWater()) {
            Vec3 steady = Steady.step(entity);
            if (steady != null) return steady;
            Vec3 creep = Calm.creep(entity, step);
            if (creep != null) return creep;
        }
        return type == MoverType.SELF && entity.isInWater() && Calm.slows(entity) ? step.scale(Calm.pace(entity)) : step;
    }
}

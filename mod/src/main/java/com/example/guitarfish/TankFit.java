package com.example.guitarfish;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

// Keeps a long waving model out of blocks. Each frame the posed model is measured and then moved,
// and if the space is too small also shrunk, so that it sits inside the open box around the animal.
class TankFit {
    private static class State {
        int[] room;              // open cells: min x, y, z, max x, y, z
        long checked = Long.MIN_VALUE;
        double scale = 1.0D, x, y, z;
        float age;
    }

    private static final Map<LivingEntity, State> STATES = new WeakHashMap<>();
    private static final double GAP = 0.07D;

    static void apply(ModelPart root, LivingEntity e, float age, float renderScale) {
        root.x = root.y = root.z = 0.0F;
        root.xScale = root.yScale = root.zScale = 1.0F;
        float partial = Mth.clamp(age - e.tickCount, 0.0F, 1.0F);
        double s = renderScale * e.getScale();
        double turn = (180.0F - Mth.rotLerp(partial, e.yBodyRotO, e.yBodyRot)) * Mth.DEG_TO_RAD;
        double cos = Math.cos(turn), sin = Math.sin(turn);
        Vec3 at = e.getPosition(partial);

        // bounds of the posed model, in blocks, measured from the animal
        double[] lo = {1.0E9, 1.0E9, 1.0E9}, hi = {-1.0E9, -1.0E9, -1.0E9};
        Vector3f p = new Vector3f();
        root.visit(new PoseStack(), (pose, path, index, cube) -> {
            for (int c = 0; c < 8; c++) {
                p.set(((c & 1) == 0 ? cube.minX : cube.maxX) / 16.0F, ((c & 2) == 0 ? cube.minY : cube.maxY) / 16.0F,
                        ((c & 4) == 0 ? cube.minZ : cube.maxZ) / 16.0F);
                pose.pose().transformPosition(p);
                double mx = -s * p.x, my = -s * (p.y - 1.501D), mz = s * p.z;
                double[] w = {mx * cos + mz * sin, my, -mx * sin + mz * cos};
                for (int i = 0; i < 3; i++) {
                    lo[i] = Math.min(lo[i], w[i]);
                    hi[i] = Math.max(hi[i], w[i]);
                }
            }
        });
        if (lo[0] > hi[0]) return;

        State st = STATES.computeIfAbsent(e, k -> new State());
        Level level = e.level();
        long now = level.getGameTime();
        if (st.room == null || now - st.checked >= 10 || now < st.checked) {
            double reach = Math.max(Math.max(hi[0] - lo[0], hi[1] - lo[1]), hi[2] - lo[2]) + 1.0D;
            st.room = room(level, e.getBoundingBox().deflate(0.01D), Mth.ceil(reach));
            st.checked = now;
        }

        double[] origin = {at.x, at.y, at.z};
        double[] min = new double[3], max = new double[3];
        double fit = 1.0D;
        for (int i = 0; i < 3; i++) {
            min[i] = st.room[i] + GAP - origin[i];
            max[i] = st.room[i + 3] + 1 - GAP - origin[i];
            fit = Math.min(fit, (max[i] - min[i]) / Math.max(0.01D, hi[i] - lo[i]));
        }
        // shrinks at once, grows back slowly
        float passed = Mth.clamp(age - st.age, 0.0F, 5.0F);
        st.age = age;
        double k = Math.min(fit, st.scale + 0.006D * passed);
        st.scale = k;
        double[] last = {st.x, st.y, st.z}, move = new double[3];
        for (int i = 0; i < 3; i++) {
            double from = min[i] - k * lo[i], to = max[i] - k * hi[i];
            move[i] = from > to ? (from + to) / 2.0D : Mth.clamp(last[i] * Math.pow(0.98D, passed), from, to);
        }
        st.x = move[0];
        st.y = move[1];
        st.z = move[2];

        // the same move, turned back into model space
        double mx = move[0] * cos - move[2] * sin, mz = move[0] * sin + move[2] * cos;
        root.x = (float) (-mx / s * 16.0D);
        root.y = (float) ((-move[1] / s - (k - 1.0D) * 1.501D) * 16.0D);
        root.z = (float) (mz / s * 16.0D);
        root.xScale = root.yScale = root.zScale = (float) k;
    }

    // grows a box of cells outward, one layer at a time, until each side meets a block
    private static int[] room(Level level, AABB start, int reach) {
        int[] r = {Mth.floor(start.minX), Mth.floor(start.minY), Mth.floor(start.minZ),
                Mth.floor(start.maxX), Mth.floor(start.maxY), Mth.floor(start.maxZ)};
        boolean[] stopped = new boolean[6];
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int step = 0; step < reach; step++) {
            for (int side = 0; side < 6; side++) {
                if (stopped[side]) continue;
                int axis = side % 3;
                int[] slab = r.clone();
                int next = side < 3 ? r[axis] - 1 : r[axis + 3] + 1;
                slab[axis] = next;
                slab[axis + 3] = next;
                if (clear(level, slab, pos)) r[side] = next;
                else stopped[side] = true;
            }
        }
        return r;
    }

    private static boolean clear(Level level, int[] box, BlockPos.MutableBlockPos pos) {
        for (int x = box[0]; x <= box[3]; x++)
            for (int y = box[1]; y <= box[4]; y++)
                for (int z = box[2]; z <= box[5]; z++) {
                    pos.set(x, y, z);
                    if (!level.getBlockState(pos).getCollisionShape(level, pos).isEmpty()) return false;
                }
        return true;
    }
}

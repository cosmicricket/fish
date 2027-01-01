package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.phys.Vec3;

// Steady swimming with no pathfinding: speed, turning and depth all change a little at a time,
// so nothing darts, hops or drops. Each species has its own pace and its own part of the water.
class Glide {
    // SCHOOL keeps with others of its kind, RISE now and then comes up to take something off the top
    enum Depth { RANGE, SURFACE, UNDER, SCHOOL, RISE }

    // speed in blocks a tick, turn in degrees a tick, climb in blocks a tick,
    // low and high as parts of the water column, hover as the chance of stopping to hang
    record Style(float speed, float turn, float climb, float low, float high, float hover, Depth depth) {
        Style(float speed, float turn, float climb, float low, float high, float hover) {
            this(speed, turn, climb, low, high, hover, Depth.RANGE);
        }
    }

    // null for the floor cruisers, crawlers and drifters, which move their own way
    static Style of(EntityType<?> type) {
        return switch (BuiltInRegistries.ENTITY_TYPE.getKey(type).getPath()) {
            case "narwhal" -> new Style(0.028F, 0.9F, 0.006F, 0.15F, 0.85F, 0.10F);
            case "beluga" -> new Style(0.028F, 0.9F, 0.006F, 0.15F, 0.85F, 0.10F);
            case "tarpon" -> new Style(0.050F, 1.5F, 0.010F, 0.35F, 0.85F, 0.05F);
            case "amberjack" -> new Style(0.055F, 1.7F, 0.011F, 0.25F, 0.80F, 0.0F);
            case "cobia" -> new Style(0.042F, 1.3F, 0.009F, 0.20F, 0.85F, 0.05F);
            case "alligator_gar" -> new Style(0.018F, 1.0F, 0.005F, 0.55F, 0.95F, 0.45F);
            case "goliath_grouper" -> new Style(0.015F, 0.8F, 0.005F, 0.08F, 0.45F, 0.45F);
            case "giant_sea_bass" -> new Style(0.018F, 0.8F, 0.005F, 0.10F, 0.55F, 0.35F);
            case "nurse_shark" -> new Style(0.026F, 1.2F, 0.006F, 0.05F, 0.60F, 0.15F);
            case "zebra_shark" -> new Style(0.026F, 1.3F, 0.006F, 0.05F, 0.45F, 0.20F);
            case "whitetip_reef_shark" -> new Style(0.028F, 1.4F, 0.006F, 0.05F, 0.60F, 0.20F);
            case "sevengill_shark" -> new Style(0.024F, 1.1F, 0.005F, 0.05F, 0.45F, 0.20F);
            case "sand_tiger_shark" -> new Style(0.022F, 1.1F, 0.005F, 0.05F, 0.45F, 0.15F);
            case "lemon_shark" -> new Style(0.028F, 1.3F, 0.006F, 0.05F, 0.55F, 0.20F);
            case "sturgeon" -> new Style(0.025F, 1.0F, 0.006F, 0.08F, 0.40F, 0.10F);
            case "wels_catfish" -> new Style(0.016F, 0.9F, 0.004F, 0.05F, 0.35F, 0.40F);
            case "paddlefish" -> new Style(0.030F, 1.1F, 0.004F, 0.0F, 1.0F, 0.0F, Depth.UNDER);
            case "bat_ray", "cownose_ray" -> new Style(0.032F, 1.5F, 0.008F, 0.10F, 0.70F, 0.05F);
            case "electric_eel" -> new Style(0.015F, 1.4F, 0.005F, 0.05F, 0.50F, 0.35F);
            case "conger_eel" -> new Style(0.017F, 1.3F, 0.005F, 0.02F, 0.35F, 0.35F);
            case "bichir" -> new Style(0.014F, 2.0F, 0.006F, 0.02F, 0.90F, 0.30F);
            case "lumpsucker" -> new Style(0.008F, 2.0F, 0.003F, 0.05F, 0.45F, 0.50F);
            case "porcupinefish" -> new Style(0.010F, 1.6F, 0.004F, 0.15F, 0.70F, 0.40F);
            case "pipefish" -> new Style(0.005F, 1.0F, 0.002F, 0.15F, 0.70F, 0.55F);
            case "trumpetfish" -> new Style(0.009F, 0.8F, 0.003F, 0.30F, 0.80F, 0.55F);
            case "whalefish" -> new Style(0.013F, 1.1F, 0.003F, 0.05F, 0.50F, 0.30F);
            case "archerfish" -> new Style(0.020F, 2.5F, 0.004F, 0.0F, 1.0F, 0.20F, Depth.SURFACE);
            case "sockeye_salmon" -> new Style(0.024F, 2.0F, 0.007F, 0.60F, 0.92F, 0.05F, Depth.SCHOOL);
            case "male_sockeye_salmon" -> new Style(0.024F, 2.0F, 0.007F, 0.60F, 0.92F, 0.05F, Depth.SCHOOL);
            case "coho_salmon" -> new Style(0.024F, 2.0F, 0.007F, 0.50F, 0.88F, 0.05F, Depth.SCHOOL);
            case "chinook_salmon" -> new Style(0.024F, 2.0F, 0.007F, 0.08F, 0.50F, 0.08F);
            case "atlantic_salmon" -> new Style(0.024F, 2.0F, 0.007F, 0.30F, 0.70F, 0.20F);
            case "rainbow_trout" -> new Style(0.024F, 2.0F, 0.007F, 0.45F, 0.85F, 0.15F, Depth.RISE);
            case "steelhead" -> new Style(0.024F, 2.0F, 0.007F, 0.55F, 0.92F, 0.08F);
            case "cutthroat_trout" -> new Style(0.024F, 2.0F, 0.007F, 0.40F, 0.80F, 0.15F, Depth.RISE);
            case "lake_trout" -> new Style(0.024F, 2.0F, 0.007F, 0.03F, 0.28F, 0.20F);
            case "arctic_char" -> new Style(0.024F, 2.0F, 0.007F, 0.10F, 0.50F, 0.15F);
            case "grayling" -> new Style(0.022F, 2.0F, 0.007F, 0.08F, 0.32F, 0.30F, Depth.RISE);
            case "sea_trout" -> new Style(0.024F, 2.0F, 0.007F, 0.15F, 0.55F, 0.35F);
            case "brycon_hilarii" -> new Style(0.032F, 2.0F, 0.008F, 0.20F, 0.80F, 0.05F);
            case "golden_dorado" -> new Style(0.032F, 2.0F, 0.008F, 0.20F, 0.80F, 0.05F);
            case "atlantic_cod" -> new Style(0.018F, 1.8F, 0.005F, 0.05F, 0.50F, 0.20F);
            case "haddock" -> new Style(0.018F, 1.8F, 0.005F, 0.05F, 0.50F, 0.20F);
            case "pollock" -> new Style(0.018F, 1.8F, 0.005F, 0.05F, 0.50F, 0.20F);
            case "goliath_tigerfish" -> new Style(0.030F, 1.8F, 0.008F, 0.15F, 0.80F, 0.10F);
            case "longnose_gar" -> new Style(0.018F, 1.0F, 0.005F, 0.55F, 0.95F, 0.45F);
            case "spotted_gar" -> new Style(0.018F, 1.0F, 0.005F, 0.55F, 0.95F, 0.45F);
            case "dogface_puffer" -> new Style(0.010F, 1.6F, 0.004F, 0.15F, 0.70F, 0.40F);
            case "fugu" -> new Style(0.010F, 1.6F, 0.004F, 0.15F, 0.70F, 0.40F);
            case "green_sea_turtle" -> new Style(0.018F, 1.1F, 0.005F, 0.10F, 0.85F, 0.20F);
            case "loggerhead_sea_turtle" -> new Style(0.018F, 1.1F, 0.005F, 0.10F, 0.85F, 0.20F);
            case "kemps_ridley_sea_turtle" -> new Style(0.018F, 1.1F, 0.005F, 0.10F, 0.85F, 0.20F);
            case "hawksbill_sea_turtle" -> new Style(0.018F, 1.1F, 0.005F, 0.10F, 0.85F, 0.20F);
            case "olive_ridley_sea_turtle" -> new Style(0.018F, 1.1F, 0.005F, 0.10F, 0.85F, 0.20F);
            case "leatherback_sea_turtle" -> new Style(0.018F, 1.1F, 0.005F, 0.10F, 0.85F, 0.20F);
            case "baby_sea_turtle" -> new Style(0.012F, 2.0F, 0.004F, 0.30F, 0.95F, 0.10F);
            default -> null;
        };
    }

    private final PathfinderMob mob;
    final Style style;
    private float heading = Float.NaN, turning, pace, level;
    private int headingTime, levelTime, hoverTime, side = 1;
    private double floor = Double.NaN, surface;
    private double climbing;
    private int stuck, escaping;
    private float way;
    private double leaderY = Double.NaN;
    private int rising;

    Glide(PathfinderMob mob, Style style) {
        this.mob = mob;
        this.style = style;
    }

    void tick() {
        if (!mob.isInWater()) return;
        var random = mob.getRandom();
        // a resized animal swims in proportion: big ones faster and in wider turns, small ones slower and tighter
        float size = mob.getScale(), pacing = Mth.sqrt(size);
        float cruise = style.speed * pacing, swing = style.turn / pacing, lift = style.climb * pacing;
        if (Float.isNaN(heading)) {
            heading = mob.getYRot();
            level = style.low + random.nextFloat() * (style.high - style.low);
        }
        // a new way to wander every so often, and only rarely a new depth
        if (--headingTime <= 0) {
            headingTime = 160 + random.nextInt(240);
            heading = mob.getYRot() + (random.nextFloat() - 0.5F) * 110.0F;
            if (random.nextFloat() < style.hover) hoverTime = 80 + random.nextInt(160);
        }
        if (--levelTime <= 0) {
            levelTime = 500 + random.nextInt(700);
            level = Mth.clamp(level + (random.nextFloat() - 0.5F) * 0.5F, style.low, style.high);
        }
        if ((style.depth == Depth.SURFACE || style.depth == Depth.SCHOOL) && mob.tickCount % 20 == 0) follow();
        if (style.depth == Depth.RISE && rising <= 0 && random.nextInt(900) == 0) rising = 70;

        // turn away from walls well before the nose gets there
        float[] body = Body.of(mob);
        double look = body[0] + 0.6D * size + cruise * 30.0D;
        boolean blocked = !open(heading, look, body);
        if (blocked || mob.horizontalCollision) {
            boolean found = false;
            for (int step = 30; step <= 180 && !found; step += 30) {
                for (int sign : new int[] { side, -side }) {
                    if (open(mob.getYRot() + step * sign, look, body)) {
                        heading = mob.getYRot() + step * sign;
                        side = sign;
                        found = true;
                        break;
                    }
                }
            }
            headingTime = Math.max(headingTime, 60);
            if (!found) heading = mob.getYRot() + 90.0F * side;
        }

        // the turn builds up and dies away
        float want = Mth.clamp(Mth.wrapDegrees(heading - mob.getYRot()) * 0.06F, -swing, swing);
        turning = Mth.approach(turning, want, swing * 0.06F);
        float yaw = mob.getYRot() + turning;
        // never swing the nose or tail through glass: hold the heading, ease back and try the other way
        boolean pinned = !Body.clear(mob, Vec3.ZERO, yaw) && Body.clear(mob, Vec3.ZERO, mob.getYRot());
        if (pinned) {
            yaw = mob.getYRot();
            turning = 0.0F;
            side = -side;
            heading = yaw + 100.0F * side;
            headingTime = 60;
        }
        mob.setYRot(yaw);
        mob.yBodyRot = yaw;
        mob.yHeadRot = yaw;

        boolean tight = !open(yaw, body[0] + 0.25D * size, body);
        float speed = hoverTime-- > 0 ? cruise * 0.12F : cruise;
        if (tight) speed = 0.0F;
        else if (blocked) speed *= 0.6F;
        if (pinned) speed = -cruise * 0.35F;
        pace = Mth.approach(pace, speed, tight ? cruise * 0.1F : cruise * 0.02F);

        double rise = 0.0D;
        if (mob.tickCount % 5 == 0 || Double.isNaN(floor)) column();
        if (!Double.isNaN(floor)) {
            double top = surface - mob.getBbHeight() - 0.08D;
            double bottom = Math.min(floor + Math.min(0.6D, (surface - floor) * 0.15D), top);
            double goal = switch (style.depth) {
                case SURFACE -> top;
                case UNDER -> Math.max(bottom, surface - 0.9D - mob.getBbHeight());
                case SCHOOL -> Double.isNaN(leaderY) ? bottom + level * Math.max(0.0D, top - bottom)
                        : Mth.clamp(leaderY, bottom, Math.max(bottom, top));
                case RANGE, RISE -> bottom + level * Math.max(0.0D, top - bottom);
            };
            if (rising > 0) {
                rising--;
                goal = top;
                lift *= 2.0F;
            }
            rise = Mth.clamp((goal - mob.getY()) * 0.015D, -lift, lift);
        }
        climbing += Mth.clamp(rise - climbing, -0.0004D, 0.0004D);

        float r = yaw * Mth.DEG_TO_RAD;
        mob.setDeltaMovement(new Vec3(-Mth.sin(r) * pace, climbing, Mth.cos(r) * pace));

        // wedged, which mostly happens after a resize: ease out toward the most open water
        boolean still = tight || mob.position().distanceToSqr(mob.xo, mob.yo, mob.zo) < cruise * cruise * 0.04D;
        stuck = still && hoverTime <= 0 ? stuck + 1 : 0;
        if (stuck > 60) {
            way = openest();
            escaping = 60;
            stuck = 0;
        }
        if (escaping > 0) {
            escaping--;
            heading = way;
            headingTime = 80;
            float w = way * Mth.DEG_TO_RAD;
            mob.setDeltaMovement(new Vec3(-Mth.sin(w) * cruise * 0.6D, climbing, Mth.cos(w) * cruise * 0.6D));
        }
    }

    // the direction with the longest run of water from the middle of the animal
    private float openest() {
        float best = mob.getYRot() + 180.0F;
        double far = 0.0D;
        for (int step = 0; step < 360; step += 30) {
            float yaw = mob.getYRot() + step;
            double run = 0.0D;
            while (run < 12.0D) {
                Vec3 p = Body.point(mob, yaw, run + 0.5D, 0.0D);
                if (Body.solid(mob, p) || !mob.level().getFluidState(BlockPos.containing(p)).is(FluidTags.WATER)) break;
                run += 0.5D;
            }
            if (run > far) {
                far = run;
                best = yaw;
            }
        }
        return best;
    }

    // is there water to swim into this way, for the nose and both sides of it
    private boolean open(float yaw, double reach, float[] body) {
        for (double along = Math.min(reach, 0.4D); ; along = Math.min(reach, along + 0.6D)) {
            for (double across : new double[] { 0.0D, body[2], -body[2] }) {
                Vec3 p = Body.point(mob, yaw, along, across);
                if (Body.solid(mob, p)) return false;
                if (across == 0.0D && !mob.level().getFluidState(BlockPos.containing(p)).is(FluidTags.WATER)) return false;
            }
            if (along >= reach) return true;
        }
    }

    // the floor and the water line where the fish is
    private void column() {
        BlockPos.MutableBlockPos at = mob.blockPosition().mutable();
        if (!mob.level().getFluidState(at).is(FluidTags.WATER)) return;
        int y = at.getY();
        for (int i = 0; i < 48; i++) {
            at.setY(at.getY() - 1);
            // glass panes stand at the edge of a cell, so only something under the middle counts as floor
            if (!mob.level().getFluidState(at).is(FluidTags.WATER)
                    || Body.solid(mob, new Vec3(at.getX() + 0.5D, at.getY() + 0.25D, at.getZ() + 0.5D))) break;
        }
        floor = at.getY() + 1;
        at.setY(y);
        for (int i = 0; i < 48; i++) {
            at.setY(at.getY() + 1);
            if (!mob.level().getFluidState(at).is(FluidTags.WATER)) break;
        }
        surface = at.getY() - 0.11D;
    }

    // schooling: drift toward an older fish of the same kind and take its line
    private void follow() {
        PathfinderMob leader = null;
        for (PathfinderMob other : mob.level().getEntitiesOfClass(PathfinderMob.class, mob.getBoundingBox().inflate(8.0D),
                o -> o.getType() == mob.getType() && o.getId() < mob.getId())) {
            if (leader == null || other.getId() < leader.getId()) leader = other;
        }
        leaderY = leader == null ? Double.NaN : leader.getY();
        if (leader == null) return;
        double dx = leader.getX() - mob.getX(), dz = leader.getZ() - mob.getZ();
        heading = dx * dx + dz * dz > 2.5D ? (float) (Mth.atan2(dz, dx) * Mth.RAD_TO_DEG) - 90.0F : leader.getYRot();
        if (style.depth == Depth.SURFACE) level = style.high;
    }
}

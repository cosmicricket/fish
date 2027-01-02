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
    enum Depth { RANGE, SURFACE, UNDER, SCHOOL, RISE, FLOOR }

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
            case "starry_flounder", "sand_flounder", "peacock_flounder", "summer_flounder", "pacific_halibut" -> new Style(0.019F, 2.0F, 0.020F, 0.0F, 0.0F, 0.35F, Depth.FLOOR);
            // corydoras and goatfish potter along with their bellies on the bed
            case "cory_panda", "cory_black_venezuela", "cory_gold_stripe", "cory_albino_pearl", "cory_blue_steel", "cory_champagne", "cory_blue", "cory_orange_laser", "cory_sterbai", "yellowfin_goatfish", "red_mullet", "red_sea_goatfish" -> new Style(0.018F, 2.4F, 0.030F, 0.0F, 0.0F, 0.50F, Depth.FLOOR);
            case "classic_angelfish", "leopoldi_angelfish" -> new Style(0.012F, 1.8F, 0.005F, 0.15F, 0.75F, 0.25F, Depth.SCHOOL);
            case "spotted_porcupinefish", "mbu_puffer" -> new Style(0.010F, 1.6F, 0.004F, 0.15F, 0.70F, 0.40F);
            case "ornate_boxfish" -> new Style(0.008F, 2.0F, 0.003F, 0.05F, 0.60F, 0.50F);
            case "thornback_ray" -> new Style(0.016F, 1.6F, 0.020F, 0.0F, 0.0F, 0.55F, Depth.FLOOR);
            case "black_diamond_ray" -> new Style(0.016F, 1.6F, 0.020F, 0.0F, 0.0F, 0.55F, Depth.FLOOR);
            case "bowmouth" -> new Style(0.020F, 1.2F, 0.020F, 0.0F, 0.0F, 0.30F, Depth.FLOOR);
            case "horn_shark", "port_jackson_shark" -> new Style(0.014F, 1.4F, 0.020F, 0.0F, 0.0F, 0.60F, Depth.FLOOR);
            case "epaulette_shark" -> new Style(0.014F, 1.8F, 0.020F, 0.0F, 0.0F, 0.60F, Depth.FLOOR);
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
            case "wolf_eel" -> new Style(0.015F, 1.4F, 0.005F, 0.08F, 0.22F, 0.0F);
            case "electric_eel", "blue_ribbon_eel", "zebra_moray" -> new Style(0.016F, 1.4F, 0.005F, 0.03F, 0.65F, 0.0F);
            case "conger_eel" -> new Style(0.017F, 1.3F, 0.005F, 0.02F, 0.50F, 0.0F);
            case "bichir" -> new Style(0.014F, 2.0F, 0.006F, 0.02F, 0.90F, 0.30F);
            case "lumpsucker" -> new Style(0.008F, 2.0F, 0.003F, 0.05F, 0.45F, 0.50F);
            case "porcupinefish" -> new Style(0.010F, 1.6F, 0.004F, 0.15F, 0.70F, 0.40F);
            case "pipefish" -> new Style(0.005F, 1.0F, 0.002F, 0.15F, 0.70F, 0.55F);
            case "trumpetfish" -> new Style(0.009F, 0.8F, 0.003F, 0.30F, 0.80F, 0.55F);
            case "whalefish" -> new Style(0.013F, 1.1F, 0.003F, 0.05F, 0.50F, 0.30F);
            case "archerfish" -> new Style(0.020F, 2.5F, 0.004F, 0.0F, 1.0F, 0.20F, Depth.SURFACE);
            case "sockeye_salmon" -> new Style(0.024F, 2.0F, 0.007F, 0.15F, 0.85F, 0.05F, Depth.SCHOOL);
            case "male_sockeye_salmon" -> new Style(0.024F, 2.0F, 0.007F, 0.15F, 0.85F, 0.05F, Depth.SCHOOL);
            case "coho_salmon" -> new Style(0.024F, 2.0F, 0.007F, 0.15F, 0.85F, 0.05F, Depth.SCHOOL);
            case "chinook_salmon" -> new Style(0.024F, 2.0F, 0.007F, 0.15F, 0.85F, 0.08F);
            case "atlantic_salmon" -> new Style(0.024F, 2.0F, 0.007F, 0.15F, 0.85F, 0.20F);
            case "rainbow_trout" -> new Style(0.024F, 2.0F, 0.007F, 0.15F, 0.85F, 0.15F, Depth.RISE);
            case "steelhead" -> new Style(0.024F, 2.0F, 0.007F, 0.15F, 0.85F, 0.08F);
            case "cutthroat_trout" -> new Style(0.024F, 2.0F, 0.007F, 0.15F, 0.85F, 0.15F, Depth.RISE);
            case "lake_trout" -> new Style(0.024F, 2.0F, 0.007F, 0.15F, 0.85F, 0.20F);
            case "arctic_char" -> new Style(0.024F, 2.0F, 0.007F, 0.15F, 0.85F, 0.15F);
            case "grayling" -> new Style(0.022F, 2.0F, 0.007F, 0.15F, 0.85F, 0.30F, Depth.RISE);
            case "sea_trout" -> new Style(0.024F, 2.0F, 0.007F, 0.15F, 0.85F, 0.35F);
            case "brycon_hilarii" -> new Style(0.032F, 2.0F, 0.008F, 0.20F, 0.80F, 0.05F);
            case "golden_dorado" -> new Style(0.032F, 2.0F, 0.008F, 0.20F, 0.80F, 0.05F);
            case "atlantic_cod" -> new Style(0.018F, 1.8F, 0.005F, 0.05F, 0.50F, 0.20F);
            case "lingcod" -> new Style(0.023F, 1.8F, 0.006F, 0.02F, 0.30F, 0.25F);
            case "blue_lingcod" -> new Style(0.023F, 1.8F, 0.006F, 0.02F, 0.30F, 0.25F);
            case "patagonian_toothfish" -> new Style(0.023F, 1.8F, 0.006F, 0.02F, 0.30F, 0.25F);
            case "red_drum" -> new Style(0.018F, 1.8F, 0.005F, 0.05F, 0.50F, 0.20F);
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
    private double deep = Double.NaN, crest;
    private int areaTime;
    private double climbing;
    private int stuck, escaping;
    private boolean avoiding;
    // bed dwellers lie still, then shoot off for a moment, then lie still again
    private final boolean bursty;
    private boolean darting;
    private int beat;
    private float way;
    private double leaderY = Double.NaN;
    private int rising;
    // eels stop only beside something to shelter by
    private final boolean lurker;

    Glide(PathfinderMob mob, Style style) {
        this.mob = mob;
        this.style = style;
        String name = BuiltInRegistries.ENTITY_TYPE.getKey(mob.getType()).getPath();
        this.lurker = name.endsWith("_eel") || name.equals("zebra_moray");
        this.bursty = style.depth == Depth.FLOOR || name.endsWith("lingcod") || name.endsWith("toothfish");
    }

    void tick() {
        if (!mob.isInWater()) return;
        var random = mob.getRandom();
        // a resized animal swims in proportion: big ones faster and in wider turns, small ones slower and tighter
        float size = mob.getScale(), pacing = Mth.sqrt(size);
        float cruise = style.speed * pacing, swing = style.turn / pacing, lift = style.climb * pacing;
        if (Float.isNaN(heading)) {
            heading = mob.getYRot();
            level = salmonid() ? midwater() : lurker ? low() : style.low + random.nextFloat() * (style.high - style.low);
        }
        // a new way to wander every so often, and only rarely a new depth
        if (--headingTime <= 0) {
            headingTime = 160 + random.nextInt(240);
            heading = mob.getYRot() + (random.nextFloat() - 0.5F) * 110.0F;
            if (!lurker && random.nextFloat() < style.hover) hoverTime = 80 + random.nextInt(160);
            if (lurker && random.nextFloat() < 0.8F) {
                float shelter = coverWay();
                if (!Float.isNaN(shelter)) {
                    heading = shelter;
                    headingTime = 60 + random.nextInt(80);
                }
            }
        }
        if (lurker && mob.tickCount % 20 == 0) {
            boolean cover = nearCover();
            if (hoverTime > 0 && !cover) hoverTime = 0;
            else if (hoverTime <= 0 && cover && random.nextInt(6) == 0) hoverTime = 200 + random.nextInt(300);
        }
        if (bursty) {
            hoverTime = 0;
            if (--beat <= 0) {
                darting = !darting;
                beat = darting ? 30 + random.nextInt(60) : 50 + random.nextInt(110);
                if (darting) {
                    heading = mob.getYRot() + (random.nextFloat() - 0.5F) * 140.0F;
                    headingTime = Math.max(headingTime, beat);
                }
            }
        }
        boolean resting = bursty && !darting;
        boolean lurking = resting || lurker && hoverTime > 0;
        if (lurking) {
            heading = mob.getYRot();
            headingTime = Math.max(headingTime, 20);
        }
        if (--levelTime <= 0) {
            levelTime = 500 + random.nextInt(700);
            level = salmonid() ? midwater() : lurker ? low()
                    : Mth.clamp(level + (random.nextFloat() - 0.5F) * 0.5F, style.low, style.high);
        }
        if ((style.depth == Depth.SURFACE || style.depth == Depth.SCHOOL) && mob.tickCount % 20 == 0) follow();
        if (style.depth == Depth.RISE && rising <= 0 && random.nextInt(900) == 0) rising = 70;

        // turn away from walls well before the nose gets there
        float[] body = Body.of(mob);
        double look = body[0] + 0.6D * size + cruise * 30.0D;
        // a tank only one block deep: a little fish there needs to mind far less room, or it never moves
        boolean shallow = style.depth != Depth.FLOOR && !Double.isNaN(floor) && surface - floor < 1.5D;
        boolean cramped = shallow && mob.getBbWidth() < 0.6F;
        if (cramped) {
            body = new float[] { 0.12F, 0.12F, 0.06F };
            look = 0.32D;
        }
        boolean blocked = !open(heading, look, body);
        if (avoiding && !blocked && !mob.horizontalCollision) {
            // clear water again: hold this line instead of carrying the turn on round
            heading = mob.getYRot() + turning * 3.0F;
            avoiding = false;
        }
        if (!lurking && (blocked || mob.horizontalCollision)) {
            if (!avoiding) side = random.nextBoolean() ? 1 : -1;
            avoiding = true;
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
        boolean pinned = !cramped && !Body.clear(mob, Vec3.ZERO, yaw) && Body.clear(mob, Vec3.ZERO, mob.getYRot());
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

        boolean tight = !open(yaw, body[0] + (cramped ? 0.08D : 0.25D * size), body);
        float speed = hoverTime-- > 0 ? (lurker ? 0.0F : cruise * 0.12F) : cruise;
        if (bursty) speed = darting ? cruise * 1.9F : 0.0F;
        if (tight) speed = 0.0F;
        else if (blocked) speed *= 0.6F;
        if (pinned) speed = -cruise * 0.35F;
        pace = Mth.approach(pace, speed, cruise * (tight ? 0.1F : bursty ? (darting ? 0.16F : 0.05F) : 0.02F));

        double rise = 0.0D;
        if (mob.tickCount % 5 == 0 || Double.isNaN(floor)) column();
        if (!Double.isNaN(floor)) {
            if (--areaTime <= 0 || Double.isNaN(deep)) {
                areaTime = 40;
                area();
            }
            // how high it wants to be is a share of all the water around it; what is right
            // under and over it only limits how far it can go
            double top = surface - mob.getBbHeight() - 0.08D;
            double bottom = Math.min(floor + (mob.getType().toShortString().equals("wolf_eel") ? 0.4D : lurker ? 0.05D : Math.min(0.6D, (surface - floor) * 0.15D)), top);
            double roof = crest - mob.getBbHeight() - 0.08D;
            double base = Math.min(deep + (crest - deep) * 0.04D, roof);
            double share = base + level * Math.max(0.0D, roof - base);
            double goal = switch (style.depth) {
                case SURFACE -> top;
                case UNDER -> roof - (crest - deep) * 0.1D;
                case SCHOOL -> Double.isNaN(leaderY) ? share : leaderY;
                case RANGE, RISE -> share;
                // belly on the bed, lifting early for whatever is under the nose
                case FLOOR -> Math.max(floor, noseFloor(yaw)) + 0.02D;
            };
            goal = style.depth == Depth.FLOOR ? Math.min(goal, top) : Mth.clamp(goal, bottom, Math.max(bottom, top));
            // off the bed and hanging in the middle of what little water there is
            if (shallow) {
                goal = floor + Math.max(0.0D, surface - floor - mob.getBbHeight()) * (0.4D + level * 0.4D);
            }
            if (rising > 0) {
                rising--;
                goal = top;
                lift *= 2.0F;
            }
            if (resting && style.depth != Depth.FLOOR) goal = floor + 0.02D;
            rise = Mth.clamp((goal - mob.getY()) * (style.depth == Depth.FLOOR || shallow ? 0.12D : 0.015D), -lift, lift);
        }
        if (lurking && !resting) rise = 0.0D;
        double ease = style.depth == Depth.FLOOR || shallow ? 0.003D : 0.0004D;
        climbing += Mth.clamp(rise - climbing, -ease, ease);

        float r = yaw * Mth.DEG_TO_RAD;
        mob.setDeltaMovement(new Vec3(-Mth.sin(r) * pace, climbing, Mth.cos(r) * pace));

        // wedged, which mostly happens after a resize: ease out toward the most open water
        boolean still = tight || mob.position().distanceToSqr(mob.xo, mob.yo, mob.zo) < cruise * cruise * 0.04D;
        stuck = still && !resting && hoverTime <= 0 ? stuck + 1 : 0;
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

    // the bed, a wall, rock, kelp or weed within a block; tank glass and water itself do not count
    private boolean nearCover() {
        BlockPos.MutableBlockPos at = new BlockPos.MutableBlockPos();
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 0; dy++) {
                for (int dz = -1; dz <= 1; dz++) {
                    at.setWithOffset(mob.blockPosition(), dx, dy, dz);
                    if (shelters(at)) return true;
                }
            }
        }
        return false;
    }

    // four times in five close to the bed, otherwise anywhere in its range
    private float low() {
        var random = mob.getRandom();
        float span = random.nextFloat() < 0.8F ? 0.10F : style.high - style.low;
        return style.low + random.nextFloat() * span;
    }

    // the way to the nearest thing standing off the bed (a plant, a rock, a block) within ten blocks
    private float coverWay() {
        var random = mob.getRandom();
        double best = Double.MAX_VALUE;
        float way = Float.NaN;
        BlockPos.MutableBlockPos at = new BlockPos.MutableBlockPos();
        for (int i = 0; i < 48; i++) {
            at.setWithOffset(mob.blockPosition(), random.nextInt(21) - 10, random.nextInt(5) - 3, random.nextInt(21) - 10);
            double dx = at.getX() + 0.5D - mob.getX(), dz = at.getZ() + 0.5D - mob.getZ();
            double far = dx * dx + dz * dz;
            if (far >= best || !shelters(at)) continue;
            // it has to have water over it or beside it to be any use, not be the bed itself
            if (!mob.level().getFluidState(at.above()).is(FluidTags.WATER)) continue;
            if (shelters(at.north()) && shelters(at.south()) && shelters(at.east()) && shelters(at.west())) continue;
            best = far;
            way = (float) (Mth.atan2(dz, dx) * Mth.RAD_TO_DEG) - 90.0F;
        }
        return way;
    }

    private boolean shelters(BlockPos at) {
        var state = mob.level().getBlockState(at);
        var block = state.getBlock();
        return !(state.isAir() || block instanceof net.minecraft.world.level.block.LiquidBlock
                || block instanceof SunbeamBlock || block instanceof WaveTopBlock || block instanceof TankGlassBlock
                || block instanceof ThinGlassBlock || block instanceof HalfThinGlassBlock);
    }

    private boolean salmonid() {
        String name = BuiltInRegistries.ENTITY_TYPE.getKey(mob.getType()).getPath();
        return name.endsWith("salmon") || name.endsWith("trout") || name.equals("steelhead")
                || name.equals("arctic_char") || name.equals("grayling");
    }

    // mostly midwater, now and then a spell up high or down low
    private float midwater() {
        var random = mob.getRandom();
        float roll = random.nextFloat();
        float from = roll < 0.70F ? 0.38F : roll < 0.85F ? 0.65F : 0.15F;
        float span = roll < 0.70F ? 0.24F : 0.20F;
        return from + random.nextFloat() * span;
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

    // the floor a little way ahead, so a floor hugger rides up over a bump instead of into it
    private double noseFloor(float yaw) {
        Vec3 nose = Body.point(mob, yaw, Body.of(mob)[0] * 0.8D, 0.0D);
        double[] there = columnAt(BlockPos.containing(nose.x, floor + 1.2D, nose.z));
        return there != null && there[0] <= floor + 1.0D ? there[0] : floor;
    }

    // the floor and the water line where the fish is
    private void column() {
        double[] here = columnAt(mob.blockPosition());
        if (here == null) return;
        floor = here[0];
        surface = here[1];
    }

    // floor and water line of the column through this spot, or null when it is not water
    private double[] columnAt(BlockPos from) {
        BlockPos.MutableBlockPos at = from.mutable();
        if (!mob.level().getFluidState(at).is(FluidTags.WATER)) return null;
        int y = at.getY();
        for (int i = 0; i < 96; i++) {
            at.setY(at.getY() - 1);
            // glass panes stand at the edge of a cell, so only something under the middle counts as floor
            if (!mob.level().getFluidState(at).is(FluidTags.WATER)
                    || Body.solid(mob, new Vec3(at.getX() + 0.5D, at.getY() + 0.25D, at.getZ() + 0.5D))) break;
        }
        double low = at.getY() + 1;
        at.setY(y);
        for (int i = 0; i < 96; i++) {
            at.setY(at.getY() + 1);
            if (!mob.level().getFluidState(at).is(FluidTags.WATER)) break;
        }
        return new double[] { low, at.getY() - 0.11D };
    }

    // the whole body of water around the fish: its deepest floor and highest water line,
    // looking outward only as far as it could swim without meeting a wall
    private void area() {
        double low = floor, high = surface;
        Vec3 from = mob.position().add(0.0D, mob.getBbHeight() * 0.5D, 0.0D);
        for (int turn = 0; turn < 360; turn += 45) {
            double dx = -Mth.sin(turn * Mth.DEG_TO_RAD), dz = Mth.cos(turn * Mth.DEG_TO_RAD);
            for (int run = 1; run <= 16; run++) {
                Vec3 p = from.add(dx * run, 0.0D, dz * run);
                BlockPos at = BlockPos.containing(p);
                if (Body.solid(mob, p) || !mob.level().getFluidState(at).is(FluidTags.WATER)) break;
                if (run % 3 != 0) continue;
                double[] there = columnAt(at);
                if (there == null) continue;
                low = Math.min(low, there[0]);
                high = Math.max(high, there[1]);
            }
        }
        deep = low;
        crest = high;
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

package com.example.guitarfish;

import java.util.EnumSet;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.SmoothSwimmingLookControl;
import net.minecraft.world.entity.ai.control.SmoothSwimmingMoveControl;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.Vec3;

// Swims the way Hybrid Aquatic's surgeonfish, goldfish and parrotfish do: the same controls,
// goals and numbers, ported over. Calm slows the steps, as it does theirs.
public class ReefFish extends Swimmer {
    private static final EntityDataAccessor<Boolean> GRAZING =
            SynchedEntityData.defineId(ReefFish.class, EntityDataSerializers.BOOLEAN);
    private static final TagKey<Block> GRAZE_ON =
            TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("hybrid_aquatic", "algivore_edible"));
    // their hagfish picks over a different set of blocks
    private static final TagKey<Block> SCRAPS =
            TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("hybrid_aquatic", "detritivore_edible"));

    // the model's own bookkeeping for blending and banking
    float swimming, blendedAt, roll, rollBefore;

    public ReefFish(EntityType<? extends Swimmer> type, Level level) {
        super(type, level);
        if ("blenny".equals(body())) this.moveControl = new net.minecraft.world.entity.ai.control.MoveControl(this);
        else if (!"corydora".equals(body())) this.moveControl = new SmoothSwimmingMoveControl(this, 85, 5, 0.02F, 0.1F, false);
        this.lookControl = new SmoothSwimmingLookControl(this, 10);
    }

    // which of Hybrid Aquatic's fish each one is built on
    static String body(String id) {
        return switch (id) {
            case "striped_bass" -> "needlefish";
            case "kelp_bass" -> "seabass";
            case "barred_sand_bass" -> "seabass";
            case "gopher_rockfish" -> "rockfish";
            case "vermilion_rockfish" -> "rockfish";
            case "copper_rockfish" -> "rockfish";
            case "rockpool_blenny" -> "blenny";
            case "bay_blenny" -> "blenny";
            case "rockweed_gunnel" -> "blenny";
            case "yellow_watchman_goby" -> "blenny";
            case "catalina_goby" -> "blenny";
            case "barred_surfperch" -> "surgeonfish";
            case "shiner_perch" -> "surgeonfish";
            case "striped_seaperch" -> "surgeonfish";
            case "black_perch" -> "surgeonfish";
            case "opaleye" -> "surgeonfish";
            case "senorita" -> "needlefish";
            case "cleaner_wrasse" -> "needlefish";
            case "pacific_bonito" -> "needlefish";
            case "blackfin_tuna" -> "needlefish";
            case "red_snapper" -> "surgeonfish";
            case "bluestriped_grunt" -> "surgeonfish";
            case "blacksmith" -> "surgeonfish";
            case "flame_angelfish" -> "surgeonfish";
            case "white_seabass" -> "needlefish";
            case "bluehead_wrasse" -> "needlefish";
            case "moon_wrasse" -> "needlefish";
            case "sixline_wrasse" -> "needlefish";
            case "rock_wrasse" -> "needlefish";
            case "giant_kelpfish" -> "needlefish";
            case "nassau_grouper" -> "needlefish";
            case "red_grouper" -> "needlefish";
            case "coral_grouper" -> "needlefish";
            case "raccoon_butterflyfish" -> "surgeonfish";
            case "threadfin_butterflyfish" -> "surgeonfish";
            case "foureye_butterflyfish" -> "surgeonfish";
            case "spotfin_butterflyfish" -> "surgeonfish";
            case "pennant_bannerfish" -> "surgeonfish";
            case "california_corbina" -> "needlefish";
            case "northern_whiting" -> "needlefish";
            case "spotfin_croaker" -> "needlefish";
            case "golden_tilefish" -> "seabass";
            case "sablefish" -> "needlefish";
            case "wreckfish" -> "needlefish";
            case "pompano" -> "needlefish";
            case "striped_mullet" -> "needlefish";
            case "sheepshead" -> "needlefish";
            case "sargo" -> "needlefish";
            case "queenfish" -> "needlefish";
            case "jacksmelt" -> "needlefish";
            case "white_sucker" -> "needlefish";
            case "bonytail_chub" -> "needlefish";
            case "pacific_sand_lance" -> "needlefish";
            case "sergeant_major" -> "needlefish";
            case "pinfish" -> "needlefish";
            case "salema" -> "needlefish";
            case "blue_and_gold_fusilier" -> "needlefish";
            case "halfmoon" -> "needlefish";
            case "rainbow_runner" -> "needlefish";
            case "bigeye_scad" -> "needlefish";
            case "golden_sweeper" -> "needlefish";
            case "boesemani_rainbowfish" -> "needlefish";
            case "yellowtail_snapper" -> "surgeonfish";
            case "french_grunt" -> "surgeonfish";
            case "porkfish" -> "surgeonfish";
            case "oriental_sweetlips" -> "surgeonfish";
            case "harlequin_sweetlips" -> "surgeonfish";
            case "ribboned_sweetlips" -> "surgeonfish";
            case "hogfish" -> "surgeonfish";
            case "gag_grouper" -> "needlefish";
            case "potato_grouper" -> "needlefish";
            case "panther_grouper" -> "needlefish";
            case "white_cloud_minnow" -> "needlefish";
            case "harlequin_rasbora" -> "needlefish";
            case "cherry_barb" -> "needlefish";
            case "zebra_danio" -> "needlefish";
            case "fathead_minnow" -> "needlefish";
            case "rosy_red_minnow" -> "needlefish";
            case "common_minnow" -> "needlefish";
            case "blacknose_dace" -> "needlefish";
            case "redbelly_dace" -> "needlefish";
            case "red_shiner" -> "needlefish";
            case "golden_shiner" -> "needlefish";
            case "mosquitofish" -> "needlefish";
            case "mummichog" -> "needlefish";
            case "threespine_stickleback" -> "needlefish";
            case "topsmelt" -> "needlefish";
            case "woolly_sculpin" -> "needlefish";
            case "reef_finspot" -> "needlefish";
            case "blackeye_goby" -> "needlefish";
            case "bluebanded_goby" -> "needlefish";
            case "frillfin_goby" -> "needlefish";
            case "longjaw_mudsucker" -> "needlefish";
            case "spotted_kelpfish" -> "needlefish";
            case "arrow_goby" -> "needlefish";
            case "tidewater_goby" -> "needlefish";
            case "california_killifish" -> "needlefish";
            case "sheepshead_minnow" -> "needlefish";
            case "rainwater_killifish" -> "needlefish";
            case "sailfin_molly" -> "needlefish";
            case "northern_clingfish" -> "needlefish";
            case "emperor_angelfish", "copperband_butterflyfish", "foxface_rabbitfish", "sailfin_tang", "moorish_idol", "lookdown" -> "surgeonfish";
            case "garibaldi" -> "surgeonfish";
            case "blue_green_chromis", "blue_chromis", "pink_anthias", "banggai_cardinalfish", "firefish", "pajama_cardinalfish", "striped_eel_catfish" -> "tetra";
            case "tidepool_sculpin", "cabezon", "flying_gurnard" -> "stonefish";
            case "royal_gramma" -> "pupfish";
            case "cory_panda", "cory_black_venezuela", "cory_gold_stripe", "cory_albino_pearl", "cory_blue_steel", "cory_champagne", "cory_blue", "cory_orange_laser", "cory_sterbai", "yellowfin_goatfish", "red_mullet", "red_sea_goatfish" -> "corydora";
            case "lamprey" -> "hagfish";
            case "napoleon_wrasse" -> "parrotfish";
            default -> null;
        };
    }

    static AttributeSupplier.Builder attributes(String id) {
        boolean parrot = "parrotfish".equals(body(id));
        boolean sturdy = parrot || "squirrelfish".equals(body(id));
        boolean wary = parrot || "stonefish".equals(body(id)) || "hagfish".equals(body(id));
        return Guitarfish.createAttributes()
                .add(Attributes.MAX_HEALTH, sturdy ? 6.0D : "hagfish".equals(body(id)) ? 4.0D : 3.0D)
                .add(Attributes.MOVEMENT_SPEED, "pupfish".equals(body(id)) ? 0.6D : 0.5D)
                .add(Attributes.FOLLOW_RANGE, wary ? 8.0D : 4.0D);
    }

    private String body() {
        return body(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(getType()).getPath());
    }

    @Override
    protected void registerGoals() {
        String kind = body();
        if ("blenny".equals(kind)) return;
        boolean school = !loner() && ("surgeonfish".equals(kind) || "squirrelfish".equals(kind) || "tetra".equals(kind) || "pupfish".equals(kind) || "corydora".equals(kind) || "needlefish".equals(kind));
        if (school) goalSelector.addGoal(0, new FollowLeader(this));
        goalSelector.addGoal(1, new TemptGoal(this, 1.1D, Ingredient.of(Items.BREAD), false));
        goalSelector.addGoal(2, new AvoidEntityGoal<>(this, Player.class, p -> p.isInWater(), 16.0F, 1.5D, 1.5D,
                EntitySelector.NO_CREATIVE_OR_SPECTATOR::test));
        if ("stonefish".equals(kind)) goalSelector.addGoal(0, new Sit(this));
        else if (!"squirrelfish".equals(kind) && !"tetra".equals(kind) && !"pupfish".equals(kind) && !"seabass".equals(kind)
                && !"rockfish".equals(kind) && !"needlefish".equals(kind)) goalSelector.addGoal(3, new Graze(this));
        if (hugsCover()) goalSelector.addGoal(4, new CoverSwim(this));
        else if ("stonefish".equals(kind)) goalSelector.addGoal(4, new BottomSwim(this));
        else goalSelector.addGoal(4, new RandomSwimmingGoal(this, 1.0D, "stonefish".equals(kind) ? 40 : 10));
        if (school) {
            goalSelector.addGoal(3, new StayInWater(this));
            goalSelector.addGoal(5, new Boids(this));
        }
    }

    private static class BottomSwim extends RandomSwimmingGoal {
        BottomSwim(ReefFish fish) { super(fish, 1.0D, 40); }

        @Override
        protected Vec3 getPosition() {
            Vec3 target = super.getPosition();
            if (target == null) return null;
            BlockPos.MutableBlockPos at = BlockPos.containing(target).mutable();
            while (at.getY() > mob.level().getMinBuildHeight() && mob.level().getFluidState(at.below()).is(FluidTags.WATER)
                    && mob.level().getBlockState(at.below()).getCollisionShape(mob.level(), at.below()).isEmpty()) {
                at.move(net.minecraft.core.Direction.DOWN);
            }
            return Vec3.atBottomCenterOf(at).add(0.0D, 0.15D, 0.0D);
        }
    }

    private boolean hugsCover() {
        String id = net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(getType()).getPath();
        return id.endsWith("_wrasse") && !"napoleon_wrasse".equals(id) || "senorita".equals(id) || "giant_kelpfish".equals(id);
    }

    // short swims from one bit of rock or weed to the next
    private static class CoverSwim extends RandomSwimmingGoal {
        private final ReefFish fish;

        CoverSwim(ReefFish fish) {
            super(fish, 1.0D, 20);
            this.fish = fish;
        }

        @Override
        protected Vec3 getPosition() {
            var random = fish.getRandom();
            for (int i = 0; i < 40; i++) {
                BlockPos at = fish.blockPosition().offset(random.nextInt(13) - 6, random.nextInt(5) - 3, random.nextInt(13) - 6);
                if (fish.level().getFluidState(at).is(FluidTags.WATER)
                        && fish.level().getBlockState(at).getCollisionShape(fish.level(), at).isEmpty()
                        && fish.besideCover(at)) return Vec3.atCenterOf(at);
            }
            return super.getPosition();
        }
    }

    private boolean loner() {
        String id = net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(getType()).getPath();
        return java.util.Set.of("garibaldi", "northern_clingfish", "woolly_sculpin", "reef_finspot", "blackeye_goby", "bluebanded_goby", "frillfin_goby", "longjaw_mudsucker", "spotted_kelpfish", "arrow_goby", "tidewater_goby").contains(id) || "wreckfish".equals(id) || id.endsWith("_grouper") || "flame_angelfish".equals(id) || "sixline_wrasse".equals(id) || "giant_kelpfish".equals(id);
    }

    boolean schools() {
        String kind = body();
        return !loner() && ("surgeonfish".equals(kind) || "squirrelfish".equals(kind) || "tetra".equals(kind)
                || "pupfish".equals(kind) || "needlefish".equals(kind));
    }

    @Override
    protected boolean plain() { return true; }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(GRAZING, false);
    }

    boolean isGrazing() { return entityData.get(GRAZING); }

    @Override
    public void aiStep() {
        boolean perches = "blenny".equals(body());
        // only a fish that has touched down flops, so these forget they touched
        if (perches && !isInWater()) verticalCollision = false;
        super.aiStep();
        if (perches && isEffectiveAi()) hop();
        rollBefore = roll;
        if (!isNoAi()) {
            float target = -Mth.clamp((getYRot() - yRotO) * 0.1F, -0.45F, 0.45F);
            roll += (target - roll) * 0.05F;
        }
    }

    // Gobies, blennies and gunnels sit on a perch for a long while, then make one neat hop to another
    // with open space over it, in the water or up onto the rocks above it
    private Vec3 from, to;
    private int arc, arcTicks, pausing = 40, startledAt = -200;

    private void hop() {
        if (to != null) {
            arc++;
            double t = arc / (double) arcTicks;
            double lift = Math.max(0.0D, to.y - from.y) + 0.25D;
            Vec3 at = from.lerp(to, t).add(0.0D, lift * 4.0D * t * (1.0D - t), 0.0D);
            if (!level().noCollision(this, getBoundingBox().move(at.subtract(position())).deflate(1.0E-4D))) {
                endHop();
                return;
            }
            setPos(at.x, at.y, at.z);
            setDeltaMovement(Vec3.ZERO);
            if (arc >= arcTicks) endHop();
            return;
        }
        if (isNoGravity()) setNoGravity(false);
        Vec3 v = getDeltaMovement();
        if (isInWater()) setDeltaMovement(v.x * 0.5D, -0.03D, v.z * 0.5D);
        else setDeltaMovement(v.x * 0.5D, v.y, v.z * 0.5D);
        Player near = level().getNearestPlayer(this, 2.0D);
        if (near != null && near.isInWater() && !near.isCreative() && !near.isSpectator()
                && tickCount - startledAt > 200 && pausing > 10) {
            startledAt = tickCount;
            pausing = 10;
        }
        if (pausing > 0) {
            pausing--;
            return;
        }
        Vec3 spot = perch();
        if (spot == null) {
            pausing = 60;
            return;
        }
        from = position();
        to = spot;
        arc = 0;
        arcTicks = 7 + (int) (from.distanceTo(to) * 4.0D);
        float way = (float) (Mth.atan2(to.z - from.z, to.x - from.x) * Mth.RAD_TO_DEG) - 90.0F;
        setYRot(way);
        yBodyRot = way;
        yHeadRot = way;
        setNoGravity(true);
    }

    private void endHop() {
        to = null;
        setNoGravity(false);
        setDeltaMovement(Vec3.ZERO);
        // ten to thirty seconds on the perch
        pausing = 60 + getRandom().nextInt(140);
    }

    // a solid top close by, clear above, never more than a block up, and never far from the water
    private Vec3 perch() {
        var random = getRandom();
        Vec3 best = null;
        double score = -1.0D;
        for (int i = 0; i < 24; i++) {
            double x = getX() + random.nextDouble() * 4.0D - 2.0D, z = getZ() + random.nextDouble() * 4.0D - 2.0D;
            if ((x - getX()) * (x - getX()) + (z - getZ()) * (z - getZ()) < 0.16D) continue;
            BlockPos cell = BlockPos.containing(x, getY() + 0.1D + random.nextInt(3) - 1, z);
            for (BlockPos at : new BlockPos[] { cell, cell.below() }) {
                var state = level().getBlockState(at);
                var shape = state.getCollisionShape(level(), at);
                if (shape.isEmpty() || state.is(net.minecraft.world.level.block.Blocks.BARRIER)) continue;
                double top = at.getY() + shape.max(net.minecraft.core.Direction.Axis.Y);
                if (top > getY() + 1.05D || top < getY() - 2.0D) continue;
                Vec3 spot = new Vec3(x, top, z);
                var box = getDimensions(getPose()).makeBoundingBox(spot);
                // open water or air above, not a crack or an overhang
                if (!level().noCollision(this, box.expandTowards(0.0D, 0.8D, 0.0D))) continue;
                if (!arcClear(spot) || !nearWater(BlockPos.containing(spot))) continue;
                double s = random.nextDouble() + (besideCover(BlockPos.containing(spot)) ? 0.6D : 0.0D)
                        + (level().getFluidState(BlockPos.containing(spot)).is(FluidTags.WATER) ? 0.5D : 0.0D);
                if (s > score) {
                    score = s;
                    best = spot;
                }
                break;
            }
        }
        return best;
    }

    private boolean arcClear(Vec3 spot) {
        Vec3 start = position();
        double lift = Math.max(0.0D, spot.y - start.y) + 0.25D;
        for (int i = 1; i <= 10; i++) {
            double t = i / 10.0D;
            Vec3 at = start.lerp(spot, t).add(0.0D, lift * 4.0D * t * (1.0D - t), 0.0D);
            if (!level().noCollision(this, getBoundingBox().move(at.subtract(start)).deflate(0.02D))) return false;
        }
        return true;
    }

    private boolean nearWater(BlockPos spot) {
        for (BlockPos at : BlockPos.betweenClosed(spot.offset(-3, -2, -3), spot.offset(3, 0, 3))) {
            if (level().getFluidState(at).is(FluidTags.WATER)) return true;
        }
        return false;
    }

    @Override
    protected void handleAirSupply(int airSupply) {
        if ("blenny".equals(body())) setAirSupply(getMaxAirSupply());
        else super.handleAirSupply(airSupply);
    }

    // a rock, plant or block standing off the bed right next to this spot; tank glass does not count
    private boolean besideCover(BlockPos spot) {
        BlockPos.MutableBlockPos at = new BlockPos.MutableBlockPos();
        for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
                at.setWithOffset(spot, dx, 0, dz);
                var state = level().getBlockState(at);
                var block = state.getBlock();
                if (!(state.isAir() || block instanceof net.minecraft.world.level.block.LiquidBlock
                        || block instanceof SunbeamBlock || block instanceof WaveTopBlock || block instanceof TankGlassBlock
                        || block instanceof ThinGlassBlock || block instanceof HalfThinGlassBlock)) return true;
            }
        }
        return false;
    }

    @Override
    public void travel(Vec3 input) {
        if (to != null) return;
        if (isEffectiveAi() && isInWater() && !"corydora".equals(body())) {
            moveRelative(getSpeed(), input);
            move(MoverType.SELF, getDeltaMovement());
            setDeltaMovement(getDeltaMovement().scale(0.9D));
        } else {
            super.travel(input);
        }
    }

    private static class StayInWater extends Goal {
        private final ReefFish fish;

        StayInWater(ReefFish fish) { this.fish = fish; }

        @Override
        public boolean canUse() { return fish.isUnderWater(); }

        @Override
        public void tick() {
            if (!fish.level().getFluidState(fish.blockPosition().above()).isEmpty()) return;
            double amount = Math.max(0.1D, Math.abs(fish.getDeltaMovement().y));
            fish.addDeltaMovement(new Vec3(0.0D, -amount, 0.0D));
        }
    }

    // their schooling: drift toward the group, match its heading, keep a little apart
    private static class Boids extends Goal {
        private final ReefFish fish;
        private List<ReefFish> near = new java.util.ArrayList<>();
        private int wait;

        Boids(ReefFish fish) { this.fish = fish; }

        @Override
        public boolean canUse() {
            if (fish.isGrazing() || !fish.isUnderWater()) return false;
            if (--wait <= 0) {
                wait = adjustedTickDelay(40);
                near = ShoalSaver.nearest(fish, ReefFish.class);
            } else {
                near.removeIf(o -> !o.isAlive());
            }
            return !near.isEmpty();
        }

        @Override
        public boolean canContinueToUse() {
            near.removeIf(o -> !o.isAlive());
            return fish.isUnderWater() && !fish.isGrazing() && !near.isEmpty();
        }

        @Override
        public void tick() {
            if (near.isEmpty()) return;
            double max = fish.getAttributeValue(Attributes.MOVEMENT_SPEED);
            Vec3 apart = Vec3.ZERO, heading = Vec3.ZERO, middle = Vec3.ZERO;
            for (ReefFish other : near) {
                Vec3 to = other.position().subtract(fish.position());
                if (to.length() < 0.5D) apart = apart.subtract(to);
                heading = heading.add(other.getDeltaMovement());
                middle = middle.add(other.position());
            }
            double each = 1.0D / near.size();
            Vec3 push = middle.scale(each).subtract(fish.position()).scale(0.05D)
                    .add(heading.scale(each).subtract(fish.getDeltaMovement()).scale(0.4D))
                    .add(apart.scale(0.25D));
            if (fish.getDeltaMovement().length() < max * 0.001D) {
                float yaw = (float) (fish.getRandom().nextGaussian() * 40.0D - 20.0D);
                float pitch = (float) (fish.getRandom().nextGaussian() * 2.0D - 1.0D);
                push = push.add(Vec3.directionFromRotation(pitch, yaw).scale(0.1D));
            } else {
                push = push.add(fish.getForward().scale(0.1D));
            }
            if (push.length() > max * 0.075D) push = push.normalize().scale(max * 0.075D);
            fish.addDeltaMovement(push);
            Vec3 at = fish.position().add(fish.getDeltaMovement());
            fish.lookAt(net.minecraft.commands.arguments.EntityAnchorArgument.Anchor.EYES,
                    new Vec3(at.x, at.y + fish.getEyeHeight(), at.z));
        }
    }

    private static class FollowLeader extends Goal {
        private final ReefFish fish;
        private ReefFish leader;
        private int look, move;

        FollowLeader(ReefFish fish) {
            this.fish = fish;
            this.look = reducedTickDelay(200 + fish.getRandom().nextInt(200) % 20);
        }

        @Override
        public boolean canUse() {
            if (look-- > 0) return false;
            look = reducedTickDelay(200 + fish.getRandom().nextInt(200) % 20);
            leader = null;
            // the oldest of the group nearby leads, so two never follow each other
            for (ReefFish other : fish.level().getEntitiesOfClass(ReefFish.class, fish.getBoundingBox().inflate(8.0D),
                    o -> o.getType() == fish.getType())) {
                if (other.getId() < (leader == null ? fish.getId() : leader.getId())) leader = other;
            }
            return leader != null;
        }

        @Override
        public boolean canContinueToUse() {
            return leader != null && leader.isAlive() && fish.distanceToSqr(leader) <= 121.0D;
        }

        @Override
        public void start() { move = 0; }

        @Override
        public void tick() {
            if (--move <= 0) {
                move = adjustedTickDelay(10);
                fish.getNavigation().moveTo(leader, 1.0D);
            }
        }
    }

    // their stonefish settles onto the bottom for a while now and then
    private static class Sit extends Goal {
        private final ReefFish fish;
        private int left, next;

        Sit(ReefFish fish) {
            this.fish = fish;
            setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
            this.next = 100 + fish.getRandom().nextInt(15) * 20;
        }

        @Override
        public boolean canUse() {
            return next <= fish.tickCount && fish.level().getNearestPlayer(fish, 32.0D) != null
                    && fish.getRandom().nextInt(40) == 0;
        }

        @Override
        public boolean canContinueToUse() { return left > 0 && fish.isInWater(); }

        @Override
        public void start() {
            left = 120 + fish.getRandom().nextInt(10) * 24;
            next = fish.tickCount + left + 300 + fish.getRandom().nextInt(15) * 30;
            fish.entityData.set(GRAZING, true);
        }

        @Override
        public void stop() { fish.entityData.set(GRAZING, false); }

        @Override
        public void tick() {
            left--;
            fish.setDeltaMovement(fish.getDeltaMovement().subtract(0.0D, 0.01D, 0.0D));
            fish.getNavigation().stop();
        }
    }

    // picks at algae covered blocks now and then
    private static class Graze extends Goal {
        private final ReefFish fish;
        private BlockPos food;
        private int left, next;

        Graze(ReefFish fish) {
            this.fish = fish;
            setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
            this.next = 400 + fish.getRandom().nextInt(10) * 80;
        }

        private TagKey<Block> food() { return "hagfish".equals(fish.body()) ? SCRAPS : GRAZE_ON; }

        @Override
        public boolean canUse() {
            if (next > fish.tickCount) return false;
            BlockPos here = fish.blockPosition();
            for (BlockPos pos : BlockPos.betweenClosed(here.offset(-4, -2, -4), here.offset(4, 2, 4))) {
                if (fish.level().getBlockState(pos).is(food()) && fish.level().getFluidState(pos.above()).is(FluidTags.WATER)) {
                    food = pos.immutable();
                    return true;
                }
            }
            next = fish.tickCount + 40;
            return false;
        }

        @Override
        public boolean canContinueToUse() { return left > 0 && fish.level().getBlockState(food).is(food()); }

        @Override
        public void start() {
            left = 60;
            next = fish.tickCount + 400 + fish.getRandom().nextInt(400);
        }

        @Override
        public void stop() { fish.entityData.set(GRAZING, false); }

        @Override
        public void tick() {
            left--;
            double x = food.getX() + 0.5D, y = food.getY() + 0.5D, z = food.getZ() + 0.5D;
            fish.getNavigation().moveTo(x, y, z, 1.0D);
            fish.getLookControl().setLookAt(x, y, z);
            if (fish.distanceToSqr(x, y, z) > 2.0D) return;
            fish.getNavigation().stop();
            fish.entityData.set(GRAZING, true);
            if (left % 10 == 0 && fish.level() instanceof ServerLevel level) {
                level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, level.getBlockState(food)),
                        x, y + 0.8D, z, 3, 0.07D, 0.07D, 0.07D, 1.0D);
            }
        }
    }
}

package com.example.guitarfish;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.phys.HitResult;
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
            case "bowmouth" -> new float[] { 0.55F, 0.62F, 0.17F };
            case "alligator_gar" -> new float[] { 1.26F, 1.26F, 0.15F };
            case "sawfish" -> new float[] { 2.12F, 1.88F, 0.38F };
            case "blue_sawfish" -> new float[] { 2.12F, 1.88F, 0.38F };
            case "goliath_grouper" -> new float[] { 1.51F, 1.99F, 0.55F };
            case "bat_ray" -> new float[] { 0.38F, 1.05F, 0.36F };
            case "nurse_shark" -> new float[] { 1.10F, 1.69F, 0.24F };
            case "port_jackson_shark" -> new float[] { 0.59F, 0.59F, 0.17F };
            case "epaulette_shark" -> new float[] { 0.55F, 0.55F, 0.13F };
            case "brownbanded_bamboo_shark" -> new float[] { 0.55F, 0.55F, 0.13F };
            case "swellshark" -> new float[] { 0.60F, 0.60F, 0.18F };
            case "narwhal" -> new float[] { 2.00F, 1.75F, 0.45F };
            case "beluga" -> new float[] { 1.75F, 1.75F, 0.45F };
            case "horn_shark" -> new float[] { 0.59F, 0.59F, 0.17F };
            case "lumpsucker" -> new float[] { 0.30F, 0.49F, 0.16F };
            case "trumpetfish" -> new float[] { 0.88F, 1.12F, 0.07F };
            case "pipefish" -> new float[] { 0.45F, 0.55F, 0.03F };
            case "cownose_ray" -> new float[] { 0.38F, 1.05F, 0.36F };
            case "electric_eel", "blue_ribbon_eel", "zebra_moray", "wolf_eel" -> new float[] { 1.19F, 1.19F, 0.10F };
            case "paddlefish" -> new float[] { 1.70F, 1.30F, 0.20F };
            case "wels_catfish" -> new float[] { 1.14F, 1.93F, 0.38F };
            case "colossal_siphonophore", "pyrosome" -> new float[] { 0.30F, 0.30F, 0.30F };
            case "salp" -> new float[] { 0.45F, 0.45F, 0.25F };
            case "siphonophore" -> new float[] { 0.30F, 0.30F, 0.30F };
            case "giant_siphonophore" -> new float[] { 0.55F, 0.55F, 0.55F };
            case "tarpon" -> new float[] { 1.11F, 1.18F, 0.18F };
            case "amberjack" -> new float[] { 1.05F, 1.23F, 0.22F };
            case "cobia" -> new float[] { 1.04F, 1.17F, 0.20F };
            case "sturgeon" -> new float[] { 1.60F, 1.40F, 0.28F };
            case "whalefish" -> new float[] { 0.43F, 0.65F, 0.09F };
            case "bichir" -> new float[] { 0.45F, 0.59F, 0.08F };
            case "green_abalone" -> new float[] { 0.28F, 0.28F, 0.12F };
            case "checkered_periwinkle" -> new float[] { 0.14F, 0.14F, 0.08F };
            case "purple_olive_snail" -> new float[] { 0.14F, 0.14F, 0.08F };
            case "mossy_chiton" -> new float[] { 0.28F, 0.28F, 0.12F };
            case "black_chiton" -> new float[] { 0.28F, 0.28F, 0.12F };
            case "purple_chiton" -> new float[] { 0.28F, 0.28F, 0.12F };
            case "blue_chiton" -> new float[] { 0.28F, 0.28F, 0.12F };
            case "green_chiton" -> new float[] { 0.28F, 0.28F, 0.12F };
            case "chiton" -> new float[] { 0.28F, 0.28F, 0.10F };
            case "blue_glaucus" -> new float[] { 0.19F, 0.23F, 0.10F };
            case "sunflower_star" -> new float[] { 0.54F, 0.54F, 0.20F };
            case "sand_dollar" -> new float[] { 0.31F, 0.31F, 0.20F };
            case "tan_sand_dollar" -> new float[] { 0.31F, 0.31F, 0.20F };
            case "brown_sand_dollar" -> new float[] { 0.31F, 0.31F, 0.20F };
            case "green_sand_dollar" -> new float[] { 0.31F, 0.31F, 0.20F };
            case "red_frogfish" -> new float[] { 0.42F, 0.56F, 0.21F };
            case "yellow_frogfish" -> new float[] { 0.42F, 0.56F, 0.21F };
            case "white_frogfish" -> new float[] { 0.42F, 0.56F, 0.21F };
            case "wobbegong" -> new float[] { 1.16F, 1.23F, 0.28F };
            case "zebra_shark" -> new float[] { 1.27F, 1.53F, 0.19F };
            case "whitetip_reef_shark" -> new float[] { 0.94F, 1.50F, 0.19F };
            case "sevengill_shark" -> new float[] { 0.95F, 1.55F, 0.21F };
            case "sand_tiger_shark" -> new float[] { 1.18F, 1.82F, 0.24F };
            case "lemon_shark" -> new float[] { 1.08F, 1.92F, 0.25F };
            case "conger_eel" -> new float[] { 1.63F, 1.63F, 0.10F };
            case "porcupinefish" -> new float[] { 0.51F, 1.01F, 0.29F };
            case "giant_sea_bass" -> new float[] { 1.30F, 1.70F, 0.48F };
            case "sockeye_salmon" -> new float[] { 0.50F, 0.65F, 0.14F };
            case "male_sockeye_salmon" -> new float[] { 0.75F, 0.75F, 0.17F };
            case "coho_salmon" -> new float[] { 0.72F, 0.91F, 0.19F };
            case "chinook_salmon" -> new float[] { 0.82F, 1.05F, 0.22F };
            case "atlantic_salmon" -> new float[] { 0.78F, 1.00F, 0.21F };
            case "rainbow_trout" -> new float[] { 0.35F, 0.44F, 0.09F };
            case "steelhead" -> new float[] { 0.44F, 0.56F, 0.12F };
            case "cutthroat_trout" -> new float[] { 0.15F, 0.20F, 0.04F };
            case "lake_trout" -> new float[] { 0.44F, 0.56F, 0.12F };
            case "arctic_char" -> new float[] { 0.22F, 0.28F, 0.06F };
            case "grayling" -> new float[] { 0.41F, 0.52F, 0.10F };
            case "sea_trout" -> new float[] { 0.66F, 0.84F, 0.17F };
            case "brycon_hilarii" -> new float[] { 0.50F, 0.63F, 0.13F };
            case "golden_dorado" -> new float[] { 0.62F, 0.79F, 0.16F };
            case "atlantic_cod" -> new float[] { 1.03F, 1.03F, 0.28F };
            case "haddock" -> new float[] { 0.58F, 0.58F, 0.16F };
            case "pollock" -> new float[] { 0.66F, 0.66F, 0.17F };
            case "emperor_angelfish" -> new float[] { 0.38F, 0.50F, 0.15F };
            case "copperband_butterflyfish" -> new float[] { 0.27F, 0.32F, 0.09F };
            case "foxface_rabbitfish" -> new float[] { 0.45F, 0.48F, 0.09F };
            case "sailfin_tang" -> new float[] { 0.34F, 0.52F, 0.15F };
            case "moorish_idol" -> new float[] { 0.24F, 0.36F, 0.10F };
            case "blue_green_chromis" -> new float[] { 0.21F, 0.27F, 0.06F };
            case "blue_chromis" -> new float[] { 0.21F, 0.27F, 0.06F };
            case "pink_anthias" -> new float[] { 0.22F, 0.29F, 0.06F };
            case "cabezon" -> new float[] { 0.33F, 0.61F, 0.51F };
            case "flying_gurnard" -> new float[] { 0.45F, 0.70F, 0.90F };
            case "tidepool_sculpin" -> new float[] { 0.27F, 0.37F, 0.35F };
            case "banggai_cardinalfish" -> new float[] { 0.19F, 0.31F, 0.06F };
            case "firefish" -> new float[] { 0.19F, 0.31F, 0.06F };
            case "royal_gramma" -> new float[] { 0.24F, 0.36F, 0.11F };
            case "pajama_cardinalfish" -> new float[] { 0.19F, 0.25F, 0.06F };
            case "cory_panda", "cory_black_venezuela", "cory_gold_stripe", "cory_albino_pearl", "cory_blue_steel", "cory_champagne" -> new float[] { 0.13F, 0.20F, 0.05F };
            case "cory_blue", "cory_orange_laser", "cory_sterbai" -> new float[] { 0.11F, 0.16F, 0.04F };
            case "yellowfin_goatfish" -> new float[] { 0.47F, 0.47F, 0.14F };
            case "red_mullet" -> new float[] { 0.37F, 0.37F, 0.11F };
            case "red_sea_goatfish" -> new float[] { 0.39F, 0.39F, 0.12F };
            case "starry_flounder", "sand_flounder", "peacock_flounder" -> new float[] { 0.55F, 0.45F, 0.40F };
            case "summer_flounder" -> new float[] { 0.95F, 0.80F, 0.45F };
            case "pacific_halibut" -> new float[] { 1.18F, 1.00F, 0.55F };
            case "classic_angelfish", "leopoldi_angelfish" -> new float[] { 0.22F, 0.32F, 0.06F };
            case "spotted_porcupinefish", "mbu_puffer" -> new float[] { 0.74F, 0.74F, 0.34F };
            case "ornate_boxfish" -> new float[] { 0.30F, 0.49F, 0.16F };
            case "striped_eel_catfish" -> new float[] { 0.16F, 0.38F, 0.07F };
            case "lookdown" -> new float[] { 0.35F, 0.45F, 0.08F };
            case "striped_bass" -> new float[] { 0.72F, 0.84F, 0.14F };
            case "kelp_bass" -> new float[] { 0.43F, 0.79F, 0.15F };
            case "barred_sand_bass" -> new float[] { 0.43F, 0.79F, 0.15F };
            case "gopher_rockfish" -> new float[] { 0.36F, 0.45F, 0.12F };
            case "vermilion_rockfish" -> new float[] { 0.45F, 0.56F, 0.15F };
            case "copper_rockfish" -> new float[] { 0.41F, 0.52F, 0.14F };
            case "rockpool_blenny" -> new float[] { 0.22F, 0.29F, 0.05F };
            case "bay_blenny" -> new float[] { 0.22F, 0.29F, 0.05F };
            case "rockweed_gunnel" -> new float[] { 0.30F, 0.64F, 0.07F };
            case "yellow_watchman_goby" -> new float[] { 0.19F, 0.25F, 0.04F };
            case "catalina_goby" -> new float[] { 0.16F, 0.21F, 0.04F };
            case "barred_surfperch" -> new float[] { 0.43F, 0.47F, 0.12F };
            case "shiner_perch" -> new float[] { 0.26F, 0.30F, 0.07F };
            case "striped_seaperch" -> new float[] { 0.43F, 0.47F, 0.12F };
            case "black_perch" -> new float[] { 0.43F, 0.47F, 0.12F };
            case "opaleye" -> new float[] { 0.43F, 0.49F, 0.11F };
            case "senorita" -> new float[] { 0.36F, 0.39F, 0.09F };
            case "lingcod" -> new float[] { 0.74F, 0.79F, 0.18F };
            case "blue_lingcod" -> new float[] { 0.74F, 0.79F, 0.18F };
            case "cleaner_wrasse" -> new float[] { 0.27F, 0.29F, 0.07F };
            case "pacific_bonito" -> new float[] { 0.37F, 0.42F, 0.09F };
            case "blackfin_tuna" -> new float[] { 0.82F, 0.93F, 0.18F };
            case "red_snapper" -> new float[] { 0.61F, 0.69F, 0.16F };
            case "bluestriped_grunt" -> new float[] { 0.45F, 0.50F, 0.12F };
            case "blacksmith" -> new float[] { 0.32F, 0.36F, 0.09F };
            case "flame_angelfish" -> new float[] { 0.21F, 0.23F, 0.06F };
            case "white_seabass" -> new float[] { 0.70F, 1.00F, 0.16F };
            case "bluehead_wrasse" -> new float[] { 0.27F, 0.29F, 0.07F };
            case "moon_wrasse" -> new float[] { 0.38F, 0.41F, 0.09F };
            case "sixline_wrasse" -> new float[] { 0.19F, 0.20F, 0.05F };
            case "rock_wrasse" -> new float[] { 0.40F, 0.43F, 0.10F };
            case "giant_kelpfish" -> new float[] { 0.57F, 0.61F, 0.14F };
            case "nassau_grouper" -> new float[] { 0.66F, 0.75F, 0.18F };
            case "red_grouper" -> new float[] { 0.59F, 0.68F, 0.16F };
            case "coral_grouper" -> new float[] { 0.53F, 0.60F, 0.14F };
            case "raccoon_butterflyfish" -> new float[] { 0.27F, 0.32F, 0.09F };
            case "threadfin_butterflyfish" -> new float[] { 0.27F, 0.32F, 0.09F };
            case "foureye_butterflyfish" -> new float[] { 0.22F, 0.26F, 0.07F };
            case "spotfin_butterflyfish" -> new float[] { 0.25F, 0.30F, 0.08F };
            case "pennant_bannerfish" -> new float[] { 0.27F, 0.32F, 0.09F };
            case "california_corbina" -> new float[] { 0.42F, 0.59F, 0.09F };
            case "northern_whiting" -> new float[] { 0.35F, 0.50F, 0.08F };
            case "spotfin_croaker" -> new float[] { 0.47F, 0.53F, 0.14F };
            case "golden_tilefish" -> new float[] { 0.52F, 0.96F, 0.18F };
            case "sablefish" -> new float[] { 0.57F, 0.81F, 0.13F };
            case "patagonian_toothfish" -> new float[] { 0.95F, 1.02F, 0.23F };
            case "wreckfish" -> new float[] { 0.75F, 0.85F, 0.20F };
            case "pompano" -> new float[] { 0.45F, 0.60F, 0.13F };
            case "striped_mullet" -> new float[] { 0.57F, 0.81F, 0.13F };
            case "sheepshead" -> new float[] { 0.54F, 0.61F, 0.16F };
            case "sargo" -> new float[] { 0.45F, 0.50F, 0.12F };
            case "queenfish" -> new float[] { 0.32F, 0.37F, 0.09F };
            case "jacksmelt" -> new float[] { 0.36F, 0.39F, 0.09F };
            case "red_drum" -> new float[] { 0.73F, 0.73F, 0.19F };
            case "white_sucker" -> new float[] { 0.49F, 0.60F, 0.11F };
            case "bonytail_chub" -> new float[] { 0.43F, 0.62F, 0.10F };
            case "pacific_sand_lance" -> new float[] { 0.17F, 0.23F, 0.05F };
            case "sergeant_major" -> new float[] { 0.26F, 0.29F, 0.04F };
            case "pinfish" -> new float[] { 0.26F, 0.29F, 0.04F };
            case "salema" -> new float[] { 0.29F, 0.31F, 0.05F };
            case "blue_and_gold_fusilier" -> new float[] { 0.36F, 0.39F, 0.06F };
            case "halfmoon" -> new float[] { 0.40F, 0.45F, 0.07F };
            case "rainbow_runner" -> new float[] { 0.66F, 0.74F, 0.11F };
            case "bigeye_scad" -> new float[] { 0.33F, 0.37F, 0.06F };
            case "golden_sweeper" -> new float[] { 0.19F, 0.21F, 0.04F };
            case "boesemani_rainbowfish" -> new float[] { 0.18F, 0.20F, 0.04F };
            case "yellowtail_snapper" -> new float[] { 0.56F, 0.64F, 0.12F };
            case "french_grunt" -> new float[] { 0.38F, 0.42F, 0.08F };
            case "porkfish" -> new float[] { 0.40F, 0.45F, 0.09F };
            case "oriental_sweetlips" -> new float[] { 0.52F, 0.58F, 0.11F };
            case "harlequin_sweetlips" -> new float[] { 0.52F, 0.58F, 0.11F };
            case "ribboned_sweetlips" -> new float[] { 0.52F, 0.58F, 0.11F };
            case "hogfish" -> new float[] { 0.57F, 0.63F, 0.12F };
            case "gag_grouper" -> new float[] { 0.84F, 0.96F, 0.22F };
            case "potato_grouper" -> new float[] { 1.03F, 1.17F, 0.26F };
            case "panther_grouper" -> new float[] { 0.51F, 0.59F, 0.13F };
            case "white_cloud_minnow" -> new float[] { 0.11F, 0.15F, 0.04F };
            case "harlequin_rasbora" -> new float[] { 0.12F, 0.15F, 0.04F };
            case "cherry_barb" -> new float[] { 0.12F, 0.15F, 0.04F };
            case "zebra_danio" -> new float[] { 0.12F, 0.16F, 0.04F };
            case "fathead_minnow" -> new float[] { 0.14F, 0.18F, 0.04F };
            case "rosy_red_minnow" -> new float[] { 0.14F, 0.18F, 0.04F };
            case "common_minnow" -> new float[] { 0.15F, 0.19F, 0.04F };
            case "blacknose_dace" -> new float[] { 0.14F, 0.18F, 0.04F };
            case "redbelly_dace" -> new float[] { 0.13F, 0.17F, 0.04F };
            case "red_shiner" -> new float[] { 0.14F, 0.18F, 0.04F };
            case "golden_shiner" -> new float[] { 0.18F, 0.24F, 0.04F };
            case "mosquitofish" -> new float[] { 0.11F, 0.15F, 0.04F };
            case "mummichog" -> new float[] { 0.15F, 0.21F, 0.04F };
            case "threespine_stickleback" -> new float[] { 0.12F, 0.16F, 0.04F };
            case "topsmelt" -> new float[] { 0.21F, 0.29F, 0.04F };
            case "woolly_sculpin" -> new float[] { 0.10F, 0.15F, 0.04F };
            case "reef_finspot" -> new float[] { 0.10F, 0.15F, 0.04F };
            case "blackeye_goby" -> new float[] { 0.10F, 0.15F, 0.04F };
            case "bluebanded_goby" -> new float[] { 0.10F, 0.15F, 0.04F };
            case "frillfin_goby" -> new float[] { 0.10F, 0.15F, 0.04F };
            case "longjaw_mudsucker" -> new float[] { 0.14F, 0.20F, 0.04F };
            case "spotted_kelpfish" -> new float[] { 0.14F, 0.20F, 0.04F };
            case "arrow_goby" -> new float[] { 0.09F, 0.13F, 0.04F };
            case "tidewater_goby" -> new float[] { 0.09F, 0.13F, 0.04F };
            case "california_killifish" -> new float[] { 0.09F, 0.13F, 0.04F };
            case "sheepshead_minnow" -> new float[] { 0.11F, 0.14F, 0.04F };
            case "rainwater_killifish" -> new float[] { 0.09F, 0.13F, 0.04F };
            case "sailfin_molly" -> new float[] { 0.14F, 0.18F, 0.04F };
            case "northern_clingfish" -> new float[] { 0.14F, 0.20F, 0.05F };
            case "lamprey" -> new float[] { 0.56F, 0.62F, 0.12F };
            case "garibaldi" -> new float[] { 0.37F, 0.43F, 0.10F };
            case "napoleon_wrasse" -> new float[] { 1.07F, 0.90F, 0.33F };
            case "thornback_ray" -> new float[] { 0.52F, 1.05F, 0.60F };
            case "black_diamond_ray" -> new float[] { 0.45F, 0.80F, 0.35F };
            case "goliath_tigerfish" -> new float[] { 0.98F, 1.12F, 0.22F };
            case "longnose_gar" -> new float[] { 1.00F, 1.00F, 0.11F };
            case "spotted_gar" -> new float[] { 0.75F, 0.75F, 0.08F };
            case "dogface_puffer" -> new float[] { 0.74F, 0.74F, 0.41F };
            case "fugu" -> new float[] { 0.74F, 0.74F, 0.34F };
            case "green_sea_turtle" -> new float[] { 0.70F, 0.84F, 0.56F };
            case "loggerhead_sea_turtle" -> new float[] { 0.74F, 0.89F, 0.56F };
            case "kemps_ridley_sea_turtle" -> new float[] { 0.57F, 0.68F, 0.43F };
            case "hawksbill_sea_turtle" -> new float[] { 0.63F, 0.76F, 0.49F };
            case "olive_ridley_sea_turtle" -> new float[] { 0.60F, 0.72F, 0.46F };
            case "leatherback_sea_turtle" -> new float[] { 1.18F, 1.42F, 0.98F };
            case "baby_sea_turtle" -> new float[] { 0.12F, 0.14F, 0.09F };
            // other mods' fish are measured from their hitbox
            default -> BuiltInRegistries.ENTITY_TYPE.getKey(e.getType()).getNamespace().equals("guitarfish")
                    ? new float[] { 0.3F, 0.3F, 0.2F }
                    : new float[] { Math.max(0.3F, e.getBbWidth()), Math.max(0.3F, e.getBbWidth()), Math.max(0.2F, e.getBbWidth() * 0.35F) };
        };
    }

    static boolean solid(Entity e, Vec3 p) {
        BlockPos pos = BlockPos.containing(p);
        VoxelShape shape = e.level().getBlockState(pos).getCollisionShape(e.level(), pos);
        if (shape.isEmpty()) return false;
        Vec3 in = p.subtract(pos.getX(), pos.getY(), pos.getZ());
        return shape.toAabbs().stream().anyMatch(box -> box.contains(in));
    }

    // is anything solid between the two points, thin panes included
    static boolean crosses(Entity e, Vec3 from, Vec3 to) {
        return e.level().clip(new ClipContext(from, to, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, e))
                .getType() != HitResult.Type.MISS;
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

    // is the whole outline of the fish, moved by this much and facing this way, free of glass and walls
    static boolean clear(Entity e, Vec3 move, float yaw) {
        float[] b = of(e);
        Vec3 middle = point(e, yaw, 0, 0).add(move);
        double wide = b[2] + 0.08D, nose = b[0] + 0.12D, tail = -b[1] - 0.12D;
        for (double along : new double[] { nose, nose * 0.5D, 0.0D, tail * 0.5D, tail }) {
            Vec3 spine = point(e, yaw, along, 0).add(move);
            if (along != 0.0D && crosses(e, middle, spine)) return false;
            if (crosses(e, spine, point(e, yaw, along, wide).add(move))
                    || crosses(e, spine, point(e, yaw, along, -wide).add(move))) return false;
        }
        return true;
    }
}

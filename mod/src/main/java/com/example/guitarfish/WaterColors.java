package com.example.guitarfish;

// name of each water colour and how much light it gives
public class WaterColors {
    // the colour of the water in a block, or -1 for ordinary water
    public static int of(net.minecraft.world.level.block.state.BlockState state) {
        if (state.getBlock() instanceof TintedWaterBlock water) return water.tint;
        return -1;
    }

    // a plant, anemone, coral or any other block with still water in it
    public static boolean decor(net.minecraft.world.level.block.state.BlockState state) {
        return !state.is(net.minecraft.world.level.block.Blocks.WATER) && !(state.getBlock() instanceof TintedWaterBlock)
                && state.getFluidState().isSource()
                && state.getFluidState().getType() == net.minecraft.world.level.material.Fluids.WATER;
    }

    // as of(), but decor has no colour of its own, so it takes the dyed water it is standing in,
    // looking through a whole patch of plants if need be
    public static int at(net.minecraft.world.level.BlockGetter level, net.minecraft.core.BlockPos pos) {
        net.minecraft.world.level.block.state.BlockState here = level.getBlockState(pos);
        if (!decor(here)) return of(here);
        java.util.ArrayDeque<net.minecraft.core.BlockPos> queue = new java.util.ArrayDeque<>();
        java.util.HashSet<net.minecraft.core.BlockPos> seen = new java.util.HashSet<>();
        queue.add(pos.immutable());
        seen.add(pos.immutable());
        while (!queue.isEmpty()) {
            net.minecraft.core.BlockPos from = queue.poll();
            for (net.minecraft.core.Direction d : net.minecraft.core.Direction.values()) {
                net.minecraft.core.BlockPos next = from.relative(d);
                if (next.distManhattan(pos) > 8 || seen.size() > 120 || !seen.add(next)) continue;
                net.minecraft.world.level.block.state.BlockState state = level.getBlockState(next);
                if (WaterDyeItem.pane(level.getBlockState(from), d) || WaterDyeItem.pane(state, d.getOpposite())) continue;
                int colour = of(state);
                if (colour >= 0 && !state.getFluidState().isEmpty()) return colour;
                if (decor(state)) queue.add(next);
            }
        }
        return -1;
    }

    static final String[] IDS = {"crystal_beach_water", "white_sand_lagoon_water", "caribbean_aqua_water", "atoll_turquoise_water", "coral_reef_water", "great_barrier_blue_water", "red_sea_water", "coral_triangle_water", "open_ocean_water", "pelagic_blue_water", "deep_ocean_water", "twilight_zone_water", "abyss_water", "cold_pacific_water", "kelp_forest_water", "north_atlantic_water", "rocky_tide_pool_water", "arctic_ice_water", "glacier_melt_water", "seagrass_bed_water", "harbour_water", "mangrove_tea_water", "estuary_water", "mountain_stream_water", "clear_spring_water", "clear_lake_water", "pond_green_water", "amazon_blackwater_water", "amazon_whitewater_water", "silty_river_water", "swamp_olive_water", "moon_jelly_blue_water", "night_tank_water"};
    static final int[] TINT = {0x7FF4EC, 0x4FF0D0, 0x17D9E6, 0x10C0A8, 0x22B4FF, 0x1E7CF0, 0x1740D8, 0x0E8C9C, 0x2A62E8, 0x3348C8, 0x1C2CA8, 0x3A1FA0, 0x14163C, 0x2E6488, 0x3E8C3A, 0x40606C, 0x4CAA84, 0xA8DCF8, 0x8CD8D0, 0x48C060, 0x5C7478, 0x7A7038, 0x808C50, 0x38B8C8, 0xA0ECFF, 0x4E98D8, 0x5E8C28, 0x5A2C0C, 0xC8A868, 0x9C6C44, 0x44501C, 0x6A50F0, 0x2A0C70};
    static final int[] LIGHT = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
}

package com.example.guitarfish;

// name of each water colour and how much light it gives
public class WaterColors {
    // the colour of the water in a block, or -1 for ordinary water
    public static int of(net.minecraft.world.level.block.state.BlockState state) {
        if (state.getBlock() instanceof TintedWaterBlock water) return water.tint;
        if (state.hasProperty(ThinGlassBlock.TINT)) {
            int tint = state.getValue(ThinGlassBlock.TINT);
            if (tint > 0) return TINT[tint - 1];
        }
        return -1;
    }

    // a plant, anemone, coral or any other block with still water in it
    public static boolean decor(net.minecraft.world.level.block.state.BlockState state) {
        return !state.is(net.minecraft.world.level.block.Blocks.WATER) && !(state.getBlock() instanceof TintedWaterBlock)
                && !state.hasProperty(ThinGlassBlock.TINT) && state.getFluidState().isSource()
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
                if (WaterDyeItem.pane(state, d.getOpposite())) continue;
                int colour = of(state);
                if (colour >= 0 && !state.getFluidState().isEmpty()) return colour;
                if (decor(state)) queue.add(next);
            }
        }
        return -1;
    }

    static final String[] IDS = {"crystal_beach_water", "white_sand_lagoon_water", "caribbean_aqua_water", "atoll_turquoise_water", "coral_reef_water", "great_barrier_blue_water", "red_sea_water", "coral_triangle_water", "open_ocean_water", "pelagic_blue_water", "deep_ocean_water", "twilight_zone_water", "abyss_water", "cold_pacific_water", "kelp_forest_water", "north_atlantic_water", "rocky_tide_pool_water", "arctic_ice_water", "glacier_melt_water", "seagrass_bed_water", "harbour_water", "mangrove_tea_water", "estuary_water", "mountain_stream_water", "clear_spring_water", "clear_lake_water", "pond_green_water", "amazon_blackwater_water", "amazon_whitewater_water", "silty_river_water", "swamp_olive_water", "moon_jelly_blue_water", "night_tank_water"};
    static final int[] TINT = {0x43D5EE, 0x4ECFE0, 0x45ADF2, 0x3FB8C8, 0x3FC0EC, 0x3F9BE8, 0x2458D8, 0x3D9CB4, 0x3F76E4, 0x3D66DE, 0x3D57D6, 0x3938C9, 0x2A2E78, 0x3D6F9E, 0x3F8F70, 0x44708C, 0x4A9C8C, 0x5AA4DC, 0x74C4D0, 0x48A87C, 0x4E7488, 0x3A7A6A, 0x6A7A5A, 0x4FA0C8, 0x5DB7EF, 0x3F8AD0, 0x617B64, 0x5A3C24, 0xB09A6C, 0x8C7658, 0x4C6559, 0x4A50DC, 0x241E66};
    static final int[] LIGHT = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
}

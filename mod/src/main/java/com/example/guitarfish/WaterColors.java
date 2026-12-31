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

    static final String[] IDS = {"crystal_beach_water", "white_sand_lagoon_water", "caribbean_aqua_water", "atoll_turquoise_water", "coral_reef_water", "great_barrier_blue_water", "red_sea_water", "coral_triangle_water", "open_ocean_water", "pelagic_blue_water", "deep_ocean_water", "twilight_zone_water", "abyss_water", "cold_pacific_water", "kelp_forest_water", "north_atlantic_water", "rocky_tide_pool_water", "arctic_ice_water", "glacier_melt_water", "seagrass_bed_water", "harbour_water", "mangrove_tea_water", "estuary_water", "mountain_stream_water", "clear_spring_water", "clear_lake_water", "pond_green_water", "amazon_blackwater_water", "amazon_whitewater_water", "silty_river_water", "swamp_olive_water", "moon_jelly_blue_water", "night_tank_water"};
    static final int[] TINT = {0x8FF4F0, 0x40F0D0, 0x00D8F0, 0x00C8A8, 0x10A8F8, 0x0888F0, 0x0060E0, 0x0098B0, 0x0850C8, 0x1038B0, 0x082890, 0x1C1068, 0x04060F, 0x106868, 0x389028, 0x2C5870, 0x50D090, 0xA8E0FF, 0x80F0E8, 0x30B858, 0x406048, 0x985810, 0x787830, 0x70D0C0, 0x58E8FF, 0x2878A0, 0x609018, 0x501C04, 0xC89850, 0xA07040, 0x485008, 0x3828F0, 0x200870};
    static final int[] LIGHT = {10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 5, 5, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 5, 10, 10, 10, 10, 5};
}

package com.example.guitarfish;

// Water colour works the way it does for biomes: one colour multiplied onto the ordinary water
// texture, and a much darker fog colour under the surface. Nothing is adjusted on top.
public class WaterTints {
    public static int surface(int colour) { return colour; }

    // the underwater fog stays close to the water's own colour, so being inside looks like the top does
    public static int fog(int colour) {
        return (colour >> 16 & 255) * 3 / 4 << 16 | (colour >> 8 & 255) * 3 / 4 << 8 | (colour & 255) * 3 / 4;
    }
}

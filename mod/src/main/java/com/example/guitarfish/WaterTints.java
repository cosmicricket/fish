package com.example.guitarfish;

// Water colour works the way it does for biomes: one colour multiplied onto the ordinary water
// texture, and a much darker fog colour under the surface. Nothing is adjusted on top.
public class WaterTints {
    public static int surface(int colour) {
        if (colour == 0xECECEC) return colour;      // clear tank water
        // the shader washes the colour out, so hand it a richer one; how see-through it is does not change
        return channel((colour >> 16 & 255) / 255.0D, 1.0D / RICH) << 16
                | channel((colour >> 8 & 255) / 255.0D, 1.0D / RICH) << 8 | channel((colour & 255) / 255.0D, 1.0D / RICH);
    }

    // the sheet seen through the side of a tank is thin, so it gets the hue of the surface at full strength;
    // how see-through it is stays the same
    public static int sheet(int colour) {
        if (colour == 0xECECEC) return colour;
        int water = surface(colour);
        double top = Math.max(1, Math.max(water >> 16 & 255, Math.max(water >> 8 & 255, water & 255)));
        return channel((water >> 16 & 255) / top, 0.8D) << 16 | channel((water >> 8 & 255) / top, 0.8D) << 8
                | channel((water & 255) / top, 0.8D);
    }

    private static final double RICH = 1.4D;

    // Under the surface Complementary raises the fog colour to about a quarter power, while on top it
    // takes the square root of the water colour. This picks the fog colour that comes out the same hue
    // inside as the surface does from above. The surface itself is left alone.
    public static int fog(int colour) {
        double r = Math.sqrt((colour >> 16 & 255) / 255.0D);
        double g = Math.sqrt(Math.max((colour >> 8 & 255) / 255.0D, 0.39D)) * 0.85D;
        double b = Math.sqrt((colour & 255) / 255.0D) * 0.8D;
        return channel(r, 0.33D) << 16 | channel(g, 0.21D) << 8 | channel(b, 0.26D);
    }

    private static int channel(double shown, double power) {
        return (int) Math.round(Math.pow(shown, 1.0D / power) * 255.0D);
    }
}

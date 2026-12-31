package com.example.guitarfish;

// Water colour works the way it does for biomes: one colour multiplied onto the ordinary water
// texture, and a much darker fog colour under the surface. Nothing is adjusted on top.
public class WaterTints {
    public static int surface(int colour) { return colour; }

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

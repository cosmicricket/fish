package com.example.guitarfish;

// Shader packs rework the water colour they are given: Complementary takes its square root and
// dulls green and blue, which squeezes every colour together. With a pack running we hand it the
// colour worked backwards, so what ends up on screen is the colour that was picked.
public class WaterTints {
    private static java.lang.reflect.Method inUse;
    private static Object iris;
    private static boolean looked;

    public static boolean shaders() {
        if (!looked) {
            try {
                Class<?> api = Class.forName("net.irisshaders.iris.api.v0.IrisApi");
                iris = api.getMethod("getInstance").invoke(null);
                inUse = api.getMethod("isShaderPackInUse");
            } catch (ReflectiveOperationException | LinkageError ignored) {
            }
            looked = true;
        }
        if (inUse == null) return false;
        try {
            return (Boolean) inUse.invoke(iris);
        } catch (ReflectiveOperationException e) {
            return false;
        }
    }

    public static int surface(int colour) {
        // part way to ordinary water, so the colour stays see-through
        colour = soften(deepen(colour));
        if (!shaders()) return colour;
        return channel(colour >> 16, 1.0D) << 16 | channel(colour >> 8, 0.9D) << 8 | channel(colour, 1.0D);
    }

    // keeps the strongest channel and pulls the others down, so every colour reads more clearly
    public static int deepen(int colour) {
        int r = colour >> 16 & 255, g = colour >> 8 & 255, b = colour & 255;
        int top = Math.max(1, Math.max(r, Math.max(g, b)));
        r = (int) Math.round(top * Math.pow(r / (double) top, 1.0D));
        g = (int) Math.round(top * Math.pow(g / (double) top, 1.0D));
        b = (int) Math.round(top * Math.pow(b / (double) top, 1.0D));
        return r << 16 | g << 8 | b;
    }

    private static int soften(int colour) {
        int r = ((colour >> 16 & 255) * 7 + 0x3F * 3) / 10;
        int g = ((colour >> 8 & 255) * 7 + 0x76 * 3) / 10;
        int b = ((colour & 255) * 7 + 0xE4 * 3) / 10;
        return r << 16 | g << 8 | b;
    }

    private static int channel(int value, double dulling) {
        double want = Math.min(1.0D, (value & 255) / 255.0D / dulling);
        return (int) Math.round(Math.max(0.004D, want * want) * 255.0D);
    }
}

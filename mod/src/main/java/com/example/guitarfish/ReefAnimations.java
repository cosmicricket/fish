package com.example.guitarfish;

// Hybrid Aquatic's fish animations, turned into code keyframe for keyframe
class ReefAnimations {
    interface Poser {
        void add(String bone, float weight, double rx, double ry, double rz, double px, double py, double pz);
    }

    private static double sin(double degrees) { return Math.sin(Math.toRadians(degrees)); }

    private static double cos(double degrees) { return Math.cos(Math.toRadians(degrees)); }

    private static double key(double t, float[] times, float[] values, boolean smooth) {
        int last = times.length - 1;
        if (t >= times[last]) return values[last];
        int i = 0;
        while (i < last - 1 && t >= times[i + 1]) i++;
        float part = (float) Math.max(0.0D, (t - times[i]) / (times[i + 1] - times[i]));
        if (!smooth) return values[i] + (values[i + 1] - values[i]) * part;
        return net.minecraft.util.Mth.catmullrom(part, values[Math.max(0, i - 1)], values[i], values[i + 1],
                values[Math.min(last, i + 2)]);
    }

    static void seabassIdle(Poser p, float w, double t) {
        t = t % 4;
        p.add("torso", w,
                cos(t * 90)*-2.5, sin(t * 90)*5, 0,
                0, sin(t * 90)*-0.25, 0);
        p.add("tail", w,
                0, cos(t * 90)*15, 0,
                0, 0, 0);
        p.add("tail_fin", w,
                0, sin(t * 90)*20, 0,
                0, 0, 0);
        p.add("left_fin", w,
                0, cos(t * 90)*-5, 0,
                0, 0, 0);
        p.add("right_fin", w,
                0, cos(t * 90)*5, 0,
                0, 0, 0);
        p.add("dorsal_fin", w,
                0, 0, sin(t * 90)*-10,
                0, 0, 0);
        p.add("left_pectoral_fin", w,
                0, 0, sin(t * 90)*10,
                0, 0, 0);
        p.add("right_pectoral_fin", w,
                0, 0, sin(t * 90)*10,
                0, 0, 0);
    }

    static void seabassSwim(Poser p, float w, double t) {
        p.add("torso", w,
                0+sin(t*90*1-160)*1.5, 0-sin(t*90*3)*12, 0-sin(t*90*1.5)*0.5,
                0+sin(t*90*3-80)*1, 0+sin(t*90*1-80)*0.75, 0);
        p.add("right_fin", w,
                0, 0+sin(t*90*3+40)*15, 0,
                0, 0, 0);
        p.add("left_fin", w,
                0, 0+sin(t*90*3+40)*15, 0,
                0, 0, 0);
        p.add("tail", w,
                0+sin(t*180*1-200)*2, 0-sin(t*90*3-80)*12, 0,
                0, 0, -0.25);
        p.add("tail_fin", w,
                0+cos(t*180*1-200)*-2, 0-sin(t*90*3-160)*16, 0-sin(t*90*3-160)*3,
                0, 0, 0);
        p.add("left_pectoral_fin", w,
                0, 0, cos(t * 180)*-10,
                0, 0, 0);
        p.add("right_pectoral_fin", w,
                0, 0, cos(t * 180)*-10,
                0, 0, 0);
        p.add("dorsal_fin_2", w,
                0, 0, cos(t * 180)*15,
                0, 0, 0);
        p.add("dorsal_fin", w,
                0, 0, cos(t * 180)*15,
                0, 0, 0);
    }

    static void seabassFlop(Poser p, float w, double t) {
        t = t % 0.5;
        p.add("torso", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 22.5F, -22.5F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-90F, -90F, -90F, -90F}, true),
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-1F, -1F, -1F, -1F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-0.75F, 1.25F, 2.25F, -0.75F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true));
        p.add("left_fin", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-67.5F, -67.6735F, -72.7371F, -67.5F}, false), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, -2.86313F, 14.5875F, 0F}, false), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 6.93488F, -39.0228F, 0F}, false),
                0, 0, 0);
        p.add("right_fin", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-70.2661F, -68.1937F, -73.1172F, -70.2661F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {11.0311F, -5.68422F, -12.5622F, 11.0311F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-28.0755F, 13.9042F, 35.5527F, -28.0755F}, true),
                0, 0, 0);
        p.add("tail", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-12.5F, 10F, 32.5F, -12.5F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true),
                0, 0, 0);
        p.add("tail_fin", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-7.5F, 22.5F, -22.5F, -7.5F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true),
                0, 0, 0);
        p.add("dorsal_fin", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-22.5F, -45F, 22.5F, -22.5F}, true),
                0, 0, 0);
        p.add("dorsal_fin_2", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-15F, -45F, 22.5F, -15F}, true),
                0, 0, 0);
    }

    static void rockfishIdle(Poser p, float w, double t) {
        t = t % 4;
        p.add("torso", w,
                cos(t * 90)*-2.5, sin(t * 90)*5, 0,
                0, sin(t * 90)*-0.25, 0);
        p.add("tail", w,
                0, cos(t * 90)*15, 0,
                0, 0, 0);
        p.add("tail_fin", w,
                0, sin(t * 90)*20, 0,
                0, 0, 0);
        p.add("left_fin", w,
                0, cos(t * 90)*-5, 0,
                0, 0, 0);
        p.add("right_fin", w,
                0, cos(t * 90)*5, 0,
                0, 0, 0);
        p.add("pelvic_fin", w,
                0, 0, sin(t * 90)*10,
                0, 0, 0);
        p.add("dorsal_fin", w,
                0, 0, sin(t * 90)*-10,
                0, 0, 0);
    }

    static void rockfishSwim(Poser p, float w, double t) {
        p.add("torso", w,
                0+sin(t*90*1-160)*1.5, 0-sin(t*90*3)*12, 0-sin(t*90*1.5)*0.5,
                0+sin(t*90*3-80)*1, 0+sin(t*90*1-80)*0.75, 0);
        p.add("right_fin", w,
                0, 0+sin(t*90*3+40)*15, 0,
                0, 0, 0);
        p.add("left_fin", w,
                0, 0+sin(t*90*3+40)*15, 0,
                0, 0, 0);
        p.add("tail", w,
                0+sin(t*180*1-200)*2, 0-sin(t*90*3-80)*12, 0,
                0, 0, -0.25);
        p.add("tail_fin", w,
                0+cos(t*180*1-200)*-2, 0-sin(t*90*3-160)*16, 0-sin(t*90*3-160)*3,
                0, 0, 0);
        p.add("pelvic_fin", w,
                0, 0, cos(t * 180)*-10,
                0, 0, 0);
        p.add("left_pectoral_fin", w,
                0, 0, cos(t * 180)*15,
                0, 0, 0);
        p.add("right_pectoral_fin", w,
                0, 0, cos(t * 180)*15,
                0, 0, 0);
        p.add("dorsal_fin", w,
                0, 0, cos(t * 180)*15,
                0, 0, 0);
        p.add("dorsal_fin_2", w,
                0, 0, cos(t * 180)*15,
                0, 0, 0);
    }

    static void rockfishFlop(Poser p, float w, double t) {
        t = t % 0.5;
        p.add("torso", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 22.5F, -22.5F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-90F, -90F, -90F, -90F}, true),
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-1F, -1F, -1F, -1F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-0.75F, 1.25F, 2.25F, -0.75F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true));
        p.add("dorsal_fin", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-22.5F, -45F, 22.5F, -22.5F}, true),
                0, 0, 0);
        p.add("left_fin", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-67.5F, -67.6735F, -72.7371F, -67.5F}, false), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, -2.86313F, 14.5875F, 0F}, false), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 6.93488F, -39.0228F, 0F}, false),
                0, 0, 0);
        p.add("right_fin", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-70.2661F, -68.1937F, -73.1172F, -70.2661F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {11.0311F, -5.68422F, -12.5622F, 11.0311F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-28.0755F, 13.9042F, 35.5527F, -28.0755F}, true),
                0, 0, 0);
        p.add("tail", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-12.5F, 10F, 32.5F, -12.5F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true),
                0, 0, 0);
        p.add("tail_fin", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-17.5F, 22.5F, -22.5F, -17.5F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true),
                0, 0, 0);
    }

    static void blennyIdle(Poser p, float w, double t) {
        t = t % 4;
        p.add("torso", w,
                cos(t * 90)*2.5, 0, 0,
                0, sin(t * 90)*-0.25, 0);
        p.add("tail", w,
                0, cos(t * 90)*10, 0,
                0, 0, 0);
    }

    static void blennySwim(Poser p, float w, double t) {
        p.add("torso", w,
                0, sin(t * 360)*-10, 0,
                0, 0, 0);
        p.add("tail", w,
                0, cos(t*360)*10, 0,
                0, 0, 0);
        p.add("head", w,
                0, cos(t*360)*-15, 0,
                0, 0, 0);
    }

    static void blennyFlop(Poser p, float w, double t) {
        t = t % 0.5;
        p.add("torso", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 22.5F, -22.5F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-90F, -90F, -90F, -90F}, true),
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 1F, 2F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true));
        p.add("tail", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-12.5F, 10F, 32.5F, -12.5F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true),
                0, 0, 0);
    }

    static void needlefishIdle(Poser p, float w, double t) {
        t = t % 4;
        p.add("torso", w,
                cos(t * 90)*-2.5, sin(t * 90)*5, 0,
                0, sin(t * 90)*-0.25, 0);
        p.add("torso_2", w,
                0, cos(t * 90)*15, 0,
                0, 0, 0);
        p.add("tail_fin", w,
                0, sin(t * 90)*20, 0,
                0, 0, 0);
        p.add("left_fin", w,
                0, 0, cos(t * 90)*-5,
                0, 0, 0);
        p.add("right_fin", w,
                0, 0, cos(t * 90)*5,
                0, 0, 0);
        p.add("anal_fin", w,
                0, 0, sin(t * 90)*10,
                0, 0, 0);
        p.add("dorsal_fin", w,
                0, 0, sin(t * 90)*-10,
                0, 0, 0);
    }

    static void needlefishSwim(Poser p, float w, double t) {
        p.add("torso", w,
                0+sin(t*90*1-160)*2.5, 0-sin(t*90*3)*12, 0-sin(t*90*1.5)*0.5,
                0+sin(t*90*3-80)*1, 0+sin(t*90*1-80)*1, 0);
        p.add("right_fin", w,
                0, 0+sin(t*90*3+80)*10, 0-sin(t*90*1.5)*0.5,
                0, 0, 0);
        p.add("left_fin", w,
                0, 0+sin(t*90*3+80)*10, 0+sin(t*90*1-50)*5,
                0, 0, 0);
        p.add("torso_2", w,
                0+sin(t*90*1-200)*2, 0-sin(t*90*3-80)*10, 0,
                0, 0, -0.25);
        p.add("tail", w,
                0, 0-sin(t*90*3-120)*8, 0,
                0, 0, 0);
        p.add("tail_fin", w,
                0+sin(t*90*1-220)*4, 0-sin(t*90*3-160)*10, 0-sin(t*90*3-160)*3,
                0, 0, 0);
        p.add("dorsal_fin", w,
                0, 0, sin(t*90*3+80)*10,
                0, 0, 0);
        p.add("anal_fin", w,
                0, 0, sin(t*90*3+80)*-10,
                0, 0, 0);
        p.add("mouth", w,
                2.5+sin(t*90*3+80)*-2.5, 0, 0,
                0, 0, 0);
    }

    static void needlefishFlop(Poser p, float w, double t) {
        t = t % 0.5;
        p.add("torso", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 22.5F, -22.5F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-90F, -90F, -90F, -90F}, true),
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-1F, 1F, 2F, -1F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true));
        p.add("dorsal_fin", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, false), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, false), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-22.5F, -45F, 22.5F, -22.5F}, false),
                0, 0, 0);
        p.add("left_fin", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {50F, 0F, 22.5F, 50F}, true),
                0, 0, 0);
        p.add("right_fin", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-57.5F, -46.25F, -15F, -57.5F}, true),
                0, 0, 0);
        p.add("tail", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-12.5F, 10F, 32.5F, -12.5F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true),
                0, 0, 0);
        p.add("tail_fin", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, false), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 22.5F, -22.5F, 0F}, false), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, false),
                0, 0, 0);
        p.add("anal_fin", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, false), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, false), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {22.5F, 45F, -22.5F, 22.5F}, false),
                0, 0, 0);
    }

    static void surgeonfishIdle(Poser p, float w, double t) {
        p.add("torso", w,
                cos(t*90)*2.5, 0, 0,
                0, sin(t*90)*-0.25, 0);
        p.add("pelvic_fin", w,
                0, 0, sin(t*90)*10,
                0, 0, 0);
        p.add("dorsal_fin", w,
                0, 0, sin(t*90)*10,
                0, 0, 0);
        p.add("tail", w,
                0, cos(t*90)*10, 0,
                0, 0, 0);
        p.add("tail_fin", w,
                0, sin(t*90)*10, 0,
                0, 0, 0);
        p.add("right_fin", w,
                0, 0, cos(t*90)*5,
                0, 0, 0);
        p.add("left_fin", w,
                0, 0, cos(t*90)*-5,
                0, 0, 0);
    }

    static void surgeonfishSwim(Poser p, float w, double t) {
        p.add("torso", w,
                0+sin(t*90*1-160)*1.5, 0-sin(t*90*3)*12, 0-sin(t*90*1.5)*0.5,
                0+sin(t*90*3-80)*1, 0+sin(t*90*1-80)*0.75, 0);
        p.add("pelvic_fin", w,
                0, 0, sin(t*360+60)*10,
                0, 0, 0);
        p.add("dorsal_fin", w,
                0, 0, sin(t*360+60)*-10,
                0, 0, 0);
        p.add("tail", w,
                0, -sin(t*360+60)*-10, 0,
                0, 0, 0);
        p.add("tail_fin", w,
                0, -sin(t*360+60)*-10, 0,
                0, 0, 0);
        p.add("right_fin", w,
                0, 0, -10+cos(t*180)*10,
                0, 0, 0);
        p.add("left_fin", w,
                0, 0, 10+cos(t*180)*-10,
                0, 0, 0);
    }

    static void surgeonfishGraze(Poser p, float w, double t) {
        p.add("torso", w,
                0+sin(t*90)*5, 0-sin(t*180*3)*6, 0,
                0+sin(t*45*3-80)*0.5, 0+sin(t*45*1-80)*0.5, 0);
        p.add("right_fin", w,
                0, 0+sin(t*45*3+40)*5, 0-sin(t*45*1-50)*5,
                0, 0, 0);
        p.add("left_fin", w,
                0, 0+sin(t*45*3+40)*5, 0+sin(t*45*1-50)*5,
                0, 0, 0);
        p.add("tail", w,
                0+sin(t*180*1-200)*2, 0-sin(t*90*3-80)*6, 0,
                0, 0, -0.25);
        p.add("tail_fin", w,
                0+cos(t*180*1-200)*-2, 0-sin(t*90*3-160)*8, 0-sin(t*90*3-160)*3,
                0, 0, 0);
    }

    static void surgeonfishFlop(Poser p, float w, double t) {
        t = t % 0.5;
        p.add("torso", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, false), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 22.5F, -22.5F, 0F}, false), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-90F, -90F, -90F, -90F}, false),
                key(t, new float[] {0F, 0.1667F, 0.5F}, new float[] {0F, 0F, 0F}, false), key(t, new float[] {0F, 0.1667F, 0.5F}, new float[] {-1F, 0F, -1F}, false), key(t, new float[] {0F, 0.1667F, 0.5F}, new float[] {0F, 0F, 0F}, false));
        p.add("left_fin", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, false), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, -45F, 0F, 0F}, false), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, false),
                0, 0, 0);
        p.add("tail", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, false), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-22.5F, 0F, 22.5F, -22.5F}, false), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, false),
                0, 0, 0);
    }

    static void goldfishIdle(Poser p, float w, double t) {
        t = t % 4;
        p.add("torso", w,
                cos(t * 90)*-2.5, sin(t * 90)*5, 0,
                0, sin(t * 90)*-0.25, 0);
        p.add("tail", w,
                0, cos(t * 90)*15, 0,
                0, 0, 0);
        p.add("tail_fin", w,
                0, sin(t * 90)*20, 0,
                0, 0, 0);
        p.add("left_fin", w,
                0, 0, cos(t * 90)*-5,
                0, 0, 0);
        p.add("right_fin", w,
                0, 0, cos(t * 90)*5,
                0, 0, 0);
    }

    static void goldfishSwim(Poser p, float w, double t) {
        p.add("torso", w,
                0+sin(t*90*1-160)*1.5, 0-sin(t*45*3)*6, 0-sin(t*45*1.5)*0.5,
                0+sin(t*90*3-80)*0.5, 0+sin(t*45*1-80)*0.5, 0);
        p.add("right_fin", w,
                0, 0+sin(t*90*3+40)*5, 0-sin(t*45*1-50)*5,
                0, 0, 0);
        p.add("left_fin", w,
                0, 0+sin(t*90*3+40)*5, 0+sin(t*45*1-50)*5,
                0, 0, 0);
        p.add("tail", w,
                0+sin(t*90*1-200)*2, 0-sin(t*45*3-80)*6, 0,
                0, 0, -0.25);
        p.add("tail_fin", w,
                0+cos(t*90*1-200)*-2, 0-sin(t*45*3-160)*8, 0-sin(t*45*3-160)*3,
                0, 0, 0);
    }

    static void goldfishGraze(Poser p, float w, double t) {
        p.add("torso", w,
                0+sin(t*90)*5, 0-sin(t*180*3)*6, 0,
                0+sin(t*45*3-80)*0.5, 0+sin(t*45*1-80)*0.5, 0);
        p.add("right_fin", w,
                0, 0+sin(t*45*3+40)*5, 0-sin(t*45*1-50)*5,
                0, 0, 0);
        p.add("left_fin", w,
                0, 0+sin(t*45*3+40)*5, 0+sin(t*45*1-50)*5,
                0, 0, 0);
        p.add("tail", w,
                0+sin(t*180*1-200)*2, 0-sin(t*90*3-80)*6, 0,
                0, 0, -0.25);
        p.add("tail_fin", w,
                0+cos(t*180*1-200)*-2, 0-sin(t*90*3-160)*8, 0-sin(t*90*3-160)*3,
                0, 0, 0);
    }

    static void goldfishFlop(Poser p, float w, double t) {
        t = t % 0.5;
        p.add("torso", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 22.5F, -22.5F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-90F, -90F, -90F, -90F}, true),
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-1F, -1F, -1F, -1F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-1F, 1F, 2F, -1F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true));
        p.add("dorsal_fin", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-22.5F, -45F, 22.5F, -22.5F}, true),
                0, 0, 0);
        p.add("left_fin", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-67.5F, -67.6735F, -72.7371F, -67.5F}, false), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, -2.86313F, 14.5875F, 0F}, false), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 6.93488F, -39.0228F, 0F}, false),
                0, 0, 0);
        p.add("right_fin", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-70.2661F, -68.1937F, -73.1172F, -70.2661F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {11.0311F, -5.68422F, -12.5622F, 11.0311F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-28.0755F, 13.9042F, 35.5527F, -28.0755F}, true),
                0, 0, 0);
        p.add("tail", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-12.5F, 10F, 32.5F, -12.5F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true),
                0, 0, 0);
        p.add("tail_fin", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-17.5F, 22.5F, -22.5F, -17.5F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true),
                0, 0, 0);
    }

    static void parrotfishIdle(Poser p, float w, double t) {
        t = t % 4;
        p.add("torso", w,
                cos(t * 90)*2.5, 0, 0,
                0, sin(t * 90)*-0.25, 0);
        p.add("tail", w,
                0, cos(t * 90)*10, 0,
                0, 0, 0);
        p.add("tail_fin", w,
                0, sin(t * 90)*10, 0,
                0, 0, 0);
        p.add("right_fin", w,
                0, 0, cos(t * 90)*5,
                0, 0, 0);
        p.add("left_fin", w,
                0, 0, cos(t * 90)*-5,
                0, 0, 0);
        p.add("pelvic_fin", w,
                0, 0, sin(t * 90)*10,
                0, 0, 0);
        p.add("dorsal_fin", w,
                0, 0, sin(t * 90)*10,
                0, 0, 0);
    }

    static void parrotfishSwim(Poser p, float w, double t) {
        t = t % 4;
        p.add("torso", w,
                cos(t * 180)*5, 0, sin(t * 180)*2.5,
                0, sin(t * 180)*-0.5, 0);
        p.add("pelvic_fin", w,
                0, 0, sin(t * 180)*5,
                0, 0, 0);
        p.add("dorsal_fin", w,
                0, 0, sin(t * 180)*5,
                0, 0, 0);
        p.add("tail", w,
                0, cos(t * 180)*15, 0,
                0, 0, 0);
        p.add("tail_fin", w,
                0, sin(t * 180)*20, 0,
                0, 0, 0);
        p.add("right_fin", w,
                0, 0, -10+cos(t * 180)*10,
                0, 0, 0);
        p.add("left_fin", w,
                0, 0, 10+cos(t * 180)*-10,
                0, 0, 0);
    }

    static void parrotfishGraze(Poser p, float w, double t) {
        p.add("torso", w,
                0+sin(t*90)*5, 0-sin(t*180*3)*6, 0,
                0+sin(t*45*3-80)*0.5, 0+sin(t*45*1-80)*0.5, 0);
        p.add("right_fin", w,
                0, 0+sin(t*45*3+40)*5, 0-sin(t*45*1-50)*5,
                0, 0, 0);
        p.add("left_fin", w,
                0, 0+sin(t*45*3+40)*5, 0+sin(t*45*1-50)*5,
                0, 0, 0);
        p.add("tail", w,
                0+sin(t*180*1-200)*2, 0-sin(t*90*3-80)*6, 0,
                0, 0, -0.25);
        p.add("tail_fin", w,
                0+cos(t*180*1-200)*-2, 0-sin(t*90*3-160)*8, 0-sin(t*90*3-160)*3,
                0, 0, 0);
    }

    static void parrotfishFlop(Poser p, float w, double t) {
        t = t % 0.5;
        p.add("torso", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, false), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 22.5F, -22.5F, 0F}, false), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-90F, -90F, -90F, -90F}, false),
                key(t, new float[] {0F, 0.1667F, 0.5F}, new float[] {0F, 0F, 0F}, false), key(t, new float[] {0F, 0.1667F, 0.5F}, new float[] {-1F, 0F, -1F}, false), key(t, new float[] {0F, 0.1667F, 0.5F}, new float[] {0F, 0F, 0F}, false));
        p.add("left_fin", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, false), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, -45F, 0F, 0F}, false), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, false),
                0, 0, 0);
        p.add("tail", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, false), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-22.5F, 0F, 22.5F, -22.5F}, false), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, false),
                0, 0, 0);
    }

    static void squirrelfishIdle(Poser p, float w, double t) {
        t = t % 4;
        p.add("torso", w,
                cos(t * 90)*-2.5, sin(t * 90)*5, 0,
                0, sin(t * 90)*-0.25, 0);
        p.add("tail", w,
                0, cos(t * 90)*15, 0,
                0, 0, 0);
        p.add("tail_fin", w,
                0, sin(t * 90)*20, 0,
                0, 0, 0);
        p.add("left_fin", w,
                0, 0, cos(t * 90)*-5,
                0, 0, 0);
        p.add("right_fin", w,
                0, 0, cos(t * 90)*5,
                0, 0, 0);
        p.add("pelvic_fin", w,
                0, 0, sin(t * 90)*10,
                0, 0, 0);
        p.add("dorsal_fin", w,
                0, 0, sin(t * 90)*-10,
                0, 0, 0);
    }

    static void squirrelfishSwim(Poser p, float w, double t) {
        p.add("torso", w,
                0+sin(t*90*1-160)*1.5, 0-sin(t*90*3)*12, 0-sin(t*90*1.5)*0.5,
                0+sin(t*90*3-80)*1, 0+sin(t*90*1-80)*0.75, 0);
        p.add("right_fin", w,
                0, 0+sin(t*90*3+40)*15, 0-sin(t*90*1-50)*5,
                0, 0, 0);
        p.add("left_fin", w,
                0, 0+sin(t*90*3+40)*15, 0+sin(t*90*1-50)*5,
                0, 0, 0);
        p.add("tail", w,
                0+sin(t*180*1-200)*2, 0-sin(t*90*3-80)*12, 0,
                0, 0, -0.25);
        p.add("tail_fin", w,
                0+cos(t*180*1-200)*-2, 0-sin(t*90*3-160)*16, 0-sin(t*90*3-160)*3,
                0, 0, 0);
        p.add("dorsal_fin", w,
                0, 0, sin(t * 180)*5,
                0, 0, 0);
        p.add("pelvic_fin", w,
                0, 0, sin(t * 180)*5,
                0, 0, 0);
    }

    static void squirrelfishGraze(Poser p, float w, double t) {
    }

    static void squirrelfishFlop(Poser p, float w, double t) {
        t = t % 4;
        p.add("torso", w,
                cos(t * 90)*-2.5, sin(t * 90)*5, 0,
                0, sin(t * 90)*-0.25, 0);
        p.add("tail", w,
                0, cos(t * 90)*15, 0,
                0, 0, 0);
        p.add("tail_fin", w,
                0, sin(t * 90)*20, 0,
                0, 0, 0);
        p.add("left_fin", w,
                0, 0, cos(t * 90)*-5,
                0, 0, 0);
        p.add("right_fin", w,
                0, 0, cos(t * 90)*5,
                0, 0, 0);
        p.add("pelvic_fin", w,
                0, 0, sin(t * 90)*10,
                0, 0, 0);
        p.add("dorsal_fin", w,
                0, 0, sin(t * 90)*-10,
                0, 0, 0);
    }

    static void tetraIdle(Poser p, float w, double t) {
        t = t % 4;
        p.add("torso", w,
                cos(t * 90)*2.5, 0, 0,
                0, sin(t * 90)*-0.25, 0);
        p.add("tail", w,
                0, cos(t * 90)*10, 0,
                0, 0, 0);
        p.add("tail_fin", w,
                0, sin(t * 90)*10, 0,
                0, 0, 0);
        p.add("left_fin", w,
                0, 0, cos(t * 90)*-5,
                0, 0, 0);
        p.add("right_fin", w,
                0, 0, cos(t * 90)*5,
                0, 0, 0);
    }

    static void tetraSwim(Poser p, float w, double t) {
        t = t % 1;
        p.add("right_fin", w,
                0, sin(t * 360)*-20, 0,
                0, 0, 0);
        p.add("left_fin", w,
                0, sin(t * 360)*-20, 0,
                0, 0, 0);
        p.add("dorsal_fin", w,
                0, 0, sin(t * 360)*-10,
                0, 0, 0);
        p.add("pelvic_fin", w,
                0, 0, sin(t * 360)*10,
                0, 0, 0);
        p.add("torso", w,
                0, cos(t * 360)*5, sin(t * 360)*2.5,
                0, 0, 0);
        p.add("tail", w,
                0, cos(t * 360)*20, 0,
                0, 0, 0);
        p.add("tail_fin", w,
                0, sin(t * 360)*25, 0,
                0, 0, 0);
    }

    static void tetraGraze(Poser p, float w, double t) {
    }

    static void tetraFlop(Poser p, float w, double t) {
        t = t % 0.5;
        p.add("torso", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 22.5F, -22.5F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-90F, -90F, -90F, -90F}, true),
                key(t, new float[] {0F, 0.1667F, 0.5F}, new float[] {-1F, -1F, -1F}, true), key(t, new float[] {0F, 0.1667F, 0.5F}, new float[] {-0.5F, 1F, -0.5F}, true), key(t, new float[] {0F, 0.1667F, 0.5F}, new float[] {0F, 0F, 0F}, true));
        p.add("tail", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-12.5F, 10F, 32.5F, -12.5F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true),
                0, 0, 0);
    }

    static void stonefishIdle(Poser p, float w, double t) {
        t = t % 4;
        p.add("torso", w,
                cos(t * 90)*2.5, 0, 0,
                0, sin(t * 90)*-0.25, 0);
        p.add("pelvic_fin", w,
                0, 0, cos(t * 90)*10,
                0, 0, 0);
        p.add("dorsal_fin", w,
                0, 0, cos(t * 90)*-10,
                0, 0, 0);
        p.add("tail", w,
                0, cos(t * 90)*10, 0,
                0, 0, 0);
        p.add("tail_fin", w,
                0, sin(t * 90)*10, 0,
                0, 0, 0);
        p.add("left_fin", w,
                0, 0, cos(t * 90)*-5,
                0, 0, 0);
        p.add("dorsal_fin_2", w,
                0, 0, cos(t * 90)*-10,
                0, 0, 0);
        p.add("right_fin", w,
                0, 0, cos(t * 90)*5,
                0, 0, 0);
    }

    static void stonefishSwim(Poser p, float w, double t) {
        p.add("torso", w,
                0+sin(t*45*1-160)*5, 0-sin(t*45*3)*12, 0-sin(t*45*1.5)*0.5,
                0+sin(t*45*3-80)*1, 0+sin(t*45*1-80)*0.75, 0);
        p.add("left_fin", w,
                0, 0+sin(t*90*3+40)*5, 0+sin(t*90*1-50)*-25,
                0, 0, 0);
        p.add("tail", w,
                0+sin(t*90*1-200)*2, 0-sin(t*45*3-80)*12, 0,
                0, 0, 0);
        p.add("tail_fin", w,
                0+cos(t*90*1-200)*-2, 0-sin(t*45*3-160)*20, 0-sin(t*45*3-160)*3,
                0, 0, 0);
        p.add("dorsal_fin", w,
                0, 0, cos(t*45*3-80)*-15,
                0, 0, 0);
        p.add("pelvic_fin", w,
                0, 0, cos(t*45*3-80)*15,
                0, 0, 0);
        p.add("left_pectoral_fin", w,
                0, 0, cos(t*45*3-80)*15,
                0, 0, 0);
        p.add("dorsal_fin_2", w,
                0, 0, cos(t*45*3-80)*-15,
                0, 0, 0);
        p.add("right_fin", w,
                0, 0+sin(t*90*3+40)*5, 0+sin(t*90*1-50)*25,
                0, 0, 0);
        p.add("right_pectoral_fin", w,
                0, 0, cos(t*45*3-80)*15,
                0, 0, 0);
    }

    static void stonefishGraze(Poser p, float w, double t) {
        p.add("torso", w,
                0, 0, 0,
                0, -1, 0);
        p.add("left_fin", w,
                0, -45, 0,
                0, 0, 0);
        p.add("right_fin", w,
                0, 45, 0,
                0, 0, 0);
    }

    static void stonefishFlop(Poser p, float w, double t) {
        t = t % 0.5;
        p.add("torso", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 22.5F, -22.5F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-90F, -90F, -90F, -90F}, true),
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-1F, -1F, -1F, -1F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-1F, 1F, 2F, -1F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true));
        p.add("dorsal_fin", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-22.5F, -45F, 22.5F, -22.5F}, true),
                0, 0, 0);
        p.add("left_fin", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-67.5F, -67.6735F, -72.7371F, -67.5F}, false), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, -2.86313F, 14.5875F, 0F}, false), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 6.93488F, -39.0228F, 0F}, false),
                0, 0, 0);
        p.add("right_fin", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-70.2661F, -68.1937F, -73.1172F, -70.2661F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {11.0311F, -5.68422F, -12.5622F, 11.0311F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-28.0755F, 13.9042F, 35.5527F, -28.0755F}, true),
                0, 0, 0);
        p.add("tail", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-12.5F, 10F, 32.5F, -12.5F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true),
                0, 0, 0);
        p.add("tail_fin", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-17.5F, 22.5F, -22.5F, -17.5F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true),
                0, 0, 0);
    }

    static void pupfishIdle(Poser p, float w, double t) {
        t = t % 4;
        p.add("torso", w,
                cos(t * 90)*-2.5, sin(t * 90)*5, 0,
                0, sin(t * 90)*-0.25, 0);
        p.add("tail", w,
                0, cos(t * 90)*15, 0,
                0, 0, 0);
        p.add("tail_fin", w,
                0, sin(t * 90)*20, 0,
                0, 0, 0);
        p.add("left_fin", w,
                0, 0, cos(t * 90)*-5,
                0, 0, 0);
        p.add("anal_fin", w,
                0, 0, sin(t * 90)*10,
                0, 0, 0);
        p.add("dorsal_fin", w,
                0, 0, sin(t * 90)*-10,
                0, 0, 0);
        p.add("right_fin", w,
                0, 0, cos(t * 90)*-5,
                0, 0, 0);
    }

    static void pupfishSwim(Poser p, float w, double t) {
        p.add("torso", w,
                0+sin(t*90*1-160)*1.5, 0-sin(t*90*3)*12, 0-sin(t*90*1.5)*0.5,
                0+sin(t*90*3-80)*1, 0+sin(t*90*1-80)*0.75, 0);
        p.add("left_fin", w,
                0, 0+sin(t*90*3+40)*15, 0+sin(t*90*1-50)*5,
                0, 0, 0);
        p.add("tail", w,
                0+sin(t*180*1-200)*2, 0-sin(t*90*3-80)*12, 0,
                0, 0, -0.25);
        p.add("tail_fin", w,
                0+cos(t*180*1-200)*-2, 0-sin(t*90*3-160)*16, 0-sin(t*90*3-160)*3,
                0, 0, 0);
        p.add("dorsal_fin", w,
                0, 0, sin(t * 180)*5,
                0, 0, 0);
        p.add("anal_fin", w,
                0, 0, sin(t * 180)*5,
                0, 0, 0);
        p.add("right_fin", w,
                0, 0+sin(t*90*3+40)*15, 0+sin(t*90*1-50)*5,
                0, 0, 0);
    }

    static void pupfishGraze(Poser p, float w, double t) {
    }

    static void pupfishFlop(Poser p, float w, double t) {
        t = t % 0.5;
        p.add("torso", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 22.5F, -22.5F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-90F, -90F, -90F, -90F}, true),
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-1F, -1F, -1F, -1F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-1F, 1F, 2F, -1F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true));
        p.add("dorsal_fin", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-22.5F, -45F, 22.5F, -22.5F}, true),
                0, 0, 0);
        p.add("left_fin", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-67.5F, -67.6735F, -72.7371F, -67.5F}, false), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, -2.86313F, 14.5875F, 0F}, false), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 6.93488F, -39.0228F, 0F}, false),
                0, 0, 0);
        p.add("right_fin", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-70.2661F, -68.1937F, -73.1172F, -70.2661F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {11.0311F, -5.68422F, -12.5622F, 11.0311F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-28.0755F, 13.9042F, 35.5527F, -28.0755F}, true),
                0, 0, 0);
        p.add("tail", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-12.5F, 10F, 32.5F, -12.5F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true),
                0, 0, 0);
        p.add("tail_fin", w,
                key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {-17.5F, 22.5F, -22.5F, -17.5F}, true), key(t, new float[] {0F, 0.1667F, 0.3333F, 0.5F}, new float[] {0F, 0F, 0F, 0F}, true),
                0, 0, 0);
    }

    static void hagfishIdle(Poser p, float w, double t) {
        p.add("tail", w,
                0+sin(t*45*1-200)*2, 0-sin(t*22.5*3-90)*12, 0,
                0, 0, 0);
        p.add("torso", w,
                0+sin(t*22.5*1-160)*1.5, 0-sin(t*22.5*3)*12, 0-sin(t*22.5*1.5)*0.5,
                0+sin(t*22.5*3-80)*1, 0+sin(t*22.5*1-80)*0.75, 0);
    }

    static void hagfishSwim(Poser p, float w, double t) {
        p.add("tail", w,
                0+sin(t*90*1-200)*2, 0-sin(t*45*3-90)*12, 0,
                0, 0, 0);
        p.add("torso", w,
                0+sin(t*45*1-160)*1.5, 0-sin(t*45*3)*12, 0-sin(t*45*1.5)*0.5,
                0+sin(t*45*3-80)*1, 0+sin(t*45*1-80)*0.75, 0);
    }

    static void hagfishGraze(Poser p, float w, double t) {
        p.add("torso", w,
                0+sin(t*90)*5, 0-sin(t*180*3)*6, 0,
                0+sin(t*45*3-80)*0.5, 0+sin(t*45*1-80)*0.5, 0);
        p.add("right_fin", w,
                0, 0+sin(t*45*3+40)*5, 0-sin(t*45*1-50)*5,
                0, 0, 0);
        p.add("left_fin", w,
                0, 0+sin(t*45*3+40)*5, 0+sin(t*45*1-50)*5,
                0, 0, 0);
        p.add("tail", w,
                0+sin(t*180*1-200)*2, 0-sin(t*90*3-80)*6, 0,
                0, 0, -0.25);
        p.add("tail_fin", w,
                0+cos(t*180*1-200)*-2, 0-sin(t*90*3-160)*8, 0-sin(t*90*3-160)*3,
                0, 0, 0);
    }

    static void hagfishFlop(Poser p, float w, double t) {
        p.add("tail", w,
                -17.5435, 3.00044, 0.2622,
                0, 0, 0);
        p.add("torso", w,
                22.5, 0, -90,
                1, 0, -1);
    }
}

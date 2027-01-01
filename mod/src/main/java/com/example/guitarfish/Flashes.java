package com.example.guitarfish;

import java.util.concurrent.ConcurrentHashMap;

// which animals are flashing right now, and whether one of them is being drawn
public class Flashes {
    private static final long LASTS = 600L;       // milliseconds
    private static final ConcurrentHashMap<Integer, Long> UNTIL = new ConcurrentHashMap<>();
    public static boolean drawing;

    static void start(int id) { UNTIL.put(id, System.currentTimeMillis() + LASTS); }

    public static boolean flashing(int id) {
        if (UNTIL.isEmpty()) return false;
        Long until = UNTIL.get(id);
        if (until == null) return false;
        if (System.currentTimeMillis() < until) return true;
        UNTIL.remove(id);
        return false;
    }
}

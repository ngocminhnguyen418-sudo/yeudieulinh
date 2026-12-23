package com.omniopt.math;

public final class FastMathTable {
    private static final int MASK = 4095;
    private static final float[] SIN = new float[4096];
    private static final float RAD_TO_INDEX = 4096.0F / (float) (Math.PI * 2.0);

    static {
        for (int i = 0; i < 4096; i++) {
            SIN[i] = (float) Math.sin((i * Math.PI * 2.0) / 4096.0);
        }
    }

    private FastMathTable() {}

    public static float sin(float rad) {
        return SIN[((int) (rad * RAD_TO_INDEX)) & MASK];
    }

    public static float cos(float rad) {
        return SIN[(((int) (rad * RAD_TO_INDEX)) + 1024) & MASK];
    }
}
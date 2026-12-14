package com.google.android.material.color;

/* JADX INFO: loaded from: classes5.dex */
final class MathUtils {
    private MathUtils() {
    }

    static float clamp(float f7, float f8, float f9) {
        return Math.min(Math.max(f9, f7), f8);
    }

    public static float differenceDegrees(float f7, float f8) {
        return 180.0f - Math.abs(Math.abs(f7 - f8) - 180.0f);
    }

    public static float lerp(float f7, float f8, float f9) {
        return ((1.0f - f9) * f7) + (f9 * f8);
    }

    public static float sanitizeDegrees(float f7) {
        if (f7 < 0.0f) {
            return (f7 % 360.0f) + 360.0f;
        }
        return f7 >= 360.0f ? f7 % 360.0f : f7;
    }

    static float toDegrees(float f7) {
        return (f7 * 180.0f) / 3.1415927f;
    }

    static float toRadians(float f7) {
        return (f7 / 180.0f) * 3.1415927f;
    }

    public static int sanitizeDegrees(int i7) {
        if (i7 < 0) {
            return (i7 % 360) + 360;
        }
        return i7 >= 360 ? i7 % 360 : i7;
    }
}

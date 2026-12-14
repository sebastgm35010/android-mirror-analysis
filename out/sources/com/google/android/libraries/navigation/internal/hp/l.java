package com.google.android.libraries.navigation.internal.hp;

import androidx.core.math.MathUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f26049a = (float) (1.0d / Math.log(2.0d));

    public static float a(float f7, float f8, float f9, float f10, float f11) {
        return f7 + ((f8 - f7) * ((MathUtils.clamp(f11, f9, f10) - f9) / (f10 - f9)));
    }

    public static float b(float f7) {
        return ((float) Math.log(f7)) * f26049a;
    }

    public static float c(float f7) {
        if (Float.isInfinite(f7) || Float.isNaN(f7)) {
            return 0.0f;
        }
        if (f7 >= 360.0f) {
            return f7 - 360.0f;
        }
        return f7 < 0.0f ? f7 + 360.0f : f7;
    }

    public static float d(float f7) {
        if (Float.isInfinite(f7) || Float.isNaN(f7)) {
            return 0.0f;
        }
        while (f7 < 0.0f) {
            f7 += 360.0f;
        }
        while (f7 >= 360.0f) {
            f7 -= 360.0f;
        }
        return f7;
    }

    public static float e(float f7) {
        if (Float.isInfinite(f7) || Float.isNaN(f7)) {
            return 0.0f;
        }
        if (f7 >= 180.0f) {
            return f7 - 360.0f;
        }
        return f7 < -180.0f ? f7 + 360.0f : f7;
    }

    public static int f(int i7, int i8) {
        while (i8 < i7) {
            i8 += i8;
        }
        return i8;
    }

    public static int g(int i7, int i8) {
        if (i7 <= 0 || i8 <= 0) {
            throw new IllegalArgumentException("Greatest common divisor should be computed on numbers greater than zero.");
        }
        while (true) {
            int i9 = i8;
            int i10 = i7;
            i7 = i9;
            if (i7 == 0) {
                return i10;
            }
            i8 = i10 % i7;
        }
    }

    public static int h(int i7, int i8, int i9, int i10) {
        return (i7 & 255) | ((i8 & 255) << 8) | ((i9 & 255) << 16) | ((i10 & 255) << 24);
    }

    public static long i(long j7) {
        return (long) Math.ceil(j7 / 1048576.0d);
    }

    public static boolean j(int i7) {
        return (i7 & (i7 + (-1))) == 0;
    }
}

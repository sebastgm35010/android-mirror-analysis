package com.google.android.libraries.navigation.internal.aew;

import net.easyconn.carman.utils.TwinSpaceCacheUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public static int a(int i7, float f7) {
        long jMax = Math.max(2L, h((long) Math.ceil(i7 / f7)));
        if (jMax <= TwinSpaceCacheUtils.STORAGE_UNIT_G) {
            return (int) jMax;
        }
        throw new IllegalArgumentException("Too large (" + i7 + " expected elements with load factor " + f7 + ")");
    }

    public static int b(double d7) {
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d7);
        return (int) (jDoubleToRawLongBits ^ (jDoubleToRawLongBits >>> 32));
    }

    public static int c(long j7) {
        return (int) (j7 ^ (j7 >>> 32));
    }

    public static int d(int i7, float f7) {
        return Math.min((int) Math.ceil(i7 * f7), i7 - 1);
    }

    public static int e(int i7) {
        int i8 = i7 * (-1640531527);
        return i8 ^ (i8 >>> 16);
    }

    public static int f(int i7) {
        return 1 << (32 - Integer.numberOfLeadingZeros(i7 - 1));
    }

    public static long g(long j7) {
        long j8 = j7 * (-7046029254386353131L);
        long j9 = j8 ^ (j8 >>> 32);
        return j9 ^ (j9 >>> 16);
    }

    public static long h(long j7) {
        return 1 << (64 - Long.numberOfLeadingZeros(j7 - 1));
    }
}

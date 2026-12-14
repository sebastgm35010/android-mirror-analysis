package com.google.android.libraries.navigation.internal.aew;

/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public static byte a(int i7) {
        if (i7 >= -128 && i7 <= 127) {
            return (byte) i7;
        }
        throw new IllegalArgumentException(i7 + " can't be represented as byte (out of range)");
    }

    public static float b(double d7) {
        if (Double.isNaN(d7)) {
            return Float.NaN;
        }
        if (Double.isInfinite(d7)) {
            return d7 < 0.0d ? Float.NEGATIVE_INFINITY : Float.POSITIVE_INFINITY;
        }
        if (d7 < -3.4028234663852886E38d || d7 > 3.4028234663852886E38d) {
            throw new IllegalArgumentException(d7 + " can't be represented as float (out of range)");
        }
        float f7 = (float) d7;
        if (f7 == d7) {
            return f7;
        }
        throw new IllegalArgumentException(d7 + " can't be represented as float (imprecise)");
    }

    public static short c(int i7) {
        if (i7 >= -32768 && i7 <= 32767) {
            return (short) i7;
        }
        throw new IllegalArgumentException(i7 + " can't be represented as short (out of range)");
    }
}

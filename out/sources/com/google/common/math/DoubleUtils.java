package com.google.common.math;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Preconditions;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
final class DoubleUtils {
    static final int EXPONENT_BIAS = 1023;
    static final long EXPONENT_MASK = 9218868437227405312L;
    static final long IMPLICIT_BIT = 4503599627370496L;

    @VisibleForTesting
    static final long ONE_BITS = 4607182418800017408L;
    static final int SIGNIFICAND_BITS = 52;
    static final long SIGNIFICAND_MASK = 4503599627370495L;
    static final long SIGN_MASK = Long.MIN_VALUE;

    private DoubleUtils() {
    }

    static double bigToDouble(BigInteger bigInteger) {
        BigInteger bigIntegerAbs = bigInteger.abs();
        int iBitLength = bigIntegerAbs.bitLength();
        int i7 = iBitLength - 1;
        if (i7 < 63) {
            return bigInteger.longValue();
        }
        if (i7 > 1023) {
            return ((double) bigInteger.signum()) * Double.POSITIVE_INFINITY;
        }
        int i8 = iBitLength - 54;
        long jLongValue = bigIntegerAbs.shiftRight(i8).longValue();
        long j7 = jLongValue >> 1;
        long j8 = SIGNIFICAND_MASK & j7;
        if ((jLongValue & 1) != 0 && ((j7 & 1) != 0 || bigIntegerAbs.getLowestSetBit() < i8)) {
            j8++;
        }
        return Double.longBitsToDouble(((((long) (iBitLength + AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED)) << 52) + j8) | (((long) bigInteger.signum()) & Long.MIN_VALUE));
    }

    static double ensureNonNegative(double d7) {
        Preconditions.checkArgument(!Double.isNaN(d7));
        return Math.max(d7, 0.0d);
    }

    static long getSignificand(double d7) {
        Preconditions.checkArgument(isFinite(d7), "not a normal value");
        int exponent = Math.getExponent(d7);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d7) & SIGNIFICAND_MASK;
        return exponent == -1023 ? jDoubleToRawLongBits << 1 : jDoubleToRawLongBits | IMPLICIT_BIT;
    }

    static boolean isFinite(double d7) {
        return Math.getExponent(d7) <= 1023;
    }

    static boolean isNormal(double d7) {
        return Math.getExponent(d7) >= -1022;
    }

    static double nextDown(double d7) {
        return -Math.nextUp(-d7);
    }

    static double scaleNormalize(double d7) {
        return Double.longBitsToDouble((Double.doubleToRawLongBits(d7) & SIGNIFICAND_MASK) | ONE_BITS);
    }
}

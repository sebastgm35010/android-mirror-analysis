package com.google.common.math;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.mapbox.search.result.SearchAddress;
import java.math.BigInteger;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes5.dex */
@ElementTypesAreNonnullByDefault
@CanIgnoreReturnValue
@GwtCompatible
final class MathPreconditions {
    private MathPreconditions() {
    }

    static void checkInRangeForRoundingInputs(boolean z6, double d7, RoundingMode roundingMode) {
        if (z6) {
            return;
        }
        String strValueOf = String.valueOf(roundingMode);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 83);
        sb.append("rounded value is out of range for input ");
        sb.append(d7);
        sb.append(" and rounding mode ");
        sb.append(strValueOf);
        throw new ArithmeticException(sb.toString());
    }

    static void checkNoOverflow(boolean z6, String str, int i7, int i8) {
        if (z6) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 36);
        sb.append("overflow: ");
        sb.append(str);
        sb.append("(");
        sb.append(i7);
        sb.append(SearchAddress.SEPARATOR);
        sb.append(i8);
        sb.append(")");
        throw new ArithmeticException(sb.toString());
    }

    static int checkNonNegative(String str, int i7) {
        if (i7 >= 0) {
            return i7;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 27);
        sb.append(str);
        sb.append(" (");
        sb.append(i7);
        sb.append(") must be >= 0");
        throw new IllegalArgumentException(sb.toString());
    }

    static int checkPositive(String str, int i7) {
        if (i7 > 0) {
            return i7;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 26);
        sb.append(str);
        sb.append(" (");
        sb.append(i7);
        sb.append(") must be > 0");
        throw new IllegalArgumentException(sb.toString());
    }

    static void checkRoundingUnnecessary(boolean z6) {
        if (!z6) {
            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
        }
    }

    static void checkNoOverflow(boolean z6, String str, long j7, long j8) {
        if (z6) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 54);
        sb.append("overflow: ");
        sb.append(str);
        sb.append("(");
        sb.append(j7);
        sb.append(SearchAddress.SEPARATOR);
        sb.append(j8);
        sb.append(")");
        throw new ArithmeticException(sb.toString());
    }

    static long checkNonNegative(String str, long j7) {
        if (j7 >= 0) {
            return j7;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 36);
        sb.append(str);
        sb.append(" (");
        sb.append(j7);
        sb.append(") must be >= 0");
        throw new IllegalArgumentException(sb.toString());
    }

    static long checkPositive(String str, long j7) {
        if (j7 > 0) {
            return j7;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 35);
        sb.append(str);
        sb.append(" (");
        sb.append(j7);
        sb.append(") must be > 0");
        throw new IllegalArgumentException(sb.toString());
    }

    static BigInteger checkNonNegative(String str, BigInteger bigInteger) {
        if (bigInteger.signum() >= 0) {
            return bigInteger;
        }
        String strValueOf = String.valueOf(bigInteger);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 16 + strValueOf.length());
        sb.append(str);
        sb.append(" (");
        sb.append(strValueOf);
        sb.append(") must be >= 0");
        throw new IllegalArgumentException(sb.toString());
    }

    static BigInteger checkPositive(String str, BigInteger bigInteger) {
        if (bigInteger.signum() > 0) {
            return bigInteger;
        }
        String strValueOf = String.valueOf(bigInteger);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 15 + strValueOf.length());
        sb.append(str);
        sb.append(" (");
        sb.append(strValueOf);
        sb.append(") must be > 0");
        throw new IllegalArgumentException(sb.toString());
    }

    static double checkNonNegative(String str, double d7) {
        if (d7 >= 0.0d) {
            return d7;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40);
        sb.append(str);
        sb.append(" (");
        sb.append(d7);
        sb.append(") must be >= 0");
        throw new IllegalArgumentException(sb.toString());
    }
}

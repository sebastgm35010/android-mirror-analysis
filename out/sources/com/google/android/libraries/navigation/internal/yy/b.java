package com.google.android.libraries.navigation.internal.yy;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    static double a(double d7, RoundingMode roundingMode) {
        long j7;
        if (!c.a(d7)) {
            throw new ArithmeticException("input is infinite or NaN");
        }
        switch (a.f42150a[roundingMode.ordinal()]) {
            case 1:
                h.c(d(d7));
                return d7;
            case 2:
                if (d7 >= 0.0d || d(d7)) {
                    return d7;
                }
                j7 = -1;
                break;
            case 3:
                if (d7 <= 0.0d || d(d7)) {
                    return d7;
                }
                j7 = 1;
                break;
            case 4:
                return d7;
            case 5:
                if (d(d7)) {
                    return d7;
                }
                return ((long) d7) + ((long) (d7 > 0.0d ? 1 : -1));
            case 6:
                return Math.rint(d7);
            case 7:
                double dRint = Math.rint(d7);
                return Math.abs(d7 - dRint) == 0.5d ? d7 + Math.copySign(0.5d, d7) : dRint;
            case 8:
                double dRint2 = Math.rint(d7);
                return Math.abs(d7 - dRint2) == 0.5d ? d7 : dRint2;
            default:
                throw new AssertionError();
        }
        return ((long) d7) + j7;
    }

    public static int b(double d7, RoundingMode roundingMode) {
        double dA = a(d7, roundingMode);
        h.a((dA > -2.147483649E9d) & (dA < 2.147483648E9d), d7, roundingMode);
        return (int) dA;
    }

    public static long c(double d7, RoundingMode roundingMode) {
        double dA = a(d7, roundingMode);
        h.a(((-9.223372036854776E18d) - dA < 1.0d) & (dA < 9.223372036854776E18d), d7, roundingMode);
        return (long) dA;
    }

    public static boolean d(double d7) {
        if (!c.a(d7)) {
            return false;
        }
        if (d7 == 0.0d) {
            return true;
        }
        ar.b(c.a(d7), "not a normal value");
        int exponent = Math.getExponent(d7);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d7) & 4503599627370495L;
        return 52 - Long.numberOfTrailingZeros(exponent == -1023 ? jDoubleToRawLongBits + jDoubleToRawLongBits : jDoubleToRawLongBits | 4503599627370496L) <= Math.getExponent(d7);
    }
}

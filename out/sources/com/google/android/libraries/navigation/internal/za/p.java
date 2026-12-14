package com.google.android.libraries.navigation.internal.za;

import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class p {
    public static int a(long j7, long j8) {
        return Long.compare(d(j7), d(j8));
    }

    public static long b(String str) {
        return c(str, 10);
    }

    public static long c(String str, int i7) {
        ar.q(str);
        if (str.length() == 0) {
            throw new NumberFormatException("empty string");
        }
        int i8 = o.f42227c[i7] - 1;
        long j7 = 0;
        for (int i9 = 0; i9 < str.length(); i9++) {
            int iDigit = Character.digit(str.charAt(i9), i7);
            if (iDigit == -1) {
                throw new NumberFormatException(str);
            }
            if (i9 > i8) {
                if (j7 >= 0) {
                    long j8 = o.f42225a[i7];
                    if (j7 >= j8 && (j7 > j8 || iDigit > o.f42226b[i7])) {
                    }
                }
                throw new NumberFormatException("Too large for unsigned long: ".concat(str));
            }
            j7 = (j7 * ((long) i7)) + ((long) iDigit);
        }
        return j7;
    }

    private static long d(long j7) {
        return j7 ^ Long.MIN_VALUE;
    }
}

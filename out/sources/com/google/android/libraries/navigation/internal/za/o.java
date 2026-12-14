package com.google.android.libraries.navigation.internal.za;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long[] f42225a = new long[37];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int[] f42226b = new int[37];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int[] f42227c = new int[37];

    static {
        long j7;
        BigInteger bigInteger = new BigInteger("10000000000000000", 16);
        for (int i7 = 2; i7 <= 36; i7++) {
            long j8 = i7;
            long j9 = -1;
            if (j8 < 0) {
                j7 = p.a(-1L, j8) < 0 ? 0L : 1L;
            } else {
                long j10 = Long.MAX_VALUE / j8;
                long j11 = j10 + j10;
                j7 = j11 + ((long) (p.a((-1) - (j11 * j8), j8) >= 0 ? 1 : 0));
            }
            f42225a[i7] = j7;
            if (j8 < 0) {
                if (p.a(-1L, j8) < 0) {
                }
                f42226b[i7] = (int) j9;
                f42227c[i7] = bigInteger.toString(i7).length() - 1;
            } else {
                long j12 = Long.MAX_VALUE / j8;
                j9 = (-1) - ((j12 + j12) * j8);
                if (p.a(j9, j8) < 0) {
                    j8 = 0;
                }
            }
            j9 -= j8;
            f42226b[i7] = (int) j9;
            f42227c[i7] = bigInteger.toString(i7).length() - 1;
        }
    }
}

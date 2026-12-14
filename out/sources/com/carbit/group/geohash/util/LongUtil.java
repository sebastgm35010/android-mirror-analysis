package com.carbit.group.geohash.util;

/* JADX INFO: loaded from: classes3.dex */
public class LongUtil {
    public static final long FIRST_BIT = Long.MIN_VALUE;

    public static final int commonPrefixLength(long j7, long j8) {
        int i7 = 0;
        while (i7 < 64 && (j7 & Long.MIN_VALUE) == (Long.MIN_VALUE & j8)) {
            i7++;
            j7 <<= 1;
            j8 <<= 1;
        }
        return i7;
    }
}

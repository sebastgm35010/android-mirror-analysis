package com.google.android.libraries.navigation.internal.za;

/* JADX INFO: loaded from: classes4.dex */
public final class k {
    public static int a(long j7) {
        return (int) (j7 ^ (j7 >>> 32));
    }

    public static long b(long j7, long j8, long j9) {
        return Math.min(Math.max(j7, j8), j9);
    }

    public static long c(byte b7, byte b8, byte b9, byte b10, byte b11, byte b12, byte b13, byte b14) {
        return ((((long) b12) & 255) << 16) | ((((long) b7) & 255) << 56) | ((((long) b8) & 255) << 48) | ((((long) b9) & 255) << 40) | ((((long) b10) & 255) << 32) | ((((long) b11) & 255) << 24) | ((((long) b13) & 255) << 8) | (((long) b14) & 255);
    }
}

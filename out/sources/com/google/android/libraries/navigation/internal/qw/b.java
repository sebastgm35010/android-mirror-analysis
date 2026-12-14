package com.google.android.libraries.navigation.internal.qw;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static int a(int i7) {
        int i8 = ((i7 >> 8) & 255) << 8;
        return ((i7 >> 16) & 255) | i8 | ((i7 & 255) << 16) | (((i7 >> 24) & 255) << 24);
    }

    public static int b(int i7) {
        return i7 >>> 24;
    }

    public static int c(int i7) {
        return i7 & 255;
    }

    public static int d(int i7) {
        return (i7 >>> 8) & 255;
    }

    public static int e(int i7) {
        return (i7 >>> 16) & 255;
    }
}

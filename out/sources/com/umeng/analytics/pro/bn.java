package com.umeng.analytics.pro;

/* JADX INFO: loaded from: classes7.dex */
public class bn {
    public static final boolean a(int i7, int i8) {
        return (i7 & (1 << i8)) != 0;
    }

    public static final int b(int i7, int i8) {
        return i7 & (~(1 << i8));
    }

    public static final boolean a(long j7, int i7) {
        return (j7 & (1 << i7)) != 0;
    }

    public static final long b(long j7, int i7) {
        return j7 & (~(1 << i7));
    }

    public static final void a(int i7, byte[] bArr) {
        a(i7, bArr, 0);
    }

    public static final byte b(byte b7, int i7) {
        return (byte) b((int) b7, i7);
    }

    public static final void a(int i7, byte[] bArr, int i8) {
        bArr[i8] = (byte) ((i7 >> 24) & 255);
        bArr[i8 + 1] = (byte) ((i7 >> 16) & 255);
        bArr[i8 + 2] = (byte) ((i7 >> 8) & 255);
        bArr[i8 + 3] = (byte) (i7 & 255);
    }

    public static final short b(short s6, int i7) {
        return (short) b((int) s6, i7);
    }

    public static final int a(byte[] bArr) {
        return a(bArr, 0);
    }

    public static final int a(byte[] bArr, int i7) {
        return (bArr[i7 + 3] & 255) | ((bArr[i7] & 255) << 24) | ((bArr[i7 + 1] & 255) << 16) | ((bArr[i7 + 2] & 255) << 8);
    }

    public static final boolean a(byte b7, int i7) {
        return a((int) b7, i7);
    }

    public static final boolean a(short s6, int i7) {
        return a((int) s6, i7);
    }

    public static final byte a(byte b7, int i7, boolean z6) {
        return (byte) a((int) b7, i7, z6);
    }

    public static final short a(short s6, int i7, boolean z6) {
        return (short) a((int) s6, i7, z6);
    }

    public static final int a(int i7, int i8, boolean z6) {
        return z6 ? i7 | (1 << i8) : b(i7, i8);
    }

    public static final long a(long j7, int i7, boolean z6) {
        return z6 ? j7 | (1 << i7) : b(j7, i7);
    }
}

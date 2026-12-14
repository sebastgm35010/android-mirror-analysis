package com.google.android.libraries.navigation.internal.ks;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public final class m {
    public static long a(byte[] bArr) {
        int length = bArr.length;
        int i7 = 37;
        char c7 = 0;
        if (length <= 32) {
            if (length > 16) {
                long jD = d(bArr, 0) * (-5435081209227447693L);
                long jD2 = d(bArr, 8);
                long j7 = ((long) (length + length)) - 7286425919675154353L;
                long jD3 = d(bArr, length - 8) * j7;
                return c(Long.rotateRight(jD + jD2, 43) + Long.rotateRight(jD3, 30) + (d(bArr, length - 16) * (-7286425919675154353L)), jD + Long.rotateRight(jD2 - 7286425919675154353L, 18) + jD3, j7);
            }
            if (length >= 8) {
                long j8 = ((long) (length + length)) - 7286425919675154353L;
                long jD4 = d(bArr, 0) - 7286425919675154353L;
                long jD5 = d(bArr, length - 8);
                return c((Long.rotateRight(jD5, 37) * j8) + jD4, (Long.rotateRight(jD4, 25) + jD5) * j8, j8);
            }
            if (length >= 4) {
                return c(((long) length) + ((((long) b(bArr, 0)) & 4294967295L) << 3), ((long) b(bArr, length - 4)) & 4294967295L, ((long) (length + length)) - 7286425919675154353L);
            }
            if (length <= 0) {
                return -7286425919675154353L;
            }
            return (-7286425919675154353L) * e((((long) ((bArr[0] & 255) + ((bArr[length >> 1] & 255) << 8))) * (-7286425919675154353L)) ^ (((long) (length + ((bArr[length - 1] & 255) << 2))) * (-4348849565147123417L)));
        }
        int i8 = 64;
        if (length <= 64) {
            long jD6 = d(bArr, 0) * (-7286425919675154353L);
            long jD7 = d(bArr, 8);
            long j9 = ((long) (length + length)) - 7286425919675154353L;
            long jD8 = d(bArr, length - 8) * j9;
            long jD9 = d(bArr, length - 16) * (-7286425919675154353L);
            long jRotateRight = Long.rotateRight(jD6 + jD7, 43) + Long.rotateRight(jD8, 30);
            long jRotateRight2 = Long.rotateRight(jD7 - 7286425919675154353L, 18) + jD6;
            long jD10 = d(bArr, 16) * j9;
            long jD11 = d(bArr, 24);
            long j10 = jRotateRight + jD9;
            long jD12 = j10 + d(bArr, length - 32);
            long j11 = jD12 * j9;
            return c(Long.rotateRight(jD10 + jD11, 43) + Long.rotateRight(j11, 30) + ((c(j10, jRotateRight2 + jD8, j9) + d(bArr, length - 24)) * j9), jD10 + Long.rotateRight(jD11 + jD6, 18) + j11, j9);
        }
        long[] jArr = new long[2];
        long[] jArr2 = new long[2];
        long jD13 = d(bArr, 0) + 95310865018149119L;
        long jE = e(-7956866745689871395L) * (-7286425919675154353L);
        long j12 = 2480279821605975764L;
        int i9 = 0;
        while (true) {
            int i10 = length - 1;
            int i11 = (i10 >> 6) * i8;
            long jRotateRight3 = Long.rotateRight(jD13 + j12 + jArr[c7] + d(bArr, i9 + 8), i7) * (-5435081209227447693L);
            long jRotateRight4 = Long.rotateRight(j12 + jArr[1] + d(bArr, i9 + 48), 42) * (-5435081209227447693L);
            long j13 = jRotateRight3 ^ jArr2[1];
            long jD14 = jArr[c7] + d(bArr, i9 + 40);
            long j14 = jArr2[c7];
            long jRotateRight5 = Long.rotateRight(jE + j14, 33) * (-5435081209227447693L);
            char c8 = c7;
            f(bArr, i9, jArr[1] * (-5435081209227447693L), j13 + j14, jArr);
            long j15 = jRotateRight4 + jD14;
            f(bArr, i9 + 32, jRotateRight5 + jArr2[1], d(bArr, i9 + 16) + j15, jArr2);
            int i12 = i9 + 64;
            if (i12 == i11) {
                int i13 = i10 & 63;
                int i14 = i11 + i13;
                long j16 = j13 & 255;
                long j17 = (j16 + j16) - 5435081209227447693L;
                long j18 = jArr2[c8] + ((long) i13);
                long j19 = jArr[c8] + j18;
                jArr[c8] = j19;
                jArr2[c8] = j18 + j19;
                long jRotateRight6 = Long.rotateRight(jRotateRight5 + j15 + j19 + d(bArr, i14 - 55), 37) * j17;
                long jRotateRight7 = Long.rotateRight(j15 + jArr[1] + d(bArr, i14 - 15), 42) * j17;
                long j20 = jArr2[1] * 9;
                long jD15 = (jArr[c8] * 9) + d(bArr, i14 - 23);
                long j21 = jArr2[c8];
                long jRotateRight8 = Long.rotateRight(j13 + j21, 33) * j17;
                long j22 = jRotateRight6 ^ j20;
                f(bArr, i14 - 63, jArr[1] * j17, j22 + j21, jArr);
                long j23 = jRotateRight7 + jD15;
                f(bArr, i14 - 31, jArr2[1] + jRotateRight8, j23 + d(bArr, i14 - 47), jArr2);
                return c(c(jArr[c8], jArr2[c8], j17) + (e(j23) * (-4348849565147123417L)) + j22, c(jArr[1], jArr2[1], j17) + jRotateRight8, j17);
            }
            i9 = i12;
            jE = j13;
            i8 = 64;
            c7 = c8;
            jD13 = jRotateRight5;
            i7 = 37;
            j12 = j15;
        }
    }

    private static int b(byte[] bArr, int i7) {
        int i8 = bArr[i7] & 255;
        int i9 = bArr[i7 + 1] & 255;
        int i10 = bArr[i7 + 2] & 255;
        return ((bArr[i7 + 3] & 255) << 24) | (i9 << 8) | i8 | (i10 << 16);
    }

    private static long c(long j7, long j8, long j9) {
        long j10 = (j7 ^ j8) * j9;
        long j11 = ((j10 ^ (j10 >>> 47)) ^ j8) * j9;
        return (j11 ^ (j11 >>> 47)) * j9;
    }

    private static long d(byte[] bArr, int i7) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i7, 8);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return byteBufferWrap.getLong();
    }

    private static long e(long j7) {
        return j7 ^ (j7 >>> 47);
    }

    private static void f(byte[] bArr, int i7, long j7, long j8, long[] jArr) {
        long jD = j7 + d(bArr, i7);
        long jD2 = d(bArr, i7 + 8);
        long jD3 = d(bArr, i7 + 16);
        long jD4 = d(bArr, i7 + 24);
        long j9 = jD2 + jD + jD3;
        long jRotateRight = Long.rotateRight(j8 + jD + jD4, 21) + Long.rotateRight(j9, 44);
        jArr[0] = j9 + jD4;
        jArr[1] = jRotateRight + jD;
    }
}

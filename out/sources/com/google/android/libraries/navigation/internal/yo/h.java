package com.google.android.libraries.navigation.internal.yo;

import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f40549a = new h();

    private static long f(long j7, long j8, long j9) {
        long j10 = (j7 ^ j8) * j9;
        long j11 = ((j10 ^ (j10 >>> 47)) ^ j8) * j9;
        return (j11 ^ (j11 >>> 47)) * j9;
    }

    private static long g(long j7) {
        return j7 ^ (j7 >>> 47);
    }

    private static void h(byte[] bArr, int i7, long j7, long j8, long[] jArr) {
        long jB = j7 + t.b(bArr, i7);
        long jB2 = t.b(bArr, i7 + 8);
        long jB3 = t.b(bArr, i7 + 16);
        long jB4 = t.b(bArr, i7 + 24);
        long j9 = jB2 + jB + jB3;
        long jRotateRight = Long.rotateRight(j8 + jB + jB4, 21) + Long.rotateRight(j9, 44);
        jArr[0] = j9 + jB4;
        jArr[1] = jRotateRight + jB;
    }

    @Override // com.google.android.libraries.navigation.internal.yo.b
    public final l d(byte[] bArr, int i7) {
        int i8;
        int i9;
        long j7;
        long jRotateRight;
        long[] jArr;
        long[] jArr2;
        long j8;
        char c7 = 0;
        ar.j(0, i7, bArr.length);
        long jF = -7286425919675154353L;
        if (i7 > 32) {
            char c8 = '@';
            if (i7 <= 64) {
                long jB = t.b(bArr, 0) * (-7286425919675154353L);
                long jB2 = t.b(bArr, 8);
                long j9 = i7;
                long j10 = (j9 + j9) - 7286425919675154353L;
                long jB3 = t.b(bArr, i7 - 8) * j10;
                long jB4 = t.b(bArr, i7 - 16) * (-7286425919675154353L);
                long jRotateRight2 = Long.rotateRight(jB + jB2, 43) + Long.rotateRight(jB3, 30);
                long jRotateRight3 = Long.rotateRight(jB2 - 7286425919675154353L, 18) + jB;
                long jB5 = t.b(bArr, 16) * j10;
                long jB6 = t.b(bArr, 24);
                long j11 = jRotateRight2 + jB4;
                long jB7 = j11 + t.b(bArr, i7 - 32);
                long jF2 = f(j11, jRotateRight3 + jB3, j10) + t.b(bArr, i7 - 24);
                long j12 = jB7 * j10;
                jF = f(Long.rotateRight(jB5 + jB6, 43) + Long.rotateRight(j12, 30) + (jF2 * j10), jB5 + Long.rotateRight(jB6 + jB, 18) + j12, j10);
            } else {
                long[] jArr3 = new long[2];
                long[] jArr4 = new long[2];
                long jB8 = t.b(bArr, 0) + 95310865018149119L;
                long jG = g(-7956866745689871395L) * (-7286425919675154353L);
                long j13 = 2480279821605975764L;
                int i10 = 0;
                while (true) {
                    i8 = i7 - 1;
                    i9 = (i8 >> 6) * 64;
                    long jRotateRight4 = Long.rotateRight(jB8 + j13 + jArr3[c7] + t.b(bArr, i10 + 8), 37) * (-5435081209227447693L);
                    long jRotateRight5 = Long.rotateRight(j13 + jArr3[1] + t.b(bArr, i10 + 48), 42) * (-5435081209227447693L);
                    j7 = jRotateRight4 ^ jArr4[1];
                    long jB9 = jArr3[c7] + t.b(bArr, i10 + 40);
                    long j14 = jArr4[c7];
                    jRotateRight = Long.rotateRight(jG + j14, 33) * (-5435081209227447693L);
                    char c9 = c8;
                    jArr = jArr4;
                    jArr2 = jArr3;
                    h(bArr, i10, jArr3[1] * (-5435081209227447693L), j7 + j14, jArr3);
                    j8 = jRotateRight5 + jB9;
                    h(bArr, i10 + 32, jArr[1] + jRotateRight, j8 + t.b(bArr, i10 + 16), jArr);
                    int i11 = i10 + 64;
                    if (i11 == i9) {
                        break;
                    }
                    i10 = i11;
                    jB8 = jRotateRight;
                    jArr4 = jArr;
                    jG = j7;
                    j13 = j8;
                    jArr3 = jArr2;
                    c8 = c9;
                    c7 = 0;
                }
                int i12 = i8 & 63;
                int i13 = i9 + i12;
                long j15 = j7 & 255;
                long j16 = (-5435081209227447693L) + j15 + j15;
                long j17 = jArr[0] + ((long) i12);
                long j18 = jArr2[0] + j17;
                jArr2[0] = j18;
                jArr[0] = j17 + j18;
                long jRotateRight6 = Long.rotateRight(jRotateRight + j8 + j18 + t.b(bArr, i13 - 55), 37) * j16;
                long jRotateRight7 = Long.rotateRight(j8 + jArr2[1] + t.b(bArr, i13 - 15), 42) * j16;
                long j19 = jArr[1] * 9;
                long jB10 = t.b(bArr, i13 - 23) + (jArr2[0] * 9);
                long j20 = jArr[0];
                long jRotateRight8 = Long.rotateRight(j7 + j20, 33) * j16;
                long j21 = jRotateRight6 ^ j19;
                h(bArr, i13 - 63, jArr2[1] * j16, j21 + j20, jArr2);
                long j22 = jRotateRight7 + jB10;
                h(bArr, i13 - 31, jArr[1] + jRotateRight8, t.b(bArr, i13 - 47) + j22, jArr);
                jF = f(f(jArr2[0], jArr[0], j16) + (g(j22) * (-4348849565147123417L)) + j21, f(jArr2[1], jArr[1], j16) + jRotateRight8, j16);
            }
        } else if (i7 > 16) {
            long jB11 = t.b(bArr, 0) * (-5435081209227447693L);
            long jB12 = t.b(bArr, 8);
            long j23 = i7;
            long j24 = (j23 + j23) - 7286425919675154353L;
            long jB13 = t.b(bArr, i7 - 8) * j24;
            jF = f(Long.rotateRight(jB11 + jB12, 43) + Long.rotateRight(jB13, 30) + (t.b(bArr, i7 - 16) * (-7286425919675154353L)), jB11 + Long.rotateRight(jB12 - 7286425919675154353L, 18) + jB13, j24);
        } else if (i7 >= 8) {
            long j25 = i7;
            long j26 = (j25 + j25) - 7286425919675154353L;
            long jB14 = t.b(bArr, 0) - 7286425919675154353L;
            long jB15 = t.b(bArr, i7 - 8);
            jF = f(jB14 + (Long.rotateRight(jB15, 37) * j26), (Long.rotateRight(jB14, 25) + jB15) * j26, j26);
        } else if (i7 >= 4) {
            jF = f(((((long) t.a(bArr, 0)) & 4294967295L) << 3) + ((long) i7), ((long) t.a(bArr, i7 - 4)) & 4294967295L, ((long) (i7 + i7)) - 7286425919675154353L);
        } else if (i7 > 0) {
            jF = (-7286425919675154353L) * g((((long) ((bArr[0] & 255) + ((bArr[i7 >> 1] & 255) << 8))) * (-7286425919675154353L)) ^ (((long) (((bArr[i7 - 1] & 255) << 2) + i7)) * (-4348849565147123417L)));
        }
        return new k(jF);
    }

    public final String toString() {
        return "Hashing.farmHashFingerprint64()";
    }
}

package com.google.android.libraries.navigation.internal.yn;

import com.google.android.libraries.navigation.internal.ya.ar;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements Comparable, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d[] f40508a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f40509c = new int[1024];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f40510d = new int[1024];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f40511b;

    static {
        o(0, 0, 0, 0, 0, 0);
        o(0, 0, 0, 1, 0, 1);
        o(0, 0, 0, 2, 0, 2);
        o(0, 0, 0, 3, 0, 3);
        f40508a = new d[6];
        for (int i7 = 0; i7 < 6; i7++) {
            f40508a[i7] = new d((((long) i7) << 61) + e(0));
        }
    }

    public d(long j7) {
        this.f40511b = j7;
    }

    static int b(long j7) {
        return (int) (j7 >>> 33);
    }

    static int c(long j7) {
        return (int) ((j7 >>> 2) & 2147483647L);
    }

    public static long e(int i7) {
        int i8 = 30 - i7;
        return 1 << (i8 + i8);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0052  */
    /* JADX WARN: Code duplicated, block: B:18:0x0056  */
    /* JADX WARN: Code duplicated, block: B:19:0x0058  */
    public static d g(e eVar) {
        int i7;
        double d7 = eVar.f40512a;
        double dCos = Math.cos(d7);
        double d8 = eVar.f40513b;
        f fVar = new f(Math.cos(d8) * dCos, dCos * Math.sin(d8), Math.sin(d7));
        double d9 = fVar.f40520g;
        double d10 = fVar.f40521h;
        double d11 = fVar.f40522i;
        double dAbs = Math.abs(d9);
        double dAbs2 = Math.abs(d10);
        double dAbs3 = Math.abs(d11);
        if (dAbs > dAbs2) {
            if (dAbs > dAbs3) {
                i7 = d9 < 0.0d ? 3 : 0;
            } else if (d11 < 0.0d) {
                i7 = 5;
            } else {
                i7 = 2;
            }
        } else if (dAbs2 > dAbs3) {
            i7 = d10 < 0.0d ? 4 : 1;
        } else if (d11 < 0.0d) {
            i7 = 5;
        } else {
            i7 = 2;
        }
        s sVar = u.f40526d[i7];
        double d12 = fVar.f40520g;
        double d13 = fVar.f40521h;
        double d14 = fVar.f40522i;
        u uVar = u.f40527e;
        int iE = u.e(uVar.d(sVar.a(d12, d13, d14)));
        int iE2 = u.e(uVar.d(sVar.b(fVar.f40520g, fVar.f40521h, fVar.f40522i)));
        int iM = i7 & 1;
        long jN = ((long) i7) << 28;
        for (int i8 = 7; i8 >= 4; i8--) {
            int iL = l(iE, iE2, i8, iM);
            jN = n(jN, i8, iL);
            iM = m(iL);
        }
        long jN2 = 0;
        for (int i9 = 3; i9 >= 0; i9--) {
            int iL2 = l(iE, iE2, i9, iM);
            jN2 = n(jN2, i9, iL2);
            iM = m(iL2);
        }
        long j7 = (jN << 32) + jN2;
        return new d(j7 + j7 + 1);
    }

    private static final int l(int i7, int i8, int i9, int i10) {
        int i11 = i9 * 4;
        return f40509c[i10 + (((i7 >> i11) & 15) << 6) + (((i8 >> i11) & 15) << 2)];
    }

    private static final int m(int i7) {
        return i7 & 3;
    }

    private static final long n(long j7, int i7, int i8) {
        int i9 = i7 & 3;
        return j7 | ((((long) i8) >> 2) << ((i9 + i9) * 4));
    }

    private static void o(int i7, int i8, int i9, int i10, int i11, int i12) {
        int i13 = i11 << 2;
        if (i7 == 4) {
            int i14 = ((i8 << 4) + i9) << 2;
            f40509c[i14 + i10] = i13 + i12;
            f40510d[i13 + i10] = i14 + i12;
            return;
        }
        int i15 = i7 + 1;
        int i16 = i8 + i8;
        int i17 = i9 + i9;
        int i18 = 0;
        while (i18 < 4) {
            int i19 = b.f40499f[i12][i18];
            ar.a(i18 >= 0 && i18 < 4);
            o(i15, (i19 >>> 1) + i16, i17 + (i19 & 1), i10, i13 + i18, i12 ^ b.f40498e[i18]);
            i18++;
        }
    }

    public final int a() {
        return (int) (this.f40511b >>> 61);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        long j7 = ((d) obj).f40511b - Long.MIN_VALUE;
        long j8 = this.f40511b - Long.MIN_VALUE;
        if (j8 < j7) {
            return -1;
        }
        return j8 <= j7 ? 0 : 1;
    }

    public final int d() {
        if (k()) {
            return 30;
        }
        return 30 - (Long.numberOfTrailingZeros(this.f40511b) >> 1);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof d) && this.f40511b == ((d) obj).f40511b;
    }

    final long f() {
        int iA = a() & 1;
        int i7 = 0;
        int i8 = 7;
        int i9 = 0;
        while (i8 >= 0) {
            int i10 = i8 == 7 ? 2 : 4;
            int i11 = f40510d[iA + ((((1 << (i10 + i10)) - 1) & ((int) (this.f40511b >>> (((i8 + i8) * 4) + 1)))) << 2)];
            int i12 = i8 * 4;
            i7 += (i11 >> 6) << i12;
            i9 += ((i11 >> 2) & 15) << i12;
            iA = m(i11);
            i8--;
        }
        if ((Long.lowestOneBit(this.f40511b) & 1229782938247303440L) != 0) {
            iA ^= 1;
        }
        return (((long) i7) << 33) | (((long) i9) << 2) | ((long) iA);
    }

    public final d h(int i7) {
        long jE = e(i7);
        return new d(jE | (this.f40511b & (-jE)));
    }

    public final int hashCode() {
        long j7 = this.f40511b;
        return (int) ((j7 >>> 32) + j7);
    }

    public final e i() {
        return new e(j());
    }

    public final f j() {
        long jF = f();
        int iB = b(jF);
        int iC = c(jF);
        int i7 = 1;
        if (!k()) {
            i7 = (((((int) this.f40511b) >>> 2) ^ iB) & 1) != 0 ? 2 : 0;
        }
        u uVar = u.f40527e;
        long j7 = (((long) (iC + iC + i7)) & 4294967295L) | (((long) ((iB + iB) + i7)) << 32);
        return u.f(a(), uVar.c(u.b((int) (j7 >> 32))), uVar.c(u.b((int) j7)));
    }

    public final boolean k() {
        return (((int) this.f40511b) & 1) != 0;
    }

    public final String toString() {
        long j7 = this.f40511b & 2305843009213693951L;
        return "(face=" + a() + ", pos=" + Long.toHexString(j7) + ", level=" + d() + ")";
    }

    public d() {
        this(0L);
    }
}

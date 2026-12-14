package com.google.android.libraries.geo.mapcore.renderer;

import java.util.Arrays;
import java.util.BitSet;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f4702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f4703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    BitSet f4704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    BitSet f4705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int[] f4706e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f4707f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int[] f4708g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int[] f4709h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f4710i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int[] f4711j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int[] f4712k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f4713l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f4714m;

    public c(int i7, int i8) {
        com.google.android.libraries.navigation.internal.ya.ar.k(i7 > 0);
        com.google.android.libraries.navigation.internal.ya.ar.k(i8 > 0);
        this.f4702a = i7;
        this.f4703b = i8;
        this.f4704c = new BitSet(i8);
        this.f4705d = new BitSet(i7 * i8);
        this.f4707f = -1;
        int[] iArr = new int[1024];
        this.f4708g = iArr;
        this.f4709h = new int[1024];
        this.f4710i = -1;
        this.f4711j = new int[i8];
        this.f4713l = -1;
        this.f4714m = 0;
        Arrays.fill(iArr, -1);
        Arrays.fill(this.f4709h, -1);
        Arrays.fill(this.f4711j, -1);
        this.f4712k = new int[a.f4487f * 1024];
        for (int i9 = 0; i9 < 1024; i9++) {
            n(i9);
        }
        this.f4706e = new int[b.f4587g * 128];
        for (int i10 = 0; i10 < 128; i10++) {
            o(i10);
        }
    }

    public static final int B(BitSet bitSet, int i7, int i8, int i9) {
        while (i7 >= 0 && i8 - i7 >= i9) {
            int iNextSetBit = bitSet.nextSetBit(i7);
            if (iNextSetBit == -1 || iNextSetBit - i7 >= i9) {
                return i7;
            }
            i7 = bitSet.nextClearBit(iNextSetBit);
        }
        return -1;
    }

    final void A(int i7, int i8) {
        b.Y.b(this.f4706e, i7, i8);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x000f  */
    public final int a(int i7, int i8) {
        int iB;
        int iK;
        int i9;
        int i10;
        int i11;
        boolean z6 = i8 > 0;
        com.google.android.libraries.navigation.internal.ya.ar.k(z6);
        if (i7 <= this.f4702a) {
            int iG = this.f4708g[i8];
            if (iG >= 0) {
                iB = -1;
                iK = -1;
                i9 = -1;
                i10 = -1;
                while (iG != -1) {
                    i10 = i(iG);
                    if (i10 + i7 <= this.f4702a && b.HOLE_LIMIT.a(this.f4706e, iG) > i7) {
                        iK = k(iG);
                        int i12 = this.f4702a;
                        i9 = iK * i12;
                        iB = B(this.f4705d, i9, i12 + i9, i7);
                        if (iB != -1) {
                            break;
                        }
                        z(iG, i7);
                    }
                    iG = g(iG);
                }
            } else {
                iB = -1;
                iK = -1;
                i9 = -1;
                i10 = -1;
            }
            if (iB == -1) {
                com.google.android.libraries.navigation.internal.ya.ar.k(z6);
                int iB2 = B(this.f4704c, 0, this.f4703b, i8);
                if (iB2 == -1) {
                    iG = -1;
                } else {
                    if (this.f4707f == -1) {
                        com.google.android.libraries.navigation.internal.ya.ar.k(true);
                        int[] iArr = this.f4706e;
                        int length = iArr.length;
                        int i13 = b.f4587g;
                        int i14 = length / i13;
                        int i15 = i14 + 128;
                        this.f4706e = Arrays.copyOf(iArr, i13 * i15);
                        while (i14 < i15) {
                            o(i14);
                            i14++;
                        }
                    }
                    iG = this.f4707f;
                    this.f4707f = g(iG);
                    v(iG, -1);
                    A(iG, iB2);
                    y(iG, i8);
                    this.f4704c.set(iB2, iB2 + i8);
                    this.f4711j[iB2] = iG;
                }
                if (iG == -1) {
                    i11 = -1;
                } else {
                    l(iG, i8);
                    iK = k(iG);
                    iB = iK * this.f4702a;
                    i10 = 0;
                    i9 = iB;
                }
            }
            int i16 = i7 + iB;
            if (this.f4713l == -1) {
                com.google.android.libraries.navigation.internal.ya.ar.k(true);
                int[] iArr2 = this.f4712k;
                int length2 = iArr2.length;
                int i17 = a.f4487f;
                int i18 = length2 / i17;
                int i19 = i18 + 1024;
                this.f4712k = Arrays.copyOf(iArr2, i17 * i19);
                while (i18 < i19) {
                    n(i18);
                    i18++;
                }
            }
            int i20 = i16 - iB;
            i11 = this.f4713l;
            this.f4713l = a.NEXT.a(this.f4712k, i11);
            u(i11, -1);
            s(i11, iB - i9);
            t(i11, iK);
            r(i11, i20);
            q(i11, i8);
            int i21 = i10 + i20;
            x(iG, i21);
            if (i21 == this.f4702a) {
                p(iG, i8);
                com.google.android.libraries.navigation.internal.ya.ar.k(iG >= 0);
                com.google.android.libraries.navigation.internal.ya.ar.k(iG < j());
                com.google.android.libraries.navigation.internal.ya.ar.k(g(iG) == -1);
                com.google.android.libraries.navigation.internal.ya.ar.k(h(iG) == -1);
                int i22 = this.f4710i;
                w(iG, -1);
                v(iG, i22);
                if (i22 != -1) {
                    w(i22, iG);
                }
                this.f4710i = iG;
            }
            this.f4705d.set(iB, i16);
        } else {
            i11 = -1;
        }
        if (i11 != -1) {
            this.f4714m++;
        }
        return i11;
    }

    public final int b(int i7) {
        return a.HEIGHT.a(this.f4712k, i7);
    }

    final int c() {
        return this.f4712k.length / a.f4487f;
    }

    public final int d(int i7) {
        return a.WIDTH.a(this.f4712k, i7);
    }

    public final int e(int i7) {
        return a.X.a(this.f4712k, i7);
    }

    public final int f(int i7) {
        return a.Y.a(this.f4712k, i7);
    }

    final int g(int i7) {
        return b.NEXT.a(this.f4706e, i7);
    }

    final int h(int i7) {
        return b.PREV.a(this.f4706e, i7);
    }

    final int i(int i7) {
        return b.CELL_COUNT.a(this.f4706e, i7);
    }

    final int j() {
        return this.f4706e.length / b.f4587g;
    }

    final int k(int i7) {
        return b.Y.a(this.f4706e, i7);
    }

    final void l(int i7, int i8) {
        com.google.android.libraries.navigation.internal.ya.ar.k(i7 >= 0);
        com.google.android.libraries.navigation.internal.ya.ar.k(i7 < j());
        com.google.android.libraries.navigation.internal.ya.ar.k(i8 > 0);
        com.google.android.libraries.navigation.internal.ya.ar.k(g(i7) == -1);
        com.google.android.libraries.navigation.internal.ya.ar.k(h(i7) == -1);
        int[] iArr = this.f4709h;
        int i9 = iArr[i8];
        if (i9 == -1) {
            this.f4708g[i8] = i7;
            iArr[i8] = i7;
        } else {
            w(i7, i9);
            v(i7, -1);
            v(i9, i7);
            this.f4709h[i8] = i7;
        }
    }

    final void m(int i7, int i8) {
        com.google.android.libraries.navigation.internal.ya.ar.k(i7 >= 0);
        com.google.android.libraries.navigation.internal.ya.ar.k(i7 < j());
        com.google.android.libraries.navigation.internal.ya.ar.k(i8 > 0);
        com.google.android.libraries.navigation.internal.ya.ar.k(i(i7) == 0);
        int iK = k(i7);
        this.f4711j[iK] = -1;
        this.f4704c.clear(iK, i8 + iK);
        o(i7);
    }

    final void n(int i7) {
        com.google.android.libraries.navigation.internal.ya.ar.k(i7 >= 0);
        com.google.android.libraries.navigation.internal.ya.ar.k(i7 < c());
        s(i7, 0);
        t(i7, 0);
        r(i7, 0);
        q(i7, 0);
        u(i7, this.f4713l);
        this.f4713l = i7;
    }

    final void o(int i7) {
        com.google.android.libraries.navigation.internal.ya.ar.k(i7 >= 0);
        com.google.android.libraries.navigation.internal.ya.ar.k(i7 < j());
        A(i7, 0);
        y(i7, 0);
        x(i7, 0);
        z(i7, this.f4702a);
        v(i7, this.f4707f);
        w(i7, -1);
        this.f4707f = i7;
    }

    final void p(int i7, int i8) {
        boolean z6;
        boolean z7;
        com.google.android.libraries.navigation.internal.ya.ar.k(i7 >= 0);
        com.google.android.libraries.navigation.internal.ya.ar.k(i7 < j());
        com.google.android.libraries.navigation.internal.ya.ar.k(i8 > 0);
        int iH = h(i7);
        int iG = g(i7);
        if (iH == -1) {
            z6 = this.f4708g[i8] == i7;
            iH = -1;
        } else {
            z6 = true;
        }
        com.google.android.libraries.navigation.internal.ya.ar.k(z6);
        if (iG == -1) {
            z7 = this.f4709h[i8] == i7;
            iG = -1;
        } else {
            z7 = true;
        }
        com.google.android.libraries.navigation.internal.ya.ar.k(z7);
        int[] iArr = this.f4708g;
        if (i7 == iArr[i8]) {
            if (iG >= 0) {
                iArr[i8] = iG;
            } else {
                iArr[i8] = -1;
            }
        }
        int[] iArr2 = this.f4709h;
        if (i7 == iArr2[i8]) {
            if (iH >= 0) {
                iArr2[i8] = iH;
            } else {
                iArr2[i8] = -1;
            }
        }
        if (iH != -1) {
            v(iH, iG);
        }
        if (iG != -1) {
            w(iG, iH);
        }
        w(i7, -1);
        v(i7, -1);
    }

    final void q(int i7, int i8) {
        a.HEIGHT.b(this.f4712k, i7, i8);
    }

    final void r(int i7, int i8) {
        a.WIDTH.b(this.f4712k, i7, i8);
    }

    final void s(int i7, int i8) {
        a.X.b(this.f4712k, i7, i8);
    }

    final void t(int i7, int i8) {
        a.Y.b(this.f4712k, i7, i8);
    }

    final void u(int i7, int i8) {
        a.NEXT.b(this.f4712k, i7, i8);
    }

    final void v(int i7, int i8) {
        b.NEXT.b(this.f4706e, i7, i8);
    }

    final void w(int i7, int i8) {
        b.PREV.b(this.f4706e, i7, i8);
    }

    final void x(int i7, int i8) {
        b.CELL_COUNT.b(this.f4706e, i7, i8);
    }

    final void y(int i7, int i8) {
        b.HEIGHT.b(this.f4706e, i7, i8);
    }

    final void z(int i7, int i8) {
        b.HOLE_LIMIT.b(this.f4706e, i7, i8);
    }
}

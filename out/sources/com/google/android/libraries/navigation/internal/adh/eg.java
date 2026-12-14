package com.google.android.libraries.navigation.internal.adh;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class eg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final eg f15265a = new eg(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f15267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f15268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f15270f;

    public eg(int i7, int[] iArr, Object[] objArr, boolean z6) {
        this.f15269e = -1;
        this.f15266b = i7;
        this.f15267c = iArr;
        this.f15268d = objArr;
        this.f15270f = z6;
    }

    private static void g(int i7, Object obj, ev evVar) throws IOException {
        int iB = eu.b(i7);
        int iA = eu.a(i7);
        if (iB == 0) {
            evVar.k(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 1) {
            evVar.g(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 2) {
            evVar.b(iA, (x) obj);
            return;
        }
        if (iB != 3) {
            if (iB != 5) {
                throw new RuntimeException(new cb());
            }
            evVar.f(iA, ((Integer) obj).intValue());
        } else {
            evVar.r(iA);
            ((eg) obj).f(evVar);
            evVar.d(iA);
        }
    }

    public final int a() {
        int iX;
        int i7 = this.f15269e;
        if (i7 != -1) {
            return i7;
        }
        int i8 = 0;
        for (int i9 = 0; i9 < this.f15266b; i9++) {
            int i10 = this.f15267c[i9];
            int iA = eu.a(i10);
            int iB = eu.b(i10);
            if (iB == 0) {
                iX = ai.X(iA, ((Long) this.f15268d[i9]).longValue());
            } else if (iB == 1) {
                iX = ai.aq(iA);
            } else if (iB == 2) {
                iX = ai.B(iA, (x) this.f15268d[i9]);
            } else if (iB == 3) {
                int iU = ai.U(iA);
                iX = iU + iU + ((eg) this.f15268d[i9]).a();
            } else {
                if (iB != 5) {
                    throw new IllegalStateException(new cb());
                }
                iX = ai.ap(iA);
            }
            i8 += iX;
        }
        this.f15269e = i8;
        return i8;
    }

    final void b() {
        if (!this.f15270f) {
            throw new UnsupportedOperationException();
        }
    }

    public final void c(int i7) {
        int[] iArr = this.f15267c;
        if (i7 > iArr.length) {
            int i8 = this.f15266b;
            int i9 = i8 + (i8 / 2);
            if (i9 >= i7) {
                i7 = i9;
            }
            if (i7 < 8) {
                i7 = 8;
            }
            this.f15267c = Arrays.copyOf(iArr, i7);
            this.f15268d = Arrays.copyOf(this.f15268d, i7);
        }
    }

    public final void d() {
        if (this.f15270f) {
            this.f15270f = false;
        }
    }

    final void e(int i7, Object obj) {
        b();
        c(this.f15266b + 1);
        int[] iArr = this.f15267c;
        int i8 = this.f15266b;
        iArr[i8] = i7;
        this.f15268d[i8] = obj;
        this.f15266b = i8 + 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof eg)) {
            return false;
        }
        eg egVar = (eg) obj;
        int i7 = this.f15266b;
        if (i7 == egVar.f15266b) {
            int[] iArr = this.f15267c;
            int[] iArr2 = egVar.f15267c;
            for (int i8 = 0; i8 < i7; i8++) {
                if (iArr[i8] == iArr2[i8]) {
                }
            }
            Object[] objArr = this.f15268d;
            Object[] objArr2 = egVar.f15268d;
            int i9 = this.f15266b;
            for (int i10 = 0; i10 < i9; i10++) {
                if (objArr[i10].equals(objArr2[i10])) {
                }
            }
            return true;
        }
        return false;
    }

    public final void f(ev evVar) throws IOException {
        if (this.f15266b != 0) {
            for (int i7 = 0; i7 < this.f15266b; i7++) {
                g(this.f15267c[i7], this.f15268d[i7], evVar);
            }
        }
    }

    public final int hashCode() {
        int i7 = this.f15266b;
        int i8 = i7 + 527;
        int[] iArr = this.f15267c;
        int iHashCode = 17;
        int i9 = 17;
        for (int i10 = 0; i10 < i7; i10++) {
            i9 = (i9 * 31) + iArr[i10];
        }
        int i11 = ((i8 * 31) + i9) * 31;
        Object[] objArr = this.f15268d;
        int i12 = this.f15266b;
        for (int i13 = 0; i13 < i12; i13++) {
            iHashCode = (iHashCode * 31) + objArr[i13].hashCode();
        }
        return i11 + iHashCode;
    }

    public eg() {
        this(0, new int[8], new Object[8], true);
    }
}

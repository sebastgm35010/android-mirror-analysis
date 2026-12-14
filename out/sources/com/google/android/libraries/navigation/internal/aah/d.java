package com.google.android.libraries.navigation.internal.aah;

import androidx.annotation.VisibleForTesting;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f7100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile e f7101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile float f7102c = -1.0f;

    public d(int[] iArr) {
        this.f7100a = iArr;
    }

    public final float a() {
        int iD = d();
        int i7 = 0;
        while (true) {
            int i8 = i7 + 1;
            if (i8 >= iD) {
                throw new IllegalStateException("all segments are degenerate");
            }
            if (!h(i7, i8)) {
                return c(i7);
            }
            i7 = i8;
        }
    }

    public final float b() {
        for (int iD = d() - 2; iD >= 0; iD--) {
            if (!h(iD, iD + 1)) {
                return c(iD);
            }
        }
        throw new IllegalStateException("all segments are degenerate");
    }

    @VisibleForTesting
    public final float c(int i7) {
        int[] iArr = this.f7100a;
        int i8 = i7 + i7;
        return (float) Math.atan2(iArr[i8 + 3] - iArr[i8 + 1], iArr[i8 + 2] - iArr[i8]);
    }

    public final int d() {
        return this.f7100a.length >> 1;
    }

    public final c e() {
        int[] iArr = this.f7100a;
        int length = iArr.length;
        return new c(iArr[length - 2], iArr[length - 1]);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            return Arrays.equals(this.f7100a, ((d) obj).f7100a);
        }
        return false;
    }

    public final c f(int i7) {
        int[] iArr = this.f7100a;
        int i8 = i7 + i7;
        return new c(iArr[i8], iArr[i8 + 1]);
    }

    public final void g(int i7, c cVar) {
        int[] iArr = this.f7100a;
        int i8 = i7 + i7;
        cVar.f7098a = iArr[i8];
        cVar.f7099b = iArr[i8 + 1];
    }

    public final boolean h(int i7, int i8) {
        int[] iArr = this.f7100a;
        int i9 = i8 + i8;
        int i10 = i9 + 1;
        int i11 = i7 + i7;
        int i12 = i11 + 1;
        return iArr[i11] == iArr[i9] && iArr[i12] == iArr[i10];
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f7100a);
    }

    public final boolean i() {
        int[] iArr = this.f7100a;
        int length = iArr.length;
        return length > 0 && iArr[0] == iArr[length + (-2)] && iArr[1] == iArr[length + (-1)];
    }

    public final boolean j(c cVar) {
        int i7;
        int iD;
        c cVarE;
        if (d() > 1) {
            if (this.f7101b == null) {
                if (d() > 0) {
                    c cVarF = f(0);
                    int i8 = cVarF.f7098a;
                    int i9 = cVarF.f7099b;
                    int i10 = i9;
                    int i11 = i8;
                    for (int i12 = 1; i12 < d(); i12++) {
                        g(i12, cVarF);
                        int i13 = cVarF.f7098a;
                        if (i13 < i8) {
                            i8 = i13;
                        }
                        if (i13 > i11) {
                            i11 = i13;
                        }
                        int i14 = cVarF.f7099b;
                        if (i14 < i9) {
                            i9 = i14;
                        }
                        if (i14 > i10) {
                            i10 = i14;
                        }
                    }
                    cVarF.d(i8, i9);
                    this.f7101b = new e(cVarF, new c(i11, i10));
                } else {
                    this.f7101b = new e(new c(), new c());
                }
            }
            e eVar = this.f7101b;
            int i15 = cVar.f7098a;
            c cVar2 = eVar.f7103a;
            if (i15 >= cVar2.f7098a) {
                c cVar3 = eVar.f7104b;
                if (i15 <= cVar3.f7098a && (i7 = cVar.f7099b) >= cVar2.f7099b && i7 <= cVar3.f7099b) {
                    if (i()) {
                        int iD2 = d();
                        iD = iD2 - 1;
                        cVarE = f(iD2 - 2);
                    } else {
                        iD = d();
                        cVarE = e();
                    }
                    c cVar4 = new c();
                    int i16 = 0;
                    for (int i17 = 0; i17 < iD; i17++) {
                        g(i17, cVar4);
                        if (c.e(cVarE, cVar4, cVar)) {
                            i16++;
                        }
                        cVarE.c(cVar4);
                    }
                    if ((i16 & 1) == 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}

package com.google.android.libraries.geo.mapcore.api.model;

import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class bk extends bm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z[] f3722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f3723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bl f3724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ap f3725d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final z[] f3726f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private z[][] f3727g;

    public bk(z[] zVarArr) {
        this.f3722a = new z[zVarArr.length];
        for (int i7 = 0; i7 < 4; i7++) {
            z[] zVarArr2 = this.f3722a;
            z zVar = new z();
            zVarArr2[i7] = zVar;
            zVarArr[i7].O(zVar);
        }
        this.f3726f = zVarArr;
        l lVar = new l(zVarArr);
        this.f3723b = lVar;
        ap apVar = lVar.f3758b;
        this.f3725d = apVar;
        bl blVar = new bl(apVar);
        this.f3724c = blVar;
        boolean z6 = blVar.f3740e;
        this.f3740e = z6;
        if (z6) {
            i();
        }
    }

    private static void h(z zVar, z zVar2, int i7, z[][] zVarArr) {
        int i8 = zVar2.f3783a;
        int iAbs = Math.abs(i8);
        int i9 = zVar.f3783a;
        int i10 = (iAbs > Math.abs(i9) ? i8 : i9) > 0 ? 536870913 : -536870913;
        int i11 = zVar2.f3784b;
        int i12 = zVar.f3784b;
        int i13 = i11 - i12;
        double d7 = i12;
        int i14 = i7 - 1;
        int i15 = (int) (((((double) (i10 - i9)) / ((double) (i8 - i9))) * ((double) i13)) + d7);
        if (i9 > i8) {
            zVarArr[i14][1] = new z(-536870913, i15);
            zVarArr[i7][0] = new z(536870913, i15);
        } else {
            zVarArr[i14][1] = new z(536870913, i15);
            zVarArr[i7][0] = new z(-536870913, i15);
        }
    }

    private final void i() {
        if (this.f3727g == null) {
            this.f3727g = (z[][]) Array.newInstance((Class<?>) z.class, 6, 2);
        }
        z[][] zVarArr = this.f3727g;
        int i7 = 0;
        boolean z6 = false;
        for (int i8 = 0; i8 < 4; i8++) {
            boolean z7 = !this.f3722a[i8].equals(this.f3726f[i8]);
            if (z7 != z6) {
                if (i8 > 0 && i7 < 5) {
                    z[] zVarArr2 = this.f3726f;
                    h(zVarArr2[i8 - 1], zVarArr2[i8], i7, zVarArr);
                    i7++;
                }
                z6 = z7;
            }
            if (i8 > 0) {
                zVarArr[i7 - 1][1] = this.f3722a[i8];
            }
            zVarArr[i7][0] = this.f3722a[i8];
            i7++;
        }
        if (i7 < 6) {
            z[] zVarArr3 = this.f3726f;
            h(zVarArr3[3], zVarArr3[0], i7, zVarArr);
        }
        zVarArr[5][1] = this.f3722a[0];
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.bm
    public final int a() {
        return this.f3740e ? 6 : 4;
    }

    public final z b(int i7) {
        return this.f3726f[i7];
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.bm
    public final z c(int i7) {
        return this.f3722a[i7];
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.bm
    public final bl d() {
        return this.f3724c;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.bm
    public final void e(int i7, z[] zVarArr) {
        z[][] zVarArr2 = this.f3727g;
        if (!this.f3740e || zVarArr2 == null) {
            zVarArr[0] = c(i7);
            zVarArr[1] = c((i7 + 1) % 4);
        } else {
            zVarArr[0] = zVarArr2[i7][0];
            zVarArr[1] = zVarArr2[i7][1];
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bk) {
            return Arrays.equals(this.f3726f, ((bk) obj).f3726f);
        }
        return false;
    }

    public final void f() {
        for (int i7 = 0; i7 < 4; i7++) {
            this.f3726f[i7].O(this.f3722a[i7]);
        }
        l lVar = this.f3723b;
        z[] zVarArr = this.f3726f;
        lVar.f3757a = zVarArr;
        lVar.f3758b.p(zVarArr);
        this.f3724c.b(this.f3725d);
        boolean z6 = this.f3724c.f3740e;
        this.f3740e = z6;
        if (z6) {
            i();
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.bm
    public final boolean g(z zVar) {
        z zVar2;
        z[][] zVarArr = this.f3727g;
        if (!this.f3740e || zVarArr == null) {
            return this.f3723b.k(zVar);
        }
        int i7 = 0;
        for (int i8 = 0; i8 < 6; i8++) {
            z[] zVarArr2 = zVarArr[i8];
            z zVar3 = zVarArr2[0];
            if (zVar3 == null || (zVar2 = zVarArr2[1]) == null) {
                return false;
            }
            if (aa.f(zVar3, zVar2, zVar)) {
                i7++;
            }
        }
        return i7 == 1;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f3726f);
    }

    public final String toString() {
        z[] zVarArr = this.f3726f;
        return "[" + String.valueOf(zVarArr[0]) + "," + String.valueOf(zVarArr[1]) + "," + String.valueOf(zVarArr[2]) + "," + String.valueOf(zVarArr[3]) + "]";
    }
}

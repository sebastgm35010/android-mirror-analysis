package com.google.android.libraries.geo.mapcore.api.model;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class be implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f3702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f3703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f3704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f3705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3707g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3708h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3709i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile ap f3710k = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int[] f3701j = {0, 2, 1, 0, 3, 2};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f3700a = new float[0];

    public be(int[] iArr, float[] fArr, float[] fArr2, int[] iArr2, int i7, int i8, int i9, int i10) {
        this.f3702b = iArr;
        this.f3703c = fArr;
        this.f3704d = fArr2;
        this.f3705e = iArr2;
        this.f3706f = i7;
        this.f3707g = i8;
        this.f3708h = i9;
        this.f3709i = i10;
    }

    public static int[] g(int i7, int i8) {
        if (i8 < 3) {
            return new int[0];
        }
        if (i8 == 4) {
            if (i7 == 0) {
                return f3701j;
            }
            i8 = 4;
        }
        int i9 = i8 - 2;
        int[] iArr = new int[i9 * 3];
        int i10 = 0;
        for (int i11 = 0; i11 < i9; i11++) {
            iArr[i10] = i7;
            int i12 = i7 + i11;
            iArr[i10 + 1] = (i12 + 2) % i8;
            iArr[i10 + 2] = (i12 + 1) % i8;
            i10 += 3;
        }
        return iArr;
    }

    private static int h(int i7, int i8, int i9) {
        int i10 = i7 - i9;
        return i8 < 0 ? i10 << (-i8) : i10 >> i8;
    }

    private static int i(int i7, int i8, int i9) {
        return (i8 < 0 ? i7 >> (-i8) : i7 << i8) + i9;
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.e
    public final ap a() {
        if (this.f3710k != null) {
            return this.f3710k;
        }
        int[] iArr = this.f3702b;
        if (iArr.length < 2) {
            this.f3710k = new ap(new z(0, 0), new z(0, 0));
            return this.f3710k;
        }
        int i7 = iArr[0];
        int i8 = this.f3709i;
        int i9 = i(i7, i8, this.f3707g);
        int i10 = i(iArr[1], i8, this.f3708h);
        int iMax = i9;
        int i11 = 2;
        int iMax2 = i10;
        int iMin = iMax;
        while (true) {
            int[] iArr2 = this.f3702b;
            if (i11 >= iArr2.length) {
                this.f3710k = new ap(new z(iMin, i10), new z(iMax, iMax2));
                return this.f3710k;
            }
            int i12 = this.f3709i;
            int i13 = i(iArr2[i11], i12, this.f3707g);
            iMin = Math.min(iMin, i13);
            iMax = Math.max(iMax, i13);
            int i14 = i(iArr2[i11 + 1], i12, this.f3708h);
            i10 = Math.min(i10, i14);
            iMax2 = Math.max(iMax2, i14);
            i11 += 2;
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.api.model.e
    public final boolean b(aq aqVar) {
        int i7 = 0;
        if (!a().b(aqVar)) {
            return false;
        }
        int[] iArr = this.f3702b;
        int i8 = iArr[0];
        int i9 = this.f3709i;
        int i10 = 1;
        if (aqVar.k(new z(i(i8, i9, this.f3707g), i(iArr[1], i9, this.f3708h), 0))) {
            return true;
        }
        z zVarJ = aqVar.j(0);
        if (this.f3702b.length != 0 && a().k(zVarJ)) {
            int i11 = zVarJ.f3783a;
            int i12 = this.f3709i;
            int iH = h(i11, i12, this.f3707g);
            int iH2 = h(zVarJ.f3784b, i12, this.f3708h);
            int i13 = 0;
            while (i13 < d()) {
                int iC = c(i13, i7);
                int iC2 = c(i13, i10);
                int iC3 = c(i13, 2);
                int[] iArr2 = this.f3702b;
                int i14 = iArr2[iC];
                int i15 = iArr2[iC + i10];
                int i16 = iArr2[iC2];
                int i17 = iArr2[iC2 + i10];
                int i18 = iArr2[iC3];
                int i19 = iArr2[iC3 + i10];
                int i20 = i17 - i19;
                int i21 = i14 - i18;
                int i22 = i18 - i16;
                int i23 = i15 - i19;
                int i24 = iH - i18;
                int i25 = iH2 - i19;
                int i26 = i19 - i15;
                int i27 = iH;
                double d7 = (i20 * i21) + (i23 * i22);
                double d8 = (i20 * i24) + (i22 * i25);
                double d9 = (i26 * i24) + (i21 * i25);
                double d10 = (d7 - d8) - d9;
                if (d7 < 0.0d) {
                    d7 = -d7;
                    d8 = -d8;
                    d9 = -d9;
                    d10 = -d10;
                }
                if (d8 >= 0.0d && d8 <= d7 && d9 >= 0.0d && d9 <= d7 && d10 >= 0.0d && d10 <= d7) {
                    return true;
                }
                i13++;
                iH = i27;
                i7 = 0;
                i10 = 1;
            }
        }
        z zVar = new z();
        z zVar2 = new z();
        z zVar3 = new z();
        z zVar4 = ((ap) aqVar).f3650a;
        int i28 = 0;
        while (i28 < 4) {
            z zVarJ2 = aqVar.j(i28);
            for (int i29 = 0; i29 < d(); i29++) {
                f(i29, zVar, zVar2, zVar3);
                if (aa.g(zVar, zVar2, zVar4, zVarJ2) || aa.g(zVar2, zVar3, zVar4, zVarJ2) || aa.g(zVar3, zVar, zVar4, zVarJ2)) {
                    return true;
                }
            }
            i28++;
            zVar4 = zVarJ2;
        }
        return false;
    }

    public final int c(int i7, int i8) {
        int i9 = i7 * 3;
        int[] iArr = this.f3705e;
        int i10 = (iArr == null || iArr.length <= 0) ? i9 + i8 : iArr[i9 + i8];
        return i10 + i10;
    }

    public final int d() {
        int i7;
        int length;
        int[] iArr = this.f3705e;
        if (iArr == null || (length = iArr.length) <= 0) {
            int length2 = this.f3702b.length;
            i7 = length2 > 0 ? length2 / 6 : 0;
        } else {
            i7 = length / 3;
        }
        return i7 == 0 ? this.f3703c.length / 6 : i7;
    }

    public final z e(int i7) {
        int[] iArr = this.f3702b;
        int i8 = i7 + i7;
        return new z(iArr[i8], iArr[i8 + 1], 0);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof be) {
            be beVar = (be) obj;
            if (Arrays.equals(this.f3702b, beVar.f3702b) && Arrays.equals(this.f3705e, beVar.f3705e)) {
                return true;
            }
        }
        return false;
    }

    public final void f(int i7, z zVar, z zVar2, z zVar3) {
        int[] iArr = this.f3702b;
        int iC = c(i7, 0);
        int iC2 = c(i7, 1);
        int iC3 = c(i7, 2);
        if (iArr.length > 0) {
            int i8 = iC + 1;
            int i9 = iArr[iC];
            int i10 = this.f3709i;
            int i11 = this.f3707g;
            zVar.f3783a = i(i9, i10, i11);
            int i12 = this.f3708h;
            zVar.f3784b = i(iArr[i8], i10, i12);
            zVar.f3785c = 0;
            zVar2.f3783a = i(iArr[iC2], i10, i11);
            zVar2.f3784b = i(iArr[iC2 + 1], i10, i12);
            zVar2.f3785c = 0;
            zVar3.f3783a = i(iArr[iC3], i10, i11);
            zVar3.f3784b = i(iArr[iC3 + 1], i10, i12);
            zVar3.f3785c = 0;
        }
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f3702b) + Arrays.hashCode(this.f3705e);
    }
}

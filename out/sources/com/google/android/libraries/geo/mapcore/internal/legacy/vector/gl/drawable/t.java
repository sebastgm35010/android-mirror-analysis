package com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable;

import com.google.android.libraries.geo.mapcore.api.model.bg;
import com.google.android.libraries.navigation.internal.afa.de;
import com.google.android.libraries.navigation.internal.afa.eq;
import com.google.android.libraries.navigation.internal.ps.bn;

/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f4192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f4193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f4194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f4195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f4196e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f4197f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f4198g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f4199h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f4200i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final bn[] f4201j;

    public t(int[] iArr, int[] iArr2, int[] iArr3, float[] fArr) {
        int[] iArrM;
        int length;
        int i7;
        this.f4192a = iArr;
        this.f4200i = iArr2;
        this.f4201j = new bn[iArr2.length];
        int length2 = iArr3.length;
        if (length2 > 0) {
            int i8 = iArr.length == 0 ? length2 >> 1 : iArr[0];
            de deVar = new de(length2);
            de deVar2 = new de();
            int i9 = 0;
            int i10 = 0;
            while (true) {
                length = iArr3.length;
                i7 = length - 2;
                if (i9 >= i7) {
                    break;
                }
                int i11 = i9 + 2;
                int i12 = iArr3[i9];
                int i13 = iArr3[i9 + 1];
                deVar.c(i12);
                deVar.c(i13);
                int i14 = 1;
                if ((i9 / 2) + 1 == i8) {
                    i10++;
                    i8 = i10 < iArr.length ? iArr[i10] : length >> 1;
                } else {
                    int i15 = iArr3[i11];
                    int i16 = iArr3[i9 + 3];
                    int iS = com.google.android.libraries.geo.mapcore.api.model.z.s(i15 - i12);
                    int iAbs = Math.abs(iS) / 153391689;
                    if (iAbs > 0) {
                        int i17 = iAbs + 1;
                        while (i14 <= iAbs) {
                            float f7 = (1.0f / i17) * i14;
                            deVar.c(com.google.android.libraries.geo.mapcore.api.model.z.s(((int) (iS * f7)) + i12));
                            deVar.c(((int) ((i16 - i13) * f7)) + i13);
                            deVar2.c(deVar.f19180b / 2);
                            i14++;
                            i8 = i8;
                        }
                    }
                    i8 = i8;
                }
                i9 = i11;
            }
            deVar.c(iArr3[i7]);
            deVar.c(iArr3[length - 1]);
            for (int i18 = 0; i18 < deVar2.f19180b; i18++) {
                int iIntValue = eq.a(deVar2, i18).intValue();
                for (int i19 = 0; i19 < iArr.length; i19++) {
                    int i20 = iArr[i19];
                    if (i20 >= iIntValue) {
                        iArr[i19] = i20 + 1;
                    }
                }
            }
            iArrM = deVar.M(new int[deVar.f19180b]);
        } else {
            iArrM = iArr3;
        }
        this.f4193b = iArrM;
        this.f4194c = fArr;
    }

    public static float a(float[] fArr) {
        bg bgVar = new bg();
        bg bgVar2 = new bg();
        bg bgVar3 = new bg();
        int i7 = 0;
        float fD = 0.0f;
        while (i7 < fArr.length - 2) {
            bgVar.f3713b = fArr[i7];
            bgVar.f3714c = fArr[i7 + 1];
            int i8 = i7 + 2;
            bgVar2.f3713b = fArr[i8];
            bgVar2.f3714c = fArr[i7 + 3];
            bg.r(bgVar2, bgVar, bgVar3);
            fD += bgVar3.d();
            i7 = i8;
        }
        return fD;
    }
}

package com.google.android.libraries.navigation.internal.pf;

/* JADX INFO: loaded from: classes4.dex */
public final class az {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.geo.mapcore.api.model.bf f31445a = new com.google.android.libraries.geo.mapcore.api.model.bf();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.geo.mapcore.api.model.bf f31446b = new com.google.android.libraries.geo.mapcore.api.model.bf();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ay[] f31447c;

    private az(ay[] ayVarArr) {
        this.f31447c = ayVarArr;
    }

    public static az e(float f7, float f8, float[] fArr, float f9) {
        int length = fArr.length - 1;
        ay[] ayVarArr = new ay[length];
        int i7 = 0;
        while (i7 < length) {
            int i8 = i7 + 1;
            float f10 = fArr[i8] - fArr[i7];
            ayVarArr[i7] = new ay(f7, f8, f10, f9);
            f7 += f10;
            i7 = i8;
        }
        return new az(ayVarArr);
    }

    public final int a() {
        return this.f31447c.length;
    }

    final ay b(int i7) {
        return this.f31447c[i7];
    }

    public final void c(com.google.android.libraries.navigation.internal.ot.a aVar, float[] fArr, float f7, float f8) {
        float f9 = 0.5f;
        int i7 = 0;
        if (aVar.f30196b == 2) {
            com.google.android.libraries.geo.mapcore.api.model.bg[] bgVarArr = (com.google.android.libraries.geo.mapcore.api.model.bg[]) f31445a.get();
            com.google.android.libraries.geo.mapcore.api.model.bg bgVar = bgVarArr[0];
            aVar.i(0, bgVar);
            com.google.android.libraries.geo.mapcore.api.model.bg bgVar2 = bgVarArr[1];
            aVar.i(1, bgVar2);
            com.google.android.libraries.geo.mapcore.api.model.bg bgVar3 = bgVarArr[2];
            com.google.android.libraries.geo.mapcore.api.model.bg.r(bgVar2, bgVar, bgVar3);
            int length = fArr.length - 1;
            float fA = aVar.a();
            float f10 = fA - ((fArr[length] * f7) * f8);
            while (i7 < length) {
                int i8 = i7 + 1;
                com.google.android.libraries.geo.mapcore.api.model.bg.f(bgVar, bgVar2, ((f10 * f9) + (((f8 * f7) * (fArr[i7] + fArr[i8])) / 2.0f)) / fA, this.f31447c[i7].f31444g);
                float f11 = bgVar3.f3713b;
                float f12 = bgVar3.f3714c;
                int i9 = length;
                float fHypot = (float) Math.hypot(f11, f12);
                ay ayVar = this.f31447c[i7];
                ayVar.f31442e = f11 / fHypot;
                ayVar.f31443f = f12 / fHypot;
                i7 = i8;
                length = i9;
                f9 = 0.5f;
            }
            return;
        }
        int length2 = fArr.length - 1;
        float fA2 = aVar.a();
        float f13 = fArr[length2] * f7 * f8;
        float f14 = fA2 - f13;
        float f15 = 1.0f / fA2;
        com.google.android.libraries.geo.mapcore.api.model.bg[] bgVarArr2 = (com.google.android.libraries.geo.mapcore.api.model.bg[]) f31446b.get();
        float f16 = f14 * 0.5f;
        aVar.j(((fArr[0] * f7 * f8) + f16) * f15, bgVarArr2[0]);
        aVar.j(((0.33333334f * f13) + f16) * f15, bgVarArr2[1]);
        aVar.j(((0.6666667f * f13) + f16) * f15, bgVarArr2[2]);
        aVar.j((f16 + f13) * f15, bgVarArr2[3]);
        com.google.android.libraries.geo.mapcore.api.model.bg[] bgVarArr3 = (com.google.android.libraries.geo.mapcore.api.model.bg[]) f31445a.get();
        bgVarArr3[0].q(bgVarArr2[0]);
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar4 = bgVarArr3[1];
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar5 = bgVarArr2[0];
        double d7 = bgVar5.f3713b;
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar6 = bgVarArr2[1];
        double d8 = bgVar6.f3713b;
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar7 = bgVarArr2[2];
        double d9 = bgVar7.f3713b;
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar8 = bgVarArr2[3];
        bgVar4.p((float) com.google.android.libraries.geo.mapcore.api.model.b.a(d7, d8, d9, bgVar8.f3713b), (float) com.google.android.libraries.geo.mapcore.api.model.b.a(bgVar5.f3714c, bgVar6.f3714c, bgVar7.f3714c, bgVar8.f3714c));
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar9 = bgVarArr3[2];
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar10 = bgVarArr2[0];
        double d10 = bgVar10.f3713b;
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar11 = bgVarArr2[1];
        double d11 = bgVar11.f3713b;
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar12 = bgVarArr2[2];
        double d12 = bgVar12.f3713b;
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar13 = bgVarArr2[3];
        bgVar9.p((float) com.google.android.libraries.geo.mapcore.api.model.b.b(d10, d11, d12, bgVar13.f3713b), (float) com.google.android.libraries.geo.mapcore.api.model.b.b(bgVar10.f3714c, bgVar11.f3714c, bgVar12.f3714c, bgVar13.f3714c));
        bgVarArr3[3].q(bgVarArr2[3]);
        int i10 = 0;
        for (int i11 = length2; i10 < i11; i11 = i11) {
            int i12 = i10 + 1;
            com.google.android.libraries.geo.mapcore.api.model.bg bgVar14 = this.f31447c[i10].f31444g;
            com.google.android.libraries.geo.mapcore.api.model.bg bgVar15 = bgVarArr3[0];
            double d13 = bgVar15.f3713b;
            com.google.android.libraries.geo.mapcore.api.model.bg bgVar16 = bgVarArr3[1];
            double d14 = bgVar16.f3713b;
            com.google.android.libraries.geo.mapcore.api.model.bg bgVar17 = bgVarArr3[2];
            int i13 = i10;
            double d15 = bgVar17.f3713b;
            com.google.android.libraries.geo.mapcore.api.model.bg bgVar18 = bgVarArr3[3];
            double d16 = (((fArr[i10] + fArr[i12]) * f7) * f8) / (f13 + f13);
            bgVar14.p((float) com.google.android.libraries.geo.mapcore.api.model.b.d(d16, d13, d14, d15, bgVar18.f3713b), (float) com.google.android.libraries.geo.mapcore.api.model.b.d(d16, bgVar15.f3714c, bgVar16.f3714c, bgVar17.f3714c, bgVar18.f3714c));
            float f17 = bgVar14.f3713b;
            float f18 = bgVar14.f3714c;
            float fHypot2 = (float) Math.hypot(f17, f18);
            ay ayVar2 = this.f31447c[i13];
            ayVar2.f31442e = f17 / fHypot2;
            ayVar2.f31443f = f18 / fHypot2;
            com.google.android.libraries.geo.mapcore.api.model.bg bgVar19 = ayVar2.f31444g;
            com.google.android.libraries.geo.mapcore.api.model.bg bgVar20 = bgVarArr3[0];
            double d17 = bgVar20.f3713b;
            com.google.android.libraries.geo.mapcore.api.model.bg bgVar21 = bgVarArr3[1];
            double d18 = bgVar21.f3713b;
            com.google.android.libraries.geo.mapcore.api.model.bg bgVar22 = bgVarArr3[2];
            double d19 = bgVar22.f3713b;
            com.google.android.libraries.geo.mapcore.api.model.bg bgVar23 = bgVarArr3[3];
            bgVar19.p((float) com.google.android.libraries.geo.mapcore.api.model.b.f(d16, d17, d18, d19, bgVar23.f3713b), (float) com.google.android.libraries.geo.mapcore.api.model.b.f(d16, bgVar20.f3714c, bgVar21.f3714c, bgVar22.f3714c, bgVar23.f3714c));
            i10 = i12;
        }
    }

    public final void d(com.google.android.libraries.geo.mapcore.api.model.bg bgVar) {
        int i7 = 0;
        while (true) {
            ay[] ayVarArr = this.f31447c;
            if (i7 >= ayVarArr.length) {
                return;
            }
            com.google.android.libraries.geo.mapcore.api.model.bg bgVar2 = ayVarArr[i7].f31444g;
            com.google.android.libraries.geo.mapcore.api.model.bg.j(bgVar2, bgVar, bgVar2);
            i7++;
        }
    }
}

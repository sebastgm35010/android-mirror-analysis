package com.google.android.libraries.navigation.internal.pz;

/* JADX INFO: loaded from: classes4.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.l f33172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pi.a f33173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.oj.t f33174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final com.google.android.libraries.geo.mapcore.api.model.z f33175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float[] f33176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f33177f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f33178g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pi.b f33180i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final w f33181j = new w();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f33179h = new float[6];

    public x(com.google.android.libraries.geo.mapcore.api.model.z zVar, float f7, com.google.android.libraries.navigation.internal.oj.t tVar) {
        float[] fArr = new float[2];
        this.f33176e = fArr;
        float[] fArr2 = new float[8];
        this.f33178g = fArr2;
        com.google.android.libraries.geo.mapcore.api.model.l.d(new com.google.android.libraries.geo.mapcore.api.model.z(0, 0), new com.google.android.libraries.geo.mapcore.api.model.z(0, 0), new com.google.android.libraries.geo.mapcore.api.model.z(0, 0), new com.google.android.libraries.geo.mapcore.api.model.z(0, 0));
        this.f33180i = new com.google.android.libraries.navigation.internal.pi.b();
        if (!com.google.android.libraries.navigation.internal.oj.j.m(tVar, zVar, fArr2)) {
            fArr2[0] = 0.0f;
            fArr2[1] = 0.0f;
        }
        float f8 = fArr2[0];
        fArr[0] = f8;
        float f9 = fArr2[1];
        fArr[1] = f9;
        float f10 = f8 - f7;
        float f11 = f8 + f7;
        float f12 = f9 - f7;
        float f13 = f9 + f7;
        this.f33172a = com.google.android.libraries.navigation.internal.oj.j.h(tVar, f10, f11, f12, f13, fArr2);
        this.f33173b = new com.google.android.libraries.navigation.internal.pi.a(f10, f12, f11, f13);
        this.f33175d = zVar;
        this.f33174c = tVar;
        this.f33177f = f7;
    }

    private static boolean d(float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14) {
        float f15 = f11 - f9;
        float f16 = f10 - f8;
        float f17 = (((f12 - f8) * f16) + ((f13 - f9) * f15)) / ((f16 * f16) + (f15 * f15));
        if (f17 > 0.0f && !Float.isNaN(f17)) {
            if (f17 >= 1.0f) {
                f8 = f10;
                f9 = f11;
            } else {
                f8 += f16 * f17;
                f9 += f17 * f15;
            }
        }
        float f18 = f14 + (f7 / 2.0f);
        float f19 = f12 - f8;
        float f20 = f13 - f9;
        return (f19 * f19) + (f20 * f20) <= f18 * f18;
    }

    public final boolean a(float f7, float f8, double d7, float f9, float f10) {
        this.f33180i.g(f7, f8, d7, f9 / 2.0f, f10 / 2.0f);
        return this.f33180i.e(this.f33173b);
    }

    public final boolean b(float[] fArr, boolean z6, float f7, com.google.android.libraries.navigation.internal.qt.c cVar, float f8) {
        com.google.android.libraries.geo.mapcore.api.model.z zVarA = this.f33181j.a(this.f33175d, cVar);
        if (z6) {
            com.google.android.libraries.navigation.internal.oj.t tVar = this.f33174c;
            float[] fArr2 = this.f33178g;
            fArr2[0] = zVarA.f3783a;
            fArr2[1] = zVarA.f3784b;
            float[] fArrD = tVar.D();
            float f9 = fArrD[0];
            float f10 = fArr2[0];
            float f11 = fArrD[4];
            float f12 = fArr2[1];
            float f13 = (f9 * f10) + (f11 * f12);
            fArr2[4] = f13;
            float f14 = (fArrD[1] * f10) + (fArrD[5] * f12);
            fArr2[5] = f14;
            float f15 = fArrD[11] + fArrD[15];
            fArr2[7] = f15;
            if (f15 <= 0.0f) {
                fArr2[0] = Float.NaN;
                fArr2[1] = Float.NaN;
                return false;
            }
            float f16 = 1.0f / f15;
            fArr2[0] = f13 * f16;
            fArr2[1] = f14 * f16;
        } else if (!com.google.android.libraries.navigation.internal.oj.j.p(this.f33174c, zVarA, this.f33178g)) {
            return false;
        }
        float[] fArr3 = this.f33178g;
        float f17 = fArr3[0];
        float f18 = fArr3[1];
        float f19 = 0.5f * f7;
        if (f17 < (com.google.android.libraries.navigation.internal.za.b.b(fArr[0], fArr[2], fArr[4]) - f8) - f19 || f17 > com.google.android.libraries.navigation.internal.za.b.a(fArr[0], fArr[2], fArr[4]) + f8 + f19 || f18 < (com.google.android.libraries.navigation.internal.za.b.b(fArr[1], fArr[3], fArr[5]) - f8) - f19 || f18 > com.google.android.libraries.navigation.internal.za.b.a(fArr[1], fArr[3], fArr[5]) + f8 + f19) {
            return false;
        }
        float f20 = fArr[0];
        float f21 = fArr[1];
        float f22 = fArr[2];
        float f23 = fArr[3];
        if (!d(f7, f20, f21, f22, f23, f17, f18, f8)) {
            float f24 = fArr[4];
            float f25 = fArr[5];
            if (!d(f7, f22, f23, f24, f25, f17, f18, f8) && !d(f7, f24, f25, f20, f21, f17, f18, f8)) {
                double d7 = f17;
                double d8 = f21;
                double d9 = f24;
                double d10 = f25;
                double d11 = ((double) f23) - d10;
                double d12 = d9 - ((double) f22);
                double d13 = ((double) f20) - d9;
                double d14 = (d11 * d13) + ((d8 - d10) * d12);
                double d15 = d7 - d9;
                double d16 = ((double) f18) - d10;
                double d17 = (d11 * d15) + (d12 * d16);
                double d18 = ((d10 - d8) * d15) + (d13 * d16);
                double d19 = (d14 - d17) - d18;
                if (d14 < 0.0d) {
                    d14 = -d14;
                    d17 = -d17;
                    d18 = -d18;
                    d19 = -d19;
                }
                return d17 >= 0.0d && d17 <= d14 && d18 >= 0.0d && d18 <= d14 && d19 >= 0.0d && d19 <= d14;
            }
        }
        return true;
    }

    public final boolean c(com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.geo.mapcore.api.model.z zVar2, com.google.android.libraries.geo.mapcore.api.model.z zVar3, com.google.android.libraries.navigation.internal.qt.c cVar) {
        com.google.android.libraries.geo.mapcore.api.model.z zVarA = this.f33181j.a(this.f33175d, cVar);
        int i7 = zVarA.f3783a;
        int i8 = zVarA.f3784b;
        long j7 = zVar.f3783a;
        long j8 = zVar.f3784b;
        long j9 = zVar2.f3783a;
        long j10 = zVar2.f3784b;
        long j11 = zVar3.f3783a;
        long j12 = zVar3.f3784b;
        long j13 = i7;
        long j14 = j10 - j12;
        long j15 = j11 - j9;
        long j16 = j7 - j11;
        long j17 = (j14 * j16) + ((j8 - j12) * j15);
        long j18 = j12 - j8;
        long j19 = j13 - j11;
        long j20 = ((long) i8) - j12;
        long j21 = (j14 * j19) + (j15 * j20);
        long j22 = (j18 * j19) + (j20 * j16);
        long j23 = (j17 - j21) - j22;
        if (j17 < 0) {
            j17 = -j17;
            j21 = -j21;
            j22 = -j22;
            j23 = -j23;
        }
        return j21 >= 0 && j21 <= j17 && j22 >= 0 && j22 <= j17 && j23 >= 0 && j23 <= j17;
    }
}

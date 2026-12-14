package com.google.android.libraries.navigation.internal.oj;

import android.graphics.Rect;
import com.google.android.libraries.geo.mapcore.api.model.bg;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f29946a = (float) (1.0d / Math.log(2.0d));

    public static float a(float f7, float f8, int i7, float f9) {
        return f(f7, i7, f9) * b(f8);
    }

    public static float b(float f7) {
        return (float) (0.5d / Math.tan((((double) f7) * 0.017453292519943295d) * 0.5d));
    }

    public static float c(t tVar) {
        return s(tVar, tVar.g());
    }

    public static float d(float f7, int i7, float f8, float f9, float f10) {
        return (f(f7, i7, f8) * b(f10)) / (f9 * i7);
    }

    public static float e(t tVar, com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        if (tVar.u().f30063l == 0.0f) {
            return 1.0f;
        }
        return tVar.g() / tVar.k(zVar, true);
    }

    public static float f(float f7, int i7, float f8) {
        return ((float) Math.pow(2.0d, 30.0f - f7)) * (i7 / (f8 * 256.0f));
    }

    public static float g(float f7, float f8, float f9) {
        return 30.0f - com.google.android.libraries.navigation.internal.hp.l.b((f8 / f9) * (f7 * 256.0f));
    }

    public static com.google.android.libraries.geo.mapcore.api.model.l h(t tVar, float f7, float f8, float f9, float f10, float[] fArr) {
        ar.k(fArr.length >= 8);
        com.google.android.libraries.geo.mapcore.api.model.z zVarS = tVar.s();
        int i7 = zVarS.f3783a;
        int i8 = zVarS.f3784b;
        int i9 = zVarS.f3785c;
        int iN = tVar.n() - i7;
        int iO = tVar.o() - i8;
        fArr[0] = f7;
        fArr[1] = f9;
        fArr[2] = 1.0f;
        fArr[3] = 1.0f;
        com.google.android.libraries.navigation.internal.qw.f.e(fArr, 4, tVar.C(), fArr);
        float f11 = 1.0f / fArr[7];
        float f12 = fArr[4] * f11;
        float f13 = fArr[5] * f11;
        float f14 = i9;
        double d7 = (fArr[6] * f11) / f14;
        if (d7 >= 1.0d) {
            return null;
        }
        double d8 = 1.0d / (1.0d - d7);
        double d9 = iN;
        double d10 = i7;
        double d11 = iO;
        double d12 = i8;
        com.google.android.libraries.geo.mapcore.api.model.z zVar = new com.google.android.libraries.geo.mapcore.api.model.z((int) (((((double) f12) + d9) * d8) + d10), (int) (((((double) f13) + d11) * d8) + d12));
        fArr[0] = f8;
        com.google.android.libraries.navigation.internal.qw.f.e(fArr, 4, tVar.C(), fArr);
        float f15 = 1.0f / fArr[7];
        float f16 = fArr[4] * f15;
        float f17 = fArr[5] * f15;
        double d13 = (fArr[6] * f15) / f14;
        if (d13 >= 1.0d) {
            return null;
        }
        double d14 = 1.0d / (1.0d - d13);
        com.google.android.libraries.geo.mapcore.api.model.z zVar2 = new com.google.android.libraries.geo.mapcore.api.model.z((int) (((((double) f16) + d9) * d14) + d10), (int) (((((double) f17) + d11) * d14) + d12));
        fArr[1] = f10;
        com.google.android.libraries.navigation.internal.qw.f.e(fArr, 4, tVar.C(), fArr);
        float f18 = 1.0f / fArr[7];
        float f19 = fArr[4] * f18;
        float f20 = fArr[5] * f18;
        double d15 = (fArr[6] * f18) / f14;
        if (d15 >= 1.0d) {
            return null;
        }
        double d16 = 1.0d / (1.0d - d15);
        com.google.android.libraries.geo.mapcore.api.model.z zVar3 = new com.google.android.libraries.geo.mapcore.api.model.z((int) (((((double) f19) + d9) * d16) + d10), (int) (((((double) f20) + d11) * d16) + d12));
        fArr[0] = f7;
        com.google.android.libraries.navigation.internal.qw.f.e(fArr, 4, tVar.C(), fArr);
        float f21 = 1.0f / fArr[7];
        float f22 = fArr[4] * f21;
        float f23 = fArr[5] * f21;
        double d17 = (fArr[6] * f21) / f14;
        if (d17 >= 1.0d) {
            return null;
        }
        double d18 = 1.0d / (1.0d - d17);
        return com.google.android.libraries.geo.mapcore.api.model.l.d(new com.google.android.libraries.geo.mapcore.api.model.z((int) (((((double) f22) + d9) * d18) + d10), (int) (((((double) f23) + d11) * d18) + d12)), zVar3, zVar, zVar2);
    }

    public static com.google.android.libraries.geo.mapcore.api.model.z i(float f7) {
        double d7 = ((double) f7) * 0.017453292519943295d;
        return new com.google.android.libraries.geo.mapcore.api.model.z(Math.round((float) (Math.sin(d7) * 65536.0d)), Math.round((float) (Math.cos(d7) * 65536.0d)));
    }

    public static com.google.android.libraries.geo.mapcore.api.model.z j(t tVar, float f7, float f8, float[] fArr) {
        com.google.android.libraries.geo.mapcore.api.model.z zVar = new com.google.android.libraries.geo.mapcore.api.model.z();
        if (q(tVar, f7, f8, zVar, fArr)) {
            return zVar;
        }
        return null;
    }

    public static com.google.android.libraries.navigation.internal.ol.d k(t tVar, com.google.android.libraries.navigation.internal.ol.d dVar, float f7, float f8, float f9) {
        float fQ = f8 - (tVar.q() * dVar.f30065n.a());
        float fP = f9 - (tVar.p() * dVar.f30065n.b());
        com.google.android.libraries.navigation.internal.ol.a aVar = new com.google.android.libraries.navigation.internal.ol.a(l(tVar, dVar, fQ, fP));
        aVar.f30041c = f7;
        tVar.f30016c.f(aVar);
        com.google.android.libraries.navigation.internal.ol.d dVarA = aVar.a();
        tVar.z(dVarA);
        return l(tVar, dVarA, -fQ, -fP);
    }

    public static com.google.android.libraries.navigation.internal.ol.d l(t tVar, com.google.android.libraries.navigation.internal.ol.d dVar, float f7, float f8) {
        float fS = s(tVar, a(dVar.f30062k, tVar.h(), tVar.p(), tVar.l()));
        float f9 = f7 * fS;
        float f10 = (-f8) * fS;
        com.google.android.libraries.navigation.internal.ol.d dVarU = tVar.u();
        float fCos = (float) Math.cos(((double) dVarU.f30063l) * 0.017453292519943295d);
        if (dVarU.f30066o == null) {
            double d7 = ((double) (dVarU.f30064m + 90.0f)) * 0.017453292519943295d;
            dVarU.f30066o = new com.google.android.libraries.geo.mapcore.api.model.q(new com.google.android.libraries.geo.mapcore.api.model.z(Math.round(((float) Math.sin(d7)) * 65536.0f), Math.round(((float) Math.cos(d7)) * 65536.0f)));
        }
        float f11 = f10 / fCos;
        com.google.android.libraries.geo.mapcore.api.model.z zVarB = dVarU.f30066o.b();
        com.google.android.libraries.geo.mapcore.api.model.z zVarB2 = dVarU.a().b();
        com.google.android.libraries.geo.mapcore.api.model.z.I(zVarB, f9, zVarB);
        com.google.android.libraries.geo.mapcore.api.model.z.I(zVarB2, f11, zVarB2);
        com.google.android.libraries.geo.mapcore.api.model.z zVar = dVar.f30061j;
        int i7 = zVar.f3785c;
        com.google.android.libraries.geo.mapcore.api.model.z zVarU = zVar.u(zVarB);
        com.google.android.libraries.geo.mapcore.api.model.z.F(zVarU, zVarB2, zVarU);
        zVarU.f3785c = i7;
        com.google.android.libraries.navigation.internal.ol.a aVar = new com.google.android.libraries.navigation.internal.ol.a(dVar);
        aVar.e(zVarU);
        return aVar.a();
    }

    public static boolean m(t tVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, float[] fArr) {
        return v(tVar, zVar, fArr, true);
    }

    public static boolean n(t tVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, bg bgVar, float[] fArr) {
        boolean zM = m(tVar, zVar, fArr);
        bgVar.p(fArr[0], fArr[1]);
        return zM;
    }

    public static boolean o(t tVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, float[] fArr) {
        fArr[0] = (((zVar.f3783a - tVar.n()) + 536870912) & 1073741823) - 536870912;
        fArr[1] = zVar.f3784b - tVar.o();
        float[] fArrD = tVar.D();
        float f7 = fArrD[0];
        float f8 = fArr[0];
        float f9 = fArrD[4];
        float f10 = fArr[1];
        float f11 = (f7 * f8) + (f9 * f10) + fArrD[12];
        fArr[4] = f11;
        float f12 = (fArrD[1] * f8) + (fArrD[5] * f10) + fArrD[13];
        fArr[5] = f12;
        float f13 = (fArrD[3] * f8) + (fArrD[7] * f10) + fArrD[15];
        fArr[7] = f13;
        if (f13 <= 0.0f) {
            fArr[0] = Float.NaN;
            fArr[1] = Float.NaN;
            return false;
        }
        float f14 = 1.0f / f13;
        fArr[0] = f11 * f14;
        fArr[1] = f12 * f14;
        return true;
    }

    public static boolean p(t tVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, float[] fArr) {
        return v(tVar, zVar, fArr, false);
    }

    public static boolean q(t tVar, float f7, float f8, com.google.android.libraries.geo.mapcore.api.model.z zVar, float[] fArr) {
        ar.k(true);
        fArr[0] = f7;
        fArr[1] = f8;
        fArr[2] = 1.0f;
        fArr[3] = 1.0f;
        com.google.android.libraries.navigation.internal.qw.f.e(fArr, 4, tVar.C(), fArr);
        com.google.android.libraries.geo.mapcore.api.model.z zVarS = tVar.s();
        int i7 = zVarS.f3783a;
        int i8 = zVarS.f3784b;
        int i9 = zVarS.f3785c;
        float f9 = 1.0f / fArr[7];
        float f10 = fArr[4] * f9;
        float f11 = fArr[5] * f9;
        double d7 = (fArr[6] * f9) / i9;
        if (d7 >= 1.0d || Double.isNaN(d7)) {
            return false;
        }
        double d8 = 1.0d / (1.0d - d7);
        tVar.y(zVar);
        double d9 = i7;
        double d10 = i8;
        zVar.J((int) ((((((double) f10) + ((double) zVar.f3783a)) - d9) * d8) + d9), (int) ((((((double) f11) + ((double) zVar.f3784b)) - d10) * d8) + d10));
        return true;
    }

    public static int[] r(t tVar, com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        float[] fArr = new float[8];
        if (m(tVar, zVar, fArr)) {
            return new int[]{Math.round(fArr[0]), Math.round(fArr[1])};
        }
        return null;
    }

    public static float s(t tVar, float f7) {
        return f7 / (tVar.i() * tVar.p());
    }

    public static com.google.android.libraries.navigation.internal.qo.c t(com.google.android.libraries.navigation.internal.qo.c cVar, m mVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, Rect rect, int i7, float f7, float f8, float f9) {
        com.google.android.libraries.geo.mapcore.api.model.l lVarW = w(cVar, rect.left, rect.right - 1, rect.top + i7, rect.bottom - 1);
        for (int i8 = 0; i8 < 5 && lVarW != null && !lVarW.k(zVar); i8++) {
            com.google.android.libraries.geo.mapcore.api.model.z zVarZ = com.google.android.libraries.geo.mapcore.api.model.z.z(((com.google.android.libraries.navigation.internal.nz.b) cVar.g()).f29701a);
            bg bgVarF = cVar.f(zVar);
            if (bgVarF == null) {
                float fAbs = Math.abs(u(lVarW.i(), lVarW.h(), zVarZ, zVar));
                float f10 = ((com.google.android.libraries.navigation.internal.nz.b) cVar.g()).f29705e;
                float fLog = ((float) Math.log(fAbs)) * f29946a;
                com.google.android.libraries.navigation.internal.nz.a aVar = new com.google.android.libraries.navigation.internal.nz.a(cVar.g());
                aVar.i(f10 - fLog);
                return cVar.h(aVar.j());
            }
            float f11 = bgVarF.f3713b;
            float fU = f11 < rect.left ? u(lVarW.h(), lVarW.e(), zVarZ, zVar) : f11 >= ((float) rect.right) ? u(lVarW.i(), lVarW.f(), zVarZ, zVar) : 1.0f;
            float f12 = bgVarF.f3714c;
            if (f12 < rect.top + i7) {
                fU = Math.max(fU, u(lVarW.f(), lVarW.e(), zVarZ, zVar));
            } else if (f12 >= rect.bottom) {
                fU = Math.max(fU, u(lVarW.i(), lVarW.h(), zVarZ, zVar));
            }
            float fLog2 = ((com.google.android.libraries.navigation.internal.nz.b) cVar.g()).f29705e - (((float) Math.log(fU)) * f29946a);
            if (Math.abs(fLog2 - ((com.google.android.libraries.navigation.internal.nz.b) cVar.g()).f29705e) < 1.0E-6d && ((com.google.android.libraries.navigation.internal.nz.b) cVar.g()).f29703c <= mVar.a(fLog2)) {
                break;
            }
            com.google.android.libraries.navigation.internal.nz.a aVar2 = new com.google.android.libraries.navigation.internal.nz.a(cVar.g());
            aVar2.i(fLog2);
            aVar2.h(Math.min(mVar.a(fLog2), ((com.google.android.libraries.navigation.internal.nz.b) cVar.g()).f29703c));
            cVar = cVar.h(aVar2.j());
            int i9 = rect.left;
            lVarW = w(cVar, i9, (i9 + rect.right) - 1, rect.top + i7, rect.bottom - 1);
        }
        float f13 = ((com.google.android.libraries.navigation.internal.nz.b) cVar.g()).f29705e;
        if (Math.floor(f13) == Math.floor(f8) || Math.abs(f13 - f8) >= f9 || f13 == f7) {
            return cVar;
        }
        com.google.android.libraries.navigation.internal.nz.a aVar3 = new com.google.android.libraries.navigation.internal.nz.a(cVar.g());
        aVar3.i(f8);
        return cVar.h(aVar3.j());
    }

    private static float u(com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.geo.mapcore.api.model.z zVar2, com.google.android.libraries.geo.mapcore.api.model.z zVar3, com.google.android.libraries.geo.mapcore.api.model.z zVar4) {
        int i7 = zVar.f3784b;
        int i8 = i7 - zVar2.f3784b;
        int i9 = zVar2.f3783a;
        int i10 = zVar.f3783a;
        int i11 = zVar3.f3783a;
        int i12 = zVar3.f3784b;
        long j7 = i10 - i11;
        long j8 = i8;
        long j9 = i9 - i10;
        return 1.0f / ((float) (((j7 * j8) + (((long) (i7 - i12)) * j9)) / ((((long) (zVar4.f3783a - i11)) * j8) + (((long) (zVar4.f3784b - i12)) * j9))));
    }

    private static boolean v(t tVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, float[] fArr, boolean z6) {
        ar.k(true);
        fArr[0] = z6 ? (((zVar.f3783a - tVar.n()) + 536870912) & 1073741823) - 536870912 : zVar.f3783a - tVar.n();
        fArr[1] = zVar.f3784b - tVar.o();
        fArr[2] = zVar.f3785c;
        float[] fArrD = tVar.D();
        float f7 = fArrD[0];
        float f8 = fArr[0];
        float f9 = fArrD[4];
        float f10 = fArr[1];
        float f11 = fArrD[8];
        float f12 = fArr[2];
        float f13 = (f7 * f8) + (f9 * f10) + (f11 * f12) + fArrD[12];
        fArr[4] = f13;
        float f14 = (fArrD[1] * f8) + (fArrD[5] * f10) + (fArrD[9] * f12) + fArrD[13];
        fArr[5] = f14;
        float f15 = (fArrD[3] * f8) + (fArrD[7] * f10) + (fArrD[11] * f12) + fArrD[15];
        fArr[7] = f15;
        if (f15 <= 0.0f) {
            fArr[0] = Float.NaN;
            fArr[1] = Float.NaN;
            return false;
        }
        float f16 = 1.0f / f15;
        fArr[0] = f13 * f16;
        fArr[1] = f14 * f16;
        return true;
    }

    private static com.google.android.libraries.geo.mapcore.api.model.l w(com.google.android.libraries.navigation.internal.qo.c cVar, float f7, float f8, float f9, float f10) {
        com.google.android.libraries.geo.mapcore.api.model.q qVarE = cVar.e(f7, f9);
        com.google.android.libraries.geo.mapcore.api.model.q qVarE2 = cVar.e(f8, f9);
        com.google.android.libraries.geo.mapcore.api.model.q qVarE3 = cVar.e(f8, f10);
        com.google.android.libraries.geo.mapcore.api.model.q qVarE4 = cVar.e(f7, f10);
        if (qVarE == null || qVarE2 == null || qVarE3 == null || qVarE4 == null) {
            return null;
        }
        return com.google.android.libraries.geo.mapcore.api.model.l.d(qVarE4.a(), qVarE3.a(), qVarE.a(), qVarE2.a());
    }
}

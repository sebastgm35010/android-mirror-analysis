package com.google.android.libraries.geo.mapcore.renderer;

import com.mapbox.search.result.SearchAddress;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class w {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ThreadLocal f5170f = new t();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicReference f5171g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final Runnable f5172h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5173i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final u f5174j;

    public w(com.google.android.libraries.navigation.internal.ol.d dVar, int i7, int i8, float f7, Runnable runnable) {
        this.f5173i = false;
        this.f5174j = new u();
        com.google.android.libraries.navigation.internal.ya.ar.g(i7 > 0 && i8 > 0, "target=%sx%s", i7, i8);
        com.google.android.libraries.navigation.internal.ya.ar.f(f7 > 0.0f, "screenDensity=%s", Float.valueOf(f7));
        com.google.android.libraries.navigation.internal.ya.ar.f(true, "nearClip=%s", Float.valueOf(0.1f));
        com.google.android.libraries.navigation.internal.ya.ar.f(true, "farClip=%s", Float.valueOf(20.0f));
        com.google.android.libraries.navigation.internal.ya.ar.f(true, "filedOfViewDegrees=%s", Float.valueOf(30.0f));
        this.f5171g = new AtomicReference(w(dVar, i7, i8, f7, 0.1f, 20.0f, 30.0f));
        this.f5172h = runnable;
    }

    public static boolean B(float f7, float f8, int i7, int i8, int i9, int i10, int i11, float[] fArr, com.google.android.libraries.geo.mapcore.api.model.z zVar, float[] fArr2) {
        com.google.android.libraries.navigation.internal.ya.ar.k(true);
        fArr2[0] = f7;
        fArr2[1] = f8;
        fArr2[2] = 1.0f;
        fArr2[3] = 1.0f;
        com.google.android.libraries.navigation.internal.qw.f.e(fArr2, 4, fArr, fArr2);
        float f9 = 1.0f / fArr2[7];
        float f10 = fArr2[4] * f9;
        float f11 = fArr2[5] * f9;
        double d7 = (fArr2[6] * f9) / i11;
        if (d7 >= 1.0d) {
            return false;
        }
        double d8 = 1.0d / (1.0d - d7);
        double d9 = i9;
        double d10 = i10;
        zVar.J((int) ((((((double) f10) + ((double) i7)) - d9) * d8) + d9), (int) ((((((double) f11) + ((double) i8)) - d10) * d8) + d10));
        return true;
    }

    public static void F(com.google.android.libraries.navigation.internal.ol.d dVar, int i7, int i8, int i9, int i10, int i11, int i12, int i13, float f7, float f8, float f9, float[] fArr, com.google.android.libraries.geo.mapcore.api.model.bk bkVar, float[] fArr2) {
        com.google.android.libraries.navigation.internal.ya.ar.k(true);
        float f10 = dVar.f30063l;
        float f11 = i13;
        float fCeil = (float) Math.ceil((((double) i13) * 0.5d) - ((double) ((f11 * f8) * ((float) Math.tan((Math.min(Math.min((0.5f * f7) + f10, 82.5f), f9) - f10) * 0.017453292f)))));
        boolean zB = B(0.0f, f11, i7, i8, i9, i10, i11, fArr, bkVar.b(0), fArr2);
        float f12 = i12;
        boolean zB2 = B(f12, f11, i7, i8, i9, i10, i11, fArr, bkVar.b(1), fArr2);
        boolean zB3 = B(f12, fCeil, i7, i8, i9, i10, i11, fArr, bkVar.b(2), fArr2);
        boolean zB4 = B(0.0f, fCeil, i7, i8, i9, i10, i11, fArr, bkVar.b(3), fArr2);
        if (zB && zB2 && zB3 && zB4) {
            bkVar.f();
            return;
        }
        bkVar.b(0).J(0, 0);
        bkVar.b(1).J(0, 0);
        bkVar.b(2).J(0, 0);
        bkVar.b(3).J(0, 0);
        bkVar.f();
    }

    protected static x w(com.google.android.libraries.navigation.internal.ol.d dVar, int i7, int i8, float f7, float f8, float f9, float f10) {
        com.google.android.libraries.navigation.internal.ol.e eVar = dVar.f30065n;
        float f11 = eVar.f30069b;
        double d7 = f10;
        double dTan = 0.5d / Math.tan((d7 * 0.017453292519943295d) * 0.5d);
        float fHypot = (float) Math.hypot(i7, i8);
        float fTan = (float) Math.tan(0.5235987755982988d);
        float fTan2 = (float) Math.tan((d7 / 2.0d) * 0.017453292519943295d);
        float f12 = fHypot / ((fTan2 + fTan2) - (2.0f / fTan));
        double dHypot = Math.hypot(f12, (-f12) / fTan);
        float f13 = 256.0f * f7;
        float fMax = Math.max(2.0f, com.google.android.libraries.navigation.internal.hp.l.b(((float) Math.ceil(((float) (dHypot + dHypot)) / f13)) + 1.0f));
        float f14 = dVar.f30064m;
        double d8 = ((double) dVar.f30063l) * 0.017453292519943295d;
        double dSin = Math.sin(d8);
        double d9 = (90.0d - ((double) f14)) * 0.017453292519943295d;
        double dCos = dSin * Math.cos(d9);
        double dSin2 = dSin * Math.sin(d9);
        double d10 = -Math.cos(d8);
        double dTan2 = 1.0d / Math.tan((d7 * 0.5d) * 0.017453292519943295d);
        double dAtan2 = Math.atan2(eVar.f30070c, dTan2);
        float f15 = (float) dTan;
        double dSin3 = Math.sin(dAtan2) / Math.sin((3.141592653589793d - (1.5707963267948966d - d8)) - dAtan2);
        float f16 = i8;
        double dPow = Math.pow(2.0d, 30.0f - dVar.f30062k) * ((double) (f16 / f13));
        double d11 = 0.5d * dPow * dTan2;
        com.google.android.libraries.geo.mapcore.api.model.z zVar = dVar.f30061j;
        double d12 = zVar.f3783a;
        double d13 = f14 * 0.017453292f;
        float fSin = (float) Math.sin(d13);
        double d14 = zVar.f3784b;
        float fCos = (float) Math.cos(d13);
        int i9 = zVar.f3785c;
        float f17 = (float) (dPow * ((double) f15));
        float f18 = f17 > 2.1474835E9f ? 2.1474835E9f : f17;
        double d15 = -f18;
        int iRound = (int) Math.round(d15 * dCos);
        int iRound2 = (int) Math.round(d15 * dSin2);
        int iRound3 = ((int) Math.round(d15 * d10)) + i9;
        float f19 = iRound3;
        float f20 = 1.0f / f19;
        com.google.android.libraries.navigation.internal.ya.ar.k(f20 >= 0.0f);
        float[] fArr = new float[16];
        com.google.android.libraries.navigation.internal.qw.f.f(fArr);
        float f21 = i7;
        float f22 = f18;
        float f23 = f16 * 0.5f;
        float f24 = 0.5f * f21;
        fArr[0] = f24;
        fArr[5] = -f23;
        fArr[10] = 1.0f;
        fArr[15] = 1.0f;
        fArr[12] = f24;
        fArr[13] = f23;
        float[] fArr2 = new float[16];
        float f25 = i8 == 0 ? 1.0f : f21 / f16;
        double d16 = dSin3 * d11;
        double d17 = d12 + (d16 * ((double) fSin));
        int i10 = (int) (d14 + (((double) fCos) * d16));
        int i11 = iRound2 + i10;
        int i12 = (int) d17;
        int i13 = iRound + i12;
        float fTan3 = ((float) Math.tan(Math.toRadians(d7) / 2.0d)) * f8;
        float f26 = f8 + f8;
        float f27 = fTan3 * f25 * (1.0f - f11);
        float f28 = -fTan3;
        float f29 = f25 * f28 * (f11 + 1.0f);
        float f30 = f27 - f29;
        fArr2[0] = f26 / f30;
        fArr2[1] = 0.0f;
        fArr2[2] = 0.0f;
        fArr2[3] = 0.0f;
        fArr2[4] = 0.0f;
        float f31 = fTan3 - f28;
        fArr2[5] = f26 / f31;
        fArr2[6] = 0.0f;
        fArr2[7] = 0.0f;
        fArr2[8] = (f27 + f29) / f30;
        fArr2[9] = (fTan3 + f28) / f31;
        float f32 = f9 - f8;
        fArr2[10] = (-(f9 + f8)) / f32;
        fArr2[11] = -1.0f;
        fArr2[12] = 0.0f;
        fArr2[13] = 0.0f;
        fArr2[14] = (-((f9 + f9) * f8)) / f32;
        fArr2[15] = 0.0f;
        com.google.android.libraries.geo.mapcore.api.model.q qVarA = dVar.a();
        float f33 = qVarA.f3762a;
        float f34 = qVarA.f3763b;
        float f35 = qVarA.f3764c;
        float f36 = -((i13 - i12) * f20);
        float f37 = -((i11 - i10) * f20);
        float f38 = -((iRound3 - i9) * f20);
        float fA = 1.0f / com.google.android.libraries.navigation.internal.qw.f.a(f36, f37, f38);
        float f39 = f36 * fA;
        float f40 = f37 * fA;
        float f41 = f40 * f33;
        float f42 = fA * f38;
        float f43 = f39 * f35;
        float f44 = (f35 * f40) - (f34 * f42);
        float f45 = (f33 * f42) - f43;
        float f46 = (f39 * f34) - f41;
        float fA2 = 1.0f / com.google.android.libraries.navigation.internal.qw.f.a(f44, f45, f46);
        float f47 = f44 * fA2;
        float f48 = f45 * fA2;
        float f49 = f46 * fA2;
        float f50 = (f49 * f39) - (f47 * f42);
        float[] fArr3 = {f47, (f48 * f42) - (f49 * f40), -f39, 0.0f, f48, f50, -f40, 0.0f, f49, (f47 * f40) - (f48 * f39), -f42, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        com.google.android.libraries.navigation.internal.qw.f.g(fArr3, f36, f37, f38);
        float[] fArr4 = new float[16];
        com.google.android.libraries.navigation.internal.qw.f.c(fArr4, fArr2, fArr3);
        float[] fArr5 = new float[16];
        float[] fArr6 = new float[16];
        com.google.android.libraries.navigation.internal.qw.f.c(fArr5, fArr, fArr2);
        com.google.android.libraries.navigation.internal.qw.f.c(fArr6, fArr5, fArr3);
        for (int i14 = 12; i14 < 16; i14++) {
            fArr6[i14] = fArr6[i14] * f19;
        }
        float[] fArr7 = new float[16];
        com.google.android.libraries.navigation.internal.qw.f.b(fArr7, fArr6);
        com.google.android.libraries.geo.mapcore.api.model.bk bkVar = new com.google.android.libraries.geo.mapcore.api.model.bk(new com.google.android.libraries.geo.mapcore.api.model.z[]{new com.google.android.libraries.geo.mapcore.api.model.z(), new com.google.android.libraries.geo.mapcore.api.model.z(), new com.google.android.libraries.geo.mapcore.api.model.z(), new com.google.android.libraries.geo.mapcore.api.model.z()});
        F(dVar, i12, i10, i13, i11, iRound3, i7, i8, f10, f15, 90.0f, fArr7, bkVar, new float[8]);
        return new x(dVar, i7, i8, f7, f8, f9, f10, i12, i10, i9, i13, i11, iRound3, dCos, dSin2, d10, f22, f15, fMax, f20, bkVar, fArr3, fArr4, fArr6, fArr7);
    }

    public final void A(int i7, int i8) {
        if (i7 <= 0 || i8 <= 0) {
            return;
        }
        x();
        x xVar = (x) this.f5171g.get();
        if (xVar.f5176b == i7 && xVar.f5177c == i8) {
            return;
        }
        this.f5171g.set(w(xVar.f5175a, i7, i8, xVar.f5178d, xVar.f5179e, xVar.f5180f, xVar.f5181g));
        Runnable runnable = this.f5172h;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final float[] C() {
        x();
        return ((x) this.f5171g.get()).f5199y;
    }

    public final float[] D() {
        x();
        return ((x) this.f5171g.get()).f5198x;
    }

    public final float[] E() {
        return ((x) this.f5171g.get()).f5197w;
    }

    public void b(int i7, int i8) {
        throw null;
    }

    public final boolean equals(Object obj) {
        x();
        if (this == obj) {
            return true;
        }
        if (obj instanceof w) {
            return ((x) this.f5171g.get()).equals(((w) obj).f5171g.get());
        }
        return false;
    }

    public final float g() {
        return ((x) this.f5171g.get()).f5191q;
    }

    public final float h() {
        return ((x) this.f5171g.get()).f5181g;
    }

    public final int hashCode() {
        return ((x) this.f5171g.get()).hashCode();
    }

    public final float i() {
        return ((x) this.f5171g.get()).f5192r;
    }

    public final float j() {
        return ((x) this.f5171g.get()).f5194t;
    }

    public final float k(com.google.android.libraries.geo.mapcore.api.model.z zVar, boolean z6) {
        double d7;
        x();
        synchronized (this.f5174j) {
            try {
                x xVar = (x) this.f5171g.get();
                com.google.android.libraries.geo.mapcore.api.model.z zVar2 = this.f5174j.f5167a;
                zVar2.f3783a = zVar.f3783a - xVar.f5182h;
                zVar2.f3784b = zVar.f3784b - xVar.f5183i;
                zVar2.f3785c = zVar.f3785c - xVar.f5184j;
                if (z6) {
                    zVar2.O(zVar2);
                }
                int i7 = xVar.f5182h - xVar.f5185k;
                int i8 = xVar.f5183i - xVar.f5186l;
                int i9 = xVar.f5184j - xVar.f5187m;
                int i10 = zVar2.f3783a + i7;
                zVar2.f3783a = i10;
                int i11 = zVar2.f3784b + i8;
                zVar2.f3784b = i11;
                int i12 = zVar2.f3785c + i9;
                zVar2.f3785c = i12;
                d7 = (((double) i10) * xVar.f5188n) + (((double) i11) * xVar.f5189o) + (((double) i12) * xVar.f5190p);
            } catch (Throwable th) {
                throw th;
            }
        }
        return (float) d7;
    }

    public final float l() {
        return ((x) this.f5171g.get()).f5178d;
    }

    public final float m() {
        return ((x) this.f5171g.get()).f5175a.f30062k;
    }

    public final int n() {
        return ((x) this.f5171g.get()).f5182h;
    }

    public final int o() {
        return ((x) this.f5171g.get()).f5183i;
    }

    public final int p() {
        return ((x) this.f5171g.get()).f5177c;
    }

    public final int q() {
        return ((x) this.f5171g.get()).f5176b;
    }

    public final com.google.android.libraries.geo.mapcore.api.model.z r() {
        x xVar = (x) this.f5171g.get();
        return new com.google.android.libraries.geo.mapcore.api.model.z(xVar.f5182h, xVar.f5183i, xVar.f5184j);
    }

    public final com.google.android.libraries.geo.mapcore.api.model.z s() {
        x();
        x xVar = (x) this.f5171g.get();
        return new com.google.android.libraries.geo.mapcore.api.model.z(xVar.f5185k, xVar.f5186l, xVar.f5187m);
    }

    public final com.google.android.libraries.geo.mapcore.api.model.bk t() {
        x();
        return ((x) this.f5171g.get()).f5195u;
    }

    public final String toString() {
        x xVar = (x) this.f5171g.get();
        String string = new com.google.android.libraries.geo.mapcore.api.model.z(xVar.f5182h, xVar.f5183i, xVar.f5184j).toString();
        float f7 = xVar.f5191q;
        com.google.android.libraries.navigation.internal.ol.d dVar = xVar.f5175a;
        return "[" + string + SearchAddress.SEPARATOR + f7 + SearchAddress.SEPARATOR + dVar.f30064m + SearchAddress.SEPARATOR + dVar.f30063l + SearchAddress.SEPARATOR + xVar.f5181g + "]";
    }

    public final com.google.android.libraries.navigation.internal.ol.d u() {
        return ((x) this.f5171g.get()).f5175a;
    }

    public final x v() {
        return (x) this.f5171g.get();
    }

    protected final void x() {
        if (this.f5173i && !dx.c()) {
            new IllegalStateException("Camera method called from wrong thread.");
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1268)).p("Camera method called from wrong thread.");
        }
    }

    public final void y(com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        x xVar = (x) this.f5171g.get();
        zVar.K(xVar.f5182h, xVar.f5183i, xVar.f5184j);
    }

    public final void z(com.google.android.libraries.navigation.internal.ol.d dVar) {
        if (dVar == null) {
            return;
        }
        x();
        x xVar = (x) this.f5171g.get();
        if (xVar.f5175a.equals(dVar)) {
            return;
        }
        this.f5171g.set(w(dVar, xVar.f5176b, xVar.f5177c, xVar.f5178d, xVar.f5179e, xVar.f5180f, xVar.f5181g));
        Runnable runnable = this.f5172h;
        if (runnable != null) {
            runnable.run();
        }
    }

    public w(w wVar) {
        this.f5173i = false;
        this.f5174j = new u();
        this.f5171g = new AtomicReference((x) wVar.f5171g.get());
        this.f5172h = null;
    }
}

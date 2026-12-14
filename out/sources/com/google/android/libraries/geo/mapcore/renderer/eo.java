package com.google.android.libraries.geo.mapcore.renderer;

/* JADX INFO: loaded from: classes4.dex */
public final class eo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f4993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4998f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4999g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f5000h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final em f5001i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f5002j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f5003k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f5004l;

    public eo(em emVar, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, float f7) {
        this.f4993a = i7;
        this.f4994b = i11;
        this.f4995c = i12;
        this.f4998f = i9;
        this.f4999g = i10;
        this.f4996d = i13;
        this.f4997e = i14;
        this.f5002j = i15;
        this.f5003k = i16;
        this.f5000h = f7;
        this.f5001i = emVar;
        this.f5004l = i8;
    }

    public final float a() {
        return this.f4997e * this.f5000h;
    }

    public final float b() {
        return this.f4996d * this.f5000h;
    }

    public final void c() {
        em emVar = this.f5001i;
        synchronized (emVar.f4983a) {
            try {
                ei eiVar = (ei) emVar.f4985c.h(this.f4993a);
                com.google.android.libraries.navigation.internal.ya.ar.q(eiVar);
                com.google.android.libraries.navigation.internal.ya.ar.k(eiVar.f4972a == this);
                com.google.android.libraries.navigation.internal.ya.ar.k(eiVar.f4973b >= 0);
                int i7 = eiVar.f4973b - 1;
                eiVar.f4973b = i7;
                if (i7 == 0) {
                    emVar.f4985c.b(eiVar.f4972a.f4993a);
                    en enVar = emVar.f4984b;
                    int i8 = eiVar.f4972a.f5004l;
                    if (i8 >= 0) {
                        c cVar = enVar.f4988a;
                        com.google.android.libraries.navigation.internal.ya.ar.k(true);
                        com.google.android.libraries.navigation.internal.ya.ar.k(i8 < cVar.c());
                        com.google.android.libraries.navigation.internal.ya.ar.k(true);
                        com.google.android.libraries.navigation.internal.ya.ar.k(i8 < cVar.c());
                        int iE = cVar.e(i8);
                        int iF = cVar.f(i8);
                        int iD = cVar.d(i8);
                        int iB = cVar.b(i8);
                        int i9 = cVar.f4711j[iF];
                        boolean z6 = i9 >= 0;
                        com.google.android.libraries.navigation.internal.ya.ar.k(z6);
                        com.google.android.libraries.navigation.internal.ya.ar.k(i9 < cVar.j());
                        int i10 = (iF * cVar.f4702a) + iE;
                        cVar.f4705d.clear(i10, i10 + iD);
                        cVar.n(i8);
                        int i11 = cVar.i(i9);
                        int i12 = i11 - iD;
                        cVar.x(i9, i12);
                        cVar.z(i9, cVar.f4702a);
                        if (i11 == cVar.f4702a) {
                            com.google.android.libraries.navigation.internal.ya.ar.k(z6);
                            com.google.android.libraries.navigation.internal.ya.ar.k(i9 < cVar.j());
                            com.google.android.libraries.navigation.internal.ya.ar.k(cVar.h(i9) != -1 || cVar.f4710i == i9);
                            int iH = cVar.h(i9);
                            int iG = cVar.g(i9);
                            if (i9 == cVar.f4710i) {
                                cVar.f4710i = iG;
                            }
                            if (iH != -1) {
                                cVar.v(iH, iG);
                            }
                            if (iG != -1) {
                                cVar.w(iG, iH);
                            }
                            cVar.w(i9, -1);
                            cVar.v(i9, -1);
                            if (i12 == 0) {
                                cVar.m(i9, iB);
                            } else {
                                cVar.l(i9, iB);
                            }
                        } else if (i12 == 0) {
                            cVar.p(i9, iB);
                            cVar.m(i9, iB);
                        }
                        cVar.f4714m--;
                    }
                    synchronized (emVar.f4986d) {
                        ek ekVar = emVar.f4986d;
                        en enVar2 = emVar.f4984b;
                        boolean z7 = enVar2.b() == 0;
                        int iF2 = enVar2.f();
                        ekVar.f4978b = z7;
                        ekVar.f4979c = iF2;
                        ekVar.a(this);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

package com.google.android.libraries.navigation.internal.pz;

import com.google.android.libraries.geo.mapcore.api.model.be;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class o implements q {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final com.google.android.libraries.geo.mapcore.api.model.z f33144j = new com.google.android.libraries.geo.mapcore.api.model.z();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final com.google.android.libraries.geo.mapcore.api.model.z f33145k = new com.google.android.libraries.geo.mapcore.api.model.z();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final com.google.android.libraries.geo.mapcore.api.model.z f33146l = new com.google.android.libraries.geo.mapcore.api.model.z();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float[] f33147m = new float[6];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ps.g[] f33148a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f33150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f33151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f33152e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f33154g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f33155h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f33156i = 1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.qt.c f33149b = new com.google.android.libraries.navigation.internal.qt.c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.qt.c f33153f = new com.google.android.libraries.navigation.internal.qt.c();

    public o(List list) {
        this.f33148a = (com.google.android.libraries.navigation.internal.ps.g[]) list.toArray(new com.google.android.libraries.navigation.internal.ps.g[0]);
    }

    @Override // com.google.android.libraries.navigation.internal.pz.q
    public final boolean a(x xVar, float f7) {
        synchronized (this) {
            this.f33149b.d(this.f33153f);
            this.f33151d = this.f33155h;
            this.f33152e = this.f33156i;
            this.f33150c = this.f33154g;
        }
        for (com.google.android.libraries.navigation.internal.ps.g gVar : this.f33148a) {
            if (d(gVar, xVar)) {
                return true;
            }
        }
        return false;
    }

    public final synchronized void b(com.google.android.libraries.navigation.internal.qt.c cVar, float f7, float f8) {
        this.f33153f.d(cVar);
        this.f33155h = f7;
        this.f33156i = f8;
        this.f33154g = false;
    }

    public final synchronized void c(com.google.android.libraries.navigation.internal.qt.c cVar, float f7) {
        this.f33153f.d(cVar);
        this.f33155h = f7;
        this.f33156i = f7;
        this.f33154g = true;
    }

    public final boolean d(com.google.android.libraries.navigation.internal.ps.g gVar, x xVar) {
        boolean zB;
        int i7 = 0;
        while (true) {
            be beVar = gVar.f32680g;
            if (i7 >= beVar.d()) {
                return false;
            }
            if (beVar.f3702b.length > 0) {
                com.google.android.libraries.geo.mapcore.api.model.z zVar = f33144j;
                com.google.android.libraries.geo.mapcore.api.model.z zVar2 = f33145k;
                com.google.android.libraries.geo.mapcore.api.model.z zVar3 = f33146l;
                beVar.f(i7, zVar, zVar2, zVar3);
                com.google.android.libraries.navigation.internal.qt.c cVar = this.f33149b;
                float f7 = this.f33151d;
                if (com.google.android.libraries.navigation.internal.oj.j.p(xVar.f33174c, zVar, xVar.f33178g)) {
                    float[] fArr = xVar.f33179h;
                    float[] fArr2 = xVar.f33178g;
                    fArr[0] = fArr2[0];
                    fArr[1] = fArr2[1];
                    if (com.google.android.libraries.navigation.internal.oj.j.p(xVar.f33174c, zVar2, fArr2)) {
                        float[] fArr3 = xVar.f33179h;
                        float[] fArr4 = xVar.f33178g;
                        fArr3[2] = fArr4[0];
                        fArr3[3] = fArr4[1];
                        if (com.google.android.libraries.navigation.internal.oj.j.p(xVar.f33174c, zVar3, fArr4)) {
                            float[] fArr5 = xVar.f33179h;
                            float[] fArr6 = xVar.f33178g;
                            fArr5[4] = fArr6[0];
                            fArr5[5] = fArr6[1];
                            zB = xVar.b(fArr5, false, 1.0f / f7, cVar, xVar.f33177f / f7);
                        } else {
                            zB = xVar.c(zVar, zVar2, zVar3, cVar);
                        }
                    } else {
                        zB = xVar.c(zVar, zVar2, zVar3, cVar);
                    }
                } else {
                    zB = xVar.c(zVar, zVar2, zVar3, cVar);
                }
                if (zB) {
                    return true;
                }
            } else {
                float[] fArr7 = f33147m;
                int iC = beVar.c(i7, 0);
                int iC2 = beVar.c(i7, 1);
                int iC3 = beVar.c(i7, 2);
                float[] fArr8 = beVar.f3703c;
                if (fArr8.length > 0) {
                    fArr7[0] = fArr8[iC];
                    fArr7[1] = fArr8[iC + 1];
                    fArr7[2] = fArr8[iC2];
                    fArr7[3] = fArr8[iC2 + 1];
                    fArr7[4] = fArr8[iC3];
                    fArr7[5] = fArr8[iC3 + 1];
                }
                com.google.android.libraries.navigation.internal.qt.c cVar2 = this.f33149b;
                float f8 = this.f33151d;
                float f9 = this.f33152e;
                if (this.f33150c) {
                    float fPow = 2.0f / ((float) Math.pow(2.0d, 22.0f - xVar.f33174c.u().f30062k));
                    f8 *= fPow;
                    f9 *= fPow;
                }
                float[] fArr9 = xVar.f33179h;
                fArr9[0] = fArr7[0] * f8;
                fArr9[1] = fArr7[1] * f9;
                fArr9[2] = fArr7[2] * f8;
                fArr9[3] = fArr7[3] * f9;
                fArr9[4] = fArr7[4] * f8;
                fArr9[5] = fArr7[5] * f9;
                if (xVar.b(fArr9, true, 1.0f, cVar2, xVar.f33177f)) {
                    return true;
                }
            }
            i7++;
        }
    }
}

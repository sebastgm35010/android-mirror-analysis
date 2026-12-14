package com.google.android.libraries.navigation.internal.dx;

import com.google.android.libraries.geo.mapcore.api.model.aa;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class v implements t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f23307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f23308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f23309e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.di.j f23313i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.google.android.libraries.geo.mapcore.api.model.b f23317m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public com.google.android.libraries.geo.mapcore.api.model.b f23318n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.google.android.libraries.geo.mapcore.api.model.b f23319o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.google.android.libraries.geo.mapcore.api.model.b f23320p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f23321q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f23305a = new u();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f23306b = new u();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f23310f = -1000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f23311g = -1000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f23312h = -4611686018427387904L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f23314j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.b f23315k = new com.google.android.libraries.geo.mapcore.api.model.b(0.0d);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f23322r = -1000;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public double f23323s = 0.0d;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public double f23324t = 0.0d;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public double f23325u = 0.0d;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f23326v = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.b f23316l = null;

    public v(boolean z6) {
    }

    public static double a(com.google.android.libraries.navigation.internal.di.j jVar, double d7, z zVar) {
        z zVar2 = new z();
        double radians = Math.toRadians(90.0d - (jVar.b(d7, zVar2, 100.0d) + 90.0d));
        z zVarU = zVar2.u(new z((int) Math.round(Math.cos(radians) * 100.0d), (int) Math.round(Math.sin(radians) * 100.0d)));
        return z.m(zVar2, zVarU, zVar) * zVar2.h(zVarU);
    }

    public static double b(com.google.android.libraries.navigation.internal.di.j jVar, z zVar, com.google.android.libraries.geo.mapcore.api.model.b bVar, com.google.android.libraries.geo.mapcore.api.model.b bVar2, double d7) {
        double dB = jVar.b(bVar.e(d7), zVar, 100.0d);
        if (bVar2 != null) {
            double dE = bVar2.e(d7);
            double radians = Math.toRadians(90.0d - (dB + 90.0d));
            zVar.Q(new z((int) Math.round(Math.cos(radians) * dE), (int) Math.round(dE * Math.sin(radians))));
        }
        return dB;
    }

    public static void d(com.google.android.libraries.geo.mapcore.api.model.b bVar) {
        if (bVar != null) {
            bVar.i(bVar.e(0.0d), 0.0d, bVar.e(0.0d), 0.0d);
        }
    }

    public final double c(long j7) {
        long j8 = this.f23310f;
        long j9 = this.f23311g;
        return j8 >= j9 ? Math.max(0.0d, Math.min(1.0d, (j7 - j9) / 1000.0d)) : 1.0d - Math.max(0.0d, Math.min(1.0d, (j7 - j8) / 1000.0d));
    }

    public final void e(long j7, double d7, double d8, double d9, u uVar) {
        float fD;
        float fD2;
        z zVar;
        boolean z6 = d8 >= -0.05d;
        Double dValueOf = Double.valueOf(d8);
        ar.b(z6, dValueOf);
        ar.b(d8 <= 1.05d, dValueOf);
        com.google.android.libraries.navigation.internal.di.j jVar = this.f23313i;
        com.google.android.libraries.geo.mapcore.api.model.b bVar = this.f23318n;
        ar.q(bVar);
        com.google.android.libraries.geo.mapcore.api.model.b bVar2 = this.f23319o;
        ar.q(bVar2);
        double dMin = Math.min(d7, 3.0d);
        if (jVar == null) {
            uVar.f23302d = (float) bVar.c(dMin);
            uVar.f23303e = (float) bVar2.c(dMin);
            com.google.android.libraries.geo.mapcore.api.model.b bVar3 = this.f23320p;
            zVar = null;
            if (bVar3 != null) {
                fD2 = (float) bVar3.c(dMin);
                fD = com.google.android.libraries.navigation.internal.hp.l.d((float) this.f23320p.e(dMin));
            } else {
                fD2 = 0.0f;
                fD = 0.0f;
            }
        } else {
            z zVar2 = new z();
            float fB = (float) b(jVar, zVar2, this.f23315k, this.f23316l, dMin);
            com.google.android.libraries.geo.mapcore.api.model.b bVar4 = this.f23315k;
            float fD3 = com.google.android.libraries.navigation.internal.hp.l.d(fB);
            double dAbs = Math.abs(bVar4.c(dMin));
            double radians = Math.toRadians(fD3);
            uVar.f23302d = (float) (dAbs * Math.sin(radians));
            uVar.f23303e = (float) (dAbs * Math.cos(radians));
            fD = fD3;
            fD2 = aa.d(fD3, (float) jVar.b(bVar4.e(1.0d + dMin), null, 100.0d));
            zVar = zVar2;
        }
        z zVar3 = new z((int) Math.round(bVar.e(dMin)), (int) Math.round(bVar2.e(dMin)));
        if (zVar != null) {
            z zVar4 = new z();
            z.H(zVar3, zVar, (float) d8, zVar4);
            zVar3 = zVar4;
        }
        uVar.f23299a = zVar3;
        com.google.android.libraries.geo.mapcore.api.model.b bVar5 = this.f23317m;
        if (bVar5 != null) {
            double dMin2 = Math.min(d9, 0.5d);
            fD = com.google.android.libraries.navigation.internal.hp.l.d((float) bVar5.e(dMin2));
            fD2 = (float) bVar5.c(dMin2);
        }
        uVar.f23300b = j7;
        uVar.f23301c = fD;
        uVar.f23304f = fD2;
    }

    public final boolean f() {
        return (this.f23320p == null && this.f23317m == null) ? false : true;
    }
}

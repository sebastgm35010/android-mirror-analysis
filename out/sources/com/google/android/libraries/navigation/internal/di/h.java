package com.google.android.libraries.navigation.internal.di;

/* JADX INFO: loaded from: classes4.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final double f22661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final com.google.android.libraries.geo.mapcore.api.model.z f22662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final com.google.android.libraries.geo.mapcore.api.model.z f22663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final com.google.android.libraries.geo.mapcore.api.model.z f22664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final i f22665e;

    public h(com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.geo.mapcore.api.model.z zVar2, com.google.android.libraries.geo.mapcore.api.model.z zVar3, i iVar) {
        this.f22661a = zVar.h(zVar3);
        this.f22662b = zVar;
        this.f22663c = zVar2;
        this.f22664d = zVar3;
        this.f22665e = iVar;
    }

    final double a(double d7, com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        com.google.android.libraries.geo.mapcore.api.model.z zVar2 = this.f22663c;
        if (zVar2 == null) {
            if (zVar != null) {
                com.google.android.libraries.geo.mapcore.api.model.z.H(this.f22662b, this.f22664d, (float) (d7 / this.f22661a), zVar);
            }
            return com.google.android.libraries.geo.mapcore.api.model.z.a(this.f22662b, this.f22664d);
        }
        double d8 = this.f22661a;
        double d9 = d7 / d8;
        if (d9 <= 0.0d) {
            if (zVar != null) {
                com.google.android.libraries.geo.mapcore.api.model.z zVar3 = this.f22662b;
                com.google.android.libraries.geo.mapcore.api.model.z.H(zVar3, zVar2, (float) (d7 / ((double) zVar3.h(zVar2))), zVar);
            }
            return com.google.android.libraries.geo.mapcore.api.model.z.a(this.f22662b, this.f22663c);
        }
        if (d9 >= 1.0d) {
            if (zVar != null) {
                double dH = zVar2.h(this.f22664d);
                com.google.android.libraries.geo.mapcore.api.model.z.H(this.f22663c, this.f22664d, (float) (((d7 - d8) + dH) / dH), zVar);
            }
            return com.google.android.libraries.geo.mapcore.api.model.z.a(this.f22663c, this.f22664d);
        }
        if (zVar != null) {
            j.c(this.f22662b, zVar2, this.f22664d, d9, zVar);
        }
        double dMax = Math.max(0.0d, Math.min(d9, 1.0d));
        float fA = (float) com.google.android.libraries.geo.mapcore.api.model.z.a(this.f22662b, this.f22663c);
        double d10 = ((double) fA) + (dMax * ((double) com.google.android.libraries.geo.mapcore.api.model.aa.d(fA, (float) com.google.android.libraries.geo.mapcore.api.model.z.a(this.f22663c, this.f22664d))));
        return d10 < 0.0d ? d10 + 360.0d : d10;
    }
}

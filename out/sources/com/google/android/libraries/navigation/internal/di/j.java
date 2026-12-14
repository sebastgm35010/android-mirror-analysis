package com.google.android.libraries.navigation.internal.di;

import com.google.android.libraries.navigation.internal.yc.go;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f22668a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.geo.mapcore.api.model.z f22669b = null;

    static com.google.android.libraries.geo.mapcore.api.model.z c(com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.geo.mapcore.api.model.z zVar2, com.google.android.libraries.geo.mapcore.api.model.z zVar3, double d7, com.google.android.libraries.geo.mapcore.api.model.z zVar4) {
        double d8 = 1.0d - d7;
        double d9 = d7 * d7;
        com.google.android.libraries.geo.mapcore.api.model.z zVar5 = zVar4 == null ? new com.google.android.libraries.geo.mapcore.api.model.z() : zVar4;
        double d10 = d8 * d8;
        double d11 = (d7 + d7) * d8;
        zVar5.J((int) ((d10 * ((double) zVar.f3783a)) + (d11 * ((double) zVar2.f3783a)) + (d9 * ((double) zVar3.f3783a))), (int) ((((double) zVar.f3784b) * d10) + (((double) zVar2.f3784b) * d11) + (((double) zVar3.f3784b) * d9)));
        return zVar5;
    }

    public final double a(com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        com.google.android.libraries.geo.mapcore.api.model.z zVar2 = new com.google.android.libraries.geo.mapcore.api.model.z();
        double dM = 0.0d;
        double d7 = 3.4028234663852886E38d;
        double d8 = 0.0d;
        for (h hVar : this.f22668a) {
            double dJ = com.google.android.libraries.geo.mapcore.api.model.z.j(hVar.f22662b, hVar.f22664d, zVar, zVar2);
            if (dJ < d7) {
                dM = (((double) com.google.android.libraries.geo.mapcore.api.model.z.m(hVar.f22662b, hVar.f22664d, zVar)) * hVar.f22661a) + d8;
                d7 = dJ;
            }
            d8 += hVar.f22661a;
        }
        return dM;
    }

    public final double b(double d7, com.google.android.libraries.geo.mapcore.api.model.z zVar, double d8) {
        com.google.android.libraries.navigation.internal.ya.ar.k(!this.f22668a.isEmpty());
        if (d7 < 0.0d) {
            h hVar = (h) this.f22668a.get(0);
            if (!Double.isInfinite(100.0d)) {
                d7 = Math.max(d7, hVar.f22662b.e() * (-100.0d));
            }
            return hVar.a(d7, zVar);
        }
        for (int i7 = 0; i7 < this.f22668a.size(); i7++) {
            h hVar2 = (h) this.f22668a.get(i7);
            double d9 = hVar2.f22661a;
            if (d7 < d9) {
                return hVar2.a(d7, zVar);
            }
            d7 -= d9;
        }
        h hVar3 = (h) go.d(this.f22668a);
        if (!Double.isInfinite(100.0d)) {
            d7 = Math.min(d7, hVar3.f22664d.e() * 100.0d);
        }
        return hVar3.a(hVar3.f22661a + d7, zVar);
    }

    public final void d(com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.geo.mapcore.api.model.z zVar2, i iVar) {
        com.google.android.libraries.navigation.internal.ya.ar.q(this.f22669b);
        com.google.android.libraries.geo.mapcore.api.model.z zVar3 = this.f22669b;
        double d7 = zVar3.f3783a;
        double d8 = zVar2.f3783a;
        double d9 = zVar.f3783a;
        double d10 = ((((double) zVar3.f3784b) * 0.25d) + (((double) zVar2.f3784b) * 0.25d)) - (((double) zVar.f3784b) * 0.5d);
        double d11 = ((d7 * 0.25d) + (d8 * 0.25d)) - (d9 * 0.5d);
        if ((d11 * d11) + (d10 * d10) < 400.0d) {
            this.f22668a.add(new h(zVar3, zVar, zVar2, iVar));
            this.f22669b = zVar2;
            return;
        }
        com.google.android.libraries.geo.mapcore.api.model.z zVarC = c(zVar3, zVar, zVar2, 0.5d, null);
        com.google.android.libraries.geo.mapcore.api.model.z zVar4 = new com.google.android.libraries.geo.mapcore.api.model.z();
        com.google.android.libraries.geo.mapcore.api.model.z zVar5 = new com.google.android.libraries.geo.mapcore.api.model.z();
        com.google.android.libraries.geo.mapcore.api.model.z.H(this.f22669b, zVar, 0.5f, zVar4);
        com.google.android.libraries.geo.mapcore.api.model.z.H(zVar, zVar2, 0.5f, zVar5);
        d(zVar4, zVarC, iVar);
        d(zVar5, zVar2, iVar);
    }

    public final void e(com.google.android.libraries.geo.mapcore.api.model.z zVar, i iVar) {
        com.google.android.libraries.geo.mapcore.api.model.z zVar2 = this.f22669b;
        com.google.android.libraries.navigation.internal.ya.ar.q(zVar2);
        this.f22668a.add(new h(zVar2, null, zVar, iVar));
        this.f22669b = zVar;
    }
}

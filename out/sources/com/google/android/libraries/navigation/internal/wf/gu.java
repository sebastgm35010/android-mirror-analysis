package com.google.android.libraries.navigation.internal.wf;

import android.os.Bundle;
import com.google.android.libraries.navigation.internal.aco.ig;

/* JADX INFO: loaded from: classes4.dex */
public class gu implements gt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.mk.at f38615a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f38617c = Boolean.FALSE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final gj f38616b = new gj();

    @Override // com.google.android.libraries.navigation.internal.wf.gt
    public gj a() {
        return this.f38616b;
    }

    @Override // com.google.android.libraries.navigation.internal.wf.gt
    public Boolean b() {
        return this.f38617c;
    }

    @Override // com.google.android.libraries.navigation.internal.wf.gt
    public void c(Bundle bundle) {
        f(Boolean.valueOf(bundle.getBoolean("TripProgressBarViewModelImpl.hasArrived")));
        gj gjVar = this.f38616b;
        if (bundle.containsKey("TripProgressBar.trafficData")) {
            try {
                byte[] byteArray = bundle.getByteArray("TripProgressBar.trafficData");
                com.google.android.libraries.navigation.internal.adh.bi biVarV = com.google.android.libraries.navigation.internal.adh.bi.v(ig.f14151a, byteArray, 0, byteArray.length, com.google.android.libraries.navigation.internal.adh.ar.b());
                com.google.android.libraries.navigation.internal.adh.bi.I(biVarV);
                gjVar.f38596a = (ig) biVarV;
            } catch (com.google.android.libraries.navigation.internal.adh.cc unused) {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1940)).p("Could not parse stored traffic data.");
            }
        }
        gjVar.f38597b = bundle.getInt("TripProgressBar.totalDistance");
        gjVar.f38598c = bundle.getInt("TripProgressBar.currentRemainingDistance");
        gjVar.f38599d = bundle.getInt("TripProgressBar.distanceToNextDest");
    }

    @Override // com.google.android.libraries.navigation.internal.wf.gt
    public void d(com.google.android.libraries.navigation.internal.mk.at atVar) {
        this.f38615a = atVar;
    }

    @Override // com.google.android.libraries.navigation.internal.wf.gt
    public void e(Bundle bundle) {
        bundle.putBoolean("TripProgressBarViewModelImpl.hasArrived", this.f38617c.booleanValue());
        gj gjVar = this.f38616b;
        bundle.putInt("TripProgressBar.totalDistance", gjVar.f38597b);
        bundle.putInt("TripProgressBar.currentRemainingDistance", gjVar.f38598c);
        bundle.putInt("TripProgressBar.distanceToNextDest", gjVar.f38599d);
        ig igVar = gjVar.f38596a;
        if (igVar != null) {
            bundle.putByteArray("TripProgressBar.trafficData", igVar.m());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.wf.gt
    public void f(Boolean bool) {
        this.f38617c = bool;
        com.google.android.libraries.navigation.internal.mk.at atVar = this.f38615a;
        if (atVar != null) {
            atVar.a(this);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.wf.gt
    public void g(int i7) {
        this.f38616b.f38598c = i7;
        com.google.android.libraries.navigation.internal.mk.at atVar = this.f38615a;
        if (atVar != null) {
            atVar.a(this);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.wf.gt
    public void h(com.google.android.libraries.navigation.internal.bs.bd bdVar) {
        if (bdVar != null) {
            gj gjVar = this.f38616b;
            gjVar.f38596a = bdVar.f20991s;
            gjVar.f38597b = bdVar.H;
            gjVar.f38599d = bdVar.i();
        }
        com.google.android.libraries.navigation.internal.mk.at atVar = this.f38615a;
        if (atVar != null) {
            atVar.a(this);
        }
    }
}

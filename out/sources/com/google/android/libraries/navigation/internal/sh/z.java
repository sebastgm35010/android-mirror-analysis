package com.google.android.libraries.navigation.internal.sh;

import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.ya.al;

/* JADX INFO: loaded from: classes4.dex */
final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ju.p f35632a = new com.google.android.libraries.navigation.internal.ju.p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ju.p f35633b = new com.google.android.libraries.navigation.internal.ju.p();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ju.p f35634c = new com.google.android.libraries.navigation.internal.ju.p();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35635d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35636e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35637f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f35638g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f35639h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f35640i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f35641j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private bd f35642k;

    final void a(com.google.android.libraries.navigation.internal.di.o oVar) {
        if (oVar.x()) {
            bd bdVar = this.f35642k;
            if (bdVar != null) {
                com.google.android.libraries.navigation.internal.di.w wVar = oVar.o().f22605i;
                long j7 = bdVar.W;
                if (wVar.g(j7)) {
                    this.f35632a.b((float) oVar.o().f22605i.c(j7));
                }
            }
            this.f35633b.b((float) oVar.o().f22613q);
            this.f35634c.b(oVar.o().f22607k);
            if (oVar.o().f22609m) {
                this.f35636e++;
            }
            if (oVar.o().f22608l) {
                this.f35635d++;
            }
            if (oVar.o().f22610n) {
                this.f35637f++;
            }
            if (oVar.o().f22611o) {
                this.f35639h++;
            }
            if (!oVar.o().f22598b) {
                this.f35638g++;
            }
            this.f35640i++;
        }
    }

    final void b(bd bdVar) {
        this.f35642k = bdVar;
        this.f35632a = new com.google.android.libraries.navigation.internal.ju.p();
    }

    final void c() {
        this.f35641j++;
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = al.b(this);
        akVarB.g("onRouteConfidence", this.f35632a);
        akVarB.g("lnObservationProbabilities", this.f35633b);
        akVarB.g("routeSnappingPerformance", this.f35634c);
        com.google.android.libraries.navigation.internal.ya.ak akVarC = akVarB.c("jumpingTransitions", this.f35635d).c("spinningTransitions", this.f35636e).c("onToOffRoadTransitions", this.f35637f).c("failsafes", this.f35639h).c("unsnappedLocations", this.f35638g).c("totalProcessedLocations", this.f35640i).c("offRouteReroutes", this.f35641j);
        akVarC.h();
        return akVarC.toString();
    }
}

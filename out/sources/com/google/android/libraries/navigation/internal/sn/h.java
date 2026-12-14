package com.google.android.libraries.navigation.internal.sn;

import com.google.android.libraries.navigation.internal.bs.be;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public class h extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f35869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f35870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f35871g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f35872h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f35873i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final m f35874j;

    public h(g gVar) {
        super(gVar);
        this.f35869e = gVar.f35863e;
        this.f35870f = gVar.f35864f;
        this.f35871g = gVar.f35865g;
        this.f35872h = gVar.f35866h;
        this.f35873i = gVar.f35867i;
        m mVar = gVar.f35868j;
        ar.q(mVar);
        this.f35874j = mVar;
    }

    public final be b() {
        return this.f35874j.f35882a;
    }

    public final com.google.android.libraries.navigation.internal.rg.b c() {
        return this.f35874j.c();
    }

    public final boolean d() {
        return this.f35874j.a().n() > 2;
    }

    public final boolean e() {
        return c().f34058f > 4900;
    }

    public final boolean f() {
        return (!c().f34063k || c().f34055c == null) && this.f35870f;
    }

    public final com.google.android.libraries.navigation.internal.rg.b[] g() {
        return this.f35874j.f35883b;
    }

    @Override // com.google.android.libraries.navigation.internal.sn.d
    public final String toString() {
        ak akVarE = a().e("offlineRoutingFailed", this.f35869e).e("rerouting", this.f35870f).e("newRouteRequested", this.f35871g).e("nextDestinationReached", this.f35872h).e("hideDestinationPins", this.f35873i);
        akVarE.g("navigationInternalState", this.f35874j);
        akVarE.g("currentNavGuidanceState", c());
        return akVarE.toString();
    }
}

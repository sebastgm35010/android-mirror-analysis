package com.google.android.apps.gmm.location.navigation;

import com.google.android.libraries.navigation.internal.afc.cu;

/* JADX INFO: loaded from: classes3.dex */
public class bp implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f2577a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.apps.gmm.location.navigation.bp");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f2578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kc.a f2579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f2580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final z f2581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final cu f2582f = new cu();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.bs.be f2583g = com.google.android.libraries.navigation.internal.bs.be.f21000c;

    public bp(com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.kc.a aVar, com.google.android.libraries.navigation.internal.ir.e eVar, z zVar) {
        this.f2578b = bVar;
        this.f2579c = aVar;
        this.f2581e = zVar;
        this.f2580d = eVar;
    }

    @Override // com.google.android.apps.gmm.location.navigation.w
    public final com.google.android.libraries.navigation.internal.di.n a(long j7) {
        com.google.android.libraries.navigation.internal.ya.ar.q(this.f2581e);
        z zVar = this.f2581e;
        com.google.android.libraries.navigation.internal.ya.ar.k(zVar.f());
        byte[] bArrNativeGetRouteLocationAsProto = zVar.nativeGetRouteLocationAsProto(zVar.f2432b, j7);
        try {
            com.google.android.libraries.navigation.internal.adh.bi biVarV = com.google.android.libraries.navigation.internal.adh.bi.v(com.google.android.libraries.navigation.internal.abt.ah.f10853a, bArrNativeGetRouteLocationAsProto, 0, bArrNativeGetRouteLocationAsProto.length, com.google.android.libraries.navigation.internal.adh.ar.b());
            com.google.android.libraries.navigation.internal.adh.bi.I(biVarV);
            com.google.android.libraries.navigation.internal.abt.ah ahVar = (com.google.android.libraries.navigation.internal.abt.ah) biVarV;
            com.google.android.libraries.navigation.internal.di.n nVarA = v.a(this.f2578b, ahVar, this.f2583g, j7);
            v.c(this.f2579c, ahVar.J);
            v.d(this.f2580d, ahVar.R, this.f2582f, this.f2578b.c());
            return nVarA;
        } catch (com.google.android.libraries.navigation.internal.adh.cc e7) {
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f2577a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F((char) 274)).p("Failed to parse LocationIntegratorResultProto");
            return null;
        }
    }

    @Override // com.google.android.apps.gmm.location.navigation.w
    public final com.google.android.libraries.navigation.internal.abt.ba b(com.google.android.libraries.navigation.internal.abt.ay ayVar) {
        com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER.f();
        if (!this.f2581e.f()) {
            return com.google.android.libraries.navigation.internal.abt.ba.f10957a;
        }
        byte[] bArrG = this.f2581e.g(ayVar.m());
        if (bArrG == null) {
            return com.google.android.libraries.navigation.internal.abt.ba.f10957a;
        }
        try {
            com.google.android.libraries.navigation.internal.adh.bi biVarV = com.google.android.libraries.navigation.internal.adh.bi.v(com.google.android.libraries.navigation.internal.abt.ba.f10957a, bArrG, 0, bArrG.length, com.google.android.libraries.navigation.internal.adh.ar.b());
            com.google.android.libraries.navigation.internal.adh.bi.I(biVarV);
            return (com.google.android.libraries.navigation.internal.abt.ba) biVarV;
        } catch (com.google.android.libraries.navigation.internal.adh.cc e7) {
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f2577a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F((char) 275)).p("Failed to parse ObservationsResponseBytes");
            return com.google.android.libraries.navigation.internal.abt.ba.f10957a;
        }
    }

    @Override // com.google.android.apps.gmm.location.navigation.w
    public final void c() {
        this.f2583g = com.google.android.libraries.navigation.internal.bs.be.f21000c;
        if (this.f2581e.f()) {
            this.f2581e.b();
        }
    }

    @Override // com.google.android.apps.gmm.location.navigation.w
    public final void d(long j7) {
        com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER.f();
        if (this.f2581e.f()) {
            this.f2581e.h(j7);
        }
    }

    @Override // com.google.android.apps.gmm.location.navigation.w
    public final void e() {
    }

    @Override // com.google.android.apps.gmm.location.navigation.w
    public final void f() {
        if (this.f2581e.f()) {
            this.f2581e.d();
        }
    }

    @Override // com.google.android.apps.gmm.location.navigation.w
    public final void g(long j7, com.google.android.libraries.navigation.internal.bs.be beVar) {
        if (this.f2581e.f()) {
            this.f2583g = beVar;
            this.f2581e.c(j7, v.b(beVar, false, false).m());
        }
    }
}

package com.google.android.libraries.navigation.internal.ow;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
class bx implements com.google.android.libraries.navigation.internal.nu.y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f30462d = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ow.bx");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.nw.h f30463a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f30464b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f30465c = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.renderer.ax f30466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.no.f f30467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nu.a f30468g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nu.ai f30469h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nu.ag f30470i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nu.au f30471j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nu.ah f30472k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final bw f30473l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final ds f30474m;

    public bx(com.google.android.libraries.navigation.internal.no.f fVar, com.google.android.libraries.geo.mapcore.renderer.ax axVar, bw bwVar, com.google.android.libraries.navigation.internal.nu.a aVar, com.google.android.libraries.navigation.internal.nu.ai aiVar, com.google.android.libraries.navigation.internal.nu.ag agVar, com.google.android.libraries.navigation.internal.nu.au auVar, com.google.android.libraries.navigation.internal.nu.ah ahVar, ds dsVar) {
        this.f30466e = axVar;
        this.f30473l = bwVar;
        this.f30468g = aVar;
        this.f30469h = aiVar;
        this.f30470i = agVar;
        this.f30471j = auVar;
        this.f30472k = ahVar;
        this.f30474m = dsVar;
        this.f30467f = fVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.y
    public final com.google.android.libraries.navigation.internal.nu.a a() {
        return this.f30468g;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.y
    public final com.google.android.libraries.navigation.internal.nu.ag b() {
        return this.f30470i;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.y
    public final com.google.android.libraries.navigation.internal.nu.ah c() {
        return this.f30472k;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.y
    public final com.google.android.libraries.navigation.internal.nu.ai d() {
        return this.f30469h;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.y
    public final com.google.android.libraries.navigation.internal.nu.au e() {
        return this.f30471j;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.y
    public final void f(com.google.android.libraries.geo.mapcore.renderer.bx bxVar) {
        this.f30466e.e(bxVar);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.y
    public final void g(Runnable runnable) {
        boolean z6;
        synchronized (this) {
            try {
                z6 = this.f30464b;
                if (!z6) {
                    this.f30465c.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z6) {
            runnable.run();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.y
    public final void h(int i7) {
        this.f30467f.a().u(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.y
    public final void i(com.google.android.libraries.navigation.internal.nu.w wVar) {
        this.f30473l.a(wVar);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.y
    public final void j(com.google.android.libraries.navigation.internal.nu.x xVar) {
        this.f30473l.b(xVar);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.y
    public final void k(int[] iArr) {
        this.f30473l.c(iArr);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.y
    public final boolean l() {
        return this.f30464b;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.y
    public final void m(int i7, com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        com.google.android.libraries.geo.mapcore.renderer.dm dmVar = this.f30466e.f4561q;
        if (dmVar == null) {
            ((com.google.android.libraries.navigation.internal.ye.h) f30462d.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 826)).p("GoogleMap.pick called with a null picker");
            return;
        }
        if (i7 == 1) {
            bt btVar = (bt) dmVar;
            bt.a aVar = btVar.f30445k;
            aVar.b(btVar);
            aVar.a(new bs(1, zVar));
            return;
        }
        bt btVar2 = (bt) dmVar;
        bt.a aVar2 = btVar2.f30445k;
        aVar2.b(btVar2);
        aVar2.a(new bs(2, zVar));
    }

    @Override // com.google.android.libraries.navigation.internal.nu.y
    public final bg n() {
        return new bg(this.f30467f.a().N());
    }

    @Override // com.google.android.libraries.navigation.internal.nu.y
    public final bg o() {
        return new bg(this.f30467f.a().N(), null);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.y
    public final ds p() {
        return this.f30474m;
    }
}

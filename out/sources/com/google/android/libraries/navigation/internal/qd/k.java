package com.google.android.libraries.navigation.internal.qd;

import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
public class k implements com.google.android.libraries.navigation.internal.qe.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f33552a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.qd.k");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final com.google.android.libraries.navigation.internal.acg.an f33553b = com.google.android.libraries.navigation.internal.acg.an.GMM_API_TILE_OVERLAY;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.qe.g f33555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.px.b f33556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final cg f33557f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final bp f33559h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Executor f33560i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ze.bl f33561j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.aw f33562k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ReentrantLock f33554c = new ReentrantLock();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m f33558g = new m();

    public k(com.google.android.libraries.geo.mapcore.api.model.aw awVar, com.google.android.libraries.navigation.internal.qe.g gVar, bp bpVar, com.google.android.libraries.navigation.internal.px.b bVar, Executor executor, com.google.android.libraries.navigation.internal.ze.bl blVar, cg cgVar) {
        com.google.android.libraries.navigation.internal.ya.ar.a(awVar.f3671c.equals(f33553b));
        this.f33562k = awVar;
        this.f33555d = gVar;
        this.f33559h = bpVar;
        this.f33556e = bVar;
        this.f33560i = executor;
        this.f33561j = blVar;
        this.f33557f = cgVar;
    }

    private final void l(com.google.android.libraries.navigation.internal.ps.bx bxVar, boolean z6, com.google.android.libraries.navigation.internal.qe.i iVar) {
        j("ApiTileStore.addTileRequest", this.f33560i, new e(this, bxVar, z6, iVar));
    }

    @Override // com.google.android.libraries.navigation.internal.qe.k
    public final com.google.android.libraries.navigation.internal.ps.ca D() {
        return com.google.android.libraries.navigation.internal.ps.ca.f32604g;
    }

    @Override // com.google.android.libraries.navigation.internal.qe.k
    public final com.google.android.libraries.navigation.internal.acg.an E() {
        return f33553b;
    }

    @Override // com.google.android.libraries.navigation.internal.qe.k
    public final void F() {
        j("ApiTileStore.clearCache", this.f33561j, new Runnable() { // from class: com.google.android.libraries.navigation.internal.qd.b
            @Override // java.lang.Runnable
            public final void run() {
                final k kVar = this.f33348a;
                kVar.f33555d.t();
                kVar.f33561j.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.qd.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        kVar.f33558g.a();
                    }
                });
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.gb.p
    public final String a() {
        return null;
    }

    public final com.google.android.libraries.navigation.internal.dv.r b(com.google.android.libraries.navigation.internal.ps.bx bxVar) {
        com.google.android.libraries.navigation.internal.dv.r rVar = (com.google.android.libraries.navigation.internal.dv.r) com.google.android.libraries.navigation.internal.dv.s.f23223a.q();
        com.google.android.libraries.navigation.internal.dv.o oVarA = com.google.android.libraries.navigation.internal.ps.cb.a(this.f33562k, com.google.android.libraries.navigation.internal.ps.ca.f32604g, bxVar, "", Locale.getDefault().toLanguageTag());
        if (!rVar.f15117b.G()) {
            rVar.x();
        }
        com.google.android.libraries.navigation.internal.dv.s sVar = (com.google.android.libraries.navigation.internal.dv.s) rVar.f15117b;
        oVarA.getClass();
        sVar.f23226c = oVarA;
        sVar.f23225b |= 1;
        return rVar;
    }

    public final void f(final com.google.android.libraries.navigation.internal.ps.bx bxVar, final com.google.android.libraries.navigation.internal.qe.i iVar, final com.google.android.libraries.navigation.internal.qe.h hVar, final com.google.android.libraries.navigation.internal.ps.bw bwVar) {
        this.f33560i.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.qd.c
            @Override // java.lang.Runnable
            public final void run() {
                com.google.android.libraries.navigation.internal.ye.j jVar = k.f33552a;
                iVar.a(bxVar, hVar, bwVar);
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.qe.k
    public final void g(com.google.android.libraries.navigation.internal.ps.bx bxVar, com.google.android.libraries.navigation.internal.qe.i iVar, com.google.android.libraries.navigation.internal.acd.j jVar) {
        l(bxVar, true, iVar);
    }

    @Override // com.google.android.libraries.navigation.internal.gb.p
    public final void h(float f7) {
        this.f33555d.t();
    }

    @Override // com.google.android.libraries.navigation.internal.qe.k
    public final void i(com.google.android.libraries.navigation.internal.ps.bx bxVar, com.google.android.libraries.navigation.internal.qe.i iVar, boolean z6) {
        l(bxVar, false, iVar);
    }

    public final void j(String str, Executor executor, Runnable runnable) {
        executor.execute(new j(this, str, runnable));
    }

    @Override // com.google.android.libraries.navigation.internal.qe.k
    public final void k(com.google.android.libraries.navigation.internal.pl.v vVar) {
        this.f33558g.b(vVar);
    }
}

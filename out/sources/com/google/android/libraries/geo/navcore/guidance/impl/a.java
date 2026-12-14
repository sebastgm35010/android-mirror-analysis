package com.google.android.libraries.geo.navcore.guidance.impl;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.vh.am f5226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.vh.m f5227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.vh.d f5228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.vh.af f5229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.vh.v f5230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f5231f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.acc.l f5232g = com.google.android.libraries.navigation.internal.acc.l.f11403a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final e f5233h;

    public a(com.google.android.libraries.navigation.internal.vh.am amVar, com.google.android.libraries.navigation.internal.vh.m mVar, e eVar, com.google.android.libraries.navigation.internal.vh.d dVar, com.google.android.libraries.navigation.internal.vh.af afVar, com.google.android.libraries.navigation.internal.vh.v vVar, com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f5226a = amVar;
        this.f5227b = mVar;
        this.f5233h = eVar;
        this.f5228c = dVar;
        this.f5229d = afVar;
        this.f5230e = vVar;
        this.f5231f = aVar;
    }

    private static final com.google.android.libraries.navigation.internal.acb.ad d() throws com.google.android.libraries.navigation.internal.vs.a {
        return com.google.android.libraries.navigation.internal.acb.ad.f11229a;
    }

    @Override // com.google.android.libraries.geo.navcore.guidance.impl.w
    public final void a(com.google.android.libraries.navigation.internal.sn.h hVar, @Nullable com.google.android.libraries.navigation.internal.rf.b bVar) {
        com.google.android.libraries.navigation.internal.acb.ad adVar = com.google.android.libraries.navigation.internal.acb.ad.f11229a;
        try {
            com.google.android.libraries.navigation.internal.acb.ad adVarD = d();
            com.google.android.libraries.navigation.internal.rc.a aVarA = com.google.android.libraries.navigation.internal.rc.b.a();
            aVarA.b(com.google.android.libraries.navigation.internal.rc.m.GUIDING);
            com.google.android.libraries.navigation.internal.rc.g gVar = (com.google.android.libraries.navigation.internal.rc.g) aVarA;
            gVar.f33971b = hVar;
            aVarA.c(adVarD);
            gVar.f33970a = new com.google.android.libraries.navigation.internal.rc.i(hVar, null);
            aVarA.a();
            ((com.google.android.libraries.navigation.internal.vh.c) this.f5231f.a()).a();
        } catch (com.google.android.libraries.navigation.internal.vs.a unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1331)).p("Failed to generate GuidanceUpdateEvent");
        }
    }

    @Override // com.google.android.libraries.geo.navcore.guidance.impl.w
    public final void b(com.google.android.libraries.navigation.internal.sn.f fVar) {
        com.google.android.libraries.navigation.internal.acb.ad adVar = com.google.android.libraries.navigation.internal.acb.ad.f11229a;
        com.google.android.libraries.navigation.internal.rc.a aVarA = com.google.android.libraries.navigation.internal.rc.b.a();
        aVarA.b(com.google.android.libraries.navigation.internal.rc.m.CRUISING);
        com.google.android.libraries.navigation.internal.rc.g gVar = (com.google.android.libraries.navigation.internal.rc.g) aVarA;
        gVar.f33972c = fVar;
        aVarA.c(adVar);
        gVar.f33970a = new com.google.android.libraries.navigation.internal.rc.i(null, fVar);
        this.f5233h.f(aVarA.a());
        ((com.google.android.libraries.navigation.internal.vh.c) this.f5231f.a()).a();
    }

    @Override // com.google.android.libraries.geo.navcore.guidance.impl.w
    public final void c(com.google.android.libraries.navigation.internal.sn.h hVar) {
        com.google.android.libraries.navigation.internal.acb.ad adVar = com.google.android.libraries.navigation.internal.acb.ad.f11229a;
        com.google.android.libraries.navigation.internal.rc.a aVarA = com.google.android.libraries.navigation.internal.rc.b.a();
        aVarA.b(com.google.android.libraries.navigation.internal.rc.m.GUIDING);
        com.google.android.libraries.navigation.internal.rc.g gVar = (com.google.android.libraries.navigation.internal.rc.g) aVarA;
        gVar.f33971b = hVar;
        aVarA.c(adVar);
        gVar.f33970a = new com.google.android.libraries.navigation.internal.rc.i(hVar, null);
        this.f5233h.f(aVarA.a());
    }
}

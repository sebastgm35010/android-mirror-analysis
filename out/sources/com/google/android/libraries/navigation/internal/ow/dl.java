package com.google.android.libraries.navigation.internal.ow;

import android.content.res.Resources;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class dl implements com.google.android.libraries.navigation.internal.nu.ah {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.nu.v f30605b = new com.google.android.libraries.navigation.internal.nu.v(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dt f30606a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pl.y f30607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.qd.ce f30608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Resources f30609e;

    public dl(com.google.android.libraries.navigation.internal.pl.y yVar, com.google.android.libraries.navigation.internal.qd.ce ceVar, dt dtVar, Resources resources) {
        this.f30607c = yVar;
        this.f30608d = ceVar;
        this.f30606a = dtVar;
        this.f30609e = resources;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ah
    public final dj a(com.google.android.libraries.navigation.internal.aak.d dVar, boolean z6, Executor executor) {
        com.google.android.libraries.navigation.internal.qd.k kVar;
        dk dkVar = new dk();
        String str = dVar.f7441a;
        com.google.android.libraries.navigation.internal.acg.an anVar = com.google.android.libraries.navigation.internal.acg.an.GMM_API_TILE_OVERLAY;
        com.google.android.libraries.geo.mapcore.api.model.aw awVar = new com.google.android.libraries.geo.mapcore.api.model.aw(str, anVar);
        com.google.android.libraries.navigation.internal.qd.ce ceVar = this.f30608d;
        synchronized (ceVar.e(awVar)) {
            com.google.android.libraries.geo.mapcore.api.model.aw awVarA = ceVar.f33491b.a(anVar);
            kVar = new com.google.android.libraries.navigation.internal.qd.k(awVarA, new com.google.android.libraries.navigation.internal.qf.b(ceVar.f33493d, awVarA, com.google.android.libraries.navigation.internal.qd.ce.a(ceVar.f33498i, anVar, ((com.google.android.libraries.navigation.internal.nv.h) ((com.google.android.libraries.navigation.internal.nv.p) ceVar.f33494e.a()).e()).f29640b, ceVar.f33499j)), new com.google.android.libraries.navigation.internal.qd.bp(new com.google.android.libraries.navigation.internal.qd.br()), new com.google.android.libraries.navigation.internal.px.b(executor, dVar), executor, ceVar.f33497h, new com.google.android.libraries.navigation.internal.qd.cg(ceVar.f33495f, anVar));
            ceVar.f(awVar, kVar);
        }
        com.google.android.libraries.navigation.internal.pl.x xVarC = this.f30607c.c(awVar, com.google.android.libraries.navigation.internal.ps.ca.f32604g, kVar, this.f30609e, dkVar, false);
        xVarC.E(f30605b);
        xVarC.J = z6;
        this.f30606a.g(xVarC);
        dj djVar = new dj(xVarC, kVar, dkVar);
        djVar.a(1.0f);
        return djVar;
    }
}

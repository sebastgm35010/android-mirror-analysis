package com.google.android.libraries.geo.mapcore.renderer;

import androidx.tracing.Trace;

/* JADX INFO: loaded from: classes4.dex */
final class di implements dj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ak f4895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nu.ar f4896b;

    public di(ak akVar, com.google.android.libraries.navigation.internal.nu.ar arVar) {
        this.f4895a = akVar;
        this.f4896b = arVar;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.dj
    public final void a(br brVar, com.google.android.libraries.navigation.internal.yc.er erVar, dm dmVar) {
        com.google.android.libraries.navigation.internal.nk.d dVarC = com.google.android.libraries.navigation.internal.nk.e.c("addEntity ", this.f4895a.x());
        try {
            com.google.android.libraries.navigation.internal.nk.a aVarB = com.google.android.libraries.navigation.internal.nk.b.b("addEntity ", this.f4895a.x());
            try {
                this.f4895a.z(brVar);
                ((du) erVar.get(this.f4895a.x().ordinal())).b(this.f4895a);
                if (this.f4895a.g() != null && dmVar != null) {
                    ak akVar = this.f4895a;
                    com.google.android.libraries.navigation.internal.nu.ar arVar = this.f4896b;
                    if (!(akVar instanceof com.google.android.libraries.navigation.internal.pz.h)) {
                        throw new IllegalArgumentException("Current implementation only supports GmmEntity");
                    }
                    if (arVar != null) {
                        ((com.google.android.libraries.navigation.internal.ow.bt) dmVar).f30439e.put((com.google.android.libraries.navigation.internal.pz.h) akVar, arVar);
                    }
                    ((com.google.android.libraries.navigation.internal.ow.bt) dmVar).f30437c.add((com.google.android.libraries.navigation.internal.pz.h) akVar);
                    ((com.google.android.libraries.navigation.internal.ow.bt) dmVar).b();
                }
                if (aVarB != null) {
                    aVarB.close();
                }
                if (dVarC != null) {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                if (aVarB != null) {
                    try {
                        aVarB.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            if (dVarC != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.dj
    public final void b() {
    }
}

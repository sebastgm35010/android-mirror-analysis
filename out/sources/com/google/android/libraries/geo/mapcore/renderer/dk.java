package com.google.android.libraries.geo.mapcore.renderer;

import androidx.tracing.Trace;

/* JADX INFO: loaded from: classes4.dex */
final class dk implements dj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ak f4897a;

    public dk(ak akVar) {
        this.f4897a = akVar;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.dj
    public final void a(br brVar, com.google.android.libraries.navigation.internal.yc.er erVar, dm dmVar) {
        com.google.android.libraries.navigation.internal.nk.d dVarC = com.google.android.libraries.navigation.internal.nk.e.c("removeEntity ", this.f4897a.x());
        try {
            com.google.android.libraries.navigation.internal.nk.a aVarB = com.google.android.libraries.navigation.internal.nk.b.b("removeEntity ", this.f4897a.x());
            try {
                this.f4897a.d(false);
                ((du) erVar.get(this.f4897a.x().ordinal())).g(this.f4897a);
                if (this.f4897a.g() != null && dmVar != null) {
                    ak akVar = this.f4897a;
                    ((com.google.android.libraries.navigation.internal.ow.bt) dmVar).f30437c.remove(akVar);
                    ((com.google.android.libraries.navigation.internal.ow.bt) dmVar).f30439e.remove(akVar);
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
        this.f4897a.d(true);
    }
}

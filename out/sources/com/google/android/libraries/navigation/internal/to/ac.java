package com.google.android.libraries.navigation.internal.to;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.io.ap;

/* JADX INFO: loaded from: classes4.dex */
public final class ac extends com.google.android.libraries.navigation.internal.ir.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f36691e;

    public ac(int i7, Class cls, y yVar, ap apVar) {
        super(cls, yVar, apVar);
        this.f36691e = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        int i7 = this.f36691e;
        if (i7 == 0) {
            com.google.android.libraries.navigation.internal.rw.f fVar = ((com.google.android.libraries.navigation.internal.rw.e) aVar).f34820a;
            return;
        }
        if (i7 == 1) {
            ((y) this.f26733b).a((com.google.android.libraries.navigation.internal.rw.j) aVar);
            return;
        }
        if (i7 == 2) {
            y yVar = (y) this.f26733b;
            com.google.android.libraries.navigation.internal.rl.g gVar = (com.google.android.libraries.navigation.internal.rl.g) aVar;
            if (gVar instanceof com.google.android.libraries.navigation.internal.rl.h) {
                com.google.android.libraries.navigation.internal.rl.h hVar = (com.google.android.libraries.navigation.internal.rl.h) gVar;
                if (hVar.g()) {
                    aa aaVar = yVar.f36737a;
                    aaVar.f36655b.f23967g = hVar;
                    com.google.android.libraries.navigation.internal.ej.e eVar = aaVar.f36656c;
                    if (eVar == null || !((com.google.android.libraries.navigation.internal.tp.a) eVar).c()) {
                        return;
                    }
                    yVar.f36737a.q();
                    return;
                }
                return;
            }
            return;
        }
        if (i7 != 3) {
            y yVar2 = (y) this.f26733b;
            aa aaVar2 = yVar2.f36737a;
            ((com.google.android.libraries.navigation.internal.tp.a.C0115a) aaVar2.f36655b).f36757r = true;
            com.google.android.libraries.navigation.internal.ej.e eVar2 = aaVar2.f36656c;
            if (eVar2 == null || !((com.google.android.libraries.navigation.internal.tp.a) eVar2).c()) {
                return;
            }
            yVar2.f36737a.q();
            return;
        }
        y yVar3 = (y) this.f26733b;
        com.google.android.libraries.navigation.internal.rw.o oVar = (com.google.android.libraries.navigation.internal.rw.o) aVar;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("NavigationUiStateTracker.onRequestDismissPromptEvent");
        try {
            com.google.android.libraries.navigation.internal.sn.s sVar = oVar.f34826a;
            if ((sVar instanceof com.google.android.libraries.navigation.internal.sn.o) && (((com.google.android.libraries.navigation.internal.sn.p) ((com.google.android.libraries.navigation.internal.sn.o) sVar)).f35887a instanceof com.google.android.libraries.navigation.internal.rl.h)) {
                aa aaVar3 = yVar3.f36737a;
                aaVar3.f36655b.f23967g = null;
                com.google.android.libraries.navigation.internal.ej.e eVar3 = aaVar3.f36656c;
                if (eVar3 != null && ((com.google.android.libraries.navigation.internal.tp.a) eVar3).c()) {
                    yVar3.f36737a.q();
                }
            }
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}

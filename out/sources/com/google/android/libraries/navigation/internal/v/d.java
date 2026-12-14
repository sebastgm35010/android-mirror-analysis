package com.google.android.libraries.navigation.internal.v;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.di.o;
import com.google.android.libraries.navigation.internal.di.p;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ir.l;
import com.google.android.libraries.navigation.internal.no.i;
import com.google.android.libraries.navigation.internal.np.f;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f37826e;

    public d(int i7, Class cls, b bVar, ap apVar) {
        super(cls, bVar, apVar);
        this.f37826e = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        int i7 = this.f37826e;
        if (i7 == 0) {
            ((b) this.f26733b).f37821a.b().d();
            return;
        }
        if (i7 == 1) {
            ((b) this.f26733b).f37821a.r(((com.google.android.libraries.navigation.internal.pu.b) aVar).f32949a);
            return;
        }
        if (i7 == 2) {
            ((b) this.f26733b).f37821a.h();
            return;
        }
        if (i7 == 3) {
            ((b) this.f26733b).f37821a.l();
            return;
        }
        i iVar = ((b) this.f26733b).f37821a;
        o oVarD = ((p) aVar).d();
        iVar.b().z(oVarD);
        if (iVar.f29383t && ((f) iVar.f29380q.a()).e()) {
            com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("MapContainer.changeLocation");
            if (oVarD != null) {
                try {
                    iVar.k();
                    com.google.android.libraries.navigation.internal.ol.d dVarD = iVar.d();
                    if (dVarD != null) {
                        com.google.android.libraries.navigation.internal.ol.a aVar2 = new com.google.android.libraries.navigation.internal.ol.a(dVarD);
                        ((f) iVar.f29380q.a()).f(aVar2, oVarD.p());
                        iVar.b().P(new com.google.android.libraries.navigation.internal.oj.d(aVar2.a()));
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
            if (dVarB != null) {
                Trace.endSection();
            }
        }
    }
}

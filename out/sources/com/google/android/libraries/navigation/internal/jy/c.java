package com.google.android.libraries.navigation.internal.jy;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.nk;

/* JADX INFO: loaded from: classes4.dex */
final class c extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f27238a;

    public c(com.google.android.libraries.navigation.internal.dq.c cVar, com.google.android.libraries.navigation.internal.aei.a aVar) {
        super(cVar);
        this.f27238a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.jy.p
    protected final void a(com.google.android.libraries.navigation.internal.fz.h hVar, com.google.android.libraries.navigation.internal.jv.c cVar, y yVar) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("ClearcutLoggingClient.process");
        try {
            if (aq.c(com.google.android.libraries.navigation.internal.fz.h.f24611d.a())) {
                i(hVar, cVar, yVar);
            } else {
                b(new b(hVar, er.q(cVar), yVar));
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.jy.p
    protected final void b(o oVar) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("ClearcutLoggingClient.send");
        try {
            nk it = ((b) oVar).f27236b.iterator();
            while (it.hasNext()) {
                ((com.google.android.libraries.navigation.internal.kc.b) this.f27238a.a()).k();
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

    @Override // com.google.android.libraries.navigation.internal.jy.p
    protected final boolean c() {
        return false;
    }
}

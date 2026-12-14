package com.google.android.libraries.navigation.internal.bl;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.aef.hp;
import com.google.android.libraries.navigation.internal.aef.ij;
import com.google.android.libraries.navigation.internal.bs.ac;
import com.google.android.libraries.navigation.internal.ya.aa;

/* JADX INFO: loaded from: classes4.dex */
final class l implements com.google.android.libraries.navigation.internal.gs.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ m f20547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f20548b;

    public l(m mVar, h hVar) {
        this.f20547a = mVar;
        this.f20548b = hVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final void a(com.google.android.libraries.navigation.internal.gs.i iVar, com.google.android.libraries.navigation.internal.gs.o oVar) {
        this.f20548b.a(iVar, oVar);
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final /* bridge */ /* synthetic */ void b(com.google.android.libraries.navigation.internal.gs.i iVar, Object obj) {
        ij ijVar = (ij) obj;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("RpcCallbackImpl.onSuccess()");
        try {
            hp hpVar = ijVar.f17219c;
            if (hpVar == null) {
                hpVar = hp.f17126a;
            }
            if ((hpVar.f17128b & 1) != 0) {
                if (com.google.android.libraries.navigation.internal.nk.e.b("DirectionsDataExchange.logTactileResponse()") != null) {
                    Trace.endSection();
                }
                h hVar = this.f20548b;
                final ac acVar = new ac(ijVar);
                hVar.b(iVar, (ac) this.f20547a.f20550a.b(new aa() { // from class: com.google.android.libraries.navigation.internal.bl.k
                    @Override // com.google.android.libraries.navigation.internal.ya.aa
                    public final Object a(Object obj2) {
                        return ((com.google.android.libraries.navigation.internal.bc.d) obj2).b();
                    }
                }).e(acVar));
            } else {
                this.f20548b.a(iVar, com.google.android.libraries.navigation.internal.gs.o.f25219g);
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

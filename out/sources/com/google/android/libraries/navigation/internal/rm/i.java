package com.google.android.libraries.navigation.internal.rm;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ j f34155a;

    public i(j jVar) {
        this.f34155a = jVar;
    }

    public final synchronized void a() {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("NavGuidanceControllerImpl.onRequestDismissPromptEvent");
        try {
            com.google.android.libraries.navigation.internal.uu.i iVar = this.f34155a.f34161f;
            ar.q(iVar);
            iVar.a();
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

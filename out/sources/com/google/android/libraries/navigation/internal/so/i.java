package com.google.android.libraries.navigation.internal.so;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements com.google.android.libraries.navigation.internal.rc.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ k f35970a;

    public i(k kVar) {
        this.f35970a = kVar;
    }

    @Override // com.google.android.libraries.navigation.internal.rc.d
    public final void a(com.google.android.libraries.navigation.internal.rc.b bVar) {
        int iC = -1;
        if (((com.google.android.libraries.navigation.internal.rc.h) bVar).f33975a == com.google.android.libraries.navigation.internal.rc.m.OFF) {
            k kVar = this.f35970a;
            kVar.f35974c.f36010o = -1;
            c cVar = kVar.f35975d;
            cVar.f35938f = null;
            cVar.b();
            return;
        }
        k kVar2 = this.f35970a;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("NotificationController.onNavigationStateChangedInternal");
        try {
            if (((com.google.android.libraries.navigation.internal.rc.h) bVar).f33975a == com.google.android.libraries.navigation.internal.rc.m.GUIDING) {
                com.google.android.libraries.navigation.internal.sn.h hVar = ((com.google.android.libraries.navigation.internal.rc.h) bVar).f33976b;
                ar.q(hVar);
                iC = hVar.c().c();
            }
            kVar2.f35974c.f36010o = iC;
            kVar2.f35975d.c(bVar);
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

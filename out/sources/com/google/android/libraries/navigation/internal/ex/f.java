package com.google.android.libraries.navigation.internal.ex;

import androidx.tracing.Trace;
import com.google.android.apps.gmm.offline.routing.OfflineReroutingController;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f24185a;

    public f(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f24185a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        com.google.android.apps.gmm.offline.routing.c cVar = (com.google.android.apps.gmm.offline.routing.c) this.f24185a.a();
        final OfflineReroutingController offlineReroutingController = new OfflineReroutingController(cVar.f2720a);
        cVar.f2721b.execute(new Runnable() { // from class: com.google.android.apps.gmm.offline.routing.b
            @Override // java.lang.Runnable
            public final void run() {
                OfflineReroutingController offlineReroutingController2 = offlineReroutingController;
                com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("OfflineReroutingControllerFactory.performExpensiveInitialization");
                try {
                    if (!offlineReroutingController2.f2717a) {
                        offlineReroutingController2.f2717a = true;
                        long j7 = offlineReroutingController2.f2718b;
                        byte[] bArr = i.f2725a;
                        try {
                            offlineReroutingController2.nativePerformExpensiveInitialization(j7);
                        } catch (com.google.android.apps.gmm.jni.util.c e7) {
                            i.a(e7);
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
        });
        return offlineReroutingController;
    }
}

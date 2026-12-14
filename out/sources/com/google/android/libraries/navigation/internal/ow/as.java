package com.google.android.libraries.navigation.internal.ow;

import androidx.tracing.Trace;

/* JADX INFO: loaded from: classes4.dex */
final class as implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ az f30342a;

    public as(az azVar) {
        this.f30342a = azVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("scheduleCameraAndRequestRenderRunnable.run");
        try {
            az azVar = this.f30342a;
            azVar.f30381y.d(azVar.f30380x);
            this.f30342a.f30381y.b();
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

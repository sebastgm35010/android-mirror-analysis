package com.google.android.libraries.navigation.internal.pa;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.ow.gn;

/* JADX INFO: loaded from: classes4.dex */
final class x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.oj.t f31015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ y f31016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final gn f31017c;

    public x(y yVar, com.google.android.libraries.navigation.internal.oj.t tVar, gn gnVar) {
        this.f31016b = yVar;
        this.f31015a = tVar;
        this.f31017c = gnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("PhoenixIndoorMapControllerImpl.CameraTrackingRunnable.run");
        try {
            this.f31017c.d(this);
            this.f31016b.o(this.f31015a);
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

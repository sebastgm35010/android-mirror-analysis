package com.google.android.libraries.navigation.internal.dy;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.ow.gn;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class ac implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.oj.t f23329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final gn f23330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ea.i f23331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ec.e f23332d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final r f23333e;

    public ac(com.google.android.libraries.navigation.internal.ea.i iVar, r rVar, gn gnVar) {
        com.google.android.libraries.navigation.internal.ec.e eVar = new com.google.android.libraries.navigation.internal.ec.e();
        this.f23331c = iVar;
        ar.q(rVar);
        this.f23333e = rVar;
        ar.q(gnVar);
        this.f23330b = gnVar;
        this.f23332d = eVar;
    }

    public final synchronized void a(com.google.android.libraries.navigation.internal.ea.i iVar) {
        this.f23331c = iVar;
        this.f23330b.d(this);
        this.f23330b.b();
    }

    @Override // java.lang.Runnable
    public final synchronized void run() {
        com.google.android.libraries.navigation.internal.oj.t tVar = this.f23329a;
        ar.q(tVar);
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("MyLocationMarkerUpdateRunnable.run");
        try {
            this.f23333e.a(this.f23332d);
            if (this.f23332d.f() && this.f23332d.e(tVar.t())) {
                com.google.android.libraries.navigation.internal.ec.e eVar = this.f23332d;
                eVar.f23693p = true;
                com.google.android.libraries.navigation.internal.ea.i iVar = this.f23331c;
                if (iVar != null) {
                    iVar.c(eVar, tVar);
                }
            } else {
                this.f23332d.f23693p = false;
            }
            if (this.f23333e.b()) {
                this.f23330b.d(this);
                this.f23330b.b();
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

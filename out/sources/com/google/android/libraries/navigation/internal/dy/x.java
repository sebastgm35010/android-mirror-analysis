package com.google.android.libraries.navigation.internal.dy;

import androidx.tracing.Trace;
import java.util.Optional;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ z f23429a;

    public x(z zVar) {
        this.f23429a = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.libraries.navigation.internal.ec.e eVar;
        if (this.f23429a.f23441k == null) {
            ((com.google.android.libraries.navigation.internal.ye.h) z.f23431a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 398)).p("mapContainer is null in MyLocationCameraUpdatedRunnable.");
            return;
        }
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("MylocationMarkerControllerImpl.run");
        try {
            final com.google.android.libraries.navigation.internal.oj.t tVarC = this.f23429a.f23441k.c();
            this.f23429a.f23439i.f();
            a0.a(Optional.ofNullable(null), new Consumer() { // from class: com.google.android.libraries.navigation.internal.dy.v
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.f23426a.f23429a.f23448r.n((com.google.android.libraries.navigation.internal.qo.a) obj);
                }
            }, new Runnable() { // from class: com.google.android.libraries.navigation.internal.dy.w
                @Override // java.lang.Runnable
                public final void run() {
                    this.f23427a.f23429a.f23448r.i(tVarC);
                }
            });
            synchronized (this.f23429a.f23447q) {
                try {
                    z zVar = this.f23429a;
                    zVar.f23448r.b(zVar.f23447q);
                    com.google.android.libraries.navigation.internal.ec.e eVar2 = this.f23429a.f23447q;
                    boolean z6 = false;
                    if (eVar2.f() && this.f23429a.f23447q.e(tVarC.t())) {
                        z6 = true;
                    }
                    eVar2.f23693p = z6;
                    eVar = new com.google.android.libraries.navigation.internal.ec.e(this.f23429a.f23447q);
                } catch (Throwable th) {
                    throw th;
                }
            }
            synchronized (this.f23429a) {
                try {
                    com.google.android.libraries.navigation.internal.ea.i iVar = this.f23429a.f23444n;
                    if (iVar != null) {
                        iVar.c(eVar, tVarC);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f23429a.f23441k.B.d(this);
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th3) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }
}

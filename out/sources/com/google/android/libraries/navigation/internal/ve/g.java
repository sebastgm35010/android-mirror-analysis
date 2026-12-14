package com.google.android.libraries.navigation.internal.ve;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.mk.cy;
import com.google.android.libraries.navigation.internal.to.z;
import com.google.android.libraries.navigation.internal.wf.bp;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.rc.f f37962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f37963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.tf.h f37964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.tg.a f37965d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f37967f = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f37966e = new f(this);

    public g(com.google.android.libraries.navigation.internal.rc.f fVar, Executor executor) {
        this.f37962a = fVar;
        this.f37963b = executor;
    }

    @Override // com.google.android.libraries.navigation.internal.to.z
    public final void a(com.google.android.libraries.navigation.internal.tp.a aVar) {
    }

    @Override // com.google.android.libraries.navigation.internal.to.z
    public final void aE(com.google.android.libraries.navigation.internal.tp.a aVar, com.google.android.libraries.navigation.internal.tp.a aVar2) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("NavigationEventForwarder.onNavigationUiStateChanged");
        try {
            if (this.f37967f) {
                com.google.android.libraries.navigation.internal.tf.h hVar = this.f37964c;
                ar.q(hVar);
                hVar.aE(aVar, aVar2);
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

    public final void b() {
        if (this.f37967f) {
            return;
        }
        this.f37967f = true;
        this.f37963b.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ve.e
            @Override // java.lang.Runnable
            public final void run() {
                com.google.android.libraries.navigation.internal.tf.h hVar = this.f37960a.f37964c;
                ar.q(hVar);
                com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("NavigationControllers.onNavigationStarted");
                try {
                    hVar.f36502c = true;
                    hVar.b();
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
        com.google.android.libraries.navigation.internal.tg.a aVar = this.f37965d;
        ar.q(aVar);
        bp bpVar = (bp) aVar;
        bpVar.f38334k = true;
        bpVar.f38335l.Y();
        bpVar.b();
        cy.a(bpVar.f38335l);
    }
}

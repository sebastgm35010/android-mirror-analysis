package com.google.android.libraries.navigation.internal.gh;

import android.app.Application;
import androidx.tracing.Trace;

/* JADX INFO: loaded from: classes4.dex */
public final class ad implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f24868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f24869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f24870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f24871d;

    public ad(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4) {
        this.f24868a = aVar;
        this.f24869b = aVar2;
        this.f24870c = aVar3;
        this.f24871d = aVar4;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        com.google.android.libraries.navigation.internal.mb.b bVar = (com.google.android.libraries.navigation.internal.mb.b) this.f24868a.a();
        com.google.android.libraries.navigation.internal.kc.a aVar = (com.google.android.libraries.navigation.internal.kc.a) this.f24869b.a();
        ac acVar = new ac(bVar, aVar);
        Application application = (Application) ((com.google.android.libraries.navigation.internal.ael.g) this.f24871d).f18183a;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("initNetworkStatsLogger");
        try {
            application.registerActivityLifecycleCallbacks(new ab(acVar));
            if (dVarB != null) {
                Trace.endSection();
            }
            return acVar;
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

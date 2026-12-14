package com.google.android.libraries.navigation.internal.aeu;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
final class cg implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.aer.cl f18632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ci f18633b;

    public cg(ci ciVar, com.google.android.libraries.navigation.internal.aer.cl clVar) {
        this.f18632a = clVar;
        this.f18633b = ciVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Logger logger = co.f18656a;
        Level level = Level.WARNING;
        ci ciVar = this.f18633b;
        com.google.android.libraries.navigation.internal.aer.aj ajVar = ciVar.f18638c.f18661f;
        com.google.android.libraries.navigation.internal.aer.cl clVar = this.f18632a;
        logger.logp(level, "io.grpc.internal.ManagedChannelImpl$NameResolverListener", "handleErrorInSyncContext", "[{0}] Failed to resolve name. status={1}", new Object[]{ajVar, clVar});
        cj cjVar = ciVar.f18638c.A;
        if (cjVar.f18639a.get() == co.f18660e) {
            cjVar.b(null);
        }
        co coVar = ciVar.f18638c;
        if (coVar.H != 3) {
            coVar.f18680y.b(3, "Failed to resolve name: {0}", clVar);
            ciVar.f18638c.H = 3;
        }
        cf cfVar = ciVar.f18636a;
        if (cfVar != ciVar.f18638c.f18671p) {
            return;
        }
        cfVar.f18630a.f18619b.b(clVar);
    }
}

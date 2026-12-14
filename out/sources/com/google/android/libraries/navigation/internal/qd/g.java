package com.google.android.libraries.navigation.internal.qd;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ h f33542a;

    public g(h hVar) {
        this.f33542a = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k.f33553b.name();
        h hVar = this.f33542a;
        final k kVar = hVar.f33545c;
        cg cgVar = kVar.f33557f;
        final com.google.android.libraries.navigation.internal.ps.bx bxVar = hVar.f33543a;
        cgVar.a(bxVar);
        cf cfVar = (cf) kVar.f33557f.f33521a.get(bxVar);
        long j7 = cfVar == null ? 0L : cfVar.f33518c;
        if (j7 <= 0) {
            return;
        }
        final com.google.android.libraries.navigation.internal.qe.i iVar = hVar.f33544b;
        kVar.f33561j.schedule(new Runnable() { // from class: com.google.android.libraries.navigation.internal.qd.d
            @Override // java.lang.Runnable
            public final void run() {
                k kVar2 = kVar;
                kVar2.j("ApiTileStore.scheduleFailureRetryOnBackground", kVar2.f33560i, new i(kVar2, bxVar, iVar));
            }
        }, j7 + 50, TimeUnit.MILLISECONDS);
    }
}

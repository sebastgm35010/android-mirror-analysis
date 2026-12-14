package com.google.android.libraries.navigation.internal.ze;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class al {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference f42309b = new AtomicReference(bc.f42320a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ak f42308a = new ak();

    static /* synthetic */ void b(cg cgVar, by byVar, bh bhVar, bh bhVar2, aj ajVar) {
        if (cgVar.isDone()) {
            byVar.aC(bhVar);
        } else if (bhVar2.isCancelled() && ajVar.compareAndSet(ai.NOT_RUN, ai.CANCELLED)) {
            cgVar.cancel(false);
        }
    }

    public final bh a(s sVar, Executor executor) {
        com.google.android.libraries.navigation.internal.ya.ar.q(executor);
        final aj ajVar = new aj(executor, this);
        ah ahVar = new ah(ajVar, sVar);
        final by byVar = new by();
        final bh bhVar = (bh) this.f42309b.getAndSet(byVar);
        final cg cgVar = new cg(ahVar);
        bhVar.l(cgVar, ajVar);
        final bh bhVarH = ax.h(cgVar);
        Runnable runnable = new Runnable() { // from class: com.google.android.libraries.navigation.internal.ze.ag
            @Override // java.lang.Runnable
            public final void run() {
                al.b(cgVar, byVar, bhVar, bhVarH, ajVar);
            }
        };
        ac acVar = ac.INSTANCE;
        bhVarH.l(runnable, acVar);
        cgVar.l(runnable, acVar);
        return bhVarH;
    }
}

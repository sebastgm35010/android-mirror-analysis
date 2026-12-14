package com.google.android.libraries.navigation.internal.bl;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hc.j f20555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f20556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f20557c;

    public o(com.google.android.libraries.navigation.internal.hc.j jVar, f fVar, Executor executor) {
        this.f20555a = jVar;
        this.f20556b = fVar;
        this.f20557c = executor;
    }

    public final com.google.android.libraries.navigation.internal.gs.b a(j jVar) {
        com.google.android.libraries.navigation.internal.hc.l lVarC;
        synchronized (this.f20555a) {
            this.f20555a.b().f25237a = jVar.c().f25249a;
            lVarC = this.f20555a.c();
        }
        return new e(this.f20556b.f20542a, lVarC).a(jVar.d(), jVar.b(), this.f20557c);
    }
}

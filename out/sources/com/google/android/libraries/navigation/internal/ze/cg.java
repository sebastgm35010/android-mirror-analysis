package com.google.android.libraries.navigation.internal.ze;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: loaded from: classes4.dex */
final class cg extends am implements RunnableFuture {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile bf f42362a;

    public cg(s sVar) {
        this.f42362a = new ce(this, sVar);
    }

    static cg f(Runnable runnable, Object obj) {
        return new cg(Executors.callable(runnable, obj));
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d
    protected final String am() {
        bf bfVar = this.f42362a;
        return bfVar != null ? com.google.android.libraries.navigation.internal.b.b.n(bfVar, "task=[", "]") : super.am();
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d
    protected final void b() {
        bf bfVar;
        if (p() && (bfVar = this.f42362a) != null) {
            bfVar.h();
        }
        this.f42362a = null;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        bf bfVar = this.f42362a;
        if (bfVar != null) {
            bfVar.run();
        }
        this.f42362a = null;
    }

    public cg(Callable callable) {
        this.f42362a = new cf(this, callable);
    }
}

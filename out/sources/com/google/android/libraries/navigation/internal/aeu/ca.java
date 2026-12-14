package com.google.android.libraries.navigation.internal.aeu;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class ca implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Executor f18622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ep f18623b;

    public ca(ep epVar) {
        com.google.android.libraries.navigation.internal.ya.ar.r(epVar, "executorPool");
        this.f18623b = epVar;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.concurrent.Executor] */
    final synchronized Executor a() {
        try {
            if (this.f18622a == null) {
                ?? A = this.f18623b.a();
                com.google.android.libraries.navigation.internal.ya.ar.s(A, "%s.getObject()", this.f18622a);
                this.f18622a = A;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f18622a;
    }

    final synchronized void b() {
        Executor executor = this.f18622a;
        if (executor != null) {
            this.f18623b.b(executor);
            this.f18622a = null;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        a().execute(runnable);
    }
}

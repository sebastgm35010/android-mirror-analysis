package com.google.android.libraries.navigation.internal.ze;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public final class bc implements bh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bh f42320a = new bc(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final bg f42321c = new bg(bc.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f42322b;

    public bc(Object obj) {
        this.f42322b = obj;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z6) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f42322b;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.bh
    public final void l(Runnable runnable, Executor executor) {
        com.google.android.libraries.navigation.internal.ya.ar.r(runnable, "Runnable was null.");
        com.google.android.libraries.navigation.internal.ya.ar.r(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (Exception e7) {
            f42321c.a().logp(Level.SEVERE, "com.google.common.util.concurrent.ImmediateFuture", "addListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e7);
        }
    }

    public final String toString() {
        Object obj = this.f42322b;
        return super.toString() + "[status=SUCCESS, result=[" + String.valueOf(obj) + "]]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j7, TimeUnit timeUnit) throws ExecutionException {
        com.google.android.libraries.navigation.internal.ya.ar.q(timeUnit);
        return this.f42322b;
    }
}

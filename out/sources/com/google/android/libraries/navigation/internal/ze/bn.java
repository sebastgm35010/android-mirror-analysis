package com.google.android.libraries.navigation.internal.ze;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class bn extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f42332a;

    public bn(ExecutorService executorService) {
        com.google.android.libraries.navigation.internal.ya.ar.q(executorService);
        this.f42332a = executorService;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j7, TimeUnit timeUnit) throws InterruptedException {
        return this.f42332a.awaitTermination(j7, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f42332a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return this.f42332a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return this.f42332a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        this.f42332a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final List shutdownNow() {
        return this.f42332a.shutdownNow();
    }

    public final String toString() {
        ExecutorService executorService = this.f42332a;
        return super.toString() + "[" + String.valueOf(executorService) + "]";
    }
}

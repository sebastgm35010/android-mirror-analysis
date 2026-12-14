package com.google.android.libraries.navigation.internal.ze;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
final class ao extends an {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final bh f42310a;

    public ao(bh bhVar) {
        com.google.android.libraries.navigation.internal.ya.ar.q(bhVar);
        this.f42310a = bhVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d, java.util.concurrent.Future
    public final boolean cancel(boolean z6) {
        return this.f42310a.cancel(z6);
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d, java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        return this.f42310a.get();
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f42310a.isCancelled();
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d, java.util.concurrent.Future
    public final boolean isDone() {
        return this.f42310a.isDone();
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d, com.google.android.libraries.navigation.internal.ze.bh
    public final void l(Runnable runnable, Executor executor) {
        this.f42310a.l(runnable, executor);
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d
    public final String toString() {
        return this.f42310a.toString();
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d, java.util.concurrent.Future
    public final Object get(long j7, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.f42310a.get(j7, timeUnit);
    }
}

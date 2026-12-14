package com.google.android.libraries.navigation.internal.wf;

import com.google.android.libraries.navigation.ListenableResultFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public final class m<T> extends com.google.android.libraries.navigation.internal.ze.d<T> implements ListenableResultFuture<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.uv.b f38626a;

    public m(Executor executor) {
        this.f38626a = new com.google.android.libraries.navigation.internal.uv.b(executor);
    }

    public static m e() {
        return new m(com.google.android.libraries.navigation.internal.uv.c.f37796a);
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d, java.util.concurrent.Future
    public final boolean cancel(boolean z6) {
        return this.f38626a.cancel(z6);
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d
    public final boolean d(Object obj) {
        return this.f38626a.d(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d, java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        return this.f38626a.get();
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f38626a.isCancelled();
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d, java.util.concurrent.Future
    public final boolean isDone() {
        return this.f38626a.isDone();
    }

    @Override // com.google.android.libraries.navigation.ListenableResultFuture
    public final void setOnResultListener(ListenableResultFuture.OnResultListener<T> onResultListener) {
        this.f38626a.c(new l(onResultListener));
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d, java.util.concurrent.Future
    public final Object get(long j7, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.f38626a.get(j7, timeUnit);
    }
}

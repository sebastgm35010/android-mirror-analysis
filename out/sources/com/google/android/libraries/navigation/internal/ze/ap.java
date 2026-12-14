package com.google.android.libraries.navigation.internal.ze;

import com.google.android.libraries.navigation.internal.yc.dk;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ap extends dk implements Future {
    protected ap() {
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dk
    protected /* bridge */ /* synthetic */ Object aF() {
        throw null;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z6) {
        return d().cancel(z6);
    }

    protected abstract Future d();

    @Override // java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        return d().get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return d().isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return d().isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j7, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return d().get(j7, timeUnit);
    }
}

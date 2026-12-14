package com.google.android.libraries.navigation.internal.aae;

import com.google.android.libraries.navigation.internal.aad.z;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends FutureTask {
    public b(Callable callable) {
        super(callable);
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        z.f6127a.b();
        return super.get();
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public final Object get(long j7, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        z.f6127a.b();
        return super.get(j7, timeUnit);
    }
}

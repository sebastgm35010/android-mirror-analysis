package com.google.android.libraries.navigation.internal.ze;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public final class bi extends FutureTask implements bh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final af f42329a;

    public bi(Runnable runnable) {
        super(runnable, null);
        this.f42329a = new af();
    }

    @Override // java.util.concurrent.FutureTask
    protected final void done() {
        af afVar = this.f42329a;
        synchronized (afVar) {
            try {
                if (afVar.f42289b) {
                    return;
                }
                afVar.f42289b = true;
                ae aeVar = afVar.f42288a;
                ae aeVar2 = null;
                afVar.f42288a = null;
                while (aeVar != null) {
                    ae aeVar3 = aeVar.f42286c;
                    aeVar.f42286c = aeVar2;
                    aeVar2 = aeVar;
                    aeVar = aeVar3;
                }
                while (aeVar2 != null) {
                    af.a(aeVar2.f42284a, aeVar2.f42285b);
                    aeVar2 = aeVar2.f42286c;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public final Object get(long j7, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j7);
        return nanos <= 2147483647999999999L ? super.get(j7, timeUnit) : super.get(Math.min(nanos, 2147483647999999999L), TimeUnit.NANOSECONDS);
    }

    @Override // com.google.android.libraries.navigation.internal.ze.bh
    public final void l(Runnable runnable, Executor executor) {
        com.google.android.libraries.navigation.internal.ya.ar.r(runnable, "Runnable was null.");
        com.google.android.libraries.navigation.internal.ya.ar.r(executor, "Executor was null.");
        af afVar = this.f42329a;
        synchronized (afVar) {
            try {
                if (afVar.f42289b) {
                    af.a(runnable, executor);
                } else {
                    afVar.f42288a = new ae(runnable, executor, afVar.f42288a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public bi(Callable callable) {
        super(callable);
        this.f42329a = new af();
    }
}

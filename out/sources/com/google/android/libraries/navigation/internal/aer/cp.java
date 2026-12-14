package com.google.android.libraries.navigation.internal.aer;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class cp implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f18446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Queue f18447b = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicReference f18448c = new AtomicReference();

    public cp(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f18446a = uncaughtExceptionHandler;
    }

    public final co a(Runnable runnable, long j7, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        cn cnVar = new cn(runnable);
        return new co(cnVar, scheduledExecutorService.schedule(new cm(this, cnVar, runnable), j7, timeUnit));
    }

    public final void b() {
        do {
            AtomicReference atomicReference = this.f18448c;
            Thread threadCurrentThread = Thread.currentThread();
            while (!androidx.lifecycle.e.a(atomicReference, null, threadCurrentThread)) {
                if (atomicReference.get() != null) {
                    return;
                }
            }
            while (true) {
                try {
                    Runnable runnable = (Runnable) this.f18447b.poll();
                    if (runnable == null) {
                        break;
                    }
                    try {
                        runnable.run();
                    } catch (Throwable th) {
                        this.f18446a.uncaughtException(Thread.currentThread(), th);
                    }
                } catch (Throwable th2) {
                    this.f18448c.set(null);
                    throw th2;
                }
            }
            this.f18448c.set(null);
        } while (!this.f18447b.isEmpty());
    }

    public final void c(Runnable runnable) {
        com.google.android.libraries.navigation.internal.ya.ar.r(runnable, "runnable is null");
        this.f18447b.add(runnable);
    }

    public final void d() {
        com.google.android.libraries.navigation.internal.ya.ar.l(Thread.currentThread() == this.f18448c.get(), "Not called from the SynchronizationContext");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        c(runnable);
        b();
    }
}

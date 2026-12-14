package com.google.android.libraries.navigation.internal.mz;

import android.os.Handler;
import android.os.Looper;
import com.google.android.libraries.navigation.internal.ze.ac;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.bj;
import com.google.android.libraries.navigation.internal.ze.bl;
import com.google.android.libraries.navigation.internal.ze.by;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class n extends com.google.android.libraries.navigation.internal.ze.g implements bl {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f29160c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f29161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f29162b = new Handler(Looper.getMainLooper());

    public n(com.google.android.libraries.navigation.internal.mb.b bVar) {
        this.f29161a = bVar;
    }

    public static int a(Delayed delayed, Delayed delayed2) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long delay = delayed2.getDelay(timeUnit);
        long delay2 = delayed.getDelay(timeUnit);
        if (delay > delay2) {
            return -1;
        }
        return delay == delay2 ? 0 : 1;
    }

    private final bj b(Runnable runnable, long j7, long j8, TimeUnit timeUnit, boolean z6) {
        long millis = timeUnit.toMillis(j7);
        l lVar = new l(this, runnable, millis + this.f29161a.c(), timeUnit.toMillis(j8), z6);
        this.f29162b.postDelayed(lVar, millis);
        h(lVar, lVar);
        return lVar;
    }

    private final void h(bh bhVar, final Runnable runnable) {
        bhVar.l(new Runnable() { // from class: com.google.android.libraries.navigation.internal.mz.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f29147a.f29162b.removeCallbacks(runnable);
            }
        }, ac.INSTANCE);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j7, TimeUnit timeUnit) throws InterruptedException {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.ze.g, com.google.android.libraries.navigation.internal.ze.bk
    /* JADX INFO: renamed from: d */
    public final bh submit(final Callable callable) {
        final by byVar = new by();
        this.f29162b.post(new Runnable() { // from class: com.google.android.libraries.navigation.internal.mz.k
            @Override // java.lang.Runnable
            public final void run() {
                int i7 = n.f29160c;
                by byVar2 = byVar;
                try {
                    byVar2.d(callable.call());
                } catch (Exception e7) {
                    byVar2.an(e7);
                    throw new RuntimeException(e7);
                }
            }
        });
        return byVar;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final bj schedule(Runnable runnable, long j7, TimeUnit timeUnit) {
        return schedule(Executors.callable(runnable), j7, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f29162b.post(runnable);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final bj schedule(Callable callable, long j7, TimeUnit timeUnit) {
        long millis = timeUnit.toMillis(j7);
        m mVar = new m(this, callable, this.f29161a.c() + millis);
        this.f29162b.postDelayed(mVar, millis);
        h(mVar, mVar);
        return mVar;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final bj scheduleAtFixedRate(Runnable runnable, long j7, long j8, TimeUnit timeUnit) {
        return b(runnable, j7, j8, timeUnit, true);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j7, long j8, TimeUnit timeUnit) {
        return b(runnable, j7, j8, timeUnit, false);
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.ExecutorService
    public final List shutdownNow() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.ze.g, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final /* bridge */ /* synthetic */ Future submit(Callable callable) {
        return submit(callable);
    }
}

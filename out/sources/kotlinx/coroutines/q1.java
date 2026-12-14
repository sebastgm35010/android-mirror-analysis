package kotlinx.coroutines;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes7.dex */
public final class q1 extends p1 implements w0 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final Executor f53153f0;

    public q1(Executor executor) {
        this.f53153f0 = executor;
        kotlinx.coroutines.internal.d.a(q());
    }

    private final void p(CoroutineContext coroutineContext, RejectedExecutionException rejectedExecutionException) {
        d2.c(coroutineContext, o1.a("The task was rejected", rejectedExecutionException));
    }

    private final ScheduledFuture s(ScheduledExecutorService scheduledExecutorService, Runnable runnable, CoroutineContext coroutineContext, long j7) {
        try {
            return scheduledExecutorService.schedule(runnable, j7, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e7) {
            p(coroutineContext, e7);
            return null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Executor executorQ = q();
        ExecutorService executorService = executorQ instanceof ExecutorService ? (ExecutorService) executorQ : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // kotlinx.coroutines.j0
    public void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        try {
            Executor executorQ = q();
            c.a();
            executorQ.execute(runnable);
        } catch (RejectedExecutionException e7) {
            c.a();
            p(coroutineContext, e7);
            d1.b().dispatch(coroutineContext, runnable);
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof q1) && ((q1) obj).q() == q();
    }

    public int hashCode() {
        return System.identityHashCode(q());
    }

    @Override // kotlinx.coroutines.w0
    public void k(long j7, p pVar) {
        Executor executorQ = q();
        ScheduledExecutorService scheduledExecutorService = executorQ instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorQ : null;
        ScheduledFuture scheduledFutureS = scheduledExecutorService != null ? s(scheduledExecutorService, new u2(this, pVar), pVar.getF48726b(), j7) : null;
        if (scheduledFutureS != null) {
            d2.g(pVar, scheduledFutureS);
        } else {
            s0.f53156j0.k(j7, pVar);
        }
    }

    @Override // kotlinx.coroutines.w0
    public f1 m(long j7, Runnable runnable, CoroutineContext coroutineContext) {
        Executor executorQ = q();
        ScheduledExecutorService scheduledExecutorService = executorQ instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorQ : null;
        ScheduledFuture scheduledFutureS = scheduledExecutorService != null ? s(scheduledExecutorService, runnable, coroutineContext, j7) : null;
        return scheduledFutureS != null ? new e1(scheduledFutureS) : s0.f53156j0.m(j7, runnable, coroutineContext);
    }

    public Executor q() {
        return this.f53153f0;
    }

    @Override // kotlinx.coroutines.j0
    public String toString() {
        return q().toString();
    }
}

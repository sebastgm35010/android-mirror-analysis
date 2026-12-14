package com.google.android.libraries.navigation.internal.io;

import androidx.annotation.CallSuper;
import androidx.core.view.ViewCompat;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ya.bx;
import com.google.android.libraries.navigation.internal.yc.cg;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.bj;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends AbstractExecutorService implements bl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f26608b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f26612f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ScheduledExecutorService f26613g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final AtomicInteger f26609c = new AtomicInteger();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConcurrentLinkedQueue f26610d = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final CountDownLatch f26614h = new CountDownLatch(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f26611e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private er f26615i = null;

    public final class a extends com.google.android.libraries.navigation.internal.ze.d implements RunnableScheduledFuture, bj {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final AtomicLong f26616a = new AtomicLong();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Callable f26617b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f26618c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final b f26619d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final com.google.android.libraries.navigation.internal.mb.b f26620e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f26621f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f26622g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final long f26623h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final long f26624i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final AtomicLong f26625j;

        public a(Callable callable, boolean z6, b bVar) {
            this(callable, z6, bVar, 0L, 0L, 0L, TimeUnit.NANOSECONDS);
        }

        final long a() {
            AtomicLong atomicLong = this.f26625j;
            return atomicLong != null ? atomicLong.get() : this.f26624i;
        }

        @Override // com.google.android.libraries.navigation.internal.ze.d
        protected final void b() {
            this.f26617b = null;
            this.f26619d.m(this);
        }

        final void c() {
            ar.q(this.f26625j);
            long j7 = this.f26623h;
            if (j7 > 0) {
                this.f26625j.addAndGet(j7);
            } else {
                this.f26625j.set(this.f26620e.d() - j7);
            }
            try {
                this.f26619d.k(this);
            } catch (RejectedExecutionException unused) {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(699)).s("Repeating task rejected on  %s", this.f26619d);
            }
        }

        @Override // java.lang.Comparable
        public final /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
            Delayed delayed2 = delayed;
            if (delayed2 instanceof a) {
                a aVar = (a) delayed2;
                return cg.f39791b.d(a(), aVar.a()).d(this.f26621f, aVar.f26621f).a();
            }
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            return Long.compare(getDelay(timeUnit), delayed2.getDelay(timeUnit));
        }

        @Override // java.util.concurrent.Delayed
        public final long getDelay(TimeUnit timeUnit) {
            return timeUnit.convert(a() - this.f26620e.d(), TimeUnit.NANOSECONDS);
        }

        @Override // java.util.concurrent.RunnableScheduledFuture
        public final boolean isPeriodic() {
            return this.f26623h != 0;
        }

        @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
        public final void run() {
            Callable callable = this.f26617b;
            if (callable == null || isDone()) {
                return;
            }
            a();
            int i7 = m.f26648a;
            try {
                Object objCall = callable.call();
                if (!isPeriodic() || isDone()) {
                    d(objCall);
                } else {
                    c();
                }
            } catch (Throwable th) {
                an(th);
                if (this.f26618c) {
                    return;
                }
                bx.c(th);
                throw new RuntimeException("Task<> Exception on " + this.f26619d.toString(), th);
            }
        }

        public a(Callable callable, boolean z6, b bVar, long j7, long j8, long j9, TimeUnit timeUnit) {
            Callable callableC;
            long j10;
            long j11;
            long j12;
            if (j7 != 0) {
                callableC = callable;
                j10 = j7;
                j11 = j8;
                j12 = j9;
            } else if (j8 != 0) {
                callableC = callable;
                j11 = j8;
                j12 = j9;
                j10 = 0;
            } else if (j9 == 0) {
                callableC = com.google.android.libraries.navigation.internal.xw.f.c(callable);
                j10 = 0;
                j11 = 0;
                j12 = 0;
            } else {
                callableC = callable;
                j12 = j9;
                j10 = 0;
                j11 = 0;
            }
            this.f26617b = callableC;
            this.f26618c = z6;
            this.f26619d = bVar;
            com.google.android.libraries.navigation.internal.mb.b bVar2 = bVar.f26608b;
            this.f26620e = bVar2;
            this.f26621f = f26616a.getAndIncrement();
            int i7 = m.f26648a;
            this.f26622g = null;
            ar.b(j11 >= 0, "'period' must not be negative");
            ar.b(j12 >= 0, "'delay' must not be negative");
            ar.b(j12 == 0 || j11 == 0, "One of 'delay' or 'period' must be zero.");
            long nanos = timeUnit.toNanos(j11 <= 0 ? -j12 : j11);
            this.f26623h = nanos;
            long jD = bVar2.d() + timeUnit.toNanos(Math.max(0L, j10));
            this.f26624i = jD;
            this.f26625j = nanos != 0 ? new AtomicLong(jD) : null;
        }
    }

    public b(String str, int i7, com.google.android.libraries.navigation.internal.mb.b bVar, ScheduledExecutorService scheduledExecutorService) {
        this.f26612f = str;
        this.f26607a = i7;
        this.f26608b = bVar;
        this.f26613g = scheduledExecutorService;
    }

    protected c a() {
        return null;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j7, TimeUnit timeUnit) throws InterruptedException {
        return this.f26614h.await(j7, timeUnit);
    }

    final b b(String str, int i7, ap apVar) {
        ScheduledExecutorService scheduledExecutorService = this.f26613g;
        i iVar = new i(str, i7, this, this.f26608b, scheduledExecutorService == null ? this : scheduledExecutorService, apVar);
        synchronized (this.f26609c) {
            try {
                if (isShutdown()) {
                    throw new IllegalStateException("Can't delegate to shut down Executor '" + this.f26612f + "'.");
                }
                this.f26610d.add(iVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return iVar;
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    /* JADX INFO: renamed from: c */
    public final bh submit(Runnable runnable) {
        return (bh) super.submit(runnable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    /* JADX INFO: renamed from: d */
    public final bh submit(Callable callable) {
        return (bh) super.submit(callable);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* JADX INFO: renamed from: e */
    public final bj schedule(Runnable runnable, long j7, TimeUnit timeUnit) {
        return schedule(Executors.callable(runnable), j7, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (isShutdown()) {
            throw new RejectedExecutionException("execute() on shut down Executor: ".concat(String.valueOf(this.f26612f)));
        }
        h(runnable instanceof a ? (a) runnable : new a(Executors.callable(runnable), false, this));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* JADX INFO: renamed from: f */
    public final bj schedule(Callable callable, long j7, TimeUnit timeUnit) {
        return p(callable, j7, 0L, 0L, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* JADX INFO: renamed from: g */
    public final bj scheduleAtFixedRate(Runnable runnable, long j7, long j8, TimeUnit timeUnit) {
        return p(Executors.callable(runnable), j7, j8, 0L, timeUnit);
    }

    protected abstract void h(a aVar);

    protected final void i() {
        if (n(NTLMConstants.FLAG_UNIDENTIFIED_8, 16777216)) {
            this.f26614h.countDown();
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return (this.f26609c.get() & ViewCompat.MEASURED_STATE_MASK) >= 33554432;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return (this.f26609c.get() & ViewCompat.MEASURED_STATE_MASK) == 50331648;
    }

    @CallSuper
    protected void j() {
    }

    public final void k(final a aVar) {
        if (this.f26613g != null) {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            long delay = aVar.getDelay(timeUnit);
            if (delay > 0) {
                synchronized (this.f26609c) {
                    try {
                        if (isShutdown()) {
                            throw new RejectedExecutionException("Delayed task on shut down Executor: " + this.f26612f);
                        }
                        this.f26611e.put(aVar, this.f26613g.schedule(new Runnable() { // from class: com.google.android.libraries.navigation.internal.io.a
                            @Override // java.lang.Runnable
                            public final void run() {
                                b bVar = this.f26557a;
                                AtomicInteger atomicInteger = bVar.f26609c;
                                b.a aVar2 = aVar;
                                synchronized (atomicInteger) {
                                    try {
                                        if (((ScheduledFuture) bVar.f26611e.remove(aVar2)) != null && !aVar2.isDone()) {
                                            bVar.h(aVar2);
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            }
                        }, delay, timeUnit));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            }
        }
        if (isShutdown()) {
            throw new RejectedExecutionException("Immeditate task on shut down Executor: ".concat(String.valueOf(this.f26612f)));
        }
        h(aVar);
    }

    public final void l() {
        synchronized (this.f26609c) {
            try {
                if (n(0, 16777216)) {
                    em emVar = new em();
                    while (true) {
                        ExecutorService executorService = (ExecutorService) this.f26610d.poll();
                        if (executorService == null) {
                            break;
                        } else {
                            emVar.j(executorService.shutdownNow());
                        }
                    }
                    ar.k(n(16777216, 16777216));
                    for (a aVar : this.f26611e.keySet()) {
                        if (m(aVar) && !aVar.isDone()) {
                            emVar.h(aVar);
                        }
                    }
                    this.f26615i = emVar.g();
                    j();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean m(a aVar) {
        ScheduledFuture scheduledFuture;
        if (this.f26613g == null || (scheduledFuture = (ScheduledFuture) this.f26611e.remove(aVar)) == null) {
            return false;
        }
        scheduledFuture.cancel(false);
        return true;
    }

    protected final boolean n(int i7, int i8) {
        int i9;
        ar.a((i7 & ViewCompat.MEASURED_STATE_MASK) <= 50331648);
        do {
            i9 = this.f26609c.get();
            if ((i9 & ViewCompat.MEASURED_STATE_MASK) != i7) {
                return false;
            }
        } while (!this.f26609c.compareAndSet(i9, i9 + i8));
        return true;
    }

    @Override // java.util.concurrent.AbstractExecutorService
    protected final /* bridge */ /* synthetic */ RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        return new a(Executors.callable(runnable, obj), true, this);
    }

    public final b o(String str) {
        return b(str, 1, null);
    }

    protected final bj p(Callable callable, long j7, long j8, long j9, TimeUnit timeUnit) {
        a aVar = new a(callable, true, this, j7, j8, j9, timeUnit);
        k(aVar);
        return aVar;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j7, long j8, TimeUnit timeUnit) {
        return p(Executors.callable(runnable), j7, 0L, j8, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    @CallSuper
    public void shutdown() {
        l();
    }

    @Override // java.util.concurrent.ExecutorService
    @CallSuper
    public List shutdownNow() {
        er erVar;
        synchronized (this.f26609c) {
            l();
            erVar = this.f26615i;
            ar.q(erVar);
            this.f26615i = lr.f40142a;
        }
        return erVar;
    }

    public final String toString() {
        c cVarA = a();
        if (cVarA == null) {
            return String.format(Locale.ENGLISH, "%s@%x[%s]", getClass().getSimpleName(), Integer.valueOf(hashCode()), this.f26612f);
        }
        return String.format(Locale.ENGLISH, "%s@%x[%s %d/%d/%dq%d]", getClass().getSimpleName(), Integer.valueOf(hashCode()), this.f26612f, Integer.valueOf(cVarA.f26626a), Integer.valueOf(cVarA.f26627b), Integer.valueOf(cVarA.f26628c), Integer.valueOf(cVarA.f26629d));
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final /* bridge */ /* synthetic */ Future submit(Runnable runnable, Object obj) {
        return (bh) super.submit(runnable, obj);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    protected final /* synthetic */ RunnableFuture newTaskFor(Callable callable) {
        return new a(callable, true, this);
    }
}

package kotlinx.coroutines;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class s0 extends k1 implements Runnable {

    @Nullable
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final s0 f53156j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final long f53157k0;

    static {
        Long l6;
        s0 s0Var = new s0();
        f53156j0 = s0Var;
        j1.A(s0Var, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l6 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l6 = 1000L;
        }
        f53157k0 = timeUnit.toNanos(l6.longValue());
    }

    private s0() {
    }

    private final synchronized boolean A0() {
        if (z0()) {
            return false;
        }
        debugStatus = 1;
        notifyAll();
        return true;
    }

    private final void B0() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    private final synchronized void w0() {
        if (z0()) {
            debugStatus = 3;
            q0();
            notifyAll();
        }
    }

    private final synchronized Thread x0() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    private final boolean y0() {
        return debugStatus == 4;
    }

    private final boolean z0() {
        int i7 = debugStatus;
        return i7 == 2 || i7 == 3;
    }

    @Override // kotlinx.coroutines.l1
    protected Thread f0() {
        Thread thread = _thread;
        return thread == null ? x0() : thread;
    }

    @Override // kotlinx.coroutines.l1
    protected void g0(long j7, k1.c cVar) {
        B0();
    }

    @Override // kotlinx.coroutines.k1
    public void l0(Runnable runnable) {
        if (y0()) {
            B0();
        }
        super.l0(runnable);
    }

    @Override // kotlinx.coroutines.k1, kotlinx.coroutines.w0
    public f1 m(long j7, Runnable runnable, CoroutineContext coroutineContext) {
        return t0(j7, runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zO0;
        a3.f52808a.d(this);
        c.a();
        try {
            if (!A0()) {
                if (zO0) {
                    return;
                } else {
                    return;
                }
            }
            long j7 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jD = D();
                if (jD == Long.MAX_VALUE) {
                    c.a();
                    long jNanoTime = System.nanoTime();
                    if (j7 == Long.MAX_VALUE) {
                        j7 = f53157k0 + jNanoTime;
                    }
                    long j8 = j7 - jNanoTime;
                    if (j8 <= 0) {
                        if (zO0) {
                            return;
                        } else {
                            return;
                        }
                    }
                    jD = kotlin.ranges.d.k(jD, j8);
                } else {
                    j7 = Long.MAX_VALUE;
                }
                if (jD > 0) {
                    if (z0()) {
                        if (zO0) {
                            return;
                        } else {
                            return;
                        }
                    } else {
                        c.a();
                        LockSupport.parkNanos(this, jD);
                    }
                }
            }
        } finally {
            _thread = null;
            w0();
            c.a();
            if (!o0()) {
                f0();
            }
        }
    }

    @Override // kotlinx.coroutines.k1, kotlinx.coroutines.j1
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }
}

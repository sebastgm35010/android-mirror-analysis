package h3;

import android.os.Handler;
import android.os.Looper;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Hashtable;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static b f47771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static ThreadPoolExecutor f47772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Handler f47773f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final AtomicInteger f47774g = new AtomicInteger(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ThreadFactory f47775h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Thread.UncaughtExceptionHandler f47776i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ThreadPoolExecutor f47777j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f47778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Hashtable f47779b = new Hashtable();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicInteger f47780c = new AtomicInteger(1);

    public class a implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "CBThreadPool #" + b.f47774g.getAndIncrement());
            thread.setUncaughtExceptionHandler(b.f47776i);
            return thread;
        }
    }

    /* JADX INFO: renamed from: h3.b$b, reason: collision with other inner class name */
    public static class C0214b extends ThreadPoolExecutor {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f47781b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private static final int f47782f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private static final BlockingQueue f47783g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private static C0214b f47784h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private static ThreadLocal f47785i0;

        static {
            int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
            f47781b = iAvailableProcessors;
            f47782f0 = iAvailableProcessors;
            f47783g0 = new LinkedBlockingQueue(128);
            f47785i0 = new ThreadLocal();
        }

        private C0214b(int i7, int i8, long j7, TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactory threadFactory) {
            super(i7, i8, j7, timeUnit, (BlockingQueue<Runnable>) blockingQueue, threadFactory);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static synchronized C0214b b() {
            try {
                if (f47784h0 == null) {
                    f47784h0 = new C0214b(f47782f0, Integer.MAX_VALUE, 10L, TimeUnit.SECONDS, f47783g0, b.f47775h);
                }
            } catch (Throwable th) {
                throw th;
            }
            return f47784h0;
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public void afterExecute(Runnable runnable, Throwable th) {
            super.afterExecute(runnable, th);
            Long l6 = (Long) f47785i0.get();
            long jCurrentTimeMillis = System.currentTimeMillis() - (l6 == null ? 0L : l6.longValue());
            if (jCurrentTimeMillis > 50) {
                String string = runnable.toString();
                if (runnable instanceof h) {
                    throw null;
                }
                L.e("CBThreadPoolExecutor", string + "  cost:" + jCurrentTimeMillis);
            }
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public void beforeExecute(Thread thread, Runnable runnable) {
            super.beforeExecute(thread, runnable);
            f47785i0.set(Long.valueOf(System.currentTimeMillis()));
        }
    }

    static {
        a aVar = new a();
        f47775h = aVar;
        f47776i = new Thread.UncaughtExceptionHandler() { // from class: h3.a
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                b.f(thread, th);
            }
        };
        f47777j = new ThreadPoolExecutor(1, 128, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), aVar);
    }

    private b() {
        f47772e = C0214b.b();
    }

    public static synchronized b e() {
        try {
            if (f47771d == null) {
                f47771d = new b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f47771d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f(Thread thread, Throwable th) {
        if ((th instanceof SocketTimeoutException) || (th instanceof UnknownHostException)) {
            th.printStackTrace();
        } else {
            L.e("CBThreadPoolExecutor", thread, th);
        }
    }

    private static synchronized Handler g() {
        try {
            if (f47773f == null) {
                f47773f = new Handler(Looper.getMainLooper());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f47773f;
    }

    public static boolean h() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public static void i(Runnable runnable) {
        j(runnable, 0L);
    }

    public static void j(Runnable runnable, long j7) {
        if (j7 > 0) {
            g().postDelayed(runnable, j7);
        } else if (h()) {
            runnable.run();
        } else {
            if (g().post(runnable)) {
                return;
            }
            L.ps("CBThreadPoolExecutor", "runOnMainThread post fail!");
        }
    }

    public static void k(Runnable runnable) {
        l(runnable, false);
    }

    private static void l(Runnable runnable, boolean z6) {
        if (h() || z6) {
            e().d(runnable);
        } else {
            runnable.run();
        }
    }

    public void d(Runnable runnable) {
        StringBuilder sb;
        if (f47772e.isShutdown()) {
            sb = new StringBuilder("drop by (sThreadPoolExecutor.isShutdown()) exit:");
        } else if (f47772e.isTerminating()) {
            sb = new StringBuilder("drop by (sThreadPoolExecutor.isTerminating()) exit:");
        } else if (f47772e.isTerminated()) {
            sb = new StringBuilder("drop by (sThreadPoolExecutor.isTerminated()) exit:");
        } else {
            if (!this.f47778a) {
                try {
                    int activeCount = f47772e.getActiveCount();
                    if (activeCount > 0) {
                        L.v("CBThreadPoolExecutor", "ActiveCount:" + activeCount + ",execute:" + runnable);
                    }
                    f47772e.execute(runnable);
                    return;
                } catch (Throwable th) {
                    L.e("CBThreadPoolExecutor", th);
                    return;
                }
            }
            sb = new StringBuilder("drop by (isApplicationExit) exit:");
        }
        sb.append(runnable);
        L.e("CBThreadPoolExecutor", sb.toString());
    }
}

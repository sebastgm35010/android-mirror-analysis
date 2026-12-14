package net.easyconn.carman;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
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
public class j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static j f55516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static ThreadPoolExecutor f55517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Handler f55518f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Handler f55519g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AtomicInteger f55520h = new AtomicInteger(1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ThreadFactory f55521i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Thread.UncaughtExceptionHandler f55522j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final ThreadPoolExecutor f55523k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f55524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Hashtable f55525b = new Hashtable();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicInteger f55526c = new AtomicInteger(1);

    class a implements ThreadFactory {
        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "CBThreadPool #" + j.f55520h.getAndIncrement());
            thread.setUncaughtExceptionHandler(j.f55522j);
            return thread;
        }
    }

    class b extends Handler {
        b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void dispatchMessage(Message message) {
            if (message.what <= 0) {
                super.dispatchMessage(message);
                return;
            }
            Runnable runnable = (Runnable) message.obj;
            j jVarI = j.i();
            jVarI.f55525b.remove(runnable);
            jVarI.f(runnable);
        }
    }

    private static class c extends ThreadPoolExecutor {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f55527b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private static final int f55528f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private static final BlockingQueue f55529g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private static c f55530h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private static ThreadLocal f55531i0;

        static {
            int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
            f55527b = iAvailableProcessors;
            f55528f0 = iAvailableProcessors;
            f55529g0 = new LinkedBlockingQueue(128);
            f55531i0 = new ThreadLocal();
        }

        private c(int i7, int i8, long j7, TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactory threadFactory) {
            super(i7, i8, j7, timeUnit, (BlockingQueue<Runnable>) blockingQueue, threadFactory);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static synchronized c b() {
            try {
                if (f55530h0 == null) {
                    f55530h0 = new c(f55528f0, Integer.MAX_VALUE, 10L, TimeUnit.SECONDS, f55529g0, j.f55521i);
                }
            } catch (Throwable th) {
                throw th;
            }
            return f55530h0;
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        protected void afterExecute(Runnable runnable, Throwable th) {
            super.afterExecute(runnable, th);
            Long l6 = (Long) f55531i0.get();
            long jCurrentTimeMillis = System.currentTimeMillis() - (l6 == null ? 0L : l6.longValue());
            if (jCurrentTimeMillis > 50) {
                String string = runnable.toString();
                if (runnable instanceof b2) {
                    string = ((b2) runnable).a();
                }
                L.e("CBThreadPoolExecutor", string + "  cost:" + jCurrentTimeMillis);
            }
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        protected void beforeExecute(Thread thread, Runnable runnable) {
            super.beforeExecute(thread, runnable);
            f55531i0.set(Long.valueOf(System.currentTimeMillis()));
        }
    }

    static {
        a aVar = new a();
        f55521i = aVar;
        f55522j = new Thread.UncaughtExceptionHandler() { // from class: net.easyconn.carman.i
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                j.k(thread, th);
            }
        };
        f55523k = new ThreadPoolExecutor(1, 128, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), aVar);
    }

    private j() {
        f55517e = c.b();
    }

    private static synchronized Handler e() {
        try {
            if (f55519g == null) {
                HandlerThread handlerThread = new HandlerThread("DelayHandler");
                handlerThread.start();
                f55519g = new b(handlerThread.getLooper());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f55519g;
    }

    public static synchronized j i() {
        try {
            if (f55516d == null) {
                f55516d = new j();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f55516d;
    }

    public static boolean j() {
        return i().f55524a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k(Thread thread, Throwable th) {
        if ((th instanceof SocketTimeoutException) || (th instanceof UnknownHostException)) {
            th.printStackTrace();
        } else {
            L.e("CBThreadPoolExecutor", thread, th);
        }
    }

    private static synchronized Handler l() {
        try {
            if (f55518f == null) {
                f55518f = new Handler(Looper.getMainLooper());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f55518f;
    }

    public static boolean m() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public static void o(Runnable runnable) {
        l().removeCallbacks(runnable);
    }

    public static void p(Runnable runnable) {
        q(runnable, 0L);
    }

    public static void q(Runnable runnable, long j7) {
        if (j7 > 0) {
            l().postDelayed(runnable, j7);
        } else if (m()) {
            runnable.run();
        } else {
            if (l().post(runnable)) {
                return;
            }
            L.ps("CBThreadPoolExecutor", "runOnMainThread post fail!");
        }
    }

    public static void r(Runnable runnable) {
        t(runnable, true);
    }

    public static void s(Runnable runnable) {
        t(runnable, false);
    }

    private static void t(Runnable runnable, boolean z6) {
        if (m()) {
            i().f(runnable);
        } else if (z6) {
            i().f(runnable);
        } else {
            runnable.run();
        }
    }

    public void f(Runnable runnable) {
        if (f55517e.isShutdown()) {
            L.e("CBThreadPoolExecutor", "drop by (sThreadPoolExecutor.isShutdown()) exit:" + runnable);
            return;
        }
        if (f55517e.isTerminating()) {
            L.e("CBThreadPoolExecutor", "drop by (sThreadPoolExecutor.isTerminating()) exit:" + runnable);
            return;
        }
        if (f55517e.isTerminated()) {
            L.e("CBThreadPoolExecutor", "drop by (sThreadPoolExecutor.isTerminated()) exit:" + runnable);
            return;
        }
        if (this.f55524a) {
            L.e("CBThreadPoolExecutor", "drop by (isApplicationExit) exit:" + runnable);
            return;
        }
        try {
            int activeCount = f55517e.getActiveCount();
            if (activeCount > 0) {
                L.v("CBThreadPoolExecutor", "ActiveCount:" + activeCount + ",execute:" + runnable);
            }
            f55517e.execute(runnable);
        } catch (Throwable th) {
            L.e("CBThreadPoolExecutor", th);
        }
    }

    public void g(Runnable runnable, int i7) {
        if (i7 <= 0) {
            f(runnable);
            return;
        }
        Handler handlerE = e();
        Message messageObtainMessage = handlerE.obtainMessage(this.f55526c.getAndIncrement(), runnable);
        this.f55525b.put(runnable, Integer.valueOf(messageObtainMessage.what));
        handlerE.sendMessageDelayed(messageObtainMessage, i7);
    }

    public void h(Runnable runnable) {
        if (f55517e.isShutdown() || f55517e.isTerminating() || f55517e.isTerminated() || this.f55524a) {
            L.e("CBThreadPoolExecutor", "drop by exit:" + runnable);
            return;
        }
        if (f55517e.getActiveCount() < f55517e.getCorePoolSize()) {
            f(runnable);
            return;
        }
        L.d("CBThreadPoolExecutor", "start new Thread!");
        Thread thread = new Thread(runnable, "CBThreadPool##");
        thread.setUncaughtExceptionHandler(f55522j);
        thread.start();
    }

    public void n(Runnable runnable) {
        Integer num = (Integer) this.f55525b.get(runnable);
        if (num != null) {
            e().removeMessages(num.intValue());
        }
    }
}

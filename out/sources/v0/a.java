package v0;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes7.dex */
public class a extends Thread {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static a f60347g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static ExecutorService f60348h0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f60345b = Logger.getLogger(a.class.getName());

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final ThreadFactory f60346f0 = new ThreadFactoryC0369a();

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static int f60349i0 = 0;

    /* JADX INFO: renamed from: v0.a$a, reason: collision with other inner class name */
    static class ThreadFactoryC0369a implements ThreadFactory {
        ThreadFactoryC0369a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            a unused = a.f60347g0 = new a(runnable, null);
            a.f60347g0.setName("EventThread");
            a.f60347g0.setDaemon(Thread.currentThread().isDaemon());
            return a.f60347g0;
        }
    }

    static class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f60350b;

        b(Runnable runnable) {
            this.f60350b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f60350b.run();
                synchronized (a.class) {
                    try {
                        a.e();
                        if (a.f60349i0 == 0) {
                            a.f60348h0.shutdown();
                            ExecutorService unused = a.f60348h0 = null;
                            a unused2 = a.f60347g0 = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                try {
                    a.f60345b.log(Level.SEVERE, "Task threw exception", th2);
                    throw th2;
                } catch (Throwable th3) {
                    synchronized (a.class) {
                        try {
                            a.e();
                            if (a.f60349i0 == 0) {
                                a.f60348h0.shutdown();
                                ExecutorService unused3 = a.f60348h0 = null;
                                a unused4 = a.f60347g0 = null;
                            }
                            throw th3;
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
            }
        }
    }

    /* synthetic */ a(Runnable runnable, ThreadFactoryC0369a threadFactoryC0369a) {
        this(runnable);
    }

    static /* synthetic */ int e() {
        int i7 = f60349i0;
        f60349i0 = i7 - 1;
        return i7;
    }

    public static void i(Runnable runnable) {
        if (j()) {
            runnable.run();
        } else {
            k(runnable);
        }
    }

    public static boolean j() {
        return Thread.currentThread() == f60347g0;
    }

    public static void k(Runnable runnable) {
        ExecutorService executorService;
        synchronized (a.class) {
            try {
                f60349i0++;
                if (f60348h0 == null) {
                    f60348h0 = Executors.newSingleThreadExecutor(f60346f0);
                }
                executorService = f60348h0;
            } catch (Throwable th) {
                throw th;
            }
        }
        executorService.execute(new b(runnable));
    }

    private a(Runnable runnable) {
        super(runnable);
    }
}

package com.huawei.hms.hatool;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class o0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static o0 f43457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static o0 f43458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static o0 f43459d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ThreadPoolExecutor f43460a = new ThreadPoolExecutor(0, 1, 60000, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(5000), new b());

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Runnable f43461a;

        public a(Runnable runnable) {
            this.f43461a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = this.f43461a;
            if (runnable != null) {
                try {
                    runnable.run();
                } catch (Exception unused) {
                    y.e("hmsSdk", "InnerTask : Exception has happened,From internal operations!");
                }
            }
        }
    }

    public static class b implements ThreadFactory {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final AtomicInteger f43462d = new AtomicInteger(1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ThreadGroup f43463a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicInteger f43464b = new AtomicInteger(1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f43465c;

        public b() {
            SecurityManager securityManager = System.getSecurityManager();
            this.f43463a = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
            this.f43465c = "FormalHASDK-base-" + f43462d.getAndIncrement();
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(this.f43463a, runnable, this.f43465c + this.f43464b.getAndIncrement(), 0L);
        }
    }

    static {
        new o0();
        new o0();
        f43457b = new o0();
        f43458c = new o0();
        f43459d = new o0();
    }

    public static o0 a() {
        return f43459d;
    }

    public static o0 b() {
        return f43458c;
    }

    public static o0 c() {
        return f43457b;
    }

    public void a(n0 n0Var) {
        try {
            this.f43460a.execute(new a(n0Var));
        } catch (RejectedExecutionException unused) {
            y.e("hmsSdk", "addToQueue() Exception has happened!Form rejected execution");
        }
    }
}

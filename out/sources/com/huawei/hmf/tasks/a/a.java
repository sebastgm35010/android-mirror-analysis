package com.huawei.hmf.tasks.a;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f43020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f43021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a f43022c = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f43023e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f43024d = new ExecutorC0149a(0);

    /* JADX INFO: renamed from: com.huawei.hmf.tasks.a.a$a, reason: collision with other inner class name */
    static class ExecutorC0149a implements Executor {
        private ExecutorC0149a() {
        }

        /* synthetic */ ExecutorC0149a(byte b7) {
            this();
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f43023e = iAvailableProcessors;
        f43020a = iAvailableProcessors + 1;
        f43021b = (iAvailableProcessors * 2) + 1;
    }

    public static ExecutorService a() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(f43020a, f43021b, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    public static Executor b() {
        return f43022c.f43024d;
    }
}

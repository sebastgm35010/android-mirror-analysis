package com.umeng.analytics.pro;

import com.umeng.commonsdk.debug.UMRTLog;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes7.dex */
public class av {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f45980a = "UMExecutor";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile ScheduledThreadPoolExecutor f45981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ThreadFactory f45982c = new ThreadFactory() { // from class: com.umeng.analytics.pro.av.1

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f45983a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ccg-" + this.f45983a.incrementAndGet());
        }
    };

    private static ScheduledThreadPoolExecutor a() {
        if (f45981b == null) {
            synchronized (av.class) {
                try {
                    if (f45981b == null) {
                        f45981b = new ScheduledThreadPoolExecutor(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors(), 4)), f45982c);
                        f45981b.setKeepAliveTime(3L, TimeUnit.SECONDS);
                        f45981b.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f45981b;
    }

    public static void a(Runnable runnable, long j7, TimeUnit timeUnit) {
        try {
            a().schedule(runnable, j7, timeUnit);
        } catch (Throwable th) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "schedule error:" + th.getMessage());
        }
    }
}

package com.huawei.hianalytics.mn.no.a.op;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class no {
    private ThreadPoolExecutor mn = new ThreadPoolExecutor(0, 1, 60000, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(5000));
    private static no qr = new no();
    private static no pq = new no();

    /* JADX INFO: renamed from: no, reason: collision with root package name */
    private static no f42967no = new no();
    private static no op = new no();

    static class mn implements Runnable {
        private Runnable mn;

        public mn(Runnable runnable) {
            this.mn = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = this.mn;
            if (runnable != null) {
                try {
                    runnable.run();
                } catch (Exception unused) {
                    com.huawei.hianalytics.mn.no.qr.mn.op("TaskThread", "InnerTask : Exception has happened,From internal operations!");
                }
            }
        }
    }

    private no() {
    }

    public static no mn() {
        return f42967no;
    }

    public static no no() {
        return op;
    }

    public void mn(com.huawei.hianalytics.mn.no.a.op.mn mnVar) {
        try {
            this.mn.execute(new mn(mnVar));
        } catch (RejectedExecutionException unused) {
            com.huawei.hianalytics.mn.no.qr.mn.op("TaskThread", "addToQueue() Exception has happened!Form rejected execution");
        }
    }
}

package com.umeng.commonsdk.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f47152e = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f47153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f47154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f47155c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private HandlerThread f47157f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Handler f47158g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f47156d = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Handler.Callback f47159h = new Handler.Callback() { // from class: com.umeng.commonsdk.utils.a.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            synchronized (a.this) {
                try {
                    if (a.this.f47156d) {
                        return true;
                    }
                    long jElapsedRealtime = a.this.f47155c - SystemClock.elapsedRealtime();
                    if (jElapsedRealtime <= 0) {
                        a.this.c();
                        if (a.this.f47157f != null) {
                            a.this.f47157f.quit();
                        }
                    } else if (jElapsedRealtime < a.this.f47154b) {
                        a.this.f47158g.sendMessageDelayed(a.this.f47158g.obtainMessage(1), jElapsedRealtime);
                    } else {
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        a.this.a(jElapsedRealtime);
                        long jElapsedRealtime3 = (jElapsedRealtime2 + a.this.f47154b) - SystemClock.elapsedRealtime();
                        while (jElapsedRealtime3 < 0) {
                            jElapsedRealtime3 += a.this.f47154b;
                        }
                        a.this.f47158g.sendMessageDelayed(a.this.f47158g.obtainMessage(1), jElapsedRealtime3);
                    }
                    return false;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    public a(long j7, long j8) {
        this.f47153a = j7;
        this.f47154b = j8;
        if (d()) {
            this.f47158g = new Handler(this.f47159h);
            return;
        }
        HandlerThread handlerThread = new HandlerThread("CountDownTimerThread");
        this.f47157f = handlerThread;
        handlerThread.start();
        this.f47158g = new Handler(this.f47157f.getLooper(), this.f47159h);
    }

    public abstract void a(long j7);

    public abstract void c();

    private boolean d() {
        return Looper.getMainLooper().getThread().equals(Thread.currentThread());
    }

    public final synchronized void a() {
        this.f47156d = true;
        this.f47158g.removeMessages(1);
    }

    public final synchronized a b() {
        this.f47156d = false;
        if (this.f47153a <= 0) {
            c();
            return this;
        }
        this.f47155c = SystemClock.elapsedRealtime() + this.f47153a;
        Handler handler = this.f47158g;
        handler.sendMessage(handler.obtainMessage(1));
        return this;
    }
}

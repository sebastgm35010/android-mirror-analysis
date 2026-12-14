package com.google.android.libraries.navigation.internal.c;

import android.os.SystemClock;
import com.google.android.libraries.navigation.internal.b.ad;
import com.google.android.libraries.navigation.internal.b.x;
import com.google.android.libraries.navigation.internal.b.y;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements Future, y, x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f21484a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f21485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ad f21486c;

    private final synchronized Object c(Long l6) throws ExecutionException, InterruptedException, TimeoutException {
        try {
            if (this.f21486c != null) {
                throw new ExecutionException(this.f21486c);
            }
            if (!this.f21484a) {
                if (l6 == null) {
                    while (!isDone()) {
                        wait(0L);
                    }
                } else if (l6.longValue() > 0) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    long jLongValue = l6.longValue() + jUptimeMillis;
                    while (!isDone() && jUptimeMillis < jLongValue) {
                        wait(jLongValue - jUptimeMillis);
                        jUptimeMillis = SystemClock.uptimeMillis();
                    }
                }
                if (this.f21486c != null) {
                    throw new ExecutionException(this.f21486c);
                }
                if (!this.f21484a) {
                    throw new TimeoutException();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f21485b;
    }

    @Override // com.google.android.libraries.navigation.internal.b.x
    public final synchronized void a(ad adVar) {
        this.f21486c = adVar;
        notifyAll();
    }

    @Override // com.google.android.libraries.navigation.internal.b.y
    public final synchronized void b(Object obj) {
        this.f21484a = true;
        this.f21485b = obj;
        notifyAll();
    }

    @Override // java.util.concurrent.Future
    public final synchronized boolean cancel(boolean z6) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        try {
            return c(null);
        } catch (TimeoutException e7) {
            throw new AssertionError(e7);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final synchronized boolean isDone() {
        return this.f21484a || this.f21486c != null;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j7, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return c(Long.valueOf(TimeUnit.MILLISECONDS.convert(j7, timeUnit)));
    }
}

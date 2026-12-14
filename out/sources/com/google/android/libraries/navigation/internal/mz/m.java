package com.google.android.libraries.navigation.internal.mz;

import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ze.bj;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class m extends com.google.android.libraries.navigation.internal.ze.d implements Runnable, bj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ n f29157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Callable f29158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f29159c;

    public m(n nVar, Callable callable, long j7) {
        this.f29157a = nVar;
        this.f29158b = callable;
        this.f29159c = j7;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Delayed delayed) {
        return n.a(this, delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return Math.max(0L, TimeUnit.MILLISECONDS.convert(this.f29159c - this.f29157a.f29161a.c(), timeUnit));
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (isDone()) {
            return;
        }
        try {
            Callable callable = this.f29158b;
            ar.q(callable);
            this.f29158b = null;
            d(callable.call());
        } catch (Throwable th) {
            an(th);
            throw new RuntimeException(th);
        }
    }
}

package com.google.android.libraries.navigation.internal.mz;

import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ze.bj;
import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
final class l extends com.google.android.libraries.navigation.internal.ze.d implements Runnable, bj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final long f29151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f29152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f29153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final AtomicLong f29154d = new AtomicLong(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Runnable f29155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ n f29156f;

    public l(n nVar, Runnable runnable, long j7, long j8, boolean z6) {
        this.f29156f = nVar;
        this.f29155e = runnable;
        this.f29151a = j7;
        this.f29152b = j8;
        this.f29153c = z6;
    }

    private final long f() {
        return Math.max(0L, ((this.f29154d.get() * this.f29152b) + this.f29151a) - this.f29156f.f29161a.c());
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Delayed delayed) {
        return n.a(this, delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return timeUnit.convert(f(), TimeUnit.MILLISECONDS);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (isDone()) {
            return;
        }
        this.f29154d.incrementAndGet();
        try {
            Runnable runnable = this.f29155e;
            ar.q(runnable);
            runnable.run();
            if (this.f29153c) {
                n nVar = this.f29156f;
                nVar.f29162b.postDelayed(this, f());
            } else {
                n nVar2 = this.f29156f;
                nVar2.f29162b.postDelayed(this, this.f29152b);
            }
        } catch (Throwable th) {
            this.f29155e = null;
            an(th);
        }
    }
}

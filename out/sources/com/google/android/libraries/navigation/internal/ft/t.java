package com.google.android.libraries.navigation.internal.ft;

import com.google.android.libraries.navigation.internal.ya.ar;
import j$.time.Instant;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f24507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f24508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f24509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f24510d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f24512f = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f24511e = 0;

    public t(Executor executor, c cVar) {
        this.f24509c = executor;
        this.f24507a = cVar;
    }

    public final synchronized void a() {
        this.f24512f = 3;
        notifyAll();
    }

    public final synchronized void b() {
        this.f24512f = 1;
        notifyAll();
    }

    public final synchronized void c(final f fVar) {
        ar.k(!this.f24510d);
        ar.k(!this.f24508b);
        this.f24510d = true;
        this.f24509c.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ft.s
            @Override // java.lang.Runnable
            public final void run() {
                f fVar2 = fVar;
                t tVar = this.f24505a;
                try {
                    tVar.f24507a.a(tVar);
                    synchronized (tVar) {
                        tVar.f24508b = true;
                        tVar.notifyAll();
                    }
                    fVar2.f(tVar);
                } catch (Throwable th) {
                    fVar2.f(tVar);
                    throw th;
                }
            }
        });
    }

    public final synchronized void d() {
        this.f24508b = true;
        notifyAll();
    }

    public final synchronized boolean e() {
        while (!this.f24508b && this.f24512f == 3) {
            try {
                wait();
            } catch (InterruptedException unused) {
                return false;
            }
        }
        return !this.f24508b;
    }

    public final synchronized void f() {
        try {
            this.f24511e++;
            if (this.f24512f == 2) {
                this.f24512f = 3;
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void g() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (!this.f24508b) {
            long epochMilli = 1000 - Instant.now().minusMillis(jCurrentTimeMillis).toEpochMilli();
            if (epochMilli <= 0) {
                break;
            }
            try {
                wait(epochMilli);
            } catch (InterruptedException e7) {
                throw new RuntimeException(e7);
            }
        }
    }
}

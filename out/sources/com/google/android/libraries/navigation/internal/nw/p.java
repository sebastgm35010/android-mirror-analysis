package com.google.android.libraries.navigation.internal.nw;

import com.google.android.libraries.navigation.internal.nu.an;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
abstract class p implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final an f29681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ q f29682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicInteger f29683c = new AtomicInteger(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f29684d = false;

    public p(q qVar, an anVar) {
        this.f29682b = qVar;
        this.f29681a = anVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nw.l
    public final an a() {
        ar.k(!this.f29684d);
        ar.k(this.f29683c.get() > 0);
        return this.f29681a;
    }

    @Override // com.google.android.libraries.navigation.internal.nw.l
    public final void b() {
        synchronized (this.f29682b) {
            try {
                ar.k(!this.f29684d);
                if (this.f29683c.decrementAndGet() == 0) {
                    this.f29682b.f29685a.k(this.f29681a);
                    this.f29684d = true;
                    c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected abstract void c();

    public final void d() {
        ar.k(!this.f29684d);
        ar.k(this.f29683c.incrementAndGet() > 1);
    }
}

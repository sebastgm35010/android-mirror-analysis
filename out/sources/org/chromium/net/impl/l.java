package org.chromium.net.impl;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes8.dex */
public final class l implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f59432b;

    private static final class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Runnable f59433b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private Thread f59434f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private e6.i f59435g0;

        @Override // java.lang.Runnable
        public void run() {
            if (Thread.currentThread() == this.f59434f0) {
                this.f59435g0 = new e6.i();
            } else {
                this.f59433b.run();
            }
        }

        private a(Runnable runnable, Thread thread) {
            this.f59433b = runnable;
            this.f59434f0 = thread;
        }
    }

    public l(Executor executor) {
        this.f59432b = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        a aVar = new a(runnable, Thread.currentThread());
        this.f59432b.execute(aVar);
        if (aVar.f59435g0 != null) {
            throw aVar.f59435g0;
        }
        aVar.f59434f0 = null;
    }
}

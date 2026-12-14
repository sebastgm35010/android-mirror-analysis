package com.google.android.libraries.navigation.internal.mz;

import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
final class p implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f29164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f29165b = new AtomicBoolean();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f29166c;

    public p(com.google.android.libraries.navigation.internal.aei.a aVar) {
        this.f29164a = aVar;
    }

    final void a() {
        if (!this.f29165b.compareAndSet(false, true) || ((Set) this.f29164a.a()).isEmpty()) {
            return;
        }
        this.f29166c = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        try {
            for (Thread.UncaughtExceptionHandler uncaughtExceptionHandler : (Set) this.f29164a.a()) {
                try {
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                } catch (RuntimeException unused) {
                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(763)).s("Uncaught exception handler failed: %s", uncaughtExceptionHandler);
                }
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.f29166c;
            if (uncaughtExceptionHandler2 != null) {
                uncaughtExceptionHandler2.uncaughtException(thread, th);
            }
        } catch (Throwable th2) {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler3 = this.f29166c;
            if (uncaughtExceptionHandler3 != null) {
                uncaughtExceptionHandler3.uncaughtException(thread, th);
            }
            throw th2;
        }
    }
}

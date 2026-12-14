package com.google.android.libraries.navigation.internal.aeu;

import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
final class bx implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ co f18615a;

    public bx(co coVar) {
        this.f18615a = coVar;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        co.f18656a.logp(Level.SEVERE, "io.grpc.internal.ManagedChannelImpl$3", "uncaughtException", "[" + String.valueOf(this.f18615a.f18661f) + "] Uncaught exception in the SynchronizationContext. Panic!", th);
        co coVar = this.f18615a;
        if (coVar.f18672q) {
            return;
        }
        coVar.f18672q = true;
        coVar.c(true);
        coVar.g(false);
        coVar.h(new bw(th));
        coVar.A.b(null);
        coVar.f18680y.a(4, "PANIC! Entering TRANSIENT_FAILURE");
        coVar.f18667l.a(com.google.android.libraries.navigation.internal.aer.r.TRANSIENT_FAILURE);
    }
}

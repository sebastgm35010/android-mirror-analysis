package com.google.android.libraries.navigation.internal.aeu;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class bs implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f18610a = Logger.getLogger(bs.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Runnable f18611b;

    public bs(Runnable runnable) {
        this.f18611b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f18611b.run();
        } catch (Throwable th) {
            f18610a.logp(Level.SEVERE, "io.grpc.internal.LogExceptionRunnable", "run", "Exception while executing runnable ".concat(String.valueOf(this.f18611b)), th);
            com.google.android.libraries.navigation.internal.ya.bx.c(th);
            throw new AssertionError(th);
        }
    }

    public final String toString() {
        return "LogExceptionRunnable(" + String.valueOf(this.f18611b) + ")";
    }
}

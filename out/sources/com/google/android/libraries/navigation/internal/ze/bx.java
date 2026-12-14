package com.google.android.libraries.navigation.internal.ze;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes4.dex */
public final class bx implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bg f42340a = new bg(bx.class);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f42344e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Deque f42341b = new ArrayDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f42343d = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f42342c = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final bw f42345f = new bw(this);

    public bx(Executor executor) {
        com.google.android.libraries.navigation.internal.ya.ar.q(executor);
        this.f42344e = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        com.google.android.libraries.navigation.internal.ya.ar.q(runnable);
        synchronized (this.f42341b) {
            int i7 = this.f42343d;
            if (i7 != 4 && i7 != 3) {
                long j7 = this.f42342c;
                bv bvVar = new bv(runnable);
                this.f42341b.add(bvVar);
                this.f42343d = 2;
                try {
                    this.f42344e.execute(this.f42345f);
                    if (this.f42343d != 2) {
                        return;
                    }
                    synchronized (this.f42341b) {
                        try {
                            if (this.f42342c == j7 && this.f42343d == 2) {
                                this.f42343d = 3;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    synchronized (this.f42341b) {
                        try {
                            int i8 = this.f42343d;
                            boolean z6 = false;
                            if ((i8 == 1 || i8 == 2) && this.f42341b.removeLastOccurrence(bvVar)) {
                                z6 = true;
                            }
                            if (!(th2 instanceof RejectedExecutionException) || z6) {
                                throw th2;
                            }
                            return;
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            }
            this.f42341b.add(runnable);
        }
    }

    public final String toString() {
        Executor executor = this.f42344e;
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + String.valueOf(executor) + "}";
    }
}

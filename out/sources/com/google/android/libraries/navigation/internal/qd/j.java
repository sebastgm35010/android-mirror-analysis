package com.google.android.libraries.navigation.internal.qd;

import androidx.tracing.Trace;

/* JADX INFO: loaded from: classes4.dex */
final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f33549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f33550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f33551c;

    public j(k kVar, String str, Runnable runnable) {
        this.f33550b = kVar;
        this.f33549a = str;
        this.f33551c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b(this.f33549a);
        try {
            this.f33550b.f33554c.lock();
            try {
                this.f33551c.run();
                this.f33550b.f33554c.unlock();
                if (dVarB != null) {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                this.f33550b.f33554c.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }
}

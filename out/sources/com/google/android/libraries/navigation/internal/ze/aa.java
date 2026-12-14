package com.google.android.libraries.navigation.internal.ze;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes4.dex */
abstract class aa extends bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f42279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ab f42280b;

    public aa(ab abVar, Executor executor) {
        this.f42280b = abVar;
        com.google.android.libraries.navigation.internal.ya.ar.q(executor);
        this.f42279a = executor;
    }

    public abstract void c(Object obj);

    @Override // com.google.android.libraries.navigation.internal.ze.bf
    public final void d(Throwable th) {
        this.f42280b.f42281b = null;
        if (th instanceof ExecutionException) {
            this.f42280b.an(((ExecutionException) th).getCause());
        } else if (th instanceof CancellationException) {
            this.f42280b.cancel(false);
        } else {
            this.f42280b.an(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ze.bf
    public final void e(Object obj) {
        this.f42280b.f42281b = null;
        c(obj);
    }

    final void f() {
        try {
            this.f42279a.execute(this);
        } catch (RejectedExecutionException e7) {
            this.f42280b.an(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ze.bf
    public final boolean g() {
        return this.f42280b.isDone();
    }
}

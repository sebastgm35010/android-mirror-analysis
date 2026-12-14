package com.google.android.libraries.navigation.internal.ze;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
final class aj extends AtomicReference implements Executor, Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    al f42301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Executor f42302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Runnable f42303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Thread f42304d;

    public aj(Executor executor, al alVar) {
        super(ai.NOT_RUN);
        this.f42302b = executor;
        this.f42301a = alVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (get() == ai.CANCELLED) {
            this.f42302b = null;
            this.f42301a = null;
            return;
        }
        this.f42304d = Thread.currentThread();
        try {
            al alVar = this.f42301a;
            Objects.requireNonNull(alVar);
            ak akVar = alVar.f42308a;
            if (akVar.f42305a == this.f42304d) {
                this.f42301a = null;
                com.google.android.libraries.navigation.internal.ya.ar.k(akVar.f42306b == null);
                akVar.f42306b = runnable;
                Executor executor = this.f42302b;
                Objects.requireNonNull(executor);
                akVar.f42307c = executor;
                this.f42302b = null;
            } else {
                Executor executor2 = this.f42302b;
                Objects.requireNonNull(executor2);
                this.f42302b = null;
                this.f42303c = runnable;
                executor2.execute(this);
            }
        } finally {
            this.f42304d = null;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Executor executor;
        Thread threadCurrentThread = Thread.currentThread();
        if (threadCurrentThread != this.f42304d) {
            Runnable runnable = this.f42303c;
            Objects.requireNonNull(runnable);
            this.f42303c = null;
            runnable.run();
            return;
        }
        ak akVar = new ak();
        akVar.f42305a = threadCurrentThread;
        al alVar = this.f42301a;
        Objects.requireNonNull(alVar);
        alVar.f42308a = akVar;
        this.f42301a = null;
        try {
            Runnable runnable2 = this.f42303c;
            Objects.requireNonNull(runnable2);
            this.f42303c = null;
            runnable2.run();
            while (true) {
                Runnable runnable3 = akVar.f42306b;
                if (runnable3 == null || (executor = akVar.f42307c) == null) {
                    break;
                }
                akVar.f42306b = null;
                akVar.f42307c = null;
                executor.execute(runnable3);
            }
            akVar.f42305a = null;
        } catch (Throwable th) {
            akVar.f42305a = null;
            throw th;
        }
    }
}

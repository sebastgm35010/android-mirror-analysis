package com.google.android.libraries.navigation.internal.ze;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes4.dex */
final class bm implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Executor f42330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ d f42331b;

    public bm(Executor executor, d dVar) {
        this.f42330a = executor;
        this.f42331b = dVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        try {
            this.f42330a.execute(runnable);
        } catch (RejectedExecutionException e7) {
            this.f42331b.an(e7);
        }
    }
}

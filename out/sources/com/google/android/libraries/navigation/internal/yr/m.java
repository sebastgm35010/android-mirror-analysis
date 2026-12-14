package com.google.android.libraries.navigation.internal.yr;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes4.dex */
final class m implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Executor f40628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ q f40629b;

    public m(q qVar, Executor executor) {
        this.f40628a = executor;
        this.f40629b = qVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        try {
            this.f40628a.execute(runnable);
        } catch (RejectedExecutionException e7) {
            this.f40629b.an(e7);
        }
    }
}

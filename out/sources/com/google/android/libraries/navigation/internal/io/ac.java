package com.google.android.libraries.navigation.internal.io;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class ac extends ThreadPoolExecutor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ad f26565a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac(ad adVar, int i7, int i8, TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactory threadFactory) {
        super(i7, i8, 5000L, timeUnit, (BlockingQueue<Runnable>) blockingQueue, threadFactory);
        this.f26565a = adVar;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected final void beforeExecute(Thread thread, Runnable runnable) {
        ad.q(this.f26565a.f26568g, this);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected final void terminated() {
        this.f26565a.i();
    }
}

package com.google.android.libraries.navigation.internal.wa;

import com.google.android.libraries.navigation.internal.gb.d;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.wc.b f38194a;

    public c() {
        this((ThreadFactory) null);
    }

    public final synchronized void a(d dVar) {
        this.f38194a.b(dVar);
    }

    public final synchronized void b(d dVar) {
        this.f38194a.c(dVar);
    }

    public c(ScheduledExecutorService scheduledExecutorService) {
        new com.google.android.libraries.navigation.internal.wc.a(scheduledExecutorService);
        this.f38194a = new com.google.android.libraries.navigation.internal.wc.b(scheduledExecutorService);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(ThreadFactory threadFactory) {
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        if (threadFactory == null) {
            scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        } else {
            scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(threadFactory);
        }
        this(scheduledExecutorServiceNewSingleThreadScheduledExecutor);
    }
}

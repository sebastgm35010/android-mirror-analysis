package com.google.android.libraries.navigation.internal.ze;

import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class bq extends bn implements bl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ScheduledExecutorService f42335a;

    public bq(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        com.google.android.libraries.navigation.internal.ya.ar.q(scheduledExecutorService);
        this.f42335a = scheduledExecutorService;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* JADX INFO: renamed from: e */
    public final bj schedule(Runnable runnable, long j7, TimeUnit timeUnit) {
        ScheduledExecutorService scheduledExecutorService = this.f42335a;
        cg cgVarF = cg.f(runnable, null);
        return new bo(cgVarF, scheduledExecutorService.schedule(cgVarF, j7, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* JADX INFO: renamed from: f */
    public final bj schedule(Callable callable, long j7, TimeUnit timeUnit) {
        cg cgVar = new cg(callable);
        return new bo(cgVar, this.f42335a.schedule(cgVar, j7, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    /* JADX INFO: renamed from: g */
    public final bj scheduleAtFixedRate(Runnable runnable, long j7, long j8, TimeUnit timeUnit) {
        bp bpVar = new bp(runnable);
        return new bo(bpVar, this.f42335a.scheduleAtFixedRate(bpVar, j7, j8, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j7, long j8, TimeUnit timeUnit) {
        bp bpVar = new bp(runnable);
        return new bo(bpVar, this.f42335a.scheduleWithFixedDelay(bpVar, j7, j8, timeUnit));
    }
}

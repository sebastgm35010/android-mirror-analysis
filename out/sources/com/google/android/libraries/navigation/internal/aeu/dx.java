package com.google.android.libraries.navigation.internal.aeu;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class dx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f18790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f18791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f18792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f18793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f18794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ScheduledFuture f18795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.bm f18796g;

    public dx(Runnable runnable, Executor executor, ScheduledExecutorService scheduledExecutorService, com.google.android.libraries.navigation.internal.ya.bm bmVar) {
        this.f18792c = runnable;
        this.f18791b = executor;
        this.f18790a = scheduledExecutorService;
        this.f18796g = bmVar;
        bmVar.d();
    }

    public final long a() {
        return this.f18796g.a(TimeUnit.NANOSECONDS);
    }
}

package com.google.android.libraries.navigation.internal.wb;

import com.google.android.libraries.navigation.internal.gb.d;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f38196b = "b";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f38197a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f38198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ScheduledExecutorService f38199d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ScheduledFuture f38200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f38201f;

    public b(ScheduledExecutorService scheduledExecutorService, int i7) {
        this.f38199d = scheduledExecutorService;
        this.f38201f = new a(this);
        this.f38198c = i7;
        this.f38197a = new HashSet();
    }

    private final synchronized void d() {
        if (this.f38200e != null || this.f38197a.isEmpty()) {
            return;
        }
        this.f38200e = this.f38199d.scheduleAtFixedRate(this.f38201f, 0L, this.f38198c, TimeUnit.MILLISECONDS);
    }

    private final synchronized void e() {
        if (this.f38200e == null || !this.f38197a.isEmpty()) {
            return;
        }
        this.f38200e.cancel(true);
        this.f38200e = null;
    }

    public abstract Object a();

    public final synchronized void b(d dVar) {
        com.google.android.libraries.navigation.internal.wy.a.a(dVar != null);
        this.f38197a.add(dVar);
        d();
    }

    public final synchronized void c(d dVar) {
        com.google.android.libraries.navigation.internal.wy.a.a(dVar != null);
        if (this.f38197a.remove(dVar)) {
            e();
        }
    }

    public b(ThreadFactory threadFactory, int i7) {
        this(Executors.newSingleThreadScheduledExecutor(), i7);
    }
}

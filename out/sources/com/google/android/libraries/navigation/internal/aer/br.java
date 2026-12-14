package com.google.android.libraries.navigation.internal.aer;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class br {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cd f18382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final cp f18383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final bx f18384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ScheduledExecutorService f18385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Executor f18386f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final g f18387g;

    public br(Integer num, cd cdVar, cp cpVar, bx bxVar, ScheduledExecutorService scheduledExecutorService, g gVar, Executor executor) {
        com.google.android.libraries.navigation.internal.ya.ar.r(num, "defaultPort not set");
        this.f18381a = num.intValue();
        com.google.android.libraries.navigation.internal.ya.ar.r(cdVar, "proxyDetector not set");
        this.f18382b = cdVar;
        com.google.android.libraries.navigation.internal.ya.ar.r(cpVar, "syncContext not set");
        this.f18383c = cpVar;
        com.google.android.libraries.navigation.internal.ya.ar.r(bxVar, "serviceConfigParser not set");
        this.f18384d = bxVar;
        this.f18385e = scheduledExecutorService;
        this.f18387g = gVar;
        this.f18386f = executor;
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarC = com.google.android.libraries.navigation.internal.ya.al.b(this).c("defaultPort", this.f18381a);
        akVarC.g("proxyDetector", this.f18382b);
        akVarC.g("syncContext", this.f18383c);
        akVarC.g("serviceConfigParser", this.f18384d);
        akVarC.g("scheduledExecutorService", this.f18385e);
        akVarC.g("channelLogger", this.f18387g);
        akVarC.g("executor", this.f18386f);
        akVarC.g("overrideAuthority", null);
        return akVarC.toString();
    }
}

package com.google.android.libraries.navigation.internal.aer;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes4.dex */
public final class co {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cn f18444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledFuture f18445b;

    public co(cn cnVar, ScheduledFuture scheduledFuture) {
        this.f18444a = cnVar;
        com.google.android.libraries.navigation.internal.ya.ar.r(scheduledFuture, "future");
        this.f18445b = scheduledFuture;
    }

    public final void a() {
        this.f18444a.f18442b = true;
        this.f18445b.cancel(false);
    }

    public final boolean b() {
        cn cnVar = this.f18444a;
        return (cnVar.f18443c || cnVar.f18442b) ? false : true;
    }
}

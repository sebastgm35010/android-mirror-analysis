package com.google.android.libraries.navigation.internal.ze;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class cd extends am {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public bh f42356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ScheduledFuture f42357b;

    public cd(bh bhVar) {
        com.google.android.libraries.navigation.internal.ya.ar.q(bhVar);
        this.f42356a = bhVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d
    protected final String am() {
        bh bhVar = this.f42356a;
        ScheduledFuture scheduledFuture = this.f42357b;
        if (bhVar == null) {
            return null;
        }
        String strN = com.google.android.libraries.navigation.internal.b.b.n(bhVar, "inputFuture=[", "]");
        if (scheduledFuture == null) {
            return strN;
        }
        long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
        if (delay <= 0) {
            return strN;
        }
        return strN + ", remaining delay=[" + delay + " ms]";
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d
    protected final void b() {
        o(this.f42356a);
        ScheduledFuture scheduledFuture = this.f42357b;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f42356a = null;
        this.f42357b = null;
    }
}

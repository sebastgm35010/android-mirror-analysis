package com.google.android.libraries.navigation.internal.ow;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class bz implements Runnable, com.google.android.libraries.navigation.internal.qi.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f30478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ze.by f30479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f30480c;

    public bz(Executor executor, com.google.android.libraries.navigation.internal.ze.by byVar, int i7) {
        com.google.android.libraries.navigation.internal.ya.ar.d(i7 > 0, "BackgroundBarrier given a count <= 0: %s", i7);
        this.f30478a = executor;
        this.f30479b = byVar;
        this.f30480c = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.qi.g
    public final void a(com.google.android.libraries.navigation.internal.qi.k kVar) {
        int i7;
        synchronized (this) {
            i7 = this.f30480c - 1;
            this.f30480c = i7;
        }
        if (i7 == 0) {
            this.f30478a.execute(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f30479b.d(null);
    }
}

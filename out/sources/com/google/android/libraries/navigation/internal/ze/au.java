package com.google.android.libraries.navigation.internal.ze;

import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes4.dex */
public final class au implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    bh f42314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Future f42315b;

    public au(bh bhVar, Future future) {
        this.f42314a = bhVar;
        this.f42315b = future;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ax.n(this.f42314a, this.f42315b);
        this.f42314a = null;
        this.f42315b = null;
    }
}

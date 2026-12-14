package com.google.android.libraries.navigation.internal.xw;

import com.google.android.libraries.navigation.internal.xt.ak;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f39414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Runnable f39415b;

    public e(Runnable runnable) {
        this.f39414a = new AtomicReference(ak.e(runnable));
        this.f39415b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((Runnable) this.f39414a.getAndSet(this.f39415b)).run();
    }
}

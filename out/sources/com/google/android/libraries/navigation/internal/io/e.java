package com.google.android.libraries.navigation.internal.io;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Runnable f26632a;

    public e(Runnable runnable) {
        this.f26632a = runnable;
    }

    public final void a() {
        this.f26632a = null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.f26632a;
        if (runnable == null) {
            return;
        }
        runnable.run();
    }
}

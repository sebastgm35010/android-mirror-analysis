package com.google.android.libraries.navigation.internal.ze;

/* JADX INFO: loaded from: classes4.dex */
final class bv implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Runnable f42337a;

    public bv(Runnable runnable) {
        this.f42337a = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f42337a.run();
    }

    public final String toString() {
        return this.f42337a.toString();
    }
}

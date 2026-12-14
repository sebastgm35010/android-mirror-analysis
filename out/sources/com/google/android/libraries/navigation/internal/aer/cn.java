package com.google.android.libraries.navigation.internal.aer;

/* JADX INFO: loaded from: classes4.dex */
final class cn implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Runnable f18441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f18442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f18443c;

    public cn(Runnable runnable) {
        this.f18441a = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f18442b) {
            return;
        }
        this.f18443c = true;
        this.f18441a.run();
    }
}

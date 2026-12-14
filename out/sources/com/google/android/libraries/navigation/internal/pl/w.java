package com.google.android.libraries.navigation.internal.pl;

/* JADX INFO: loaded from: classes4.dex */
final class w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Runnable f32044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Runnable f32045b;

    public w(Runnable runnable) {
        this.f32044a = runnable;
        this.f32045b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f32044a.run();
    }
}

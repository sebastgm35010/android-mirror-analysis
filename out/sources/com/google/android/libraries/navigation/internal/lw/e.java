package com.google.android.libraries.navigation.internal.lw;

/* JADX INFO: loaded from: classes4.dex */
final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ o f28574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ f f28575b;

    public e(f fVar, o oVar) {
        this.f28574a = oVar;
        this.f28575b = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f28575b.f28576a) {
            this.f28575b.f28577b.a(this.f28574a);
        }
    }
}

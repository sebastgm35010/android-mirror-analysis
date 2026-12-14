package com.google.android.libraries.navigation.internal.ow;

/* JADX INFO: loaded from: classes4.dex */
public final class gn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f30815a;

    public gn(com.google.android.libraries.navigation.internal.aei.a aVar) {
        this.f30815a = aVar;
    }

    public final synchronized void a(Runnable runnable) {
        ((com.google.android.libraries.geo.mapcore.renderer.ax) this.f30815a.a()).l(runnable);
    }

    public final void b() {
        ((com.google.android.libraries.geo.mapcore.renderer.ax) this.f30815a.a()).o();
    }

    public final void c(Runnable runnable) {
        ((com.google.android.libraries.geo.mapcore.renderer.ax) this.f30815a.a()).p(runnable);
    }

    public final synchronized void d(Runnable runnable) {
        ((com.google.android.libraries.geo.mapcore.renderer.ax) this.f30815a.a()).r(runnable);
    }

    public final synchronized void e(Runnable runnable) {
        ((com.google.android.libraries.geo.mapcore.renderer.ax) this.f30815a.a()).v(runnable);
    }

    public final synchronized void f() {
        ((com.google.android.libraries.geo.mapcore.renderer.ax) this.f30815a.a()).u();
    }
}

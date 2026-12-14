package com.google.android.libraries.navigation.internal.hb;

/* JADX INFO: loaded from: classes4.dex */
final class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ e6.c f25683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ n f25684b;

    public l(n nVar, e6.c cVar) {
        this.f25683a = cVar;
        this.f25684b = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f25684b.f25686a.an(com.google.android.libraries.navigation.internal.hf.b.a(this.f25683a));
        this.f25684b.f25687b.b();
    }
}

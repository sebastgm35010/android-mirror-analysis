package com.google.android.libraries.navigation.internal.gz;

/* JADX INFO: loaded from: classes4.dex */
final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ e6.c f25581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ e f25582b;

    public d(e eVar, e6.c cVar) {
        this.f25581a = cVar;
        this.f25582b = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f25582b.f25583a.an(com.google.android.libraries.navigation.internal.hf.b.a(this.f25581a));
    }
}

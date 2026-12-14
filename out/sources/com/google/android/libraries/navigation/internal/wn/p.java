package com.google.android.libraries.navigation.internal.wn;

/* JADX INFO: loaded from: classes4.dex */
final class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ e6.c f38758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ s f38759b;

    public p(s sVar, e6.c cVar) {
        this.f38758a = cVar;
        this.f38759b = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f38759b.f38762a.an(com.google.android.libraries.navigation.internal.hf.b.a(this.f38758a));
    }
}

package com.google.android.libraries.navigation.internal.b;

/* JADX INFO: loaded from: classes4.dex */
final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ t f20386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ e f20387b;

    public d(e eVar, t tVar) {
        this.f20386a = tVar;
        this.f20387b = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f20387b.f20389a.put(this.f20386a);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}

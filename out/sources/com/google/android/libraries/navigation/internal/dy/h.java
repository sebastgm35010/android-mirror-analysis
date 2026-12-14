package com.google.android.libraries.navigation.internal.dy;

/* JADX INFO: loaded from: classes4.dex */
final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.pu.a f23347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ i f23348b;

    public h(i iVar, com.google.android.libraries.navigation.internal.pu.a aVar) {
        this.f23347a = aVar;
        this.f23348b = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar = this.f23348b.f23349a;
        if (kVar.f23360j == null) {
            return;
        }
        kVar.e(this.f23347a);
    }
}

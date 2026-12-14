package com.google.android.libraries.navigation.internal.aeu;

/* JADX INFO: loaded from: classes4.dex */
final class dw implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ dx f18789a;

    public dw(dx dxVar) {
        this.f18789a = dxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dx dxVar = this.f18789a;
        dxVar.f18791b.execute(new dv(dxVar));
    }
}

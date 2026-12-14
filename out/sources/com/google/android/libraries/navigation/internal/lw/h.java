package com.google.android.libraries.navigation.internal.lw;

import com.google.android.libraries.navigation.internal.kz.ba;

/* JADX INFO: loaded from: classes4.dex */
final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ o f28579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ i f28580b;

    public h(i iVar, o oVar) {
        this.f28579a = oVar;
        this.f28580b = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f28580b.f28581a) {
            j jVar = this.f28580b.f28582b;
            Exception excB = this.f28579a.b();
            ba.j(excB);
            jVar.a(excB);
        }
    }
}

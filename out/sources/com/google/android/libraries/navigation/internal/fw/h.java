package com.google.android.libraries.navigation.internal.fw;

/* JADX INFO: loaded from: classes4.dex */
final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ i f24539a;

    public h(i iVar) {
        this.f24539a = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f24539a) {
            i iVar = this.f24539a;
            iVar.f24544e = false;
            iVar.f24543d.run();
        }
    }
}

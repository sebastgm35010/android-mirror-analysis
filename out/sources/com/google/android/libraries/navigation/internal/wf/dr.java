package com.google.android.libraries.navigation.internal.wf;

/* JADX INFO: loaded from: classes4.dex */
final class dr implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ds f38409a;

    public dr(ds dsVar) {
        this.f38409a = dsVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ds dsVar = this.f38409a;
        dsVar.f38410a = true;
        dsVar.j();
    }
}

package com.google.android.libraries.navigation.internal.wf;

/* JADX INFO: loaded from: classes4.dex */
final class ec implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f38438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ed f38439b;

    public ec(ed edVar, int i7) {
        this.f38438a = i7;
        this.f38439b = edVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.libraries.navigation.internal.vg.d dVarA = this.f38439b.f38440a.bj().a(com.google.android.libraries.navigation.internal.aav.b.NAVIGATION_SERVICE_READY);
        ed edVar = this.f38439b;
        edVar.f38441b.c(edVar.f38440a, this.f38438a);
        dVarA.b(this.f38438a);
    }
}

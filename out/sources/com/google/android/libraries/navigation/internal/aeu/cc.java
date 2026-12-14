package com.google.android.libraries.navigation.internal.aeu;

/* JADX INFO: loaded from: classes4.dex */
final class cc implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ co f18625a;

    public cc(co coVar) {
        this.f18625a = coVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        co coVar = this.f18625a;
        if (coVar.f18671p == null) {
            return;
        }
        coVar.g(true);
        coVar.f18675t.d(null);
        coVar.f18680y.a(2, "Entering IDLE state");
        coVar.f18667l.a(com.google.android.libraries.navigation.internal.aer.r.IDLE);
        ax axVar = coVar.F;
        Object[] objArr = {coVar.f18674s, coVar.f18675t};
        for (int i7 = 0; i7 < 2; i7++) {
            if (axVar.f18558a.contains(objArr[i7])) {
                coVar.d();
                return;
            }
        }
    }
}

package com.google.android.libraries.navigation.internal.so;

/* JADX INFO: loaded from: classes4.dex */
final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c f35931a;

    public b(c cVar) {
        this.f35931a = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c cVar = this.f35931a;
        if (cVar.f35939g) {
            cVar.e();
            c cVar2 = this.f35931a;
            cVar2.f35935c.postDelayed(cVar2.f35947o, 1000L);
        }
    }
}

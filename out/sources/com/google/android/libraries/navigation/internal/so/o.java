package com.google.android.libraries.navigation.internal.so;

/* JADX INFO: loaded from: classes4.dex */
final class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ p f35995a;

    public o(p pVar) {
        this.f35995a = pVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.libraries.navigation.internal.ua.d dVar = this.f35995a.f36011p;
        if (dVar != null) {
            dVar.c();
            this.f35995a.a();
        }
    }
}

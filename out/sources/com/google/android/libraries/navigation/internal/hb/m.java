package com.google.android.libraries.navigation.internal.hb;

/* JADX INFO: loaded from: classes4.dex */
final class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ n f25685a;

    public m(n nVar) {
        this.f25685a = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f25685a.f25686a.an(new com.google.android.libraries.navigation.internal.gs.p(com.google.android.libraries.navigation.internal.gs.o.f25220h.d("More redirects than allowed")));
    }
}

package com.google.android.libraries.navigation.internal.bp;

/* JADX INFO: loaded from: classes4.dex */
final class k implements com.google.android.libraries.navigation.internal.nh.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ n f20683a;

    public k(n nVar) {
        this.f20683a = nVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nh.t
    public final void a(com.google.android.libraries.navigation.internal.nh.m mVar) {
        if (mVar != null) {
            mVar.c();
        }
        Boolean bool = (Boolean) mVar.c();
        com.google.android.libraries.navigation.internal.ya.ar.q(bool);
        n nVar = this.f20683a;
        boolean zBooleanValue = bool.booleanValue();
        synchronized (nVar.f20696i) {
            try {
                au auVar = this.f20683a.f20697j;
                if (auVar != null) {
                    auVar.b(zBooleanValue);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

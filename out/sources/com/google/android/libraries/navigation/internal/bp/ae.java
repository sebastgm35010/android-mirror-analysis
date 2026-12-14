package com.google.android.libraries.navigation.internal.bp;

/* JADX INFO: loaded from: classes4.dex */
final class ae implements com.google.android.libraries.navigation.internal.nh.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ap f20592a;

    public ae(ap apVar) {
        this.f20592a = apVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nh.t
    public final void a(com.google.android.libraries.navigation.internal.nh.m mVar) {
        int i7 = ap.aj;
        if (mVar != null) {
            mVar.c();
        }
        ap apVar = this.f20592a;
        Boolean bool = (Boolean) mVar.c();
        com.google.android.libraries.navigation.internal.ya.ar.q(bool);
        apVar.F = bool;
        synchronized (this.f20592a.T) {
            try {
                ap apVar2 = this.f20592a;
                an anVar = apVar2.U;
                if (anVar != null) {
                    anVar.f20607a.e(apVar2.F.booleanValue());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

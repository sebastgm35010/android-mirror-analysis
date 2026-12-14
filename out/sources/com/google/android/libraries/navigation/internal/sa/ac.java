package com.google.android.libraries.navigation.internal.sa;

/* JADX INFO: loaded from: classes4.dex */
final class ac implements com.google.android.libraries.navigation.internal.ze.as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.bs.bd f34887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ag f34888b;

    public ac(ag agVar, com.google.android.libraries.navigation.internal.bs.bd bdVar) {
        this.f34887a = bdVar;
        this.f34888b = agVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(Throwable th) {
        if (th instanceof com.google.android.libraries.navigation.internal.sc.y) {
            com.google.android.libraries.navigation.internal.sc.y yVar = (com.google.android.libraries.navigation.internal.sc.y) th;
            com.google.android.libraries.navigation.internal.sc.ae aeVarF = ag.f(yVar);
            this.f34888b.p(aeVarF, yVar.f35322e);
            this.f34888b.u(aeVarF, this.f34887a);
        }
        this.f34888b.Q = null;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        com.google.android.libraries.navigation.internal.sc.ae aeVar = (com.google.android.libraries.navigation.internal.sc.ae) obj;
        this.f34888b.p(aeVar, null);
        this.f34888b.u(aeVar, this.f34887a);
        this.f34888b.Q = null;
    }
}

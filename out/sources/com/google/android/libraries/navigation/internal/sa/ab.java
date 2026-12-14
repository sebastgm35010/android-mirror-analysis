package com.google.android.libraries.navigation.internal.sa;

/* JADX INFO: loaded from: classes4.dex */
final class ab implements com.google.android.libraries.navigation.internal.ze.as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.di.o f34885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ag f34886b;

    public ab(ag agVar, com.google.android.libraries.navigation.internal.di.o oVar) {
        this.f34885a = oVar;
        this.f34886b = agVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(Throwable th) {
        if (th instanceof com.google.android.libraries.navigation.internal.sc.y) {
            com.google.android.libraries.navigation.internal.sc.y yVar = (com.google.android.libraries.navigation.internal.sc.y) th;
            com.google.android.libraries.navigation.internal.sc.ae aeVarF = ag.f(yVar);
            this.f34886b.p(aeVarF, yVar.f35322e);
            this.f34886b.t(aeVarF, this.f34885a);
        }
        this.f34886b.f34914r = null;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        com.google.android.libraries.navigation.internal.sc.ae aeVar = (com.google.android.libraries.navigation.internal.sc.ae) obj;
        this.f34886b.p(aeVar, null);
        this.f34886b.t(aeVar, this.f34885a);
        this.f34886b.f34914r = null;
    }
}

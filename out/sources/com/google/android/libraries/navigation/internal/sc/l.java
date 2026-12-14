package com.google.android.libraries.navigation.internal.sc;

import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
final class l implements com.google.android.libraries.navigation.internal.gs.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ n f35235a;

    public l(n nVar) {
        this.f35235a = nVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final void a(com.google.android.libraries.navigation.internal.gs.i iVar, com.google.android.libraries.navigation.internal.gs.o oVar) {
        int i7 = n.f35239n;
        this.f35235a.d(null, oVar.f25229p);
    }

    @Override // com.google.android.libraries.navigation.internal.gs.e
    public final /* bridge */ /* synthetic */ void b(com.google.android.libraries.navigation.internal.gs.i iVar, Object obj) {
        ae aeVar = (ae) obj;
        int i7 = n.f35239n;
        ar.r(aeVar.f35155c, "Offline response must have directions");
        ar.q(this.f35235a.f35244f);
        n.c(this.f35235a.f35244f, aeVar.f35155c.f20879a);
        this.f35235a.d(aeVar, null);
    }
}

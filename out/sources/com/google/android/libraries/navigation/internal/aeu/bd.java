package com.google.android.libraries.navigation.internal.aeu;

/* JADX INFO: loaded from: classes4.dex */
final class bd implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.aer.cl f18565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ bo f18566b;

    public bd(bo boVar, com.google.android.libraries.navigation.internal.aer.cl clVar) {
        this.f18565a = clVar;
        this.f18566b = boVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.libraries.navigation.internal.aer.r rVar = this.f18566b.f18599q.f18461a;
        com.google.android.libraries.navigation.internal.aer.r rVar2 = com.google.android.libraries.navigation.internal.aer.r.SHUTDOWN;
        if (rVar == rVar2) {
            return;
        }
        bo boVar = this.f18566b;
        boVar.f18600r = this.f18565a;
        db dbVar = boVar.f18598p;
        t tVar = boVar.f18597o;
        boVar.f18598p = null;
        this.f18566b.f18597o = null;
        this.f18566b.d(rVar2);
        this.f18566b.f18589g.b();
        if (this.f18566b.f18595m.isEmpty()) {
            this.f18566b.f();
        }
        bo boVar2 = this.f18566b;
        boVar2.f18588f.d();
        com.google.android.libraries.navigation.internal.aer.co coVar = boVar2.f18592j;
        if (coVar != null) {
            coVar.a();
            boVar2.f18592j = null;
            boVar2.f18601s = null;
        }
        com.google.android.libraries.navigation.internal.aer.co coVar2 = this.f18566b.f18593k;
        if (coVar2 != null) {
            coVar2.a();
            bo boVar3 = this.f18566b;
            boVar3.f18594l.c(this.f18565a);
            bo boVar4 = this.f18566b;
            boVar4.f18593k = null;
            boVar4.f18594l = null;
        }
        if (dbVar != null) {
            dbVar.c(this.f18565a);
        }
        if (tVar != null) {
            tVar.c(this.f18565a);
        }
    }
}

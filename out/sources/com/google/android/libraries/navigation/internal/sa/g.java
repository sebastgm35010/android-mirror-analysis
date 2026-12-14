package com.google.android.libraries.navigation.internal.sa;

/* JADX INFO: loaded from: classes4.dex */
final class g implements com.google.android.libraries.navigation.internal.ze.as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.sn.p f35027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ h f35028b;

    public g(h hVar, com.google.android.libraries.navigation.internal.sn.p pVar) {
        this.f35027a = pVar;
        this.f35028b = hVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(Throwable th) {
        this.f35028b.f35029a.a(new com.google.android.libraries.navigation.internal.rw.m(this.f35027a));
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        com.google.android.libraries.navigation.internal.sc.ae aeVar = (com.google.android.libraries.navigation.internal.sc.ae) obj;
        com.google.android.libraries.navigation.internal.bs.be beVarJ = aeVar.f35154b;
        if (!aeVar.b() || beVarJ.l()) {
            com.google.android.libraries.navigation.internal.sn.p.f(null);
        } else {
            if (!beVarJ.k()) {
                beVarJ = beVarJ.j(0);
            }
            com.google.android.libraries.navigation.internal.sn.p.f(beVarJ);
        }
        h hVar = this.f35028b;
        hVar.f35029a.a(new com.google.android.libraries.navigation.internal.rw.m(this.f35027a));
    }
}

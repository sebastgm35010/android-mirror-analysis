package com.google.android.libraries.navigation.internal.aeu;

/* JADX INFO: loaded from: classes4.dex */
final class ci extends com.google.android.libraries.navigation.internal.aer.bu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final cf f18636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.aer.by f18637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ co f18638c;

    public ci(co coVar, cf cfVar, com.google.android.libraries.navigation.internal.aer.by byVar) {
        this.f18638c = coVar;
        this.f18636a = cfVar;
        com.google.android.libraries.navigation.internal.ya.ar.r(byVar, "resolver");
        this.f18637b = byVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aer.bu
    public final void a(com.google.android.libraries.navigation.internal.aer.cl clVar) {
        com.google.android.libraries.navigation.internal.ya.ar.b(!clVar.c(), "the error status must not be OK");
        this.f18638c.f18665j.execute(new cg(this, clVar));
    }

    @Override // com.google.android.libraries.navigation.internal.aer.bu
    public final void b(com.google.android.libraries.navigation.internal.aer.bw bwVar) {
        this.f18638c.f18665j.execute(new ch(this, bwVar));
    }
}

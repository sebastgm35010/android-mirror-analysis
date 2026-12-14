package com.google.android.libraries.navigation.internal.aeu;

/* JADX INFO: loaded from: classes4.dex */
final class bz implements da {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ co f18617a;

    public bz(co coVar) {
        this.f18617a = coVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aeu.da
    public final com.google.android.libraries.navigation.internal.aer.c a(com.google.android.libraries.navigation.internal.aer.c cVar) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.aeu.da
    public final void b(boolean z6) {
        co coVar = this.f18617a;
        coVar.F.c(coVar.f18675t, false);
    }

    @Override // com.google.android.libraries.navigation.internal.aeu.da
    public final void c() {
    }

    @Override // com.google.android.libraries.navigation.internal.aeu.da
    public final void d(com.google.android.libraries.navigation.internal.aer.cl clVar) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.aeu.da
    public final void e() {
        com.google.android.libraries.navigation.internal.ya.ar.l(this.f18617a.f18676u.get(), "Channel must have been shut down");
        co coVar = this.f18617a;
        coVar.f18677v = true;
        coVar.g(false);
        this.f18617a.e();
    }
}

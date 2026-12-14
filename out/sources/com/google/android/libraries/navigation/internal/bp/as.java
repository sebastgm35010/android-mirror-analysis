package com.google.android.libraries.navigation.internal.bp;

/* JADX INFO: loaded from: classes4.dex */
final class as implements com.google.android.libraries.navigation.internal.pt.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pt.ae f20641a = new com.google.android.libraries.navigation.internal.pt.ae();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pt.o f20642b;

    public as() {
        com.google.android.libraries.navigation.internal.pt.ah.a aVar = new com.google.android.libraries.navigation.internal.pt.ah.a();
        aVar.c(new com.google.android.libraries.navigation.internal.pt.ac());
        aVar.c(new com.google.android.libraries.navigation.internal.pt.w());
        aVar.c(new com.google.android.libraries.navigation.internal.pt.s());
        this.f20642b = aVar.a();
    }

    @Override // com.google.android.libraries.navigation.internal.pt.r
    public final boolean a(com.google.android.libraries.navigation.internal.ny.f fVar, com.google.android.libraries.navigation.internal.pt.q qVar, com.google.android.libraries.navigation.internal.pt.p pVar) {
        com.google.android.libraries.geo.mapcore.api.model.z zVarA = qVar.a();
        com.google.android.libraries.navigation.internal.ya.ar.q(zVarA);
        return com.google.android.libraries.navigation.internal.pt.ae.b(fVar, qVar, this.f20642b, zVarA, pVar);
    }
}

package com.google.android.libraries.navigation.internal.cs;

/* JADX INFO: loaded from: classes4.dex */
public final class q implements p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ba f22092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.bs.av f22093c;

    public q(ba baVar, com.google.android.libraries.navigation.internal.bs.av avVar) {
        this.f22092b = baVar;
        this.f22093c = avVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.o
    public final float a(com.google.android.libraries.navigation.internal.ny.f fVar, com.google.android.libraries.navigation.internal.pt.q qVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.navigation.internal.ace.b bVar) {
        com.google.android.libraries.geo.mapcore.api.model.au auVarE;
        com.google.android.libraries.navigation.internal.bs.av avVar = this.f22093c;
        if (this.f22092b.f21973d.W == avVar.a().W || (auVarE = avVar.b().e()) == null) {
            return 0.0f;
        }
        return this.f22092b.f21955a.equals(auVarE.c()) ? 1.0f : 0.0f;
    }
}

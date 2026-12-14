package com.google.android.libraries.navigation.internal.cs;

/* JADX INFO: loaded from: classes4.dex */
public final class al implements com.google.android.libraries.navigation.internal.pt.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pt.ae f21917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pt.o f21918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.z f21919c;

    public al(com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.navigation.internal.pt.ae aeVar, com.google.android.libraries.navigation.internal.pt.o oVar) {
        this.f21919c = zVar;
        this.f21917a = aeVar;
        this.f21918b = oVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.r
    public final boolean a(com.google.android.libraries.navigation.internal.ny.f fVar, com.google.android.libraries.navigation.internal.pt.q qVar, com.google.android.libraries.navigation.internal.pt.p pVar) {
        return com.google.android.libraries.navigation.internal.pt.ae.b(fVar, qVar, this.f21918b, this.f21919c, pVar);
    }
}

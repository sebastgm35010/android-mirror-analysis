package com.google.android.libraries.navigation.internal.cr;

/* JADX INFO: loaded from: classes4.dex */
public final class x implements at {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.r f21873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21874b;

    public x(com.google.android.libraries.geo.mapcore.api.model.r rVar, int i7) {
        this.f21873a = rVar;
        this.f21874b = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.at
    public final Object a(bx bxVar, int i7) {
        return bxVar.f21734d.a(this.f21873a, bxVar.f21735e.b(this.f21874b, true), i7);
    }
}

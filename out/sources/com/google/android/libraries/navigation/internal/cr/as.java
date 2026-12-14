package com.google.android.libraries.navigation.internal.cr;

/* JADX INFO: loaded from: classes4.dex */
public final class as implements at {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.r f21666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21667b;

    public as(com.google.android.libraries.geo.mapcore.api.model.r rVar, int i7) {
        this.f21666a = rVar;
        this.f21667b = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.at
    public final Object a(bx bxVar, int i7) {
        return bxVar.f21734d.a(this.f21666a, this.f21667b == 1 ? bxVar.f21732b : bxVar.f21733c, i7);
    }
}

package com.google.android.libraries.navigation.internal.oj;

import com.google.android.libraries.geo.mapcore.api.model.as;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ as f29930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f29931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ int f29932e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ int f29933f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ int f29934g;

    public e(as asVar, int i7, int i8, int i9, int i10) {
        this.f29930c = asVar;
        this.f29931d = i7;
        this.f29932e = i8;
        this.f29933f = i9;
        this.f29934g = i10;
    }

    @Override // com.google.android.libraries.navigation.internal.oj.c
    public final void a(b bVar) {
        com.google.android.libraries.geo.mapcore.api.model.z zVar = new com.google.android.libraries.geo.mapcore.api.model.z();
        as asVar = this.f29930c;
        asVar.d(zVar);
        int iB = bVar.b() - (this.f29931d + this.f29932e);
        int iA = bVar.a() - (this.f29933f + this.f29934g);
        as asVar2 = this.f29930c;
        float fMax = Math.max(-1.0f, 30.0f - ((float) (Math.log(((double) Math.max(asVar2.f3662b / iB, asVar2.f3663c / iA)) * ((double) (bVar.c().l() * 256.0f))) / Math.log(2.0d))));
        com.google.android.libraries.navigation.internal.ol.e eVarC = com.google.android.libraries.navigation.internal.ol.e.c(((bVar.b() - this.f29932e) + this.f29931d) / 2.0f, ((bVar.a() - this.f29934g) + this.f29933f) / 2.0f, bVar.b(), bVar.a());
        com.google.android.libraries.navigation.internal.ol.a aVar = new com.google.android.libraries.navigation.internal.ol.a();
        aVar.e(zVar);
        aVar.f30044f = eVarC;
        aVar.f30043e = asVar.f3664d;
        aVar.f30041c = fMax;
        bVar.d(aVar.a(), this.f29927a, this.f29928b);
    }
}

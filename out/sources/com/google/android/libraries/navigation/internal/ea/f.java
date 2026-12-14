package com.google.android.libraries.navigation.internal.ea;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f23537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f23538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f23539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f23540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k f23542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f23543g = true;

    public f(com.google.android.libraries.navigation.internal.ir.e eVar, l lVar, com.google.android.libraries.navigation.internal.hi.d dVar, e eVar2) {
        this.f23537a = eVar;
        this.f23538b = lVar;
        this.f23539c = eVar2;
        int iA = eVar2.a();
        this.f23541e = iA;
        this.f23540d = eVar2.f23533a.a("Direction cone around the blue dot", iA);
        if (dVar == null || !dVar.x(com.google.android.libraries.navigation.internal.hi.y.F, false)) {
            return;
        }
        this.f23542f = eVar2.f23533a.a("Direction arrow around the blue dot", com.google.android.libraries.navigation.internal.ed.c.ag);
    }

    public final void a() {
        this.f23540d.b(false);
        k kVar = this.f23542f;
        if (kVar != null) {
            kVar.b(false);
        }
    }

    public final void b(k kVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, float f7, float f8) {
        kVar.b(this.f23543g);
        kVar.c(zVar, Float.valueOf(f7), Float.valueOf(f8), null);
    }
}

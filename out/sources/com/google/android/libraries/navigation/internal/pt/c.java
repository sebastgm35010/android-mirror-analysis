package com.google.android.libraries.navigation.internal.pt;

import com.google.android.libraries.navigation.internal.yc.er;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f32860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.geo.mapcore.api.model.z f32861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte f32862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ny.e f32863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private af f32864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f32865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private er f32866g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ace.b f32867h;

    public c() {
    }

    @Override // com.google.android.libraries.navigation.internal.pt.aj
    public final ak a() {
        com.google.android.libraries.navigation.internal.ny.e eVar;
        r rVar;
        af afVar;
        er erVar;
        com.google.android.libraries.navigation.internal.ace.b bVar;
        if (this.f32862c == 3 && (eVar = this.f32863d) != null && (rVar = this.f32860a) != null && (afVar = this.f32864e) != null && (erVar = this.f32866g) != null && (bVar = this.f32867h) != null) {
            return new d(eVar, rVar, afVar, this.f32865f, erVar, bVar, this.f32861b);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f32863d == null) {
            sb.append(" callout");
        }
        if (this.f32860a == null) {
            sb.append(" positioner");
        }
        if (this.f32864e == null) {
            sb.append(" useCase");
        }
        if ((this.f32862c & 1) == 0) {
            sb.append(" priority");
        }
        if (this.f32866g == null) {
            sb.append(" supportedAnchors");
        }
        if (this.f32867h == null) {
            sb.append(" initialAnchor");
        }
        if ((this.f32862c & 2) == 0) {
            sb.append(" counterfactual");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.pt.aj
    public final com.google.android.libraries.navigation.internal.ya.an b() {
        com.google.android.libraries.navigation.internal.ace.b bVar = this.f32867h;
        return bVar == null ? com.google.android.libraries.navigation.internal.ya.a.f39427a : com.google.android.libraries.navigation.internal.ya.an.i(bVar);
    }

    @Override // com.google.android.libraries.navigation.internal.pt.aj
    public final er c() {
        er erVar = this.f32866g;
        if (erVar != null) {
            return erVar;
        }
        throw new IllegalStateException("Property \"supportedAnchors\" has not been set");
    }

    @Override // com.google.android.libraries.navigation.internal.pt.aj
    public final void d(com.google.android.libraries.navigation.internal.ny.e eVar) {
        if (eVar == null) {
            throw new NullPointerException("Null callout");
        }
        this.f32863d = eVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.aj
    public final void e(com.google.android.libraries.navigation.internal.ace.b bVar) {
        if (bVar == null) {
            throw new NullPointerException("Null initialAnchor");
        }
        this.f32867h = bVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.aj
    public final void f(int i7) {
        this.f32865f = i7;
        this.f32862c = (byte) (this.f32862c | 1);
    }

    @Override // com.google.android.libraries.navigation.internal.pt.aj
    public final void g(er erVar) {
        if (erVar == null) {
            throw new NullPointerException("Null supportedAnchors");
        }
        this.f32866g = erVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.aj
    public final void h(af afVar) {
        if (afVar == null) {
            throw new NullPointerException("Null useCase");
        }
        this.f32864e = afVar;
    }

    public c(ak akVar) {
        d dVar = (d) akVar;
        this.f32863d = dVar.f32868a;
        this.f32860a = dVar.f32869b;
        this.f32864e = dVar.f32870c;
        this.f32865f = dVar.f32871d;
        this.f32866g = dVar.f32872e;
        this.f32867h = dVar.f32873f;
        this.f32861b = dVar.f32874g;
        this.f32862c = (byte) 3;
    }
}

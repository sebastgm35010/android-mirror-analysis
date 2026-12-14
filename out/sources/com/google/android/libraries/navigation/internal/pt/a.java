package com.google.android.libraries.navigation.internal.pt;

import com.google.android.libraries.navigation.internal.yc.er;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f32783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.nu.n f32784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private af f32785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f32786d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private er f32787e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f32788f;

    public a() {
    }

    @Override // com.google.android.libraries.navigation.internal.pt.f
    public final g a() {
        com.google.android.libraries.navigation.internal.nu.n nVar;
        r rVar;
        af afVar;
        er erVar;
        if (this.f32788f == 1 && (nVar = this.f32784b) != null && (rVar = this.f32783a) != null && (afVar = this.f32785c) != null && (erVar = this.f32787e) != null) {
            return new b(nVar, rVar, afVar, this.f32786d, erVar);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f32784b == null) {
            sb.append(" callout");
        }
        if (this.f32783a == null) {
            sb.append(" positioner");
        }
        if (this.f32785c == null) {
            sb.append(" useCase");
        }
        if (this.f32788f == 0) {
            sb.append(" priority");
        }
        if (this.f32787e == null) {
            sb.append(" supportedAnchors");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.pt.f
    public final void b(com.google.android.libraries.navigation.internal.nu.n nVar) {
        this.f32784b = nVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.f
    public final void c(int i7) {
        this.f32786d = i7;
        this.f32788f = (byte) 1;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.f
    public final void d(er erVar) {
        if (erVar == null) {
            throw new NullPointerException("Null supportedAnchors");
        }
        this.f32787e = erVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.f
    public final void e(af afVar) {
        if (afVar == null) {
            throw new NullPointerException("Null useCase");
        }
        this.f32785c = afVar;
    }

    public a(g gVar) {
        b bVar = (b) gVar;
        this.f32784b = bVar.f32855a;
        this.f32783a = bVar.f32856b;
        this.f32785c = bVar.f32857c;
        this.f32786d = bVar.f32858d;
        this.f32787e = bVar.f32859e;
        this.f32788f = (byte) 1;
    }
}

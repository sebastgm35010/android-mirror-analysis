package com.google.android.libraries.navigation.internal.nu;

import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.ace.fq;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ed f29494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ya.an f29495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ya.an f29496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ya.an f29497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private fq f29498e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f29499f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f29500g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f29501h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f29502i;

    public d() {
        com.google.android.libraries.navigation.internal.ya.a aVar = com.google.android.libraries.navigation.internal.ya.a.f39427a;
        this.f29495b = aVar;
        this.f29496c = aVar;
        this.f29497d = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.al
    public final am a() {
        ed edVar;
        fq fqVar;
        int i7;
        if (this.f29501h == 3 && (edVar = this.f29494a) != null && (fqVar = this.f29498e) != null && (i7 = this.f29502i) != 0) {
            return new e(edVar, fqVar, this.f29499f, this.f29500g, i7, this.f29495b, this.f29496c, this.f29497d);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f29494a == null) {
            sb.append(" proto");
        }
        if (this.f29498e == null) {
            sb.append(" mapsMetadataContainer");
        }
        if ((this.f29501h & 1) == 0) {
            sb.append(" isFromPaint");
        }
        if ((this.f29501h & 2) == 0) {
            sb.append(" id");
        }
        if (this.f29502i == 0) {
            sb.append(" visibility");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.nu.al
    public final void b(int i7) {
        this.f29500g = i7;
        this.f29501h = (byte) (this.f29501h | 2);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.al
    public final void c(boolean z6) {
        this.f29499f = z6;
        this.f29501h = (byte) (this.f29501h | 1);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.al
    public final void d(fq fqVar) {
        if (fqVar == null) {
            throw new NullPointerException("Null mapsMetadataContainer");
        }
        this.f29498e = fqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.al
    public final void e(int i7) {
        this.f29502i = i7;
    }

    public d(am amVar) {
        com.google.android.libraries.navigation.internal.ya.a aVar = com.google.android.libraries.navigation.internal.ya.a.f39427a;
        this.f29495b = aVar;
        this.f29496c = aVar;
        this.f29497d = aVar;
        e eVar = (e) amVar;
        this.f29494a = eVar.f29503a;
        this.f29498e = eVar.f29504b;
        this.f29499f = eVar.f29505c;
        this.f29500g = eVar.f29506d;
        this.f29502i = eVar.f29510h;
        this.f29495b = eVar.f29507e;
        this.f29496c = eVar.f29508f;
        this.f29497d = eVar.f29509g;
        this.f29501h = (byte) 3;
    }
}

package com.google.android.libraries.navigation.internal.nz;

import com.google.android.libraries.geo.mapcore.api.model.r;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private r f29695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f29696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f29697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f29698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f29699e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f29700f;

    public a() {
    }

    @Override // com.google.android.libraries.navigation.internal.nz.d
    public final float a() {
        if ((this.f29700f & 1) != 0) {
            return this.f29696b;
        }
        throw new IllegalStateException("Property \"bearing\" has not been set");
    }

    @Override // com.google.android.libraries.navigation.internal.nz.d
    public final float b() {
        if ((this.f29700f & 2) != 0) {
            return this.f29697c;
        }
        throw new IllegalStateException("Property \"tilt\" has not been set");
    }

    @Override // com.google.android.libraries.navigation.internal.nz.d
    public final float c() {
        if ((this.f29700f & 4) != 0) {
            return this.f29699e;
        }
        throw new IllegalStateException("Property \"zoom\" has not been set");
    }

    @Override // com.google.android.libraries.navigation.internal.nz.d
    public final e d() {
        if (this.f29700f == 7 && this.f29695a != null && this.f29698d != null) {
            return new b(this.f29695a, this.f29696b, this.f29697c, this.f29698d, this.f29699e);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f29695a == null) {
            sb.append(" target");
        }
        if ((this.f29700f & 1) == 0) {
            sb.append(" bearing");
        }
        if ((this.f29700f & 2) == 0) {
            sb.append(" tilt");
        }
        if (this.f29698d == null) {
            sb.append(" lookAhead");
        }
        if ((this.f29700f & 4) == 0) {
            sb.append(" zoom");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.nz.d
    public final void e(float f7) {
        this.f29696b = f7;
        this.f29700f = (byte) (this.f29700f | 1);
    }

    @Override // com.google.android.libraries.navigation.internal.nz.d
    public final void f(f fVar) {
        if (fVar == null) {
            throw new NullPointerException("Null lookAhead");
        }
        this.f29698d = fVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nz.d
    public final void g(r rVar) {
        if (rVar == null) {
            throw new NullPointerException("Null target");
        }
        this.f29695a = rVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nz.d
    public final void h(float f7) {
        this.f29697c = f7;
        this.f29700f = (byte) (this.f29700f | 2);
    }

    @Override // com.google.android.libraries.navigation.internal.nz.d
    public final void i(float f7) {
        this.f29699e = f7;
        this.f29700f = (byte) (this.f29700f | 4);
    }

    public a(e eVar) {
        b bVar = (b) eVar;
        this.f29695a = bVar.f29701a;
        this.f29696b = bVar.f29702b;
        this.f29697c = bVar.f29703c;
        this.f29698d = bVar.f29704d;
        this.f29699e = bVar.f29705e;
        this.f29700f = (byte) 7;
    }
}

package com.google.android.libraries.navigation.internal.pf;

/* JADX INFO: loaded from: classes4.dex */
final class s extends dy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.oj.t f31841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f31842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ps.aq f31843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ph.d f31844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f31845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nv.n f31846f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pj.c f31847g;

    public s(com.google.android.libraries.navigation.internal.oj.t tVar, float f7, com.google.android.libraries.navigation.internal.ps.aq aqVar, com.google.android.libraries.navigation.internal.ph.d dVar, com.google.android.libraries.navigation.internal.pj.c cVar, boolean z6, com.google.android.libraries.navigation.internal.nv.n nVar) {
        this.f31841a = tVar;
        this.f31842b = f7;
        if (aqVar == null) {
            throw new NullPointerException("Null legend");
        }
        this.f31843c = aqVar;
        if (dVar == null) {
            throw new NullPointerException("Null theme");
        }
        this.f31844d = dVar;
        this.f31847g = cVar;
        this.f31845e = z6;
        if (nVar == null) {
            throw new NullPointerException("Null labelConfigSettings");
        }
        this.f31846f = nVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.dy
    public final float a() {
        return this.f31842b;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.dy
    public final com.google.android.libraries.navigation.internal.nv.n b() {
        return this.f31846f;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.dy
    public final com.google.android.libraries.navigation.internal.oj.t c() {
        return this.f31841a;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.dy
    public final com.google.android.libraries.navigation.internal.ph.d d() {
        return this.f31844d;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.dy
    public final com.google.android.libraries.navigation.internal.ps.aq e() {
        return this.f31843c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dy) {
            dy dyVar = (dy) obj;
            if (this.f31841a.equals(dyVar.c()) && Float.floatToIntBits(this.f31842b) == Float.floatToIntBits(dyVar.a()) && this.f31843c.equals(dyVar.e()) && this.f31844d.equals(dyVar.d()) && this.f31847g.equals(dyVar.g()) && this.f31845e == dyVar.f() && this.f31846f.equals(dyVar.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.dy
    public final boolean f() {
        return this.f31845e;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.dy
    public final com.google.android.libraries.navigation.internal.pj.c g() {
        return this.f31847g;
    }

    public final int hashCode() {
        return ((((((((((((this.f31841a.hashCode() ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f31842b)) * 1000003) ^ this.f31843c.hashCode()) * 1000003) ^ this.f31844d.hashCode()) * 1000003) ^ this.f31847g.hashCode()) * 1000003) ^ (true != this.f31845e ? 1237 : 1231)) * 1000003) ^ this.f31846f.hashCode();
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.nv.n nVar = this.f31846f;
        com.google.android.libraries.navigation.internal.pj.c cVar = this.f31847g;
        com.google.android.libraries.navigation.internal.ph.d dVar = this.f31844d;
        com.google.android.libraries.navigation.internal.ps.aq aqVar = this.f31843c;
        return "PlacementContext{camera=" + this.f31841a.toString() + ", zoomFloat=" + this.f31842b + ", legend=" + aqVar.toString() + ", theme=" + dVar.toString() + ", collisionResolver=" + cVar.toString() + ", hasRenderingStarted=" + this.f31845e + ", labelConfigSettings=" + nVar.toString() + "}";
    }
}

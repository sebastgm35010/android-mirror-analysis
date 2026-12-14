package com.google.android.libraries.navigation.internal.ej;

import com.google.android.libraries.navigation.internal.bs.be;
import com.google.android.libraries.navigation.internal.cs.bb;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.maps.android.BuildConfig;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final be f23954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bb f23955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.bw.e f23956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final an f23957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f23958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final an f23959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final an f23960g;

    public b(be beVar, bb bbVar, com.google.android.libraries.navigation.internal.bw.e eVar, an anVar, boolean z6, an anVar2, an anVar3) {
        this.f23954a = beVar;
        this.f23955b = bbVar;
        this.f23956c = eVar;
        this.f23957d = anVar;
        this.f23958e = z6;
        this.f23960g = anVar2;
        this.f23959f = anVar3;
    }

    @Override // com.google.android.libraries.navigation.internal.ej.g
    public final be a() {
        return this.f23954a;
    }

    @Override // com.google.android.libraries.navigation.internal.ej.g
    public final com.google.android.libraries.navigation.internal.bw.e b() {
        return this.f23956c;
    }

    @Override // com.google.android.libraries.navigation.internal.ej.g
    public final bb c() {
        return this.f23955b;
    }

    @Override // com.google.android.libraries.navigation.internal.ej.g
    public final an d() {
        return this.f23959f;
    }

    @Override // com.google.android.libraries.navigation.internal.ej.g
    public final an e() {
        return this.f23957d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f23954a.equals(gVar.a()) && this.f23955b.equals(gVar.c()) && this.f23956c.equals(gVar.b()) && this.f23957d.equals(gVar.e())) {
                gVar.h();
                gVar.j();
                gVar.i();
                gVar.k();
                gVar.l();
                if (this.f23958e == gVar.g() && this.f23960g.equals(gVar.f()) && this.f23959f.equals(gVar.d())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.ej.g
    public final an f() {
        return this.f23960g;
    }

    @Override // com.google.android.libraries.navigation.internal.ej.g
    public final boolean g() {
        return this.f23958e;
    }

    @Override // com.google.android.libraries.navigation.internal.ej.g
    public final void h() {
    }

    public final int hashCode() {
        return ((((((((((((((((((((this.f23954a.hashCode() ^ 1000003) * 1000003) ^ this.f23955b.hashCode()) * 1000003) ^ this.f23956c.hashCode()) * 1000003) ^ 2040732332) * (-721379959)) ^ 1237) * 1000003) ^ 1237) * 1000003) ^ 1237) * 1000003) ^ 1237) * 1000003) ^ (true != this.f23958e ? 1237 : 1231)) * 1000003) ^ 2040732332) * 1000003) ^ 2040732332;
    }

    @Override // com.google.android.libraries.navigation.internal.ej.g
    public final void i() {
    }

    @Override // com.google.android.libraries.navigation.internal.ej.g
    public final void j() {
    }

    @Override // com.google.android.libraries.navigation.internal.ej.g
    public final void k() {
    }

    @Override // com.google.android.libraries.navigation.internal.ej.g
    public final void l() {
    }

    public final String toString() {
        an anVar = this.f23959f;
        an anVar2 = this.f23960g;
        an anVar3 = this.f23957d;
        com.google.android.libraries.navigation.internal.bw.e eVar = this.f23956c;
        bb bbVar = this.f23955b;
        return "{" + String.valueOf(this.f23954a) + SearchAddress.SEPARATOR + String.valueOf(bbVar) + SearchAddress.SEPARATOR + String.valueOf(eVar) + SearchAddress.SEPARATOR + String.valueOf(anVar3) + SearchAddress.SEPARATOR + BuildConfig.TRAVIS + SearchAddress.SEPARATOR + false + SearchAddress.SEPARATOR + false + SearchAddress.SEPARATOR + false + SearchAddress.SEPARATOR + false + SearchAddress.SEPARATOR + this.f23958e + SearchAddress.SEPARATOR + String.valueOf(anVar2) + SearchAddress.SEPARATOR + String.valueOf(anVar) + "}";
    }
}

package com.google.android.libraries.navigation.internal.pt;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.google.maps.android.BuildConfig;

/* JADX INFO: loaded from: classes4.dex */
final class d extends ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ny.e f32868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f32869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final af f32870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final er f32872e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ace.b f32873f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.z f32874g;

    public d(com.google.android.libraries.navigation.internal.ny.e eVar, r rVar, af afVar, int i7, er erVar, com.google.android.libraries.navigation.internal.ace.b bVar, com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        this.f32868a = eVar;
        this.f32869b = rVar;
        this.f32870c = afVar;
        this.f32871d = i7;
        this.f32872e = erVar;
        this.f32873f = bVar;
        this.f32874g = zVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.ak
    public final int a() {
        return this.f32871d;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.ak
    public final com.google.android.libraries.geo.mapcore.api.model.z b() {
        return this.f32874g;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.ak
    public final com.google.android.libraries.navigation.internal.ny.e c() {
        return this.f32868a;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.ak
    public final r d() {
        return this.f32869b;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.ak
    public final af e() {
        return this.f32870c;
    }

    public final boolean equals(Object obj) {
        com.google.android.libraries.geo.mapcore.api.model.z zVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ak) {
            ak akVar = (ak) obj;
            if (this.f32868a.equals(akVar.c()) && this.f32869b.equals(akVar.d()) && this.f32870c.equals(akVar.e()) && this.f32871d == akVar.a() && ht.i(this.f32872e, akVar.f()) && this.f32873f.equals(akVar.g()) && ((zVar = this.f32874g) != null ? zVar.equals(akVar.b()) : akVar.b() == null)) {
                akVar.i();
                akVar.h();
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.ak
    public final er f() {
        return this.f32872e;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.ak
    public final com.google.android.libraries.navigation.internal.ace.b g() {
        return this.f32873f;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.ak
    public final void h() {
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.f32868a.hashCode() ^ 1000003) * 1000003) ^ this.f32869b.hashCode()) * 1000003) ^ this.f32870c.hashCode()) * 1000003) ^ this.f32871d) * 1000003) ^ this.f32872e.hashCode()) * 1000003) ^ this.f32873f.hashCode();
        com.google.android.libraries.geo.mapcore.api.model.z zVar = this.f32874g;
        return ((((iHashCode * 1000003) ^ (zVar == null ? 0 : zVar.hashCode())) * 1000003) ^ 1237) * 1000003;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.ak
    public final void i() {
    }

    public final String toString() {
        com.google.android.libraries.geo.mapcore.api.model.z zVar = this.f32874g;
        com.google.android.libraries.navigation.internal.ace.b bVar = this.f32873f;
        er erVar = this.f32872e;
        af afVar = this.f32870c;
        r rVar = this.f32869b;
        return "CalloutManagerParameters{callout=" + String.valueOf(this.f32868a) + ", positioner=" + String.valueOf(rVar) + ", useCase=" + String.valueOf(afVar) + ", priority=" + this.f32871d + ", supportedAnchors=" + String.valueOf(erVar) + ", initialAnchor=" + String.valueOf(bVar) + ", initialPosition=" + String.valueOf(zVar) + ", counterfactual=false, onShown=" + BuildConfig.TRAVIS + "}";
    }
}

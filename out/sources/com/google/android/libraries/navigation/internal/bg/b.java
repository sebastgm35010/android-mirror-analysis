package com.google.android.libraries.navigation.internal.bg;

import com.google.android.libraries.navigation.internal.aef.id;
import com.google.android.libraries.navigation.internal.bs.af;
import com.google.android.libraries.navigation.internal.gs.o;
import com.google.maps.android.BuildConfig;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f20467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f20468b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.bv.b f20469c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final id f20470d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final af f20471e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f20472f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o f20473g = null;

    public b(f fVar, boolean z6, com.google.android.libraries.navigation.internal.bv.b bVar, id idVar, af afVar, boolean z7, o oVar) {
        this.f20467a = fVar;
    }

    @Override // com.google.android.libraries.navigation.internal.bg.g
    public final f a() {
        return this.f20467a;
    }

    @Override // com.google.android.libraries.navigation.internal.bg.g
    public final af b() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.bg.g
    public final com.google.android.libraries.navigation.internal.bv.b c() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.bg.g
    public final o d() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.bg.g
    public final id e() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f20467a.equals(gVar.a())) {
                gVar.j();
                gVar.g();
                gVar.k();
                gVar.c();
                gVar.e();
                gVar.b();
                gVar.f();
                gVar.i();
                gVar.h();
                gVar.d();
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.bg.g
    public final boolean f() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.bg.g
    public final boolean g() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.bg.g
    public final void h() {
    }

    public final int hashCode() {
        return (((((((this.f20467a.hashCode() ^ 1000003) * 1000003) ^ 1237) * 1000003) ^ 1237) * (-429739981)) ^ 1237) * 583896283;
    }

    @Override // com.google.android.libraries.navigation.internal.bg.g
    public final void i() {
    }

    @Override // com.google.android.libraries.navigation.internal.bg.g
    public final void j() {
    }

    @Override // com.google.android.libraries.navigation.internal.bg.g
    public final void k() {
    }

    public final String toString() {
        return "{" + String.valueOf(this.f20467a) + SearchAddress.SEPARATOR + false + SearchAddress.SEPARATOR + false + SearchAddress.SEPARATOR + BuildConfig.TRAVIS + SearchAddress.SEPARATOR + BuildConfig.TRAVIS + SearchAddress.SEPARATOR + BuildConfig.TRAVIS + SearchAddress.SEPARATOR + BuildConfig.TRAVIS + SearchAddress.SEPARATOR + false + SearchAddress.SEPARATOR + BuildConfig.TRAVIS + SearchAddress.SEPARATOR + 0 + SearchAddress.SEPARATOR + BuildConfig.TRAVIS + "}";
    }
}

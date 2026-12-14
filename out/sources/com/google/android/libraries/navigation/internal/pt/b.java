package com.google.android.libraries.navigation.internal.pt;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.google.maps.android.BuildConfig;

/* JADX INFO: loaded from: classes4.dex */
final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.n f32855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f32856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final af f32857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final er f32859e;

    public b(com.google.android.libraries.navigation.internal.nu.n nVar, r rVar, af afVar, int i7, er erVar) {
        this.f32855a = nVar;
        this.f32856b = rVar;
        this.f32857c = afVar;
        this.f32858d = i7;
        this.f32859e = erVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.g
    public final int a() {
        return this.f32858d;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.g
    public final com.google.android.libraries.navigation.internal.nu.n b() {
        return this.f32855a;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.g
    public final r c() {
        return this.f32856b;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.g
    public final af d() {
        return this.f32857c;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.g
    public final er e() {
        return this.f32859e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f32855a.equals(gVar.b()) && this.f32856b.equals(gVar.c()) && this.f32857c.equals(gVar.d()) && this.f32858d == gVar.a() && ht.i(this.f32859e, gVar.e())) {
                gVar.f();
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.g
    public final void f() {
    }

    public final int hashCode() {
        return (((((((((this.f32855a.hashCode() ^ 1000003) * 1000003) ^ this.f32856b.hashCode()) * 1000003) ^ this.f32857c.hashCode()) * 1000003) ^ this.f32858d) * 1000003) ^ this.f32859e.hashCode()) * 1000003;
    }

    public final String toString() {
        er erVar = this.f32859e;
        af afVar = this.f32857c;
        r rVar = this.f32856b;
        return "CalloutManagerParameters{callout=" + String.valueOf(this.f32855a) + ", positioner=" + String.valueOf(rVar) + ", useCase=" + String.valueOf(afVar) + ", priority=" + this.f32858d + ", supportedAnchors=" + String.valueOf(erVar) + ", calloutLogger=" + BuildConfig.TRAVIS + "}";
    }
}

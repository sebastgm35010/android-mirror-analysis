package com.google.android.libraries.navigation.internal.ju;

import com.google.android.libraries.navigation.internal.ys.ce;
import com.google.android.libraries.navigation.internal.yu.bs;
import com.google.maps.android.BuildConfig;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ce f26973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bs f26974b;

    public h(ce ceVar, bs bsVar) {
        this.f26973a = ceVar;
        this.f26974b = bsVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ju.w
    public final ce a() {
        return this.f26973a;
    }

    @Override // com.google.android.libraries.navigation.internal.ju.w
    public final bs b() {
        return this.f26974b;
    }

    @Override // com.google.android.libraries.navigation.internal.ju.w
    public final void c() {
    }

    @Override // com.google.android.libraries.navigation.internal.ju.w
    public final void d() {
    }

    @Override // com.google.android.libraries.navigation.internal.ju.w
    public final void e() {
    }

    public final boolean equals(Object obj) {
        bs bsVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof w) {
            w wVar = (w) obj;
            if (this.f26973a.equals(wVar.a()) && ((bsVar = this.f26974b) != null ? bsVar.equals(wVar.b()) : wVar.b() == null)) {
                wVar.m();
                wVar.h();
                wVar.l();
                wVar.d();
                wVar.e();
                wVar.c();
                wVar.j();
                wVar.n();
                wVar.o();
                wVar.f();
                wVar.g();
                wVar.i();
                wVar.k();
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.ju.w
    public final void f() {
    }

    @Override // com.google.android.libraries.navigation.internal.ju.w
    public final void g() {
    }

    @Override // com.google.android.libraries.navigation.internal.ju.w
    public final void h() {
    }

    public final int hashCode() {
        int iN;
        int iHashCode = this.f26973a.hashCode() ^ 1000003;
        bs bsVar = this.f26974b;
        if (bsVar == null) {
            iN = 0;
        } else if (bsVar.G()) {
            iN = bsVar.n();
        } else {
            int iN2 = bsVar.ak;
            if (iN2 == 0) {
                iN2 = bsVar.n();
                bsVar.ak = iN2;
            }
            iN = iN2;
        }
        return ((iHashCode * 1000003) ^ iN) * (-701661933);
    }

    @Override // com.google.android.libraries.navigation.internal.ju.w
    public final void i() {
    }

    @Override // com.google.android.libraries.navigation.internal.ju.w
    public final void j() {
    }

    @Override // com.google.android.libraries.navigation.internal.ju.w
    public final void k() {
    }

    @Override // com.google.android.libraries.navigation.internal.ju.w
    public final void l() {
    }

    @Override // com.google.android.libraries.navigation.internal.ju.w
    public final void m() {
    }

    @Override // com.google.android.libraries.navigation.internal.ju.w
    public final void n() {
    }

    @Override // com.google.android.libraries.navigation.internal.ju.w
    public final void o() {
    }

    public final String toString() {
        bs bsVar = this.f26974b;
        return "{" + String.valueOf(this.f26973a) + SearchAddress.SEPARATOR + String.valueOf(bsVar) + SearchAddress.SEPARATOR + BuildConfig.TRAVIS + SearchAddress.SEPARATOR + BuildConfig.TRAVIS + SearchAddress.SEPARATOR + BuildConfig.TRAVIS + SearchAddress.SEPARATOR + BuildConfig.TRAVIS + SearchAddress.SEPARATOR + BuildConfig.TRAVIS + SearchAddress.SEPARATOR + BuildConfig.TRAVIS + SearchAddress.SEPARATOR + BuildConfig.TRAVIS + SearchAddress.SEPARATOR + BuildConfig.TRAVIS + SearchAddress.SEPARATOR + BuildConfig.TRAVIS + SearchAddress.SEPARATOR + BuildConfig.TRAVIS + SearchAddress.SEPARATOR + BuildConfig.TRAVIS + SearchAddress.SEPARATOR + BuildConfig.TRAVIS + SearchAddress.SEPARATOR + BuildConfig.TRAVIS + "}";
    }
}

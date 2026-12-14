package com.google.android.libraries.navigation.internal.cr;

import android.content.Context;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.google.maps.android.BuildConfig;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends bu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f21830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final er f21831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.au f21832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f21833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f21834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gk.d f21835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hi.d f21836g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hw.c f21837h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f21838i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.cs.ah f21839j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f21840k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f21841l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f21842m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f21843n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.eg.h f21844o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f21845p;

    public h(long j7, er erVar, com.google.android.libraries.navigation.internal.nu.au auVar, Context context, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.hi.d dVar2, com.google.android.libraries.navigation.internal.hw.c cVar, Integer num, com.google.android.libraries.navigation.internal.cs.ah ahVar, boolean z6, boolean z7, boolean z8, boolean z9, com.google.android.libraries.navigation.internal.eg.h hVar, boolean z10) {
        this.f21830a = j7;
        this.f21831b = erVar;
        this.f21832c = auVar;
        this.f21833d = context;
        this.f21834e = bVar;
        this.f21835f = dVar;
        this.f21836g = dVar2;
        this.f21838i = num;
        this.f21839j = ahVar;
        this.f21840k = z6;
        this.f21841l = z7;
        this.f21842m = z8;
        this.f21843n = z9;
        this.f21844o = hVar;
        this.f21845p = z10;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.bu
    public final long a() {
        return this.f21830a;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.bu
    public final Context b() {
        return this.f21833d;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.bu
    public final com.google.android.libraries.navigation.internal.cs.ah c() {
        return this.f21839j;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.bu
    public final com.google.android.libraries.navigation.internal.eg.h d() {
        return this.f21844o;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.bu
    public final com.google.android.libraries.navigation.internal.gk.d e() {
        return this.f21835f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bu) {
            bu buVar = (bu) obj;
            if (this.f21830a == buVar.a() && ht.i(this.f21831b, buVar.j()) && this.f21832c.equals(buVar.i()) && this.f21833d.equals(buVar.b()) && this.f21834e.equals(buVar.h()) && this.f21835f.equals(buVar.e())) {
                buVar.q();
                com.google.android.libraries.navigation.internal.hi.d dVar = this.f21836g;
                if (dVar != null ? dVar.equals(buVar.f()) : buVar.f() == null) {
                    buVar.g();
                    Integer num = this.f21838i;
                    if (num != null ? num.equals(buVar.k()) : buVar.k() == null) {
                        if (this.f21839j.equals(buVar.c()) && this.f21840k == buVar.m() && this.f21841l == buVar.l() && this.f21842m == buVar.p() && this.f21843n == buVar.o() && this.f21844o.equals(buVar.d()) && this.f21845p == buVar.n()) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.bu
    public final com.google.android.libraries.navigation.internal.hi.d f() {
        return this.f21836g;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.bu
    public final com.google.android.libraries.navigation.internal.hw.c g() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.bu
    public final com.google.android.libraries.navigation.internal.mb.b h() {
        return this.f21834e;
    }

    public final int hashCode() {
        long j7 = this.f21830a;
        int iHashCode = ((((((((((((int) (j7 ^ (j7 >>> 32))) ^ 1000003) * 1000003) ^ this.f21831b.hashCode()) * 1000003) ^ this.f21832c.hashCode()) * 1000003) ^ this.f21833d.hashCode()) * 1000003) ^ this.f21834e.hashCode()) * 1000003) ^ this.f21835f.hashCode();
        com.google.android.libraries.navigation.internal.hi.d dVar = this.f21836g;
        int iHashCode2 = dVar == null ? 0 : dVar.hashCode();
        int i7 = iHashCode * (-721379959);
        Integer num = this.f21838i;
        return ((((((((((((((((i7 ^ iHashCode2) * (-721379959)) ^ (num != null ? num.hashCode() : 0)) * 1000003) ^ this.f21839j.hashCode()) * 1000003) ^ (true != this.f21840k ? 1237 : 1231)) * 1000003) ^ (true != this.f21841l ? 1237 : 1231)) * 1000003) ^ (true != this.f21842m ? 1237 : 1231)) * 1000003) ^ (true != this.f21843n ? 1237 : 1231)) * 1000003) ^ this.f21844o.hashCode()) * 1000003) ^ (true != this.f21845p ? 1237 : 1231);
    }

    @Override // com.google.android.libraries.navigation.internal.cr.bu
    public final com.google.android.libraries.navigation.internal.nu.au i() {
        return this.f21832c;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.bu
    public final er j() {
        return this.f21831b;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.bu
    public final Integer k() {
        return this.f21838i;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.bu
    public final boolean l() {
        return this.f21841l;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.bu
    public final boolean m() {
        return this.f21840k;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.bu
    public final boolean n() {
        return this.f21845p;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.bu
    public final boolean o() {
        return this.f21843n;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.bu
    public final boolean p() {
        return this.f21842m;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.bu
    public final void q() {
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.eg.h hVar = this.f21844o;
        com.google.android.libraries.navigation.internal.cs.ah ahVar = this.f21839j;
        com.google.android.libraries.navigation.internal.hi.d dVar = this.f21836g;
        com.google.android.libraries.navigation.internal.gk.d dVar2 = this.f21835f;
        com.google.android.libraries.navigation.internal.mb.b bVar = this.f21834e;
        Context context = this.f21833d;
        com.google.android.libraries.navigation.internal.nu.au auVar = this.f21832c;
        return "{" + this.f21830a + SearchAddress.SEPARATOR + String.valueOf(this.f21831b) + SearchAddress.SEPARATOR + String.valueOf(auVar) + SearchAddress.SEPARATOR + String.valueOf(context) + SearchAddress.SEPARATOR + String.valueOf(bVar) + SearchAddress.SEPARATOR + String.valueOf(dVar2) + SearchAddress.SEPARATOR + BuildConfig.TRAVIS + SearchAddress.SEPARATOR + String.valueOf(dVar) + SearchAddress.SEPARATOR + BuildConfig.TRAVIS + SearchAddress.SEPARATOR + this.f21838i + SearchAddress.SEPARATOR + String.valueOf(ahVar) + SearchAddress.SEPARATOR + this.f21840k + SearchAddress.SEPARATOR + this.f21841l + SearchAddress.SEPARATOR + this.f21842m + SearchAddress.SEPARATOR + this.f21843n + SearchAddress.SEPARATOR + String.valueOf(hVar) + SearchAddress.SEPARATOR + this.f21845p + "}";
    }
}

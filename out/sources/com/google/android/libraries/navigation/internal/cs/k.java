package com.google.android.libraries.navigation.internal.cs;

import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
final class k extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bb f22063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ba f22064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bc f22065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f22066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f22067e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f22068f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f22069g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f22070h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f22071i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f22072j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f22073k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.an f22074l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nx.d f22075m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.an f22076n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nx.d f22077o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.an f22078p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nx.d f22079q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f22080r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f22081s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f22082t;

    public k(bb bbVar, ba baVar, bc bcVar, boolean z6, boolean z7, int i7, int i8, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, String str, com.google.android.libraries.navigation.internal.nu.an anVar, com.google.android.libraries.navigation.internal.nx.d dVar, com.google.android.libraries.navigation.internal.nu.an anVar2, com.google.android.libraries.navigation.internal.nx.d dVar2, com.google.android.libraries.navigation.internal.nu.an anVar3, com.google.android.libraries.navigation.internal.nx.d dVar3, boolean z13) {
        this.f22063a = bbVar;
        this.f22064b = baVar;
        this.f22065c = bcVar;
        this.f22066d = z6;
        this.f22081s = z7;
        this.f22067e = i7;
        this.f22068f = i8;
        this.f22082t = z8;
        this.f22069g = z9;
        this.f22070h = z10;
        this.f22071i = z11;
        this.f22072j = z12;
        this.f22073k = str;
        this.f22074l = anVar;
        this.f22075m = dVar;
        this.f22076n = anVar2;
        this.f22077o = dVar2;
        this.f22078p = anVar3;
        this.f22079q = dVar3;
        this.f22080r = z13;
    }

    @Override // com.google.android.libraries.navigation.internal.cs.f
    public final int a() {
        return this.f22068f;
    }

    @Override // com.google.android.libraries.navigation.internal.cs.f
    public final int b() {
        return this.f22067e;
    }

    @Override // com.google.android.libraries.navigation.internal.cs.f
    public final ba c() {
        return this.f22064b;
    }

    @Override // com.google.android.libraries.navigation.internal.cs.f
    public final bb d() {
        return this.f22063a;
    }

    @Override // com.google.android.libraries.navigation.internal.cs.f
    public final bc e() {
        return this.f22065c;
    }

    public final boolean equals(Object obj) {
        String str;
        com.google.android.libraries.navigation.internal.nu.an anVar;
        com.google.android.libraries.navigation.internal.nx.d dVar;
        com.google.android.libraries.navigation.internal.nu.an anVar2;
        com.google.android.libraries.navigation.internal.nx.d dVar2;
        com.google.android.libraries.navigation.internal.nu.an anVar3;
        com.google.android.libraries.navigation.internal.nx.d dVar3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f22063a.equals(fVar.d()) && this.f22064b.equals(fVar.c()) && this.f22065c.equals(fVar.e()) && this.f22066d == fVar.r() && this.f22081s == fVar.q() && this.f22067e == fVar.b() && this.f22068f == fVar.a() && this.f22082t == fVar.o() && this.f22069g == fVar.t() && this.f22070h == fVar.n() && this.f22071i == fVar.m() && this.f22072j == fVar.p() && ((str = this.f22073k) != null ? str.equals(fVar.l()) : fVar.l() == null) && ((anVar = this.f22074l) != null ? anVar.equals(fVar.f()) : fVar.f() == null) && ((dVar = this.f22075m) != null ? dVar.equals(fVar.i()) : fVar.i() == null) && ((anVar2 = this.f22076n) != null ? anVar2.equals(fVar.h()) : fVar.h() == null) && ((dVar2 = this.f22077o) != null ? dVar2.equals(fVar.k()) : fVar.k() == null) && ((anVar3 = this.f22078p) != null ? anVar3.equals(fVar.g()) : fVar.g() == null) && ((dVar3 = this.f22079q) != null ? dVar3.equals(fVar.j()) : fVar.j() == null) && this.f22080r == fVar.s()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.cs.f
    public final com.google.android.libraries.navigation.internal.nu.an f() {
        return this.f22074l;
    }

    @Override // com.google.android.libraries.navigation.internal.cs.f
    public final com.google.android.libraries.navigation.internal.nu.an g() {
        return this.f22078p;
    }

    @Override // com.google.android.libraries.navigation.internal.cs.f
    public final com.google.android.libraries.navigation.internal.nu.an h() {
        return this.f22076n;
    }

    public final int hashCode() {
        int iHashCode = ((((this.f22063a.hashCode() ^ 1000003) * 1000003) ^ this.f22064b.hashCode()) * 1000003) ^ this.f22065c.hashCode();
        String str = this.f22073k;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        int i7 = true != this.f22066d ? 1237 : 1231;
        int i8 = iHashCode * 1000003;
        int i9 = true != this.f22081s ? 1237 : 1231;
        int i10 = (i8 ^ i7) * 1000003;
        int i11 = this.f22067e;
        int i12 = (i10 ^ i9) * 1000003;
        int i13 = this.f22068f;
        int i14 = (i12 ^ i11) * 1000003;
        int i15 = true != this.f22082t ? 1237 : 1231;
        int i16 = (i14 ^ i13) * 1000003;
        int i17 = true != this.f22069g ? 1237 : 1231;
        int i18 = (i16 ^ i15) * 1000003;
        int i19 = (((((((((i18 ^ i17) * 1000003) ^ (true != this.f22070h ? 1237 : 1231)) * 1000003) ^ (true != this.f22071i ? 1237 : 1231)) * 1000003) ^ (true != this.f22072j ? 1237 : 1231)) * 1000003) ^ iHashCode2) * 1000003;
        com.google.android.libraries.navigation.internal.nu.an anVar = this.f22074l;
        int iHashCode3 = (i19 ^ (anVar == null ? 0 : anVar.hashCode())) * 1000003;
        com.google.android.libraries.navigation.internal.nx.d dVar = this.f22075m;
        int iHashCode4 = (iHashCode3 ^ (dVar == null ? 0 : dVar.hashCode())) * 1000003;
        com.google.android.libraries.navigation.internal.nu.an anVar2 = this.f22076n;
        int iHashCode5 = (iHashCode4 ^ (anVar2 == null ? 0 : anVar2.hashCode())) * 1000003;
        com.google.android.libraries.navigation.internal.nx.d dVar2 = this.f22077o;
        int iHashCode6 = (iHashCode5 ^ (dVar2 == null ? 0 : dVar2.hashCode())) * 1000003;
        com.google.android.libraries.navigation.internal.nu.an anVar3 = this.f22078p;
        int iHashCode7 = (iHashCode6 ^ (anVar3 == null ? 0 : anVar3.hashCode())) * 1000003;
        com.google.android.libraries.navigation.internal.nx.d dVar3 = this.f22079q;
        return ((iHashCode7 ^ (dVar3 != null ? dVar3.hashCode() : 0)) * 1000003) ^ (true != this.f22080r ? 1237 : 1231);
    }

    @Override // com.google.android.libraries.navigation.internal.cs.f
    public final com.google.android.libraries.navigation.internal.nx.d i() {
        return this.f22075m;
    }

    @Override // com.google.android.libraries.navigation.internal.cs.f
    public final com.google.android.libraries.navigation.internal.nx.d j() {
        return this.f22079q;
    }

    @Override // com.google.android.libraries.navigation.internal.cs.f
    public final com.google.android.libraries.navigation.internal.nx.d k() {
        return this.f22077o;
    }

    @Override // com.google.android.libraries.navigation.internal.cs.f
    public final String l() {
        return this.f22073k;
    }

    @Override // com.google.android.libraries.navigation.internal.cs.f
    public final boolean m() {
        return this.f22071i;
    }

    @Override // com.google.android.libraries.navigation.internal.cs.f
    public final boolean n() {
        return this.f22070h;
    }

    @Override // com.google.android.libraries.navigation.internal.cs.f
    public final boolean o() {
        return this.f22082t;
    }

    @Override // com.google.android.libraries.navigation.internal.cs.f
    public final boolean p() {
        return this.f22072j;
    }

    @Override // com.google.android.libraries.navigation.internal.cs.f
    public final boolean q() {
        return this.f22081s;
    }

    @Override // com.google.android.libraries.navigation.internal.cs.f
    public final boolean r() {
        return this.f22066d;
    }

    @Override // com.google.android.libraries.navigation.internal.cs.f
    public final boolean s() {
        return this.f22080r;
    }

    @Override // com.google.android.libraries.navigation.internal.cs.f
    public final boolean t() {
        return this.f22069g;
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.nx.d dVar = this.f22079q;
        com.google.android.libraries.navigation.internal.nu.an anVar = this.f22078p;
        com.google.android.libraries.navigation.internal.nx.d dVar2 = this.f22077o;
        com.google.android.libraries.navigation.internal.nu.an anVar2 = this.f22076n;
        com.google.android.libraries.navigation.internal.nx.d dVar3 = this.f22075m;
        com.google.android.libraries.navigation.internal.nu.an anVar3 = this.f22074l;
        bc bcVar = this.f22065c;
        ba baVar = this.f22064b;
        return "{" + String.valueOf(this.f22063a) + SearchAddress.SEPARATOR + String.valueOf(baVar) + SearchAddress.SEPARATOR + String.valueOf(bcVar) + SearchAddress.SEPARATOR + this.f22066d + SearchAddress.SEPARATOR + this.f22081s + SearchAddress.SEPARATOR + this.f22067e + SearchAddress.SEPARATOR + this.f22068f + SearchAddress.SEPARATOR + this.f22082t + SearchAddress.SEPARATOR + this.f22069g + SearchAddress.SEPARATOR + this.f22070h + SearchAddress.SEPARATOR + this.f22071i + SearchAddress.SEPARATOR + this.f22072j + SearchAddress.SEPARATOR + this.f22073k + SearchAddress.SEPARATOR + String.valueOf(anVar3) + SearchAddress.SEPARATOR + String.valueOf(dVar3) + SearchAddress.SEPARATOR + String.valueOf(anVar2) + SearchAddress.SEPARATOR + String.valueOf(dVar2) + SearchAddress.SEPARATOR + String.valueOf(anVar) + SearchAddress.SEPARATOR + String.valueOf(dVar) + SearchAddress.SEPARATOR + this.f22080r + "}";
    }
}

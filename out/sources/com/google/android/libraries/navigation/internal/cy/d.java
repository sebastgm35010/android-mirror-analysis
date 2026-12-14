package com.google.android.libraries.navigation.internal.cy;

import com.google.android.libraries.navigation.internal.ace.ev;
import com.google.android.libraries.navigation.internal.ys.cf;
import com.google.android.libraries.navigation.internal.zq.an;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
final class d extends aa {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f22304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f22305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f22306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ev f22307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ev f22308f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ev f22309g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final w f22310h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pt.af f22311i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.aa f22312j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Integer f22313k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f22314l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f22315m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final cf f22316n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f22317o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final m f22318p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final an f22319q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.acl.j f22320r;

    public d(int i7, int i8, String str, ev evVar, ev evVar2, ev evVar3, w wVar, com.google.android.libraries.navigation.internal.pt.af afVar, com.google.android.libraries.navigation.internal.ya.aa aaVar, Integer num, String str2, String str3, cf cfVar, String str4, m mVar, an anVar, com.google.android.libraries.navigation.internal.acl.j jVar) {
        this.f22304b = i7;
        this.f22305c = i8;
        this.f22306d = str;
        this.f22307e = evVar;
        this.f22308f = evVar2;
        this.f22309g = evVar3;
        this.f22310h = wVar;
        this.f22311i = afVar;
        this.f22312j = aaVar;
        this.f22313k = num;
        this.f22314l = str2;
        this.f22315m = str3;
        this.f22316n = cfVar;
        this.f22317o = str4;
        this.f22318p = mVar;
        this.f22319q = anVar;
        this.f22320r = jVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.aa
    public final int a() {
        return this.f22305c;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.aa
    public final int b() {
        return this.f22304b;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.aa
    public final m c() {
        return this.f22318p;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.aa
    public final w d() {
        return this.f22310h;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.aa
    public final com.google.android.libraries.navigation.internal.pt.af e() {
        return this.f22311i;
    }

    public final boolean equals(Object obj) {
        w wVar;
        com.google.android.libraries.navigation.internal.ya.aa aaVar;
        Integer num;
        String str;
        String str2;
        cf cfVar;
        String str3;
        m mVar;
        an anVar;
        com.google.android.libraries.navigation.internal.acl.j jVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof aa) {
            aa aaVar2 = (aa) obj;
            if (this.f22304b == aaVar2.b() && this.f22305c == aaVar2.a() && this.f22306d.equals(aaVar2.o()) && this.f22307e.equals(aaVar2.j()) && this.f22308f.equals(aaVar2.i()) && this.f22309g.equals(aaVar2.k()) && ((wVar = this.f22310h) != null ? wVar.equals(aaVar2.d()) : aaVar2.d() == null) && this.f22311i.equals(aaVar2.e()) && ((aaVar = this.f22312j) != null ? aaVar.equals(aaVar2.f()) : aaVar2.f() == null) && ((num = this.f22313k) != null ? num.equals(aaVar2.m()) : aaVar2.m() == null) && ((str = this.f22314l) != null ? str.equals(aaVar2.p()) : aaVar2.p() == null) && ((str2 = this.f22315m) != null ? str2.equals(aaVar2.n()) : aaVar2.n() == null) && ((cfVar = this.f22316n) != null ? cfVar.equals(aaVar2.g()) : aaVar2.g() == null) && ((str3 = this.f22317o) != null ? str3.equals(aaVar2.q()) : aaVar2.q() == null) && ((mVar = this.f22318p) != null ? mVar.equals(aaVar2.c()) : aaVar2.c() == null) && ((anVar = this.f22319q) != null ? anVar.equals(aaVar2.h()) : aaVar2.h() == null) && ((jVar = this.f22320r) != null ? jVar.equals(aaVar2.l()) : aaVar2.l() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.aa
    public final com.google.android.libraries.navigation.internal.ya.aa f() {
        return this.f22312j;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.aa
    public final cf g() {
        return this.f22316n;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.aa
    public final an h() {
        return this.f22319q;
    }

    public final int hashCode() {
        int iN;
        int iHashCode = ((((((((((this.f22304b ^ 1000003) * 1000003) ^ this.f22305c) * 1000003) ^ this.f22306d.hashCode()) * 1000003) ^ this.f22307e.hashCode()) * 1000003) ^ this.f22308f.hashCode()) * 1000003) ^ this.f22309g.hashCode();
        w wVar = this.f22310h;
        int iN2 = 0;
        int iHashCode2 = ((((iHashCode * 1000003) ^ (wVar == null ? 0 : wVar.hashCode())) * 1000003) ^ this.f22311i.hashCode()) * 1000003;
        com.google.android.libraries.navigation.internal.ya.aa aaVar = this.f22312j;
        int iHashCode3 = (iHashCode2 ^ (aaVar == null ? 0 : aaVar.hashCode())) * 1000003;
        Integer num = this.f22313k;
        int iHashCode4 = (iHashCode3 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f22314l;
        int iHashCode5 = (iHashCode4 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f22315m;
        int iHashCode6 = (iHashCode5 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        cf cfVar = this.f22316n;
        int iHashCode7 = (iHashCode6 ^ (cfVar == null ? 0 : cfVar.hashCode())) * 1000003;
        String str3 = this.f22317o;
        int iHashCode8 = (iHashCode7 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        m mVar = this.f22318p;
        int iHashCode9 = (iHashCode8 ^ (mVar == null ? 0 : mVar.hashCode())) * 1000003;
        an anVar = this.f22319q;
        if (anVar == null) {
            iN = 0;
        } else if (anVar.G()) {
            iN = anVar.n();
        } else {
            int iN3 = anVar.ak;
            if (iN3 == 0) {
                iN3 = anVar.n();
                anVar.ak = iN3;
            }
            iN = iN3;
        }
        int i7 = (iHashCode9 ^ iN) * 1000003;
        com.google.android.libraries.navigation.internal.acl.j jVar = this.f22320r;
        if (jVar != null) {
            if (jVar.G()) {
                iN2 = jVar.n();
            } else {
                iN2 = jVar.ak;
                if (iN2 == 0) {
                    iN2 = jVar.n();
                    jVar.ak = iN2;
                }
            }
        }
        return i7 ^ iN2;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.aa
    public final ev i() {
        return this.f22308f;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.aa
    public final ev j() {
        return this.f22307e;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.aa
    public final ev k() {
        return this.f22309g;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.aa
    public final com.google.android.libraries.navigation.internal.acl.j l() {
        return this.f22320r;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.aa
    public final Integer m() {
        return this.f22313k;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.aa
    public final String n() {
        return this.f22315m;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.aa
    public final String o() {
        return this.f22306d;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.aa
    public final String p() {
        return this.f22314l;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.aa
    public final String q() {
        return this.f22317o;
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.acl.j jVar = this.f22320r;
        an anVar = this.f22319q;
        m mVar = this.f22318p;
        cf cfVar = this.f22316n;
        com.google.android.libraries.navigation.internal.ya.aa aaVar = this.f22312j;
        com.google.android.libraries.navigation.internal.pt.af afVar = this.f22311i;
        w wVar = this.f22310h;
        ev evVar = this.f22309g;
        ev evVar2 = this.f22308f;
        return "{" + this.f22304b + SearchAddress.SEPARATOR + this.f22305c + SearchAddress.SEPARATOR + this.f22306d + SearchAddress.SEPARATOR + String.valueOf(this.f22307e) + SearchAddress.SEPARATOR + String.valueOf(evVar2) + SearchAddress.SEPARATOR + String.valueOf(evVar) + SearchAddress.SEPARATOR + String.valueOf(wVar) + SearchAddress.SEPARATOR + String.valueOf(afVar) + SearchAddress.SEPARATOR + String.valueOf(aaVar) + SearchAddress.SEPARATOR + this.f22313k + SearchAddress.SEPARATOR + this.f22314l + SearchAddress.SEPARATOR + this.f22315m + SearchAddress.SEPARATOR + String.valueOf(cfVar) + SearchAddress.SEPARATOR + this.f22317o + SearchAddress.SEPARATOR + String.valueOf(mVar) + SearchAddress.SEPARATOR + String.valueOf(anVar) + SearchAddress.SEPARATOR + String.valueOf(jVar) + "}";
    }
}

package com.google.android.libraries.navigation.internal.cy;

import com.google.android.libraries.navigation.internal.nu.an;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final an f22331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nx.d f22332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final an f22333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nx.d f22334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final an f22335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nx.d f22336f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final an f22337g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nx.d f22338h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final an f22339i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nx.d f22340j;

    public f(an anVar, com.google.android.libraries.navigation.internal.nx.d dVar, an anVar2, com.google.android.libraries.navigation.internal.nx.d dVar2, an anVar3, com.google.android.libraries.navigation.internal.nx.d dVar3, an anVar4, com.google.android.libraries.navigation.internal.nx.d dVar4, an anVar5, com.google.android.libraries.navigation.internal.nx.d dVar5) {
        this.f22331a = anVar;
        this.f22332b = dVar;
        this.f22333c = anVar2;
        this.f22334d = dVar2;
        this.f22335e = anVar3;
        this.f22336f = dVar3;
        this.f22337g = anVar4;
        this.f22338h = dVar4;
        this.f22339i = anVar5;
        this.f22340j = dVar5;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.w
    public final an a() {
        return this.f22333c;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.w
    public final an b() {
        return this.f22331a;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.w
    public final an c() {
        return this.f22335e;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.w
    public final an d() {
        return this.f22337g;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.w
    public final an e() {
        return this.f22339i;
    }

    public final boolean equals(Object obj) {
        an anVar;
        com.google.android.libraries.navigation.internal.nx.d dVar;
        an anVar2;
        com.google.android.libraries.navigation.internal.nx.d dVar2;
        an anVar3;
        com.google.android.libraries.navigation.internal.nx.d dVar3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof w) {
            w wVar = (w) obj;
            if (this.f22331a.equals(wVar.b()) && this.f22332b.equals(wVar.g()) && this.f22333c.equals(wVar.a()) && this.f22334d.equals(wVar.f()) && ((anVar = this.f22335e) != null ? anVar.equals(wVar.c()) : wVar.c() == null) && ((dVar = this.f22336f) != null ? dVar.equals(wVar.h()) : wVar.h() == null) && ((anVar2 = this.f22337g) != null ? anVar2.equals(wVar.d()) : wVar.d() == null) && ((dVar2 = this.f22338h) != null ? dVar2.equals(wVar.i()) : wVar.i() == null) && ((anVar3 = this.f22339i) != null ? anVar3.equals(wVar.e()) : wVar.e() == null) && ((dVar3 = this.f22340j) != null ? dVar3.equals(wVar.j()) : wVar.j() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.w
    public final com.google.android.libraries.navigation.internal.nx.d f() {
        return this.f22334d;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.w
    public final com.google.android.libraries.navigation.internal.nx.d g() {
        return this.f22332b;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.w
    public final com.google.android.libraries.navigation.internal.nx.d h() {
        return this.f22336f;
    }

    public final int hashCode() {
        int iHashCode = ((((((this.f22331a.hashCode() ^ 1000003) * 1000003) ^ this.f22332b.hashCode()) * 1000003) ^ this.f22333c.hashCode()) * 1000003) ^ this.f22334d.hashCode();
        an anVar = this.f22335e;
        int iHashCode2 = ((iHashCode * 1000003) ^ (anVar == null ? 0 : anVar.hashCode())) * 1000003;
        com.google.android.libraries.navigation.internal.nx.d dVar = this.f22336f;
        int iHashCode3 = (iHashCode2 ^ (dVar == null ? 0 : dVar.hashCode())) * 1000003;
        an anVar2 = this.f22337g;
        int iHashCode4 = (iHashCode3 ^ (anVar2 == null ? 0 : anVar2.hashCode())) * 1000003;
        com.google.android.libraries.navigation.internal.nx.d dVar2 = this.f22338h;
        int iHashCode5 = (iHashCode4 ^ (dVar2 == null ? 0 : dVar2.hashCode())) * 1000003;
        an anVar3 = this.f22339i;
        int iHashCode6 = (iHashCode5 ^ (anVar3 == null ? 0 : anVar3.hashCode())) * 1000003;
        com.google.android.libraries.navigation.internal.nx.d dVar3 = this.f22340j;
        return iHashCode6 ^ (dVar3 != null ? dVar3.hashCode() : 0);
    }

    @Override // com.google.android.libraries.navigation.internal.cy.w
    public final com.google.android.libraries.navigation.internal.nx.d i() {
        return this.f22338h;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.w
    public final com.google.android.libraries.navigation.internal.nx.d j() {
        return this.f22340j;
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.nx.d dVar = this.f22340j;
        an anVar = this.f22339i;
        com.google.android.libraries.navigation.internal.nx.d dVar2 = this.f22338h;
        an anVar2 = this.f22337g;
        com.google.android.libraries.navigation.internal.nx.d dVar3 = this.f22336f;
        an anVar3 = this.f22335e;
        com.google.android.libraries.navigation.internal.nx.d dVar4 = this.f22334d;
        an anVar4 = this.f22333c;
        com.google.android.libraries.navigation.internal.nx.d dVar5 = this.f22332b;
        return "{" + String.valueOf(this.f22331a) + SearchAddress.SEPARATOR + String.valueOf(dVar5) + SearchAddress.SEPARATOR + String.valueOf(anVar4) + SearchAddress.SEPARATOR + String.valueOf(dVar4) + SearchAddress.SEPARATOR + String.valueOf(anVar3) + SearchAddress.SEPARATOR + String.valueOf(dVar3) + SearchAddress.SEPARATOR + String.valueOf(anVar2) + SearchAddress.SEPARATOR + String.valueOf(dVar2) + SearchAddress.SEPARATOR + String.valueOf(anVar) + SearchAddress.SEPARATOR + String.valueOf(dVar) + "}";
    }
}

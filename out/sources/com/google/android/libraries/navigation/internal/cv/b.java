package com.google.android.libraries.navigation.internal.cv;

import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.nu.au;
import com.google.maps.android.BuildConfig;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final al f22141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f22142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f22143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f22144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f22145e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final au f22146f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f22147g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gk.d f22148h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hi.d f22149i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final bd f22150j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.cx.a f22151k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.oq.s f22152l;

    public b(al alVar, boolean z6, boolean z7, boolean z8, int i7, au auVar, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.hi.d dVar2, com.google.android.libraries.navigation.internal.oq.s sVar, com.google.android.libraries.navigation.internal.cx.a aVar, bd bdVar) {
        this.f22141a = alVar;
        this.f22142b = z6;
        this.f22143c = z7;
        this.f22144d = z8;
        this.f22145e = i7;
        this.f22146f = auVar;
        this.f22147g = bVar;
        this.f22148h = dVar;
        this.f22149i = dVar2;
        this.f22152l = sVar;
        this.f22151k = aVar;
        this.f22150j = bdVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.n
    public final int a() {
        return this.f22145e;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.n
    public final bd b() {
        return this.f22150j;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.n
    public final com.google.android.libraries.navigation.internal.gk.d c() {
        return this.f22148h;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.n
    public final com.google.android.libraries.navigation.internal.hi.d d() {
        return this.f22149i;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.n
    public final com.google.android.libraries.navigation.internal.mb.b e() {
        return this.f22147g;
    }

    public final boolean equals(Object obj) {
        au auVar;
        com.google.android.libraries.navigation.internal.mb.b bVar;
        com.google.android.libraries.navigation.internal.gk.d dVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.f22141a.equals(nVar.h()) && this.f22142b == nVar.i() && this.f22143c == nVar.j() && this.f22144d == nVar.k() && this.f22145e == nVar.a() && ((auVar = this.f22146f) != null ? auVar.equals(nVar.f()) : nVar.f() == null) && ((bVar = this.f22147g) != null ? bVar.equals(nVar.e()) : nVar.e() == null) && ((dVar = this.f22148h) != null ? dVar.equals(nVar.c()) : nVar.c() == null)) {
                nVar.m();
                com.google.android.libraries.navigation.internal.hi.d dVar2 = this.f22149i;
                if (dVar2 != null ? dVar2.equals(nVar.d()) : nVar.d() == null) {
                    com.google.android.libraries.navigation.internal.oq.s sVar = this.f22152l;
                    if (sVar != null ? sVar.equals(nVar.g()) : nVar.g() == null) {
                        com.google.android.libraries.navigation.internal.cx.a aVar = this.f22151k;
                        if (aVar != null ? aVar.equals(nVar.l()) : nVar.l() == null) {
                            bd bdVar = this.f22150j;
                            if (bdVar != null ? bdVar.equals(nVar.b()) : nVar.b() == null) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.n
    public final au f() {
        return this.f22146f;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.n
    public final com.google.android.libraries.navigation.internal.oq.s g() {
        return this.f22152l;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.n
    public final al h() {
        return this.f22141a;
    }

    public final int hashCode() {
        int iHashCode = this.f22141a.hashCode() ^ 1000003;
        au auVar = this.f22146f;
        int iHashCode2 = ((((((((((iHashCode * 1000003) ^ (true != this.f22142b ? 1237 : 1231)) * 1000003) ^ (true != this.f22143c ? 1237 : 1231)) * 1000003) ^ (true != this.f22144d ? 1237 : 1231)) * 1000003) ^ this.f22145e) * 1000003) ^ (auVar == null ? 0 : auVar.hashCode())) * 1000003;
        com.google.android.libraries.navigation.internal.mb.b bVar = this.f22147g;
        int iHashCode3 = (iHashCode2 ^ (bVar == null ? 0 : bVar.hashCode())) * 1000003;
        com.google.android.libraries.navigation.internal.gk.d dVar = this.f22148h;
        int iHashCode4 = iHashCode3 ^ (dVar == null ? 0 : dVar.hashCode());
        com.google.android.libraries.navigation.internal.hi.d dVar2 = this.f22149i;
        int iHashCode5 = ((iHashCode4 * (-721379959)) ^ (dVar2 == null ? 0 : dVar2.hashCode())) * 1000003;
        com.google.android.libraries.navigation.internal.oq.s sVar = this.f22152l;
        int iHashCode6 = (iHashCode5 ^ (sVar == null ? 0 : sVar.hashCode())) * 1000003;
        com.google.android.libraries.navigation.internal.cx.a aVar = this.f22151k;
        int iHashCode7 = (iHashCode6 ^ (aVar == null ? 0 : aVar.hashCode())) * 1000003;
        bd bdVar = this.f22150j;
        return iHashCode7 ^ (bdVar != null ? bdVar.hashCode() : 0);
    }

    @Override // com.google.android.libraries.navigation.internal.cv.n
    public final boolean i() {
        return this.f22142b;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.n
    public final boolean j() {
        return this.f22143c;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.n
    public final boolean k() {
        return this.f22144d;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.n
    public final com.google.android.libraries.navigation.internal.cx.a l() {
        return this.f22151k;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.n
    public final void m() {
    }

    public final String toString() {
        bd bdVar = this.f22150j;
        com.google.android.libraries.navigation.internal.cx.a aVar = this.f22151k;
        com.google.android.libraries.navigation.internal.oq.s sVar = this.f22152l;
        com.google.android.libraries.navigation.internal.hi.d dVar = this.f22149i;
        com.google.android.libraries.navigation.internal.gk.d dVar2 = this.f22148h;
        com.google.android.libraries.navigation.internal.mb.b bVar = this.f22147g;
        au auVar = this.f22146f;
        return "{" + String.valueOf(this.f22141a) + SearchAddress.SEPARATOR + this.f22142b + SearchAddress.SEPARATOR + this.f22143c + SearchAddress.SEPARATOR + this.f22144d + SearchAddress.SEPARATOR + this.f22145e + SearchAddress.SEPARATOR + String.valueOf(auVar) + SearchAddress.SEPARATOR + String.valueOf(bVar) + SearchAddress.SEPARATOR + String.valueOf(dVar2) + SearchAddress.SEPARATOR + BuildConfig.TRAVIS + SearchAddress.SEPARATOR + String.valueOf(dVar) + SearchAddress.SEPARATOR + String.valueOf(sVar) + SearchAddress.SEPARATOR + String.valueOf(aVar) + SearchAddress.SEPARATOR + String.valueOf(bdVar) + "}";
    }
}

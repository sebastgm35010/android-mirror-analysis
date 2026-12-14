package com.google.android.libraries.navigation.internal.rc;

import com.google.android.libraries.navigation.internal.acb.ad;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f33975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.sn.h f33976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.sn.f f33977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ad f33978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q f33979e;

    public h(ad adVar, q qVar, m mVar, com.google.android.libraries.navigation.internal.sn.h hVar, com.google.android.libraries.navigation.internal.sn.f fVar) {
        this.f33978d = adVar;
        this.f33979e = qVar;
        this.f33975a = mVar;
        this.f33976b = hVar;
        this.f33977c = fVar;
    }

    @Override // com.google.android.libraries.navigation.internal.rc.b
    public final m c() {
        return this.f33975a;
    }

    @Override // com.google.android.libraries.navigation.internal.rc.b
    public final q d() {
        return this.f33979e;
    }

    @Override // com.google.android.libraries.navigation.internal.rc.b
    public final com.google.android.libraries.navigation.internal.sn.f e() {
        return this.f33977c;
    }

    public final boolean equals(Object obj) {
        com.google.android.libraries.navigation.internal.sn.h hVar;
        com.google.android.libraries.navigation.internal.sn.f fVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f33978d.equals(bVar.g()) && this.f33979e.equals(bVar.d()) && this.f33975a.equals(bVar.c()) && ((hVar = this.f33976b) != null ? hVar.equals(bVar.f()) : bVar.f() == null) && ((fVar = this.f33977c) != null ? fVar.equals(bVar.e()) : bVar.e() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.rc.b
    public final com.google.android.libraries.navigation.internal.sn.h f() {
        return this.f33976b;
    }

    @Override // com.google.android.libraries.navigation.internal.rc.b
    public final ad g() {
        return this.f33978d;
    }

    public final int hashCode() {
        int iN;
        ad adVar = this.f33978d;
        if (adVar.G()) {
            iN = adVar.n();
        } else {
            int iN2 = adVar.ak;
            if (iN2 == 0) {
                iN2 = adVar.n();
                adVar.ak = iN2;
            }
            iN = iN2;
        }
        int iHashCode = ((((iN ^ 1000003) * 1000003) ^ this.f33979e.hashCode()) * 1000003) ^ this.f33975a.hashCode();
        com.google.android.libraries.navigation.internal.sn.h hVar = this.f33976b;
        int iHashCode2 = ((iHashCode * 1000003) ^ (hVar == null ? 0 : hVar.hashCode())) * 1000003;
        com.google.android.libraries.navigation.internal.sn.f fVar = this.f33977c;
        return iHashCode2 ^ (fVar != null ? fVar.hashCode() : 0);
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.sn.f fVar = this.f33977c;
        com.google.android.libraries.navigation.internal.sn.h hVar = this.f33976b;
        m mVar = this.f33975a;
        q qVar = this.f33979e;
        return "AggregatedNavigationState{guidanceUpdateEvent=" + String.valueOf(this.f33978d) + ", prototypeNavigationData=" + String.valueOf(qVar) + ", guidanceMode=" + String.valueOf(mVar) + ", guidedNavState=" + String.valueOf(hVar) + ", freeNavState=" + String.valueOf(fVar) + "}";
    }
}

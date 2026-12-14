package com.google.android.libraries.navigation.internal.ju;

import com.google.maps.android.BuildConfig;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ys.l f26960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ys.t f26961b;

    public b(com.google.android.libraries.navigation.internal.ys.l lVar, com.google.android.libraries.navigation.internal.ys.t tVar) {
        this.f26960a = lVar;
        this.f26961b = tVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ju.n
    public final com.google.android.libraries.navigation.internal.ys.l a() {
        return this.f26960a;
    }

    @Override // com.google.android.libraries.navigation.internal.ju.n
    public final com.google.android.libraries.navigation.internal.ys.t b() {
        return this.f26961b;
    }

    @Override // com.google.android.libraries.navigation.internal.ju.n
    public final void c() {
    }

    @Override // com.google.android.libraries.navigation.internal.ju.n
    public final void d() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.f26960a.equals(nVar.a())) {
                nVar.c();
                com.google.android.libraries.navigation.internal.ys.t tVar = this.f26961b;
                if (tVar != null ? tVar.equals(nVar.b()) : nVar.b() == null) {
                    nVar.d();
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iN;
        int iHashCode = this.f26960a.hashCode() ^ 1000003;
        com.google.android.libraries.navigation.internal.ys.t tVar = this.f26961b;
        if (tVar == null) {
            iN = 0;
        } else if (tVar.G()) {
            iN = tVar.n();
        } else {
            int iN2 = tVar.ak;
            if (iN2 == 0) {
                iN2 = tVar.n();
                tVar.ak = iN2;
            }
            iN = iN2;
        }
        return (((iHashCode * (-721379959)) ^ iN) * 1000003) ^ 1237;
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ys.t tVar = this.f26961b;
        return "{" + String.valueOf(this.f26960a) + SearchAddress.SEPARATOR + BuildConfig.TRAVIS + SearchAddress.SEPARATOR + String.valueOf(tVar) + SearchAddress.SEPARATOR + "false}";
    }
}

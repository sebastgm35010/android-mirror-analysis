package com.google.android.libraries.navigation.internal.cy;

import com.google.android.libraries.navigation.internal.ace.ev;
import com.google.android.libraries.navigation.internal.zq.an;
import com.google.maps.android.BuildConfig;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f22348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ev f22349b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f22350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f22351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f22352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final an f22353f;

    public h(int i7, int i8, String str, m mVar, ev evVar, an anVar) {
        this.f22350c = i7;
        this.f22351d = i8;
        this.f22352e = str;
        this.f22348a = mVar;
        this.f22353f = anVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.ac
    public final int a() {
        return this.f22351d;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.ac
    public final int b() {
        return this.f22350c;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.ac
    public final m c() {
        return this.f22348a;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.ac
    public final an d() {
        return this.f22353f;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.ac
    public final ev e() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ac) {
            ac acVar = (ac) obj;
            if (this.f22350c == acVar.b() && this.f22351d == acVar.a() && this.f22352e.equals(acVar.f()) && this.f22348a.equals(acVar.c())) {
                acVar.e();
                an anVar = this.f22353f;
                if (anVar != null ? anVar.equals(acVar.d()) : acVar.d() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.ac
    public final String f() {
        return this.f22352e;
    }

    public final int hashCode() {
        int iN;
        int iHashCode = ((((((this.f22350c ^ 1000003) * 1000003) ^ this.f22351d) * 1000003) ^ this.f22352e.hashCode()) * 1000003) ^ this.f22348a.hashCode();
        an anVar = this.f22353f;
        if (anVar == null) {
            iN = 0;
        } else if (anVar.G()) {
            iN = anVar.n();
        } else {
            int iN2 = anVar.ak;
            if (iN2 == 0) {
                iN2 = anVar.n();
                anVar.ak = iN2;
            }
            iN = iN2;
        }
        return (iHashCode * (-721379959)) ^ iN;
    }

    public final String toString() {
        an anVar = this.f22353f;
        return "{" + this.f22350c + SearchAddress.SEPARATOR + this.f22351d + SearchAddress.SEPARATOR + this.f22352e + SearchAddress.SEPARATOR + String.valueOf(this.f22348a) + SearchAddress.SEPARATOR + BuildConfig.TRAVIS + SearchAddress.SEPARATOR + String.valueOf(anVar) + "}";
    }
}

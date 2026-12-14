package com.google.android.libraries.navigation.internal.cv;

import com.google.android.libraries.navigation.internal.zq.an;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f22168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f22169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f22170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final an f22171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.abf.c f22172e;

    public h(String str, int i7, int i8, an anVar, com.google.android.libraries.navigation.internal.abf.c cVar) {
        this.f22168a = str;
        this.f22169b = i7;
        this.f22170c = i8;
        this.f22171d = anVar;
        this.f22172e = cVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.t
    public final int a() {
        return this.f22170c;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.t
    public final int b() {
        return this.f22169b;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.t
    public final an c() {
        return this.f22171d;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.t
    public final com.google.android.libraries.navigation.internal.abf.c d() {
        return this.f22172e;
    }

    @Override // com.google.android.libraries.navigation.internal.cv.t
    public final String e() {
        return this.f22168a;
    }

    public final boolean equals(Object obj) {
        an anVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (this.f22168a.equals(tVar.e()) && this.f22169b == tVar.b() && this.f22170c == tVar.a() && ((anVar = this.f22171d) != null ? anVar.equals(tVar.c()) : tVar.c() == null) && this.f22172e.equals(tVar.d())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iN;
        int iHashCode = this.f22168a.hashCode() ^ 1000003;
        an anVar = this.f22171d;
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
        return (((((((iHashCode * 1000003) ^ this.f22169b) * 1000003) ^ this.f22170c) * 1000003) ^ iN) * 1000003) ^ this.f22172e.hashCode();
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.abf.c cVar = this.f22172e;
        return "{" + this.f22168a + SearchAddress.SEPARATOR + this.f22169b + SearchAddress.SEPARATOR + this.f22170c + SearchAddress.SEPARATOR + String.valueOf(this.f22171d) + SearchAddress.SEPARATOR + String.valueOf(cVar) + "}";
    }
}

package com.google.android.libraries.navigation.internal.cw;

import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.ys.cf;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f22206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f22207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ej f22209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final cf f22210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f22211f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f22212g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f22213h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Boolean f22214i;

    public b(Integer num, Integer num2, String str, ej ejVar, cf cfVar, String str2, String str3, String str4, Boolean bool) {
        this.f22206a = num;
        this.f22207b = num2;
        this.f22208c = str;
        this.f22209d = ejVar;
        this.f22210e = cfVar;
        this.f22211f = str2;
        this.f22212g = str3;
        this.f22213h = str4;
        this.f22214i = bool;
    }

    @Override // com.google.android.libraries.navigation.internal.cw.h
    public final cf a() {
        return this.f22210e;
    }

    @Override // com.google.android.libraries.navigation.internal.cw.h
    public final ej b() {
        return this.f22209d;
    }

    @Override // com.google.android.libraries.navigation.internal.cw.h
    public final Boolean c() {
        return this.f22214i;
    }

    @Override // com.google.android.libraries.navigation.internal.cw.h
    public final Integer d() {
        return this.f22207b;
    }

    @Override // com.google.android.libraries.navigation.internal.cw.h
    public final Integer e() {
        return this.f22206a;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f22206a.equals(hVar.e()) && this.f22207b.equals(hVar.d()) && this.f22208c.equals(hVar.h()) && this.f22209d.equals(hVar.b()) && this.f22210e.equals(hVar.a()) && ((str = this.f22211f) != null ? str.equals(hVar.i()) : hVar.i() == null) && ((str2 = this.f22212g) != null ? str2.equals(hVar.g()) : hVar.g() == null) && ((str3 = this.f22213h) != null ? str3.equals(hVar.f()) : hVar.f() == null) && this.f22214i.equals(hVar.c())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.cw.h
    public final String f() {
        return this.f22213h;
    }

    @Override // com.google.android.libraries.navigation.internal.cw.h
    public final String g() {
        return this.f22212g;
    }

    @Override // com.google.android.libraries.navigation.internal.cw.h
    public final String h() {
        return this.f22208c;
    }

    public final int hashCode() {
        int iN;
        int iHashCode = ((((this.f22206a.hashCode() ^ 1000003) * 1000003) ^ this.f22207b.hashCode()) * 1000003) ^ this.f22208c.hashCode();
        ej ejVar = this.f22209d;
        if (ejVar.G()) {
            iN = ejVar.n();
        } else {
            int iN2 = ejVar.ak;
            if (iN2 == 0) {
                iN2 = ejVar.n();
                ejVar.ak = iN2;
            }
            iN = iN2;
        }
        int iHashCode2 = ((((iHashCode * 1000003) ^ iN) * 1000003) ^ this.f22210e.hashCode()) * 1000003;
        String str = this.f22211f;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f22212g;
        int iHashCode4 = (iHashCode3 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f22213h;
        return ((iHashCode4 ^ (str3 != null ? str3.hashCode() : 0)) * 1000003) ^ this.f22214i.hashCode();
    }

    @Override // com.google.android.libraries.navigation.internal.cw.h
    public final String i() {
        return this.f22211f;
    }

    public final String toString() {
        cf cfVar = this.f22210e;
        return "{" + this.f22206a + SearchAddress.SEPARATOR + this.f22207b + SearchAddress.SEPARATOR + this.f22208c + SearchAddress.SEPARATOR + String.valueOf(this.f22209d) + SearchAddress.SEPARATOR + String.valueOf(cfVar) + SearchAddress.SEPARATOR + this.f22211f + SearchAddress.SEPARATOR + this.f22212g + SearchAddress.SEPARATOR + this.f22213h + SearchAddress.SEPARATOR + this.f22214i + "}";
    }
}

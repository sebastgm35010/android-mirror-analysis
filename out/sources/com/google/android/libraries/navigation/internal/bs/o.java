package com.google.android.libraries.navigation.internal.bs;

import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
final class o extends bv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f21134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f21136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f21137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.br f21138e;

    public o(int i7, int i8, boolean z6, boolean z7, com.google.android.libraries.navigation.internal.ya.br brVar) {
        this.f21134a = i7;
        this.f21135b = i8;
        this.f21136c = z6;
        this.f21137d = z7;
        this.f21138e = brVar;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.bv
    public final int a() {
        return this.f21134a;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.bv
    public final int b() {
        return this.f21135b;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.bv
    public final com.google.android.libraries.navigation.internal.ya.br c() {
        return this.f21138e;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.bv
    public final boolean d() {
        return this.f21136c;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.bv
    public final boolean e() {
        return this.f21137d;
    }

    public final boolean equals(Object obj) {
        com.google.android.libraries.navigation.internal.ya.br brVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof bv) {
            bv bvVar = (bv) obj;
            if (this.f21134a == bvVar.a() && this.f21135b == bvVar.b() && this.f21136c == bvVar.d() && this.f21137d == bvVar.e() && ((brVar = this.f21138e) != null ? brVar.equals(bvVar.c()) : bvVar.c() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        com.google.android.libraries.navigation.internal.ya.br brVar = this.f21138e;
        int iHashCode = brVar == null ? 0 : brVar.hashCode();
        int i7 = this.f21134a;
        int i8 = this.f21135b;
        return iHashCode ^ ((((((((i7 ^ 1000003) * 1000003) ^ i8) * 1000003) ^ (true != this.f21136c ? 1237 : 1231)) * 1000003) ^ (true != this.f21137d ? 1237 : 1231)) * 1000003);
    }

    public final String toString() {
        return "{" + this.f21134a + SearchAddress.SEPARATOR + this.f21135b + SearchAddress.SEPARATOR + this.f21136c + SearchAddress.SEPARATOR + this.f21137d + SearchAddress.SEPARATOR + String.valueOf(this.f21138e) + "}";
    }
}

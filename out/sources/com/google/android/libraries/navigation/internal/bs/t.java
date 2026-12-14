package com.google.android.libraries.navigation.internal.bs;

import com.google.android.libraries.navigation.internal.aco.lj;
import com.google.maps.android.BuildConfig;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
final class t extends ci {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.r f21198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f21199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f21200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f21201d;

    public t(com.google.android.libraries.geo.mapcore.api.model.r rVar, long j7, int i7, int i8) {
        this.f21198a = rVar;
        this.f21199b = j7;
        this.f21200c = i7;
        this.f21201d = i8;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.ci
    public final int a() {
        return this.f21200c;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.ci
    public final long b() {
        return this.f21199b;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.ci
    public final com.google.android.libraries.geo.mapcore.api.model.r c() {
        return this.f21198a;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.ci
    public final int d() {
        return this.f21201d;
    }

    public final boolean equals(Object obj) {
        int i7;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ci) {
            ci ciVar = (ci) obj;
            if (this.f21198a.equals(ciVar.c()) && this.f21199b == ciVar.b() && this.f21200c == ciVar.a() && ((i7 = this.f21201d) != 0 ? i7 == ciVar.d() : ciVar.d() == 0)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f21198a.hashCode() ^ 1000003;
        int i7 = this.f21201d;
        int iA = i7 == 0 ? 0 : lj.a(i7);
        long j7 = this.f21199b;
        return (((((iHashCode * 1000003) ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003) ^ this.f21200c) * 1000003) ^ iA;
    }

    public final String toString() {
        int i7 = this.f21201d;
        return "{" + String.valueOf(this.f21198a) + SearchAddress.SEPARATOR + this.f21199b + SearchAddress.SEPARATOR + this.f21200c + SearchAddress.SEPARATOR + String.valueOf(i7 != 0 ? lj.toString$ar$edu$badbf1e6_0(i7) : BuildConfig.TRAVIS) + "}";
    }
}

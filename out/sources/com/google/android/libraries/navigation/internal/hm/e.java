package com.google.android.libraries.navigation.internal.hm;

import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
final class e extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f25977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f25978b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f25979e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.p.d f25980f;

    public e(Integer num, Integer num2, boolean z6, com.google.android.libraries.navigation.internal.p.d dVar) {
        this.f25977a = num;
        this.f25978b = num2;
        this.f25979e = z6;
        this.f25980f = dVar;
    }

    @Override // com.google.android.libraries.navigation.internal.hm.x
    public final com.google.android.libraries.navigation.internal.p.d a() {
        return this.f25980f;
    }

    @Override // com.google.android.libraries.navigation.internal.hm.x
    public final Integer b() {
        return this.f25978b;
    }

    @Override // com.google.android.libraries.navigation.internal.hm.x
    public final Integer c() {
        return this.f25977a;
    }

    @Override // com.google.android.libraries.navigation.internal.hm.x
    public final boolean d() {
        return this.f25979e;
    }

    @Override // com.google.android.libraries.navigation.internal.hm.x
    public final void e() {
    }

    public final boolean equals(Object obj) {
        com.google.android.libraries.navigation.internal.p.d dVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof x) {
            x xVar = (x) obj;
            Integer num = this.f25977a;
            if (num != null ? num.equals(xVar.c()) : xVar.c() == null) {
                Integer num2 = this.f25978b;
                if (num2 != null ? num2.equals(xVar.b()) : xVar.b() == null) {
                    xVar.e();
                    if (this.f25979e == xVar.d() && ((dVar = this.f25980f) != null ? dVar.equals(xVar.a()) : xVar.a() == null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Integer num = this.f25977a;
        int iHashCode = num == null ? 0 : num.hashCode();
        Integer num2 = this.f25978b;
        int iHashCode2 = (((((((iHashCode ^ 1000003) * 1000003) ^ (num2 == null ? 0 : num2.hashCode())) * 1000003) ^ 1237) * 1000003) ^ (true != this.f25979e ? 1237 : 1231)) * 1000003;
        com.google.android.libraries.navigation.internal.p.d dVar = this.f25980f;
        return iHashCode2 ^ (dVar != null ? dVar.hashCode() : 0);
    }

    public final String toString() {
        return "{" + this.f25977a + SearchAddress.SEPARATOR + this.f25978b + SearchAddress.SEPARATOR + false + SearchAddress.SEPARATOR + this.f25979e + SearchAddress.SEPARATOR + String.valueOf(this.f25980f) + "}";
    }
}

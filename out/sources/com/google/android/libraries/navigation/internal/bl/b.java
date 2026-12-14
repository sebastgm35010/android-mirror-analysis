package com.google.android.libraries.navigation.internal.bl;

import com.google.android.libraries.navigation.internal.aef.id;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final id f20533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gt.e f20534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gs.e f20535c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f20536d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f20537e;

    public b(id idVar, com.google.android.libraries.navigation.internal.gt.e eVar, boolean z6, long j7, com.google.android.libraries.navigation.internal.gs.e eVar2) {
        this.f20533a = idVar;
        this.f20534b = eVar;
        this.f20536d = z6;
        this.f20537e = j7;
        this.f20535c = eVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.bl.j
    public final long a() {
        return this.f20537e;
    }

    @Override // com.google.android.libraries.navigation.internal.bl.j
    public final com.google.android.libraries.navigation.internal.gs.e b() {
        return this.f20535c;
    }

    @Override // com.google.android.libraries.navigation.internal.bl.j
    public final com.google.android.libraries.navigation.internal.gt.e c() {
        return this.f20534b;
    }

    @Override // com.google.android.libraries.navigation.internal.bl.j
    public final id d() {
        return this.f20533a;
    }

    @Override // com.google.android.libraries.navigation.internal.bl.j
    public final boolean e() {
        return this.f20536d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f20533a.equals(jVar.d()) && this.f20534b.equals(jVar.c()) && this.f20536d == jVar.e() && this.f20537e == jVar.a()) {
                jVar.f();
                if (this.f20535c.equals(jVar.b())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.bl.j
    public final void f() {
    }

    public final int hashCode() {
        int iN;
        id idVar = this.f20533a;
        if (idVar.G()) {
            iN = idVar.n();
        } else {
            int iN2 = idVar.ak;
            if (iN2 == 0) {
                iN2 = idVar.n();
                idVar.ak = iN2;
            }
            iN = iN2;
        }
        int iHashCode = (((((iN ^ 1000003) * 1000003) ^ this.f20534b.hashCode()) * 1000003) ^ (true != this.f20536d ? 1237 : 1231)) * 1000003;
        long j7 = this.f20537e;
        return ((iHashCode ^ ((int) (j7 ^ (j7 >>> 32)))) * (-721379959)) ^ this.f20535c.hashCode();
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.gs.e eVar = this.f20535c;
        com.google.android.libraries.navigation.internal.gt.e eVar2 = this.f20534b;
        return "{" + String.valueOf(this.f20533a) + SearchAddress.SEPARATOR + String.valueOf(eVar2) + SearchAddress.SEPARATOR + this.f20536d + SearchAddress.SEPARATOR + this.f20537e + SearchAddress.SEPARATOR + 0 + SearchAddress.SEPARATOR + String.valueOf(eVar) + "}";
    }
}

package com.google.android.libraries.navigation.internal.cw;

import android.content.Context;
import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.nu.au;
import com.google.maps.android.BuildConfig;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ej f22227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final au f22228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f22229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f22230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gk.d f22231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hi.d f22232f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hw.c f22233g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f22234h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f22235i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f22236j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.eg.h f22237k;

    public d(ej ejVar, au auVar, Context context, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.hi.d dVar2, com.google.android.libraries.navigation.internal.hw.c cVar, Integer num, boolean z6, boolean z7, com.google.android.libraries.navigation.internal.eg.h hVar) {
        this.f22227a = ejVar;
        this.f22228b = auVar;
        this.f22229c = context;
        this.f22230d = bVar;
        this.f22231e = dVar;
        this.f22232f = dVar2;
        this.f22234h = num;
        this.f22235i = z6;
        this.f22236j = z7;
        this.f22237k = hVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cw.j
    public final Context a() {
        return this.f22229c;
    }

    @Override // com.google.android.libraries.navigation.internal.cw.j
    public final com.google.android.libraries.navigation.internal.eg.h b() {
        return this.f22237k;
    }

    @Override // com.google.android.libraries.navigation.internal.cw.j
    public final com.google.android.libraries.navigation.internal.gk.d c() {
        return this.f22231e;
    }

    @Override // com.google.android.libraries.navigation.internal.cw.j
    public final com.google.android.libraries.navigation.internal.hi.d d() {
        return this.f22232f;
    }

    @Override // com.google.android.libraries.navigation.internal.cw.j
    public final com.google.android.libraries.navigation.internal.hw.c e() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f22227a.equals(jVar.h()) && this.f22228b.equals(jVar.g()) && this.f22229c.equals(jVar.a()) && this.f22230d.equals(jVar.f()) && this.f22231e.equals(jVar.c())) {
                jVar.l();
                com.google.android.libraries.navigation.internal.hi.d dVar = this.f22232f;
                if (dVar != null ? dVar.equals(jVar.d()) : jVar.d() == null) {
                    jVar.e();
                    Integer num = this.f22234h;
                    if (num != null ? num.equals(jVar.i()) : jVar.i() == null) {
                        if (this.f22235i == jVar.j() && this.f22236j == jVar.k() && this.f22237k.equals(jVar.b())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.cw.j
    public final com.google.android.libraries.navigation.internal.mb.b f() {
        return this.f22230d;
    }

    @Override // com.google.android.libraries.navigation.internal.cw.j
    public final au g() {
        return this.f22228b;
    }

    @Override // com.google.android.libraries.navigation.internal.cw.j
    public final ej h() {
        return this.f22227a;
    }

    public final int hashCode() {
        int iN;
        ej ejVar = this.f22227a;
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
        int iHashCode = ((((((((iN ^ 1000003) * 1000003) ^ this.f22228b.hashCode()) * 1000003) ^ this.f22229c.hashCode()) * 1000003) ^ this.f22230d.hashCode()) * 1000003) ^ this.f22231e.hashCode();
        com.google.android.libraries.navigation.internal.hi.d dVar = this.f22232f;
        int iHashCode2 = dVar == null ? 0 : dVar.hashCode();
        int i7 = iHashCode * (-721379959);
        Integer num = this.f22234h;
        return ((((((((i7 ^ iHashCode2) * (-721379959)) ^ (num != null ? num.hashCode() : 0)) * 1000003) ^ (true != this.f22235i ? 1237 : 1231)) * 1000003) ^ (true != this.f22236j ? 1237 : 1231)) * 1000003) ^ this.f22237k.hashCode();
    }

    @Override // com.google.android.libraries.navigation.internal.cw.j
    public final Integer i() {
        return this.f22234h;
    }

    @Override // com.google.android.libraries.navigation.internal.cw.j
    public final boolean j() {
        return this.f22235i;
    }

    @Override // com.google.android.libraries.navigation.internal.cw.j
    public final boolean k() {
        return this.f22236j;
    }

    @Override // com.google.android.libraries.navigation.internal.cw.j
    public final void l() {
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.eg.h hVar = this.f22237k;
        com.google.android.libraries.navigation.internal.hi.d dVar = this.f22232f;
        com.google.android.libraries.navigation.internal.gk.d dVar2 = this.f22231e;
        com.google.android.libraries.navigation.internal.mb.b bVar = this.f22230d;
        Context context = this.f22229c;
        au auVar = this.f22228b;
        return "{" + String.valueOf(this.f22227a) + SearchAddress.SEPARATOR + String.valueOf(auVar) + SearchAddress.SEPARATOR + String.valueOf(context) + SearchAddress.SEPARATOR + String.valueOf(bVar) + SearchAddress.SEPARATOR + String.valueOf(dVar2) + SearchAddress.SEPARATOR + BuildConfig.TRAVIS + SearchAddress.SEPARATOR + String.valueOf(dVar) + SearchAddress.SEPARATOR + BuildConfig.TRAVIS + SearchAddress.SEPARATOR + this.f22234h + SearchAddress.SEPARATOR + this.f22235i + SearchAddress.SEPARATOR + this.f22236j + SearchAddress.SEPARATOR + String.valueOf(hVar) + "}";
    }
}

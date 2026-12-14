package com.google.android.libraries.navigation.internal.cy;

import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends af {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f22362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.oc.j f22363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final er f22364c;

    public l(Integer num, com.google.android.libraries.navigation.internal.oc.j jVar, er erVar) {
        this.f22362a = num;
        this.f22363b = jVar;
        this.f22364c = erVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.af
    public final com.google.android.libraries.navigation.internal.oc.j a() {
        return this.f22363b;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.af
    public final er b() {
        return this.f22364c;
    }

    @Override // com.google.android.libraries.navigation.internal.cy.af
    public final Integer c() {
        return this.f22362a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof af) {
            af afVar = (af) obj;
            Integer num = this.f22362a;
            if (num != null ? num.equals(afVar.c()) : afVar.c() == null) {
                com.google.android.libraries.navigation.internal.oc.j jVar = this.f22363b;
                if (jVar != null ? jVar.equals(afVar.a()) : afVar.a() == null) {
                    if (ht.i(this.f22364c, afVar.b())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Integer num = this.f22362a;
        int iHashCode = num == null ? 0 : num.hashCode();
        com.google.android.libraries.navigation.internal.oc.j jVar = this.f22363b;
        return ((((iHashCode ^ 1000003) * 1000003) ^ (jVar != null ? jVar.hashCode() : 0)) * 1000003) ^ this.f22364c.hashCode();
    }

    public final String toString() {
        er erVar = this.f22364c;
        return "{" + this.f22362a + SearchAddress.SEPARATOR + String.valueOf(this.f22363b) + SearchAddress.SEPARATOR + String.valueOf(erVar) + "}";
    }
}

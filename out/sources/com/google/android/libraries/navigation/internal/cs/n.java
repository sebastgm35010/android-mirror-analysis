package com.google.android.libraries.navigation.internal.cs;

import com.google.android.libraries.navigation.internal.aco.cf;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
final class n extends be {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.an f22088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nx.d f22089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final cf f22090c;

    public n(cf cfVar, com.google.android.libraries.navigation.internal.nu.an anVar, com.google.android.libraries.navigation.internal.nx.d dVar) {
        this.f22090c = cfVar;
        this.f22088a = anVar;
        this.f22089b = dVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cs.be
    public final com.google.android.libraries.navigation.internal.nu.an a() {
        return this.f22088a;
    }

    @Override // com.google.android.libraries.navigation.internal.cs.be
    public final com.google.android.libraries.navigation.internal.nx.d b() {
        return this.f22089b;
    }

    @Override // com.google.android.libraries.navigation.internal.cs.be
    public final cf c() {
        return this.f22090c;
    }

    public final boolean equals(Object obj) {
        com.google.android.libraries.navigation.internal.nu.an anVar;
        com.google.android.libraries.navigation.internal.nx.d dVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof be) {
            be beVar = (be) obj;
            if (this.f22090c.equals(beVar.c()) && ((anVar = this.f22088a) != null ? anVar.equals(beVar.a()) : beVar.a() == null) && ((dVar = this.f22089b) != null ? dVar.equals(beVar.b()) : beVar.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f22090c.hashCode() ^ 1000003;
        com.google.android.libraries.navigation.internal.nu.an anVar = this.f22088a;
        int iHashCode2 = ((iHashCode * 1000003) ^ (anVar == null ? 0 : anVar.hashCode())) * 1000003;
        com.google.android.libraries.navigation.internal.nx.d dVar = this.f22089b;
        return iHashCode2 ^ (dVar != null ? dVar.hashCode() : 0);
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.nx.d dVar = this.f22089b;
        com.google.android.libraries.navigation.internal.nu.an anVar = this.f22088a;
        return "{" + String.valueOf(this.f22090c) + SearchAddress.SEPARATOR + String.valueOf(anVar) + SearchAddress.SEPARATOR + String.valueOf(dVar) + "}";
    }
}

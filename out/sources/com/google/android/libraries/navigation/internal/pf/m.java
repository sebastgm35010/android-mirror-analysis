package com.google.android.libraries.navigation.internal.pf;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends ch {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ps.c f31816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.ak f31817b;

    public m(com.google.android.libraries.navigation.internal.ps.c cVar, com.google.android.libraries.geo.mapcore.api.model.ak akVar) {
        this.f31816a = cVar;
        this.f31817b = akVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ch
    public final com.google.android.libraries.geo.mapcore.api.model.ak a() {
        return this.f31817b;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ch
    public final com.google.android.libraries.navigation.internal.ps.c b() {
        return this.f31816a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ch) {
            ch chVar = (ch) obj;
            com.google.android.libraries.navigation.internal.ps.c cVar = this.f31816a;
            if (cVar != null ? cVar.equals(chVar.b()) : chVar.b() == null) {
                com.google.android.libraries.geo.mapcore.api.model.ak akVar = this.f31817b;
                if (akVar != null ? akVar.equals(chVar.a()) : chVar.a() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        com.google.android.libraries.navigation.internal.ps.c cVar = this.f31816a;
        int iHashCode = cVar == null ? 0 : cVar.hashCode();
        com.google.android.libraries.geo.mapcore.api.model.ak akVar = this.f31817b;
        return ((iHashCode ^ 1000003) * 1000003) ^ (akVar != null ? akVar.hashCode() : 0);
    }

    public final String toString() {
        com.google.android.libraries.geo.mapcore.api.model.ak akVar = this.f31817b;
        return "LabelPosition{pointPosition=" + String.valueOf(this.f31816a) + ", polylinePosition=" + String.valueOf(akVar) + "}";
    }
}

package com.google.android.libraries.navigation.internal.rc;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.sn.h f33980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.sn.f f33981b;

    public i(com.google.android.libraries.navigation.internal.sn.h hVar, com.google.android.libraries.navigation.internal.sn.f fVar) {
        this.f33980a = hVar;
        this.f33981b = fVar;
    }

    @Override // com.google.android.libraries.navigation.internal.rc.q
    public final com.google.android.libraries.navigation.internal.sn.f a() {
        return this.f33981b;
    }

    @Override // com.google.android.libraries.navigation.internal.rc.q
    public final com.google.android.libraries.navigation.internal.sn.h b() {
        return this.f33980a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q) {
            q qVar = (q) obj;
            com.google.android.libraries.navigation.internal.sn.h hVar = this.f33980a;
            if (hVar != null ? hVar.equals(qVar.b()) : qVar.b() == null) {
                com.google.android.libraries.navigation.internal.sn.f fVar = this.f33981b;
                if (fVar != null ? fVar.equals(qVar.a()) : qVar.a() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        com.google.android.libraries.navigation.internal.sn.h hVar = this.f33980a;
        int iHashCode = hVar == null ? 0 : hVar.hashCode();
        com.google.android.libraries.navigation.internal.sn.f fVar = this.f33981b;
        return ((iHashCode ^ 1000003) * 1000003) ^ (fVar != null ? fVar.hashCode() : 0);
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.sn.f fVar = this.f33981b;
        return "PrototypeNavigationData{guidedNavState=" + String.valueOf(this.f33980a) + ", freeNavState=" + String.valueOf(fVar) + "}";
    }
}

package com.google.android.libraries.navigation.internal.re;

/* JADX INFO: loaded from: classes4.dex */
final class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f34019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rf.b f34020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rf.a f34021c;

    public b(com.google.android.libraries.navigation.internal.rf.b bVar, com.google.android.libraries.navigation.internal.rf.a aVar, boolean z6) {
        this.f34020b = bVar;
        this.f34021c = aVar;
        this.f34019a = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.re.d
    public final com.google.android.libraries.navigation.internal.rf.a a() {
        return this.f34021c;
    }

    @Override // com.google.android.libraries.navigation.internal.re.d
    public final com.google.android.libraries.navigation.internal.rf.b b() {
        return this.f34020b;
    }

    @Override // com.google.android.libraries.navigation.internal.re.d
    public final boolean c() {
        return this.f34019a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            com.google.android.libraries.navigation.internal.rf.b bVar = this.f34020b;
            if (bVar != null ? bVar.equals(dVar.b()) : dVar.b() == null) {
                com.google.android.libraries.navigation.internal.rf.a aVar = this.f34021c;
                if (aVar != null ? aVar.equals(dVar.a()) : dVar.a() == null) {
                    if (this.f34019a == dVar.c()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        com.google.android.libraries.navigation.internal.rf.b bVar = this.f34020b;
        int iHashCode = bVar == null ? 0 : bVar.hashCode();
        com.google.android.libraries.navigation.internal.rf.a aVar = this.f34021c;
        return ((((iHashCode ^ 1000003) * 1000003) ^ (aVar != null ? aVar.hashCode() : 0)) * 1000003) ^ (true != this.f34019a ? 1237 : 1231);
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.rf.a aVar = this.f34021c;
        return "OnLocationChangedResponse{guidanceEvent=" + String.valueOf(this.f34020b) + ", approachingGuidanceEvent=" + String.valueOf(aVar) + ", usedProjectionFallback=" + this.f34019a + "}";
    }
}

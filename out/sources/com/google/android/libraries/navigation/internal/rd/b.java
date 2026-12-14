package com.google.android.libraries.navigation.internal.rd;

/* JADX INFO: loaded from: classes4.dex */
final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f33995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Boolean f33996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f33997c;

    public b(d dVar, int i7, Boolean bool) {
        this.f33995a = dVar;
        this.f33997c = i7;
        this.f33996b = bool;
    }

    @Override // com.google.android.libraries.navigation.internal.rd.f
    public final d a() {
        return this.f33995a;
    }

    @Override // com.google.android.libraries.navigation.internal.rd.f
    public final Boolean b() {
        return this.f33996b;
    }

    @Override // com.google.android.libraries.navigation.internal.rd.f
    public final int c() {
        return this.f33997c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f33995a.equals(fVar.a()) && this.f33997c == fVar.c() && this.f33996b.equals(fVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f33995a.hashCode() ^ 1000003) * 1000003) ^ e.b(this.f33997c)) * 1000003) ^ this.f33996b.hashCode();
    }

    public final String toString() {
        int i7 = this.f33997c;
        return "LaneOption{shape=" + String.valueOf(this.f33995a) + ", side=" + e.a(i7) + ", isRecommended=" + this.f33996b + "}";
    }
}

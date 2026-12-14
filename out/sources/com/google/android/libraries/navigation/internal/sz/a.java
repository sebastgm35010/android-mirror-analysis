package com.google.android.libraries.navigation.internal.sz;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f36363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f36364b;

    public a(d dVar, d dVar2) {
        this.f36363a = dVar;
        this.f36364b = dVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.sz.e
    public final d a() {
        return this.f36363a;
    }

    @Override // com.google.android.libraries.navigation.internal.sz.e
    public final d b() {
        return this.f36364b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            d dVar = this.f36363a;
            if (dVar != null ? dVar.equals(eVar.a()) : eVar.a() == null) {
                d dVar2 = this.f36364b;
                if (dVar2 != null ? dVar2.equals(eVar.b()) : eVar.b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        d dVar = this.f36363a;
        int iHashCode = dVar == null ? 0 : dVar.hashCode();
        d dVar2 = this.f36364b;
        return ((iHashCode ^ 1000003) * 1000003) ^ (dVar2 != null ? dVar2.hashCode() : 0);
    }

    public final String toString() {
        d dVar = this.f36364b;
        return "TtsProviders{localProvider=" + String.valueOf(this.f36363a) + ", networkProvider=" + String.valueOf(dVar) + "}";
    }
}

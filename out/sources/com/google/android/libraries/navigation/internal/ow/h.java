package com.google.android.libraries.navigation.internal.ow;

/* JADX INFO: loaded from: classes4.dex */
final class h extends ep {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pz.f f30847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30848b;

    public h(com.google.android.libraries.navigation.internal.pz.f fVar, int i7) {
        this.f30847a = fVar;
        this.f30848b = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.ep
    public final int a() {
        return this.f30848b;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.ep
    public final com.google.android.libraries.navigation.internal.pz.f b() {
        return this.f30847a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ep) {
            ep epVar = (ep) obj;
            if (this.f30847a.equals(epVar.b()) && this.f30848b == epVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f30847a.hashCode() ^ 1000003) * 1000003) ^ this.f30848b;
    }

    public final String toString() {
        return "DrawingConfig{drawMode=" + String.valueOf(this.f30847a) + ", epoch=" + this.f30848b + "}";
    }
}

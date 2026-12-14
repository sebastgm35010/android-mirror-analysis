package com.google.android.libraries.navigation.internal.ow;

import com.google.android.libraries.navigation.internal.ace.hz;

/* JADX INFO: loaded from: classes4.dex */
final class f extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final hz f30711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.internal.vector.gl.n f30712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.internal.vector.gl.n f30713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.internal.vector.gl.n f30714d;

    public f(hz hzVar, com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar, com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar2, com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar3) {
        this.f30711a = hzVar;
        this.f30712b = nVar;
        this.f30713c = nVar2;
        this.f30714d = nVar3;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.j
    public final com.google.android.libraries.geo.mapcore.internal.vector.gl.n a() {
        return this.f30714d;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.j
    public final com.google.android.libraries.geo.mapcore.internal.vector.gl.n b() {
        return this.f30712b;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.j
    public final com.google.android.libraries.geo.mapcore.internal.vector.gl.n c() {
        return this.f30713c;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.j
    public final hz d() {
        return this.f30711a;
    }

    public final boolean equals(Object obj) {
        com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar;
        com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar2;
        com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f30711a.equals(jVar.d()) && ((nVar = this.f30712b) != null ? nVar.equals(jVar.b()) : jVar.b() == null) && ((nVar2 = this.f30713c) != null ? nVar2.equals(jVar.c()) : jVar.c() == null) && ((nVar3 = this.f30714d) != null ? nVar3.equals(jVar.a()) : jVar.a() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iN;
        hz hzVar = this.f30711a;
        if (hzVar.G()) {
            iN = hzVar.n();
        } else {
            int iN2 = hzVar.ak;
            if (iN2 == 0) {
                iN2 = hzVar.n();
                hzVar.ak = iN2;
            }
            iN = iN2;
        }
        com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar = this.f30712b;
        int iHashCode = nVar == null ? 0 : nVar.hashCode();
        int i7 = iN ^ 1000003;
        com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar2 = this.f30713c;
        int iHashCode2 = ((((i7 * 1000003) ^ iHashCode) * 1000003) ^ (nVar2 == null ? 0 : nVar2.hashCode())) * 1000003;
        com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar3 = this.f30714d;
        return iHashCode2 ^ (nVar3 != null ? nVar3.hashCode() : 0);
    }

    public final String toString() {
        com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar = this.f30714d;
        com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar2 = this.f30713c;
        com.google.android.libraries.geo.mapcore.internal.vector.gl.n nVar3 = this.f30712b;
        return "BitmapLineDefinitionInternal{strokeStyle=" + this.f30711a.toString() + ", lineTextureKey=" + String.valueOf(nVar3) + ", startCapTextureKey=" + String.valueOf(nVar2) + ", endCapTextureKey=" + String.valueOf(nVar) + "}";
    }
}

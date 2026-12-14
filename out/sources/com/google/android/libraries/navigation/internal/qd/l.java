package com.google.android.libraries.navigation.internal.qd;

import com.google.android.libraries.navigation.internal.aeg.dc;

/* JADX INFO: loaded from: classes4.dex */
final class l extends bs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.acg.an f33563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ps.bx f33564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.qe.i f33565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f33566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f33567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f33568f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f33569g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f33570h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hb.b f33571i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f33572j;

    public l(com.google.android.libraries.navigation.internal.acg.an anVar, com.google.android.libraries.navigation.internal.ps.bx bxVar, com.google.android.libraries.navigation.internal.qe.i iVar, int i7, boolean z6, boolean z7, boolean z8, String str, boolean z9, com.google.android.libraries.navigation.internal.hb.b bVar) {
        if (anVar == null) {
            throw new NullPointerException("Null getPaintTileType");
        }
        this.f33563a = anVar;
        if (bxVar == null) {
            throw new NullPointerException("Null getCoords");
        }
        this.f33564b = bxVar;
        this.f33565c = iVar;
        if (i7 == 0) {
            throw new NullPointerException("Null getFetchType");
        }
        this.f33572j = i7;
        this.f33566d = z6;
        this.f33567e = z7;
        this.f33568f = z8;
        if (str == null) {
            throw new NullPointerException("Null getPaintVersionId");
        }
        this.f33569g = str;
        this.f33570h = z9;
        this.f33571i = bVar;
    }

    @Override // com.google.android.libraries.navigation.internal.qd.bs
    public final com.google.android.libraries.navigation.internal.hb.b a() {
        return this.f33571i;
    }

    @Override // com.google.android.libraries.navigation.internal.qd.bs
    public final com.google.android.libraries.navigation.internal.ps.bx b() {
        return this.f33564b;
    }

    @Override // com.google.android.libraries.navigation.internal.qd.bs
    public final com.google.android.libraries.navigation.internal.qe.i c() {
        return this.f33565c;
    }

    @Override // com.google.android.libraries.navigation.internal.qd.bs
    public final com.google.android.libraries.navigation.internal.acg.an d() {
        return this.f33563a;
    }

    @Override // com.google.android.libraries.navigation.internal.qd.bs
    public final String e() {
        return this.f33569g;
    }

    public final boolean equals(Object obj) {
        com.google.android.libraries.navigation.internal.qe.i iVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof bs) {
            bs bsVar = (bs) obj;
            if (this.f33563a.equals(bsVar.d()) && this.f33564b.equals(bsVar.b()) && ((iVar = this.f33565c) != null ? iVar.equals(bsVar.c()) : bsVar.c() == null) && this.f33572j == bsVar.k() && this.f33566d == bsVar.h() && this.f33567e == bsVar.i() && this.f33568f == bsVar.g() && this.f33569g.equals(bsVar.e())) {
                bsVar.j();
                if (this.f33570h == bsVar.f() && this.f33571i.equals(bsVar.a())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.qd.bs
    public final boolean f() {
        return this.f33570h;
    }

    @Override // com.google.android.libraries.navigation.internal.qd.bs
    public final boolean g() {
        return this.f33568f;
    }

    @Override // com.google.android.libraries.navigation.internal.qd.bs
    public final boolean h() {
        return this.f33566d;
    }

    public final int hashCode() {
        int iHashCode = ((this.f33563a.hashCode() ^ 1000003) * 1000003) ^ this.f33564b.hashCode();
        com.google.android.libraries.navigation.internal.qe.i iVar = this.f33565c;
        return ((((~(((((((((((((iHashCode * 1000003) ^ (iVar == null ? 0 : iVar.hashCode())) * 1000003) ^ dc.a(this.f33572j)) * 1000003) ^ (true != this.f33566d ? 1237 : 1231)) * 1000003) ^ (true != this.f33567e ? 1237 : 1231)) * 1000003) ^ (true != this.f33568f ? 1237 : 1231)) * 1000003) ^ this.f33569g.hashCode()) * 1000003)) * 1000003) ^ (true != this.f33570h ? 1237 : 1231)) * 1000003) ^ this.f33571i.hashCode();
    }

    @Override // com.google.android.libraries.navigation.internal.qd.bs
    public final boolean i() {
        return this.f33567e;
    }

    @Override // com.google.android.libraries.navigation.internal.qd.bs
    public final void j() {
    }

    @Override // com.google.android.libraries.navigation.internal.qd.bs
    public final int k() {
        return this.f33572j;
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.hb.b bVar = this.f33571i;
        int i7 = this.f33572j;
        com.google.android.libraries.navigation.internal.qe.i iVar = this.f33565c;
        com.google.android.libraries.navigation.internal.ps.bx bxVar = this.f33564b;
        return "SingleTileRequest{getPaintTileType=" + this.f33563a.toString() + ", getCoords=" + bxVar.toString() + ", getCallback=" + String.valueOf(iVar) + ", getFetchType=" + dc.toString$ar$edu$fe490f2f_0(i7) + ", shouldFetchMissing=" + this.f33566d + ", shouldFetchUpdate=" + this.f33567e + ", isUpdateRequest=" + this.f33568f + ", getPaintVersionId=" + this.f33569g + ", getLastKnownServerPerTileEpoch=-1, getEnableUnchangedEpochDetection=" + this.f33570h + ", getPaintCensusHttpHeader=" + bVar.toString() + "}";
    }
}

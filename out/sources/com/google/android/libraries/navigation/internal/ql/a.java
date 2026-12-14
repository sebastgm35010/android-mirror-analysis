package com.google.android.libraries.navigation.internal.ql;

import com.google.android.libraries.geo.mapcore.api.model.j;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.ace.fq;
import com.google.android.libraries.navigation.internal.pf.dj;

/* JADX INFO: loaded from: classes4.dex */
final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ed f33758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final fq f33759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f33760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dj f33761d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j f33762e;

    public a(ed edVar, fq fqVar, boolean z6, dj djVar, j jVar) {
        this.f33758a = edVar;
        if (fqVar == null) {
            throw new NullPointerException("Null mapsMetadataContainer");
        }
        this.f33759b = fqVar;
        this.f33760c = z6;
        this.f33761d = djVar;
        this.f33762e = jVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ql.d
    public final j a() {
        return this.f33762e;
    }

    @Override // com.google.android.libraries.navigation.internal.ql.d
    public final dj b() {
        return this.f33761d;
    }

    @Override // com.google.android.libraries.navigation.internal.ql.d
    public final ed c() {
        return this.f33758a;
    }

    @Override // com.google.android.libraries.navigation.internal.ql.d
    public final fq d() {
        return this.f33759b;
    }

    @Override // com.google.android.libraries.navigation.internal.ql.d
    public final boolean e() {
        return this.f33760c;
    }

    public final boolean equals(Object obj) {
        dj djVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f33758a.equals(dVar.c()) && this.f33759b.equals(dVar.d()) && this.f33760c == dVar.e() && ((djVar = this.f33761d) != null ? djVar.equals(dVar.b()) : dVar.b() == null) && this.f33762e.equals(dVar.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iN;
        int iN2;
        ed edVar = this.f33758a;
        if (edVar.G()) {
            iN = edVar.n();
        } else {
            int iN3 = edVar.ak;
            if (iN3 == 0) {
                iN3 = edVar.n();
                edVar.ak = iN3;
            }
            iN = iN3;
        }
        fq fqVar = this.f33759b;
        if (fqVar.G()) {
            iN2 = fqVar.n();
        } else {
            int iN4 = fqVar.ak;
            if (iN4 == 0) {
                iN4 = fqVar.n();
                fqVar.ak = iN4;
            }
            iN2 = iN4;
        }
        int i7 = (((((iN ^ 1000003) * 1000003) ^ iN2) * 1000003) ^ (true != this.f33760c ? 1237 : 1231)) * 1000003;
        dj djVar = this.f33761d;
        return ((i7 ^ (djVar == null ? 0 : djVar.hashCode())) * 1000003) ^ this.f33762e.hashCode();
    }

    public final String toString() {
        return "LoggingInfoInternal{labelRenderOp=" + this.f33758a.toString() + ", mapsMetadataContainer=" + this.f33759b.toString() + ", isClientInjected=" + this.f33760c + ", loggedLabel=" + String.valueOf(this.f33761d) + ", featureId=" + this.f33762e.f() + "}";
    }
}

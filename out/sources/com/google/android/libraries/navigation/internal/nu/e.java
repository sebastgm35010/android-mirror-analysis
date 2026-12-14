package com.google.android.libraries.navigation.internal.nu;

import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.ace.fq;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends am {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ed f29503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final fq f29504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f29505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.an f29507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.an f29508f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.an f29509g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f29510h;

    public e(ed edVar, fq fqVar, boolean z6, int i7, int i8, com.google.android.libraries.navigation.internal.ya.an anVar, com.google.android.libraries.navigation.internal.ya.an anVar2, com.google.android.libraries.navigation.internal.ya.an anVar3) {
        this.f29503a = edVar;
        this.f29504b = fqVar;
        this.f29505c = z6;
        this.f29506d = i7;
        this.f29510h = i8;
        this.f29507e = anVar;
        this.f29508f = anVar2;
        this.f29509g = anVar3;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.am
    public final int a() {
        return this.f29506d;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.am
    public final al b() {
        return new d(this);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.am
    public final com.google.android.libraries.navigation.internal.ya.an c() {
        return this.f29508f;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.am
    public final com.google.android.libraries.navigation.internal.ya.an d() {
        return this.f29507e;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.am
    public final com.google.android.libraries.navigation.internal.ya.an e() {
        return this.f29509g;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof am) {
            am amVar = (am) obj;
            if (this.f29503a.equals(amVar.f()) && this.f29504b.equals(amVar.g()) && this.f29505c == amVar.h() && this.f29506d == amVar.a() && this.f29510h == amVar.i() && this.f29507e.equals(amVar.d()) && this.f29508f.equals(amVar.c()) && this.f29509g.equals(amVar.e())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.am
    public final ed f() {
        return this.f29503a;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.am
    public final fq g() {
        return this.f29504b;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.am
    public final boolean h() {
        return this.f29505c;
    }

    public final int hashCode() {
        int iN;
        int iN2;
        ed edVar = this.f29503a;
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
        fq fqVar = this.f29504b;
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
        return ((((((((((((((iN ^ 1000003) * 1000003) ^ iN2) * 1000003) ^ (true != this.f29505c ? 1237 : 1231)) * 1000003) ^ this.f29506d) * 1000003) ^ this.f29510h) * 1000003) ^ this.f29507e.hashCode()) * 1000003) ^ this.f29508f.hashCode()) * 1000003) ^ this.f29509g.hashCode();
    }

    @Override // com.google.android.libraries.navigation.internal.nu.am
    public final int i() {
        return this.f29510h;
    }

    public final String toString() {
        String str;
        int i7 = this.f29510h;
        fq fqVar = this.f29504b;
        String strValueOf = String.valueOf(this.f29503a);
        String strValueOf2 = String.valueOf(fqVar);
        if (i7 == 1) {
            str = "PLACED_FULLY";
        } else if (i7 == 2) {
            str = "SECONDARY_HIDDEN";
        } else if (i7 == 3) {
            str = "TERTIARY_HIDDEN";
        } else if (i7 != 4) {
            str = i7 != 5 ? "TRUMPED" : "REPRESSED";
        } else {
            str = "SECONDARY_AND_TERTIARY_HIDDEN";
        }
        int i8 = this.f29506d;
        boolean z6 = this.f29505c;
        com.google.android.libraries.navigation.internal.ya.an anVar = this.f29507e;
        com.google.android.libraries.navigation.internal.ya.an anVar2 = this.f29508f;
        com.google.android.libraries.navigation.internal.ya.an anVar3 = this.f29509g;
        return "TaggedLabel{proto=" + strValueOf + ", mapsMetadataContainer=" + strValueOf2 + ", isFromPaint=" + z6 + ", id=" + i8 + ", visibility=" + str + ", point=" + String.valueOf(anVar) + ", labelAttentionData=" + String.valueOf(anVar2) + ", renderedBounds=" + String.valueOf(anVar3) + "}";
    }
}

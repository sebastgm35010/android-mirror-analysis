package com.google.android.libraries.navigation.internal.pf;

import com.google.android.libraries.navigation.internal.ace.fq;

/* JADX INFO: loaded from: classes4.dex */
final class x extends b {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private volatile transient fq f31861l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private volatile transient int f31862m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private volatile transient boolean f31863n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private volatile transient int f31864o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private volatile transient boolean f31865p;

    public x(com.google.android.libraries.navigation.internal.ace.ed edVar, com.google.android.libraries.navigation.internal.ace.ed edVar2, int i7, long j7, com.google.android.libraries.geo.mapcore.api.model.j jVar, String str, ei eiVar, boolean z6, com.google.android.libraries.navigation.internal.yc.er erVar, String str2, ch chVar, float f7, float f8, int i8, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, com.google.android.libraries.navigation.internal.acn.ah ahVar, com.google.android.libraries.navigation.internal.ps.v vVar, int i9, com.google.android.libraries.navigation.internal.ace.eq eqVar, boolean z21, boolean z22, boolean z23, com.google.android.libraries.navigation.internal.acl.j jVar2, boolean z24, boolean z25, boolean z26, boolean z27, com.google.android.libraries.navigation.internal.acj.aq aqVar, boolean z28, com.google.android.libraries.navigation.internal.ps.av avVar) {
        super(edVar, edVar2, i7, j7, jVar, str, eiVar, z6, erVar, str2, chVar, f7, f8, i8, z7, z8, z9, z10, z11, z12, z13, z14, z15, z16, z17, z18, z19, z20, ahVar, vVar, i9, eqVar, z21, z22, z23, jVar2, z24, z25, z26, z27, aqVar, z28, avVar);
    }

    @Override // com.google.android.libraries.navigation.internal.pf.eo, com.google.android.libraries.navigation.internal.pf.ej
    public final int S() {
        if (!this.f31863n) {
            synchronized (this) {
                try {
                    if (!this.f31863n) {
                        this.f31862m = super.S();
                        this.f31863n = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f31862m;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.eo, com.google.android.libraries.navigation.internal.pf.ej
    public final int T() {
        if (!this.f31865p) {
            synchronized (this) {
                try {
                    if (!this.f31865p) {
                        this.f31864o = super.T();
                        this.f31865p = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f31864o;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.eo, com.google.android.libraries.navigation.internal.pf.ej
    public final fq U() {
        if (this.f31861l == null) {
            synchronized (this) {
                try {
                    if (this.f31861l == null) {
                        this.f31861l = super.U();
                        if (this.f31861l == null) {
                            throw new NullPointerException("mapsMetadataContainer() cannot return null");
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f31861l;
    }
}

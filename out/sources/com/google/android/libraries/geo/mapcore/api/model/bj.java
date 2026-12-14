package com.google.android.libraries.geo.mapcore.api.model;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class bj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f3717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f3718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f3719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f3720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f3721e;

    public bj(r rVar, r rVar2, r rVar3, r rVar4, t tVar) {
        this.f3717a = rVar;
        this.f3718b = rVar2;
        this.f3719c = rVar3;
        this.f3720d = rVar4;
        this.f3721e = tVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bj)) {
            return false;
        }
        bj bjVar = (bj) obj;
        return this.f3717a.equals(bjVar.f3717a) && this.f3718b.equals(bjVar.f3718b) && this.f3719c.equals(bjVar.f3719c) && this.f3720d.equals(bjVar.f3720d) && this.f3721e.equals(bjVar.f3721e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3717a, this.f3718b, this.f3719c, this.f3720d, this.f3721e});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.g("nearLeft", this.f3717a);
        akVarB.g("nearRight", this.f3718b);
        akVarB.g("farLeft", this.f3719c);
        akVarB.g("farRight", this.f3720d);
        akVarB.g("latLngBounds", this.f3721e);
        return akVarB.toString();
    }
}

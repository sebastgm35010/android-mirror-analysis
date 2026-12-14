package com.google.android.libraries.navigation.internal.bs;

import com.google.android.libraries.navigation.internal.aco.df;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class bs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final df f21073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f21077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f21078f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f21079g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public bn f21080h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f21081i;

    public bs(br brVar) {
        this.f21073a = brVar.f21064a;
        this.f21074b = brVar.f21065b;
        this.f21075c = brVar.f21066c;
        this.f21076d = brVar.f21067d;
        this.f21077e = brVar.f21068e;
        this.f21078f = brVar.f21069f;
        this.f21079g = brVar.f21070g;
        this.f21080h = brVar.f21071h;
        this.f21081i = brVar.f21072i;
    }

    public final bn a() {
        bn bnVar = this.f21080h;
        com.google.android.libraries.navigation.internal.ya.ar.q(bnVar);
        return bnVar;
    }

    public final String b() {
        String str = this.f21079g;
        if (str != null) {
            return str;
        }
        bn bnVar = this.f21080h;
        com.google.android.libraries.navigation.internal.ya.ar.q(bnVar);
        return bnVar.f21049q;
    }

    public final List c() {
        ArrayList arrayList = new ArrayList();
        for (com.google.android.libraries.navigation.internal.ya.br brVar : this.f21081i) {
            if (((com.google.android.libraries.navigation.internal.ya.an) brVar.a()).g()) {
                arrayList.add((bv) ((com.google.android.libraries.navigation.internal.ya.an) brVar.a()).c());
            }
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bs)) {
            return false;
        }
        bs bsVar = (bs) obj;
        return com.google.android.libraries.navigation.internal.ya.am.a(this.f21073a, bsVar.f21073a) && this.f21074b == bsVar.f21074b && this.f21076d == bsVar.f21076d && this.f21075c == bsVar.f21075c && this.f21077e == bsVar.f21077e && this.f21078f == bsVar.f21078f && com.google.android.libraries.navigation.internal.ya.am.a(this.f21079g, bsVar.f21079g) && com.google.android.libraries.navigation.internal.ya.am.a(this.f21080h, bsVar.f21080h) && this.f21081i.equals(bsVar.f21081i);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f21073a, Integer.valueOf(this.f21074b), Integer.valueOf(this.f21076d), Integer.valueOf(this.f21075c), Boolean.valueOf(this.f21077e), Integer.valueOf(this.f21078f), this.f21079g, this.f21080h, this.f21081i});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.h();
        akVarB.g("guidanceType", this.f21073a);
        com.google.android.libraries.navigation.internal.ya.ak akVarC = akVarB.c("relevanceRangeEndMeters", this.f21074b).c("minRelevanceDistanceMeters", this.f21076d).c("minRelevanceSeconds", this.f21075c).e("isNextStepRelevant", this.f21077e).c("guidanceIndex", this.f21078f);
        akVarC.g("spokenText", b());
        bn bnVar = this.f21080h;
        akVarC.g("step#", bnVar != null ? Integer.valueOf(bnVar.f21041i) : null);
        akVarC.g("overrideText", this.f21079g);
        akVarC.g("guidanceWithDistanceMessages", this.f21081i.toString());
        return akVarC.toString();
    }
}

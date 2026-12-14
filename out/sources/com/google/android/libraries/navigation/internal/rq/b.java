package com.google.android.libraries.navigation.internal.rq;

import com.google.android.libraries.navigation.internal.ya.ak;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends com.google.android.libraries.navigation.internal.kh.c implements com.google.android.libraries.navigation.internal.it.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f34713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f34714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f34715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f34716d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f34717e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f34718f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f34719g;

    public b(String str, int i7, int i8, int i9, double d7, boolean z6, String str2) {
        this.f34713a = str;
        this.f34714b = i7;
        this.f34715c = i8;
        this.f34716d = i9;
        this.f34717e = d7;
        this.f34718f = z6;
        this.f34719g = str2;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.e, com.google.android.libraries.navigation.internal.it.a
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.c
    public final com.google.android.libraries.navigation.internal.kh.f c() {
        com.google.android.libraries.navigation.internal.kh.f fVar = new com.google.android.libraries.navigation.internal.kh.f("gwd");
        fVar.n("text", this.f34713a);
        com.google.android.libraries.navigation.internal.kh.f fVarH = fVar.d("gwdMinDist", this.f34714b).d("gwdMaxDist", this.f34715c).d("stepDistanceFromStartM", this.f34716d).a("confidence", this.f34717e).h("isStrict", this.f34718f);
        fVarH.n("probBall", this.f34719g);
        return fVarH;
    }

    public final String toString() {
        ak akVar = new ak("GuidanceAlertDataEvent");
        akVar.g("text", this.f34713a);
        ak akVarE = akVar.c("gwdMinDist", this.f34714b).c("gwdMaxDist", this.f34715c).c("stepDistanceFromStartM", this.f34716d).a("confidence", this.f34717e).e("isStrict", this.f34718f);
        akVarE.g("probBall", this.f34719g);
        return akVarE.toString();
    }
}

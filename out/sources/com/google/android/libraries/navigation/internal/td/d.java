package com.google.android.libraries.navigation.internal.td;

/* JADX INFO: loaded from: classes4.dex */
final class d extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t f36419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t f36420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t f36421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t f36422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t f36423e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t f36424f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f36425g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f36426h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f36427i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f36428j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f36429k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f36430l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f36431m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f36432n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final float f36433o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final float f36434p;

    public d(t tVar, t tVar2, t tVar3, t tVar4, t tVar5, t tVar6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, float f7, float f8) {
        this.f36419a = tVar;
        this.f36420b = tVar2;
        this.f36421c = tVar3;
        this.f36422d = tVar4;
        this.f36423e = tVar5;
        this.f36424f = tVar6;
        this.f36425g = i7;
        this.f36426h = i8;
        this.f36427i = i9;
        this.f36428j = i10;
        this.f36429k = i11;
        this.f36430l = i12;
        this.f36431m = i13;
        this.f36432n = i14;
        this.f36433o = f7;
        this.f36434p = f8;
    }

    @Override // com.google.android.libraries.navigation.internal.td.n
    public final float a() {
        return this.f36434p;
    }

    @Override // com.google.android.libraries.navigation.internal.td.n
    public final float b() {
        return this.f36433o;
    }

    @Override // com.google.android.libraries.navigation.internal.td.n
    public final int c() {
        return this.f36432n;
    }

    @Override // com.google.android.libraries.navigation.internal.td.n
    public final int d() {
        return this.f36431m;
    }

    @Override // com.google.android.libraries.navigation.internal.td.n
    public final int e() {
        return this.f36428j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.f36419a.equals(nVar.n()) && this.f36420b.equals(nVar.p()) && this.f36421c.equals(nVar.k()) && this.f36422d.equals(nVar.l()) && this.f36423e.equals(nVar.m()) && this.f36424f.equals(nVar.o())) {
                nVar.q();
                if (this.f36425g == nVar.g() && this.f36426h == nVar.h() && this.f36427i == nVar.f() && this.f36428j == nVar.e() && this.f36429k == nVar.j() && this.f36430l == nVar.i() && this.f36431m == nVar.d() && this.f36432n == nVar.c() && Float.floatToIntBits(this.f36433o) == Float.floatToIntBits(nVar.b()) && Float.floatToIntBits(this.f36434p) == Float.floatToIntBits(nVar.a())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.td.n
    public final int f() {
        return this.f36427i;
    }

    @Override // com.google.android.libraries.navigation.internal.td.n
    public final int g() {
        return this.f36425g;
    }

    @Override // com.google.android.libraries.navigation.internal.td.n
    public final int h() {
        return this.f36426h;
    }

    public final int hashCode() {
        return ((((((((((((((((((((((((((((((this.f36419a.hashCode() ^ 1000003) * 1000003) ^ this.f36420b.hashCode()) * 1000003) ^ this.f36421c.hashCode()) * 1000003) ^ this.f36422d.hashCode()) * 1000003) ^ this.f36423e.hashCode()) * 1000003) ^ this.f36424f.hashCode()) * (-721379959)) ^ this.f36425g) * 1000003) ^ this.f36426h) * 1000003) ^ this.f36427i) * 1000003) ^ this.f36428j) * 1000003) ^ this.f36429k) * 1000003) ^ this.f36430l) * 1000003) ^ this.f36431m) * 1000003) ^ this.f36432n) * 1000003) ^ Float.floatToIntBits(this.f36433o)) * 1000003) ^ Float.floatToIntBits(this.f36434p);
    }

    @Override // com.google.android.libraries.navigation.internal.td.n
    public final int i() {
        return this.f36430l;
    }

    @Override // com.google.android.libraries.navigation.internal.td.n
    public final int j() {
        return this.f36429k;
    }

    @Override // com.google.android.libraries.navigation.internal.td.n
    public final t k() {
        return this.f36421c;
    }

    @Override // com.google.android.libraries.navigation.internal.td.n
    public final t l() {
        return this.f36422d;
    }

    @Override // com.google.android.libraries.navigation.internal.td.n
    public final t m() {
        return this.f36423e;
    }

    @Override // com.google.android.libraries.navigation.internal.td.n
    public final t n() {
        return this.f36419a;
    }

    @Override // com.google.android.libraries.navigation.internal.td.n
    public final t o() {
        return this.f36424f;
    }

    @Override // com.google.android.libraries.navigation.internal.td.n
    public final t p() {
        return this.f36420b;
    }

    @Override // com.google.android.libraries.navigation.internal.td.n
    public final void q() {
    }

    public final String toString() {
        t tVar = this.f36424f;
        t tVar2 = this.f36423e;
        t tVar3 = this.f36422d;
        t tVar4 = this.f36421c;
        t tVar5 = this.f36420b;
        return "TurnCardStepDimensions{minStepInstructionContainerPadding=" + String.valueOf(this.f36419a) + ", stepInstructionContentContainerPadding=" + String.valueOf(tVar5) + ", buttonSheetPadding=" + String.valueOf(tVar4) + ", laneGuidanceListViewPadding=" + String.valueOf(tVar3) + ", longCueTextViewPadding=" + String.valueOf(tVar2) + ", nextStepInstructionViewPadding=" + String.valueOf(tVar) + ", stepInstructionMinHeight=0, nextStepIconHeight=" + this.f36425g + ", nextStepIconWidth=" + this.f36426h + ", multiLineManeuverIconWidth=" + this.f36427i + ", multiLineManeuverIconHeight=" + this.f36428j + ", singleLineManeuverIconWidth=" + this.f36429k + ", singleLineManeuverIconHeight=" + this.f36430l + ", laneGuidanceIconHeight=" + this.f36431m + ", laneGuidanceDividerTickHeight=" + this.f36432n + ", minDistanceBetweenLaneIconsToIconHeightRatio=" + this.f36433o + ", maxDistanceBetweenLaneIconsToIconHeightRatio=" + this.f36434p + "}";
    }
}

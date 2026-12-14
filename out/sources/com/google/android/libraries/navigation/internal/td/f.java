package com.google.android.libraries.navigation.internal.td;

import com.google.android.libraries.navigation.internal.ya.an;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f36449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f36450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f36451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l f36452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final r f36453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final r f36454f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f36455g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final r f36456h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f36457i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f36458j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final r f36459k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f36460l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final an f36461m;

    public f(int i7, l lVar, l lVar2, l lVar3, r rVar, r rVar2, int i8, r rVar3, int i9, int i10, r rVar4, int i11, an anVar) {
        this.f36449a = i7;
        this.f36450b = lVar;
        this.f36451c = lVar2;
        this.f36452d = lVar3;
        this.f36453e = rVar;
        this.f36454f = rVar2;
        this.f36455g = i8;
        this.f36456h = rVar3;
        this.f36457i = i9;
        this.f36458j = i10;
        this.f36459k = rVar4;
        this.f36460l = i11;
        this.f36461m = anVar;
    }

    @Override // com.google.android.libraries.navigation.internal.td.p
    public final int a() {
        return this.f36449a;
    }

    @Override // com.google.android.libraries.navigation.internal.td.p
    public final int b() {
        return this.f36455g;
    }

    @Override // com.google.android.libraries.navigation.internal.td.p
    public final int c() {
        return this.f36458j;
    }

    @Override // com.google.android.libraries.navigation.internal.td.p
    public final int d() {
        return this.f36460l;
    }

    @Override // com.google.android.libraries.navigation.internal.td.p
    public final int e() {
        return this.f36457i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.f36449a == pVar.a() && this.f36450b.equals(pVar.f()) && this.f36451c.equals(pVar.g()) && this.f36452d.equals(pVar.h()) && this.f36453e.equals(pVar.k()) && this.f36454f.equals(pVar.l()) && this.f36455g == pVar.b() && this.f36456h.equals(pVar.i()) && this.f36457i == pVar.e() && this.f36458j == pVar.c() && this.f36459k.equals(pVar.j()) && this.f36460l == pVar.d()) {
                pVar.o();
                pVar.n();
                if (this.f36461m.equals(pVar.m())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.td.p
    public final l f() {
        return this.f36450b;
    }

    @Override // com.google.android.libraries.navigation.internal.td.p
    public final l g() {
        return this.f36451c;
    }

    @Override // com.google.android.libraries.navigation.internal.td.p
    public final l h() {
        return this.f36452d;
    }

    public final int hashCode() {
        return ((((((((((((((((((((((((this.f36449a ^ 1000003) * 1000003) ^ this.f36450b.hashCode()) * 1000003) ^ this.f36451c.hashCode()) * 1000003) ^ this.f36452d.hashCode()) * 1000003) ^ this.f36453e.hashCode()) * 1000003) ^ this.f36454f.hashCode()) * 1000003) ^ this.f36455g) * 1000003) ^ this.f36456h.hashCode()) * 1000003) ^ this.f36457i) * 1000003) ^ this.f36458j) * 1000003) ^ this.f36459k.hashCode()) * 1000003) ^ this.f36460l) * 583896283) ^ this.f36461m.hashCode();
    }

    @Override // com.google.android.libraries.navigation.internal.td.p
    public final r i() {
        return this.f36456h;
    }

    @Override // com.google.android.libraries.navigation.internal.td.p
    public final r j() {
        return this.f36459k;
    }

    @Override // com.google.android.libraries.navigation.internal.td.p
    public final r k() {
        return this.f36453e;
    }

    @Override // com.google.android.libraries.navigation.internal.td.p
    public final r l() {
        return this.f36454f;
    }

    @Override // com.google.android.libraries.navigation.internal.td.p
    public final an m() {
        return this.f36461m;
    }

    @Override // com.google.android.libraries.navigation.internal.td.p
    public final void n() {
    }

    @Override // com.google.android.libraries.navigation.internal.td.p
    public final void o() {
    }

    public final String toString() {
        an anVar = this.f36461m;
        r rVar = this.f36459k;
        r rVar2 = this.f36456h;
        r rVar3 = this.f36454f;
        r rVar4 = this.f36453e;
        l lVar = this.f36452d;
        l lVar2 = this.f36451c;
        return "TurnCardStepStyle{cornerRadius=" + this.f36449a + ", currentStepColorScheme=" + String.valueOf(this.f36450b) + ", futureStepColorScheme=" + String.valueOf(lVar2) + ", statusColorScheme=" + String.valueOf(lVar) + ", primaryCueAppearance=" + String.valueOf(rVar4) + ", secondaryCueAppearance=" + String.valueOf(rVar3) + ", laneGuidanceHintAlpha=" + this.f36455g + ", distanceTextAppearance=" + String.valueOf(rVar2) + ", nextStepForegroundColor=" + this.f36457i + ", nextStepBackgroundColor=" + this.f36458j + ", nextStepTextAppearance=" + String.valueOf(rVar) + ", nextStepCornerRadius=" + this.f36460l + ", outlineWidth=0, focusOutlineWidth=0, nextStepManeuverIconColor=" + String.valueOf(anVar) + "}";
    }
}

package com.google.android.libraries.navigation.internal.nv;

import com.google.android.libraries.navigation.internal.afa.ey;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f29603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ey f29604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f29607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f29608f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f29609g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f29610h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f29611i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f29612j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f29613k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f29614l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f29615m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f29616n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f29617o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f29618p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f29619q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f29620r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f29621s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f29622t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f29623u;

    public f(boolean z6, boolean z7, ey eyVar, boolean z8, int i7, boolean z9, boolean z10, String str, int i8, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, int i9, boolean z19, boolean z20, boolean z21) {
        this.f29609g = z6;
        this.f29603a = z7;
        this.f29604b = eyVar;
        this.f29610h = z8;
        this.f29611i = i7;
        this.f29612j = z9;
        this.f29613k = z10;
        this.f29605c = str;
        this.f29614l = i8;
        this.f29615m = z11;
        this.f29616n = z12;
        this.f29606d = z13;
        this.f29617o = z14;
        this.f29618p = z15;
        this.f29619q = z16;
        this.f29607e = z17;
        this.f29620r = z18;
        this.f29621s = i9;
        this.f29622t = z19;
        this.f29608f = z20;
        this.f29623u = z21;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.n
    public final int a() {
        return this.f29621s;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.n
    public final int b() {
        return this.f29611i;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.n
    public final int c() {
        return this.f29614l;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.n
    public final ey d() {
        return this.f29604b;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.n
    public final String e() {
        return this.f29605c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.f29609g == nVar.n() && this.f29603a == nVar.g() && this.f29604b.equals(nVar.d()) && this.f29610h == nVar.r() && this.f29611i == nVar.b() && this.f29612j == nVar.i() && this.f29613k == nVar.f() && this.f29605c.equals(nVar.e()) && this.f29614l == nVar.c() && this.f29615m == nVar.p() && this.f29616n == nVar.o() && this.f29606d == nVar.s() && this.f29617o == nVar.u() && this.f29618p == nVar.m() && this.f29619q == nVar.q() && this.f29607e == nVar.t() && this.f29620r == nVar.k() && this.f29621s == nVar.a() && this.f29622t == nVar.j() && this.f29608f == nVar.l() && this.f29623u == nVar.h()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.n
    public final boolean f() {
        return this.f29613k;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.n
    public final boolean g() {
        return this.f29603a;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.n
    public final boolean h() {
        return this.f29623u;
    }

    public final int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((true != this.f29609g ? 1237 : 1231) ^ 1000003) * 1000003) ^ (true != this.f29603a ? 1237 : 1231)) * 1000003) ^ this.f29604b.hashCode()) * 1000003) ^ (true != this.f29610h ? 1237 : 1231)) * 1000003) ^ this.f29611i) * 1000003) ^ (true != this.f29612j ? 1237 : 1231)) * 1000003) ^ (true != this.f29613k ? 1237 : 1231)) * 1000003) ^ this.f29605c.hashCode()) * 1000003) ^ this.f29614l) * 1000003) ^ (true != this.f29615m ? 1237 : 1231)) * 1000003) ^ (true != this.f29616n ? 1237 : 1231)) * 1000003) ^ (true != this.f29606d ? 1237 : 1231)) * 1000003) ^ (true != this.f29617o ? 1237 : 1231)) * 1000003) ^ (true != this.f29618p ? 1237 : 1231)) * 1000003) ^ (true != this.f29619q ? 1237 : 1231)) * 1000003) ^ (true != this.f29607e ? 1237 : 1231)) * 1000003) ^ (true != this.f29620r ? 1237 : 1231)) * 1000003) ^ this.f29621s) * 1000003) ^ (true != this.f29622t ? 1237 : 1231)) * 1000003) ^ (true != this.f29608f ? 1237 : 1231)) * 1000003) ^ (true != this.f29623u ? 1237 : 1231);
    }

    @Override // com.google.android.libraries.navigation.internal.nv.n
    public final boolean i() {
        return this.f29612j;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.n
    public final boolean j() {
        return this.f29622t;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.n
    public final boolean k() {
        return this.f29620r;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.n
    public final boolean l() {
        return this.f29608f;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.n
    public final boolean m() {
        return this.f29618p;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.n
    public final boolean n() {
        return this.f29609g;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.n
    public final boolean o() {
        return this.f29616n;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.n
    public final boolean p() {
        return this.f29615m;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.n
    public final boolean q() {
        return this.f29619q;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.n
    public final boolean r() {
        return this.f29610h;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.n
    public final boolean s() {
        return this.f29606d;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.n
    public final boolean t() {
        return this.f29607e;
    }

    public final String toString() {
        return "LabelConfigSettings{inheritOrganicRank=" + this.f29609g + ", disableAllAnnotations=" + this.f29603a + ", annotationExperimentIds=" + String.valueOf(this.f29604b) + ", spotlightSecondaryLabelEnabled=" + this.f29610h + ", reservedLabelBoundingBoxPixelSize=" + this.f29611i + ", disableSecondaryLabelClickability=" + this.f29612j + ", animationFrameworkEnabled=" + this.f29613k + ", iconBaseUrl=" + this.f29605c + ", waitForLabelCandidatesMs=" + this.f29614l + ", isLabelSelectionTransformOnlyEnabledForSearchResult=" + this.f29615m + ", isFilteringStyledOffLabelsEnabled=" + this.f29616n + ", useGoogleSans=" + this.f29606d + ", useStyleBasedMatching=" + this.f29617o + ", enableViewportAttentionLogging=" + this.f29618p + ", logFreshLabelSnapshotWhenMapStopsAnimating=" + this.f29619q + ", useSharedLabeler=" + this.f29607e + ", enableBasemapAccessibilityLabels=" + this.f29620r + ", maxDuplicateLabelsInTiltedViewports=" + this.f29621s + ", enableAnnotatedLabelCache=" + this.f29622t + ", enableMapcoreLabelingV3ApiAppWideMigrations=" + this.f29608f + ", disableIconPrefetching=" + this.f29623u + "}";
    }

    @Override // com.google.android.libraries.navigation.internal.nv.n
    public final boolean u() {
        return this.f29617o;
    }
}

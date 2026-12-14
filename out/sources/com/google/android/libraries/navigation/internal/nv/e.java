package com.google.android.libraries.navigation.internal.nv;

import com.google.android.libraries.navigation.internal.afa.ey;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f29581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f29582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ey f29583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f29584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f29585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f29586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f29587g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f29588h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f29589i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f29590j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f29591k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f29592l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f29593m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f29594n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f29595o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f29596p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f29597q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f29598r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f29599s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f29600t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f29601u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f29602v;

    @Override // com.google.android.libraries.navigation.internal.nv.m
    public final n a() {
        ey eyVar;
        String str;
        if (this.f29602v == 524287 && (eyVar = this.f29583c) != null && (str = this.f29588h) != null) {
            return new f(this.f29581a, this.f29582b, eyVar, this.f29584d, this.f29585e, this.f29586f, this.f29587g, str, this.f29589i, this.f29590j, this.f29591k, this.f29592l, this.f29593m, this.f29594n, this.f29595o, this.f29596p, this.f29597q, this.f29598r, this.f29599s, this.f29600t, this.f29601u);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f29602v & 1) == 0) {
            sb.append(" inheritOrganicRank");
        }
        if ((this.f29602v & 2) == 0) {
            sb.append(" disableAllAnnotations");
        }
        if (this.f29583c == null) {
            sb.append(" annotationExperimentIds");
        }
        if ((this.f29602v & 4) == 0) {
            sb.append(" spotlightSecondaryLabelEnabled");
        }
        if ((this.f29602v & 8) == 0) {
            sb.append(" reservedLabelBoundingBoxPixelSize");
        }
        if ((this.f29602v & 16) == 0) {
            sb.append(" disableSecondaryLabelClickability");
        }
        if ((this.f29602v & 32) == 0) {
            sb.append(" animationFrameworkEnabled");
        }
        if (this.f29588h == null) {
            sb.append(" iconBaseUrl");
        }
        if ((this.f29602v & 64) == 0) {
            sb.append(" waitForLabelCandidatesMs");
        }
        if ((this.f29602v & 128) == 0) {
            sb.append(" isLabelSelectionTransformOnlyEnabledForSearchResult");
        }
        if ((this.f29602v & 256) == 0) {
            sb.append(" isFilteringStyledOffLabelsEnabled");
        }
        if ((this.f29602v & 512) == 0) {
            sb.append(" useGoogleSans");
        }
        if ((this.f29602v & 1024) == 0) {
            sb.append(" useStyleBasedMatching");
        }
        if ((this.f29602v & 2048) == 0) {
            sb.append(" enableViewportAttentionLogging");
        }
        if ((this.f29602v & 4096) == 0) {
            sb.append(" logFreshLabelSnapshotWhenMapStopsAnimating");
        }
        if ((this.f29602v & 8192) == 0) {
            sb.append(" useSharedLabeler");
        }
        if ((this.f29602v & 16384) == 0) {
            sb.append(" enableBasemapAccessibilityLabels");
        }
        if ((this.f29602v & 32768) == 0) {
            sb.append(" maxDuplicateLabelsInTiltedViewports");
        }
        if ((this.f29602v & 65536) == 0) {
            sb.append(" enableAnnotatedLabelCache");
        }
        if ((this.f29602v & 131072) == 0) {
            sb.append(" enableMapcoreLabelingV3ApiAppWideMigrations");
        }
        if ((this.f29602v & 262144) == 0) {
            sb.append(" disableIconPrefetching");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.nv.m
    public final void b(boolean z6) {
        this.f29587g = z6;
        this.f29602v |= 32;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.m
    public final void c(ey eyVar) {
        if (eyVar == null) {
            throw new NullPointerException("Null annotationExperimentIds");
        }
        this.f29583c = eyVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.m
    public final void d(boolean z6) {
        this.f29582b = z6;
        this.f29602v |= 2;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.m
    public final void e(boolean z6) {
        this.f29601u = z6;
        this.f29602v |= 262144;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.m
    public final void f(boolean z6) {
        this.f29586f = z6;
        this.f29602v |= 16;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.m
    public final void g(boolean z6) {
        this.f29599s = z6;
        this.f29602v |= 65536;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.m
    public final void h(boolean z6) {
        this.f29597q = z6;
        this.f29602v |= 16384;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.m
    public final void i(boolean z6) {
        this.f29600t = z6;
        this.f29602v |= 131072;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.m
    public final void j(boolean z6) {
        this.f29594n = z6;
        this.f29602v |= 2048;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.m
    public final void k(String str) {
        if (str == null) {
            throw new NullPointerException("Null iconBaseUrl");
        }
        this.f29588h = str;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.m
    public final void l(boolean z6) {
        this.f29581a = z6;
        this.f29602v |= 1;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.m
    public final void m(boolean z6) {
        this.f29591k = z6;
        this.f29602v |= 256;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.m
    public final void n(boolean z6) {
        this.f29590j = z6;
        this.f29602v |= 128;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.m
    public final void o(boolean z6) {
        this.f29595o = z6;
        this.f29602v |= 4096;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.m
    public final void p(int i7) {
        this.f29598r = i7;
        this.f29602v |= 32768;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.m
    public final void q(int i7) {
        this.f29585e = i7;
        this.f29602v |= 8;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.m
    public final void r(boolean z6) {
        this.f29584d = z6;
        this.f29602v |= 4;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.m
    public final void s(boolean z6) {
        this.f29592l = z6;
        this.f29602v |= 512;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.m
    public final void t(boolean z6) {
        this.f29596p = z6;
        this.f29602v |= 8192;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.m
    public final void u(boolean z6) {
        this.f29593m = z6;
        this.f29602v |= 1024;
    }

    @Override // com.google.android.libraries.navigation.internal.nv.m
    public final void v(int i7) {
        this.f29589i = i7;
        this.f29602v |= 64;
    }
}

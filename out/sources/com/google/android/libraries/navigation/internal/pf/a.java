package com.google.android.libraries.navigation.internal.pf;

import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* JADX INFO: loaded from: classes4.dex */
final class a extends el {
    public com.google.android.libraries.navigation.internal.acj.aq A;
    public com.google.android.libraries.navigation.internal.ps.av B;
    public int C;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean G;
    private boolean H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private boolean M;
    private boolean N;
    private boolean O;
    private boolean P;
    private boolean Q;
    private int R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ace.ed f31285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ace.ed f31286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f31288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.geo.mapcore.api.model.j f31289e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f31290f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ei f31291g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.yc.er f31292h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f31293i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ch f31294j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f31295k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f31296l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f31297m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f31298n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f31299o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f31300p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f31301q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acn.ah f31302r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ps.v f31303s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f31304t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ace.eq f31305u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f31306v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f31307w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acl.j f31308x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f31309y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f31310z;

    public a() {
    }

    @Override // com.google.android.libraries.navigation.internal.pf.el
    public final eo a() {
        com.google.android.libraries.navigation.internal.ace.ed edVar;
        com.google.android.libraries.geo.mapcore.api.model.j jVar;
        String str;
        com.google.android.libraries.navigation.internal.yc.er erVar;
        String str2;
        ch chVar;
        int i7;
        com.google.android.libraries.navigation.internal.ace.eq eqVar;
        if (this.C == 268435455 && (edVar = this.f31285a) != null && (jVar = this.f31289e) != null && (str = this.f31290f) != null && (erVar = this.f31292h) != null && (str2 = this.f31293i) != null && (chVar = this.f31294j) != null && (i7 = this.R) != 0 && (eqVar = this.f31305u) != null) {
            return new x(edVar, this.f31286b, this.f31287c, this.f31288d, jVar, str, this.f31291g, this.D, erVar, str2, chVar, this.f31295k, this.f31296l, i7, this.E, this.F, this.G, this.H, this.I, this.f31297m, this.J, this.K, this.L, this.M, this.f31298n, this.f31299o, this.f31300p, this.f31301q, this.f31302r, this.f31303s, this.f31304t, eqVar, this.N, this.f31306v, this.f31307w, this.f31308x, this.O, this.f31309y, this.P, this.f31310z, this.A, this.Q, this.B);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f31285a == null) {
            sb.append(" renderOp");
        }
        if ((this.C & 1) == 0) {
            sb.append(" styleNamespaceIndex");
        }
        if ((this.C & 2) == 0) {
            sb.append(" fprint");
        }
        if (this.f31289e == null) {
            sb.append(" featureId");
        }
        if (this.f31290f == null) {
            sb.append(" mid");
        }
        if ((this.C & 4) == 0) {
            sb.append(" isSelectableRepresentation");
        }
        if (this.f31292h == null) {
            sb.append(" multiRepresentationInstances");
        }
        if (this.f31293i == null) {
            sb.append(" placeResolverKey");
        }
        if (this.f31294j == null) {
            sb.append(" position");
        }
        if ((this.C & 8) == 0) {
            sb.append(" minZoomLevel");
        }
        if ((this.C & 16) == 0) {
            sb.append(" maxZoomLevel");
        }
        if (this.R == 0) {
            sb.append(" featureCase");
        }
        if ((this.C & 32) == 0) {
            sb.append(" isPrimaryInvisibleHackForBeck");
        }
        if ((this.C & 64) == 0) {
            sb.append(" isSelectedPlacemark");
        }
        if ((this.C & 128) == 0) {
            sb.append(" isSplatted");
        }
        if ((this.C & 256) == 0) {
            sb.append(" isSdkInfoWindow");
        }
        if ((this.C & 512) == 0) {
            sb.append(" isInjectedHotel");
        }
        if ((this.C & 1024) == 0) {
            sb.append(" isSearchNearbyPoi");
        }
        if ((this.C & 2048) == 0) {
            sb.append(" renderWhileOffscreen");
        }
        if ((this.C & 4096) == 0) {
            sb.append(" isNavigationPoi");
        }
        if ((this.C & 8192) == 0) {
            sb.append(" useGoogleMapPickHandler");
        }
        if ((this.C & 16384) == 0) {
            sb.append(" isSuitableForTransitDepartureBoard");
        }
        if ((this.C & 32768) == 0) {
            sb.append(" isSearchResult");
        }
        if ((this.C & 65536) == 0) {
            sb.append(" isAd");
        }
        if ((this.C & 131072) == 0) {
            sb.append(" isCounterfactual");
        }
        if ((this.C & 262144) == 0) {
            sb.append(" isMajorEvent");
        }
        if ((this.C & 524288) == 0) {
            sb.append(" zoomForDedupe");
        }
        if (this.f31305u == null) {
            sb.append(" topLevelNamedStyle");
        }
        if ((this.C & 1048576) == 0) {
            sb.append(" hasInteractivityMetadata");
        }
        if ((this.C & 2097152) == 0) {
            sb.append(" hasAdMetadata");
        }
        if ((this.C & 4194304) == 0) {
            sb.append(" hasPromotedPlacesLoggingMetadata");
        }
        if ((this.C & 8388608) == 0) {
            sb.append(" hasIncidentMetadata");
        }
        if ((this.C & 16777216) == 0) {
            sb.append(" hasStreetViewMetadata");
        }
        if ((this.C & NTLMConstants.FLAG_UNIDENTIFIED_8) == 0) {
            sb.append(" isMyMapsLabel");
        }
        if ((this.C & 67108864) == 0) {
            sb.append(" isTrafficIncident");
        }
        if ((this.C & 134217728) == 0) {
            sb.append(" isSdkInjected");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.pf.el
    public final void b(int i7) {
        if (i7 == 0) {
            throw new NullPointerException("Null featureCase");
        }
        this.R = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.el
    public final void c(boolean z6) {
        this.O = z6;
        this.C |= 8388608;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.el
    public final void d(boolean z6) {
        this.N = z6;
        this.C |= 1048576;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.el
    public final void e(boolean z6) {
        this.I = z6;
        this.C |= 512;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.el
    public final void f(boolean z6) {
        this.P = z6;
        this.C |= NTLMConstants.FLAG_UNIDENTIFIED_8;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.el
    public final void g(boolean z6) {
        this.K = z6;
        this.C |= 4096;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.el
    public final void h(boolean z6) {
        this.E = z6;
        this.C |= 32;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.el
    public final void i(boolean z6) {
        this.H = z6;
        this.C |= 256;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.el
    public final void j(boolean z6) {
        this.Q = z6;
        this.C |= 134217728;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.el
    public final void k(boolean z6) {
        this.D = z6;
        this.C |= 4;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.el
    public final void l(boolean z6) {
        this.F = z6;
        this.C |= 64;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.el
    public final void m(boolean z6) {
        this.G = z6;
        this.C |= 128;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.el
    public final void n(boolean z6) {
        this.M = z6;
        this.C |= 16384;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.el
    public final void o(boolean z6) {
        this.J = z6;
        this.C |= 2048;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.el
    public final void p(boolean z6) {
        this.L = z6;
        this.C |= 8192;
    }

    public a(eo eoVar) {
        this.f31285a = eoVar.n();
        this.f31286b = eoVar.m();
        this.f31287c = eoVar.c();
        this.f31288d = eoVar.e();
        this.f31289e = eoVar.f();
        this.f31290f = eoVar.s();
        this.f31291g = eoVar.h();
        this.D = eoVar.K();
        this.f31292h = eoVar.l();
        this.f31293i = eoVar.t();
        this.f31294j = eoVar.g();
        this.f31295k = eoVar.b();
        this.f31296l = eoVar.a();
        this.R = eoVar.R();
        this.E = eoVar.F();
        this.F = eoVar.L();
        this.G = eoVar.M();
        this.H = eoVar.G();
        this.I = eoVar.B();
        this.f31297m = eoVar.I();
        this.J = eoVar.P();
        this.K = eoVar.E();
        this.L = eoVar.Q();
        this.M = eoVar.N();
        this.f31298n = eoVar.J();
        this.f31299o = eoVar.z();
        this.f31300p = eoVar.A();
        this.f31301q = eoVar.C();
        this.f31302r = eoVar.r();
        this.f31303s = eoVar.j();
        this.f31304t = eoVar.d();
        this.f31305u = eoVar.o();
        this.N = eoVar.w();
        this.f31306v = eoVar.u();
        this.f31307w = eoVar.x();
        this.f31308x = eoVar.q();
        this.O = eoVar.v();
        this.f31309y = eoVar.y();
        this.P = eoVar.D();
        this.f31310z = eoVar.O();
        this.A = eoVar.p();
        this.Q = eoVar.H();
        this.B = eoVar.k();
        this.C = 268435455;
    }
}

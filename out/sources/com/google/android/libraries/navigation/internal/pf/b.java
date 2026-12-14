package com.google.android.libraries.navigation.internal.pf;

import com.google.maps.android.BuildConfig;

/* JADX INFO: loaded from: classes4.dex */
public class b extends eo {
    private final boolean A;
    private final boolean B;
    private final com.google.android.libraries.navigation.internal.ps.v C;
    private final int D;
    private final com.google.android.libraries.navigation.internal.ace.eq E;
    private final boolean F;
    private final boolean G;
    private final boolean H;
    private final com.google.android.libraries.navigation.internal.acl.j I;
    private final boolean J;
    private final boolean K;
    private final boolean L;
    private final boolean M;
    private final com.google.android.libraries.navigation.internal.acj.aq N;
    private final boolean O;
    private final com.google.android.libraries.navigation.internal.ps.av P;
    private final int Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ace.ed f31448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ace.ed f31449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f31450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.j f31451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f31452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ch f31453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f31454g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f31455h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f31456i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f31457j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.acn.ah f31458k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f31459l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final ei f31460m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f31461n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.yc.er f31462o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f31463p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final float f31464q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f31465r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f31466s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f31467t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f31468u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f31469v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f31470w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final boolean f31471x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final boolean f31472y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final boolean f31473z;

    public b(com.google.android.libraries.navigation.internal.ace.ed edVar, com.google.android.libraries.navigation.internal.ace.ed edVar2, int i7, long j7, com.google.android.libraries.geo.mapcore.api.model.j jVar, String str, ei eiVar, boolean z6, com.google.android.libraries.navigation.internal.yc.er erVar, String str2, ch chVar, float f7, float f8, int i8, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, com.google.android.libraries.navigation.internal.acn.ah ahVar, com.google.android.libraries.navigation.internal.ps.v vVar, int i9, com.google.android.libraries.navigation.internal.ace.eq eqVar, boolean z21, boolean z22, boolean z23, com.google.android.libraries.navigation.internal.acl.j jVar2, boolean z24, boolean z25, boolean z26, boolean z27, com.google.android.libraries.navigation.internal.acj.aq aqVar, boolean z28, com.google.android.libraries.navigation.internal.ps.av avVar) {
        if (edVar == null) {
            throw new NullPointerException("Null renderOp");
        }
        this.f31448a = edVar;
        this.f31449b = edVar2;
        this.f31459l = i7;
        this.f31450c = j7;
        if (jVar == null) {
            throw new NullPointerException("Null featureId");
        }
        this.f31451d = jVar;
        if (str == null) {
            throw new NullPointerException("Null mid");
        }
        this.f31452e = str;
        this.f31460m = eiVar;
        this.f31461n = z6;
        if (erVar == null) {
            throw new NullPointerException("Null multiRepresentationInstances");
        }
        this.f31462o = erVar;
        if (str2 == null) {
            throw new NullPointerException("Null placeResolverKey");
        }
        this.f31463p = str2;
        if (chVar == null) {
            throw new NullPointerException("Null position");
        }
        this.f31453f = chVar;
        this.f31454g = f7;
        this.f31464q = f8;
        if (i8 == 0) {
            throw new NullPointerException("Null featureCase");
        }
        this.Q = i8;
        this.f31465r = z7;
        this.f31455h = z8;
        this.f31466s = z9;
        this.f31467t = z10;
        this.f31468u = z11;
        this.f31469v = z12;
        this.f31470w = z13;
        this.f31471x = z14;
        this.f31472y = z15;
        this.f31473z = z16;
        this.f31456i = z17;
        this.A = z18;
        this.f31457j = z19;
        this.B = z20;
        this.f31458k = ahVar;
        this.C = vVar;
        this.D = i9;
        if (eqVar == null) {
            throw new NullPointerException("Null topLevelNamedStyle");
        }
        this.E = eqVar;
        this.F = z21;
        this.G = z22;
        this.H = z23;
        this.I = jVar2;
        this.J = z24;
        this.K = z25;
        this.L = z26;
        this.M = z27;
        this.N = aqVar;
        this.O = z28;
        this.P = avVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean A() {
        return this.f31457j;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean B() {
        return this.f31468u;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean C() {
        return this.B;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean D() {
        return this.L;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean E() {
        return this.f31471x;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean F() {
        return this.f31465r;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean G() {
        return this.f31467t;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean H() {
        return this.O;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean I() {
        return this.f31469v;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean J() {
        return this.f31456i;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean K() {
        return this.f31461n;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean L() {
        return this.f31455h;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean M() {
        return this.f31466s;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean N() {
        return this.f31473z;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean O() {
        return this.M;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean P() {
        return this.f31470w;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean Q() {
        return this.f31472y;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final int R() {
        return this.Q;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final float a() {
        return this.f31464q;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final float b() {
        return this.f31454g;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final int c() {
        return this.f31459l;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final int d() {
        return this.D;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final long e() {
        return this.f31450c;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final com.google.android.libraries.geo.mapcore.api.model.j f() {
        return this.f31451d;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final ch g() {
        return this.f31453f;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final ei h() {
        return this.f31460m;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.eo
    public final el i() {
        return new a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final com.google.android.libraries.navigation.internal.ps.v j() {
        return this.C;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.eo
    public final com.google.android.libraries.navigation.internal.ps.av k() {
        return this.P;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final com.google.android.libraries.navigation.internal.yc.er l() {
        return this.f31462o;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final com.google.android.libraries.navigation.internal.ace.ed m() {
        return this.f31449b;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final com.google.android.libraries.navigation.internal.ace.ed n() {
        return this.f31448a;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final com.google.android.libraries.navigation.internal.ace.eq o() {
        return this.E;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final com.google.android.libraries.navigation.internal.acj.aq p() {
        return this.N;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final com.google.android.libraries.navigation.internal.acl.j q() {
        return this.I;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final com.google.android.libraries.navigation.internal.acn.ah r() {
        return this.f31458k;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final String s() {
        return this.f31452e;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final String t() {
        return this.f31463p;
    }

    public final String toString() {
        String str;
        ei eiVar = this.f31460m;
        String string = this.f31448a.toString();
        String strValueOf = String.valueOf(this.f31449b);
        String strF = this.f31451d.f();
        String strValueOf2 = String.valueOf(eiVar);
        String string2 = this.f31462o.toString();
        String string3 = this.f31453f.toString();
        int i7 = this.Q;
        if (i7 == 1) {
            str = "FEATURE_NOT_SET";
        } else if (i7 == 2) {
            str = "IS_DESTINATION_REFINEMENT";
        } else if (i7 == 3) {
            str = "PLACEMARK_METADATA";
        } else if (i7 == 5) {
            str = "FRIEND_LABEL_METADATA";
        } else if (i7 == 6) {
            str = "PERSONAL_PLACE_METADATA";
        } else if (i7 == 11) {
            str = "IS_FROM_SPOTLIGHT";
        } else if (i7 == 36) {
            str = "TRANSIT_STATION_METADATA";
        } else if (i7 == 22) {
            str = "IS_RECENTLY_VIEWED";
        } else if (i7 == 23) {
            str = "IS_BLUE_DOT_CALLOUT";
        } else if (i7 == 38) {
            str = "POLYLINE_TRAVERSAL_SPRITE_ID";
        } else if (i7 != 39) {
            switch (i7) {
                case 17:
                    str = "IS_TRANSIT_VEHICLE";
                    break;
                case 18:
                    str = "IS_INJECTED_PERSISTENT_PLACE";
                    break;
                case 19:
                    str = "IS_VISUAL_EXPLORE_CLUSTER";
                    break;
                case 20:
                    str = "IS_BIKESHARING_VEHICLE";
                    break;
                default:
                    str = BuildConfig.TRAVIS;
                    break;
            }
        } else {
            str = "IS_STREET_VIEW_POINT_OF_VIEW";
        }
        float f7 = this.f31464q;
        float f8 = this.f31454g;
        String str2 = this.f31463p;
        boolean z6 = this.f31461n;
        String str3 = this.f31452e;
        long j7 = this.f31450c;
        int i8 = this.f31459l;
        String str4 = str;
        boolean z7 = this.f31465r;
        boolean z8 = this.f31455h;
        boolean z9 = this.f31466s;
        boolean z10 = this.f31467t;
        boolean z11 = this.f31468u;
        boolean z12 = this.f31469v;
        boolean z13 = this.f31470w;
        boolean z14 = this.f31471x;
        boolean z15 = this.f31472y;
        boolean z16 = this.f31473z;
        boolean z17 = this.f31456i;
        boolean z18 = this.A;
        boolean z19 = this.f31457j;
        boolean z20 = this.B;
        com.google.android.libraries.navigation.internal.acn.ah ahVar = this.f31458k;
        com.google.android.libraries.navigation.internal.ps.v vVar = this.C;
        int i9 = this.D;
        com.google.android.libraries.navigation.internal.ace.eq eqVar = this.E;
        boolean z21 = this.F;
        boolean z22 = this.G;
        boolean z23 = this.H;
        com.google.android.libraries.navigation.internal.acl.j jVar = this.I;
        boolean z24 = this.J;
        boolean z25 = this.K;
        boolean z26 = this.L;
        boolean z27 = this.M;
        com.google.android.libraries.navigation.internal.acj.aq aqVar = this.N;
        boolean z28 = this.O;
        com.google.android.libraries.navigation.internal.ps.av avVar = this.P;
        return "RenderOpInfoImpl{renderOp=" + string + ", originalRenderOp=" + strValueOf + ", styleNamespaceIndex=" + i8 + ", fprint=" + j7 + ", featureId=" + strF + ", mid=" + str3 + ", representationInfo=" + strValueOf2 + ", isSelectableRepresentation=" + z6 + ", multiRepresentationInstances=" + string2 + ", placeResolverKey=" + str2 + ", position=" + string3 + ", minZoomLevel=" + f8 + ", maxZoomLevel=" + f7 + ", featureCase=" + str4 + ", isPrimaryInvisibleHackForBeck=" + z7 + ", isSelectedPlacemark=" + z8 + ", isSplatted=" + z9 + ", isSdkInfoWindow=" + z10 + ", isInjectedHotel=" + z11 + ", isSearchNearbyPoi=" + z12 + ", renderWhileOffscreen=" + z13 + ", isNavigationPoi=" + z14 + ", useGoogleMapPickHandler=" + z15 + ", isSuitableForTransitDepartureBoard=" + z16 + ", isSearchResult=" + z17 + ", isAd=" + z18 + ", isCounterfactual=" + z19 + ", isMajorEvent=" + z20 + ", loggedFeature=" + String.valueOf(ahVar) + ", styleTableData=" + String.valueOf(vVar) + ", zoomForDedupe=" + i9 + ", topLevelNamedStyle=" + eqVar.toString() + ", hasInteractivityMetadata=" + z21 + ", hasAdMetadata=" + z22 + ", hasPromotedPlacesLoggingMetadata=" + z23 + ", loggingMetadata=" + String.valueOf(jVar) + ", hasIncidentMetadata=" + z24 + ", hasStreetViewMetadata=" + z25 + ", isMyMapsLabel=" + z26 + ", isTrafficIncident=" + z27 + ", tertiaryLabel=" + String.valueOf(aqVar) + ", isSdkInjected=" + z28 + ", tileCoord=" + String.valueOf(avVar) + "}";
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean u() {
        return this.G;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean v() {
        return this.J;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean w() {
        return this.F;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean x() {
        return this.H;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean y() {
        return this.K;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ej
    public final boolean z() {
        return this.A;
    }
}

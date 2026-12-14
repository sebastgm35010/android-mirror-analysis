package com.google.android.libraries.navigation.internal.cr;

import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class ax {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aw f21669a = new aw();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.acv.al f21670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f21671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f21672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f21673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f21674f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f21675g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f21676h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f21677i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f21678j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f21679k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i f21680l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List f21681m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f21682n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.ak f21683o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List f21684p;

    public /* synthetic */ ax(com.google.android.libraries.navigation.internal.acv.al travelMode, boolean z6, boolean z7, com.google.android.libraries.geo.mapcore.api.model.ak polyline, List list, boolean z8, List list2, List list3, List list4, List list5, int i7, float f7, i iVar, int i8) {
        List vertexBreaks = (i8 & 16) != 0 ? kotlin.collections.f.k() : list;
        boolean z9 = (!((i8 & 32) == 0)) | z8;
        List trafficProblemVisualizations = (i8 & 64) != 0 ? kotlin.collections.f.k() : list2;
        List styleableTrafficRoadStretches = (i8 & 128) != 0 ? kotlin.collections.f.k() : list3;
        List styleableADRoadStretches = (i8 & 256) != 0 ? kotlin.collections.f.k() : list4;
        List styledPolylineStretches = (i8 & 512) != 0 ? kotlin.collections.f.k() : list5;
        int i9 = (i8 & 1024) != 0 ? 0 : i7;
        float f8 = (i8 & 2048) != 0 ? 0.0f : f7;
        int i10 = i8 & 2;
        boolean z10 = (i8 & 4) == 0;
        boolean z11 = i10 == 0;
        i debugRenderUseCase = i.NONE;
        Intrinsics.j(travelMode, "travelMode");
        Intrinsics.j(polyline, "polyline");
        Intrinsics.j(vertexBreaks, "vertexBreaks");
        Intrinsics.j(trafficProblemVisualizations, "trafficProblemVisualizations");
        Intrinsics.j(styleableTrafficRoadStretches, "styleableTrafficRoadStretches");
        Intrinsics.j(styleableADRoadStretches, "styleableADRoadStretches");
        Intrinsics.j(styledPolylineStretches, "styledPolylineStretches");
        Intrinsics.j(debugRenderUseCase, "debugRenderUseCase");
        this.f21670b = travelMode;
        this.f21671c = z11 & z6;
        this.f21672d = z10 & z7;
        this.f21683o = polyline;
        this.f21673e = vertexBreaks;
        this.f21674f = z9;
        this.f21675g = trafficProblemVisualizations;
        this.f21676h = styleableTrafficRoadStretches;
        this.f21684p = styleableADRoadStretches;
        this.f21677i = styledPolylineStretches;
        this.f21678j = i9;
        this.f21679k = f8;
        this.f21680l = debugRenderUseCase;
        List listP = polyline.p();
        Intrinsics.i(listP, "getVertices(...)");
        this.f21681m = listP;
        this.f21682n = polyline.a();
    }

    @JvmStatic
    public static final a a(com.google.android.libraries.geo.mapcore.api.model.ak akVar, com.google.android.libraries.navigation.internal.acv.al alVar) {
        return aw.a(akVar, alVar);
    }

    @JvmStatic
    public static final a b(List points, com.google.android.libraries.navigation.internal.acv.al travelMode) {
        Intrinsics.j(points, "points");
        Intrinsics.j(travelMode, "travelMode");
        com.google.android.libraries.geo.mapcore.api.model.ak akVarL = com.google.android.libraries.geo.mapcore.api.model.ak.l(points);
        Intrinsics.i(akVarL, "fromPoints(...)");
        return aw.a(akVarL, travelMode);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ax)) {
            return false;
        }
        ax axVar = (ax) obj;
        return this.f21670b == axVar.f21670b && this.f21671c == axVar.f21671c && this.f21672d == axVar.f21672d && Intrinsics.e(this.f21683o, axVar.f21683o) && Intrinsics.e(this.f21673e, axVar.f21673e) && this.f21674f == axVar.f21674f && Intrinsics.e(this.f21675g, axVar.f21675g) && Intrinsics.e(this.f21676h, axVar.f21676h) && Intrinsics.e(this.f21684p, axVar.f21684p) && Intrinsics.e(this.f21677i, axVar.f21677i) && this.f21678j == axVar.f21678j && Float.compare(this.f21679k, axVar.f21679k) == 0 && this.f21680l == axVar.f21680l;
    }

    public final int hashCode() {
        int iHashCode = this.f21670b.hashCode() * 31;
        com.google.android.libraries.geo.mapcore.api.model.ak akVar = this.f21683o;
        return ((((((((((((((((((((((iHashCode + av.a(this.f21671c)) * 31) + av.a(this.f21672d)) * 31) + akVar.hashCode()) * 31) + this.f21673e.hashCode()) * 31) + av.a(this.f21674f)) * 31) + this.f21675g.hashCode()) * 31) + this.f21676h.hashCode()) * 31) + this.f21684p.hashCode()) * 31) + this.f21677i.hashCode()) * 31) + this.f21678j) * 31) + Float.floatToIntBits(this.f21679k)) * 31) + this.f21680l.hashCode();
    }

    public final String toString() {
        return "RenderablePolyline(travelMode=" + this.f21670b + ", isIndeterminateRoute=" + this.f21671c + ", isIndoors=" + this.f21672d + ", polyline=" + this.f21683o + ", vertexBreaks=" + this.f21673e + ", isActive=" + this.f21674f + ", trafficProblemVisualizations=" + this.f21675g + ", styleableTrafficRoadStretches=" + this.f21676h + ", styleableADRoadStretches=" + this.f21684p + ", styledPolylineStretches=" + this.f21677i + ", zWithinGrade=" + this.f21678j + ", distanceAlongLine=" + this.f21679k + ", debugRenderUseCase=" + this.f21680l + ")";
    }
}

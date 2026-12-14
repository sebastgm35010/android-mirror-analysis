package com.google.android.libraries.navigation.internal.di;

import com.google.android.apps.gmm.location.navigation.ca;
import com.google.android.libraries.navigation.internal.abt.bv;
import com.google.android.libraries.navigation.internal.afa.ee;
import com.google.android.libraries.navigation.internal.afb.gs;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ai f22597a = new ai();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f22598b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f22599c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ad f22600d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.geo.mapcore.api.model.z f22601e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f22602f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f22603g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f22604h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public w f22605i = w.f22735a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f22606j = 0;
    private com.google.android.libraries.navigation.internal.acv.al N = com.google.android.libraries.navigation.internal.acv.al.DRIVE;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f22607k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f22608l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f22609m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f22610n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f22611o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f22612p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public double f22613q = 0.0d;
    private double O = 0.0d;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f22614r = -1;
    private long P = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f22615s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f22616t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f22617u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f22618v = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f22619w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.yu.d f22620x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f22621y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public j f22622z = null;
    public ee A = null;
    public ao B = null;
    public ac C = null;
    public com.google.android.libraries.navigation.internal.ach.d D = null;
    public String E = null;
    public ca F = null;
    public com.google.android.libraries.navigation.internal.abt.aj G = null;
    public bv H = null;
    public com.google.android.libraries.geo.mapcore.api.model.z I = null;
    public double J = Double.NaN;
    public double K = Double.NaN;
    public double L = Double.NaN;
    public y M = null;

    public final ai a() {
        ai aiVar = new ai();
        aiVar.f22598b = this.f22598b;
        aiVar.f22599c = this.f22599c;
        aiVar.f22600d = this.f22600d;
        com.google.android.libraries.geo.mapcore.api.model.z zVar = this.f22601e;
        aiVar.f22601e = zVar == null ? null : new com.google.android.libraries.geo.mapcore.api.model.z(zVar);
        aiVar.f22602f = this.f22602f;
        aiVar.f22603g = this.f22603g;
        aiVar.f22604h = this.f22604h;
        aiVar.f22605i = this.f22605i;
        aiVar.f22606j = this.f22606j;
        aiVar.N = this.N;
        aiVar.f22607k = this.f22607k;
        aiVar.f22608l = this.f22608l;
        aiVar.f22609m = this.f22609m;
        aiVar.f22610n = this.f22610n;
        aiVar.f22611o = this.f22611o;
        aiVar.f22612p = this.f22612p;
        aiVar.f22613q = this.f22613q;
        aiVar.O = 0.0d;
        aiVar.f22614r = this.f22614r;
        aiVar.P = this.P;
        aiVar.f22615s = this.f22615s;
        aiVar.f22616t = this.f22616t;
        aiVar.f22617u = this.f22617u;
        aiVar.f22618v = this.f22618v;
        aiVar.f22619w = this.f22619w;
        aiVar.f22620x = this.f22620x;
        aiVar.f22621y = this.f22621y;
        aiVar.f22622z = this.f22622z;
        aiVar.A = this.A;
        aiVar.B = this.B;
        aiVar.C = this.C;
        aiVar.D = this.D;
        aiVar.E = this.E;
        aiVar.F = this.F;
        aiVar.G = this.G;
        aiVar.H = this.H;
        com.google.android.libraries.geo.mapcore.api.model.z zVar2 = this.I;
        aiVar.I = zVar2 != null ? new com.google.android.libraries.geo.mapcore.api.model.z(zVar2) : null;
        aiVar.J = this.J;
        aiVar.K = this.K;
        aiVar.L = this.L;
        aiVar.M = this.M;
        return aiVar;
    }

    public final boolean b() {
        return this.f22620x != null;
    }

    public final boolean c() {
        return !this.f22598b || this.f22605i.a() < 0.1d;
    }

    public final boolean d() {
        return this.f22598b && this.f22605i.a() > 0.75d;
    }

    public final boolean equals(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final int hashCode() {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.afb.ai aiVar = new com.google.android.libraries.navigation.internal.afb.ai();
        gs it = this.f22605i.f22736b.iterator();
        while (it.hasNext()) {
            long jLongValue = it.next().longValue();
            aiVar.b(jLongValue, this.f22605i.c(jLongValue));
        }
        com.google.android.libraries.navigation.internal.ya.ak akVarC = com.google.android.libraries.navigation.internal.ya.al.b(this).e("onRoad", this.f22598b).e("inStartupConfusion", this.f22599c).c("laneNumber", this.f22603g);
        akVarC.g("onRouteConfidence", aiVar);
        com.google.android.libraries.navigation.internal.ya.ak akVarE = akVarC.d("timeToComputeSnappingMs", this.f22607k).e("jumpedBackwardsAndSpun", this.f22609m).e("onToOffRoadTransition", this.f22610n).e("failsafesGenerated", this.f22611o).e("jumpedDisconnectedSegments", this.f22608l).d("selectedRouteId", this.f22606j).d("snappingTileDataVersion", this.f22614r).d("laneTileVersion", this.P).e("isCarTileVersion", this.f22619w);
        akVarE.g("mostLikelyFuturePath", this.f22622z);
        com.google.android.libraries.navigation.internal.ya.ak akVarE2 = akVarE.a("lnObservationProbability", this.f22613q).a("lnExpectedDensity", 0.0d).e("singleModeAltitude", this.f22604h);
        ee eeVar = this.A;
        akVarE2.g("connectedNonBranchingSegmentIds", eeVar == null ? null : Arrays.toString(eeVar.l()));
        akVarE2.g("segmentDebugInfoBundle", this.H);
        return akVarE2.toString();
    }
}

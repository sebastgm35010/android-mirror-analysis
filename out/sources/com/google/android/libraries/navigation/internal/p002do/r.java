package com.google.android.libraries.navigation.internal.p002do;

import com.google.android.libraries.navigation.internal.di.o;
import com.google.android.libraries.navigation.internal.di.w;
import com.google.android.libraries.navigation.internal.is.a;
import com.google.android.libraries.navigation.internal.kh.c;
import com.google.android.libraries.navigation.internal.kh.f;
import com.google.android.libraries.navigation.internal.pb.d;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.common.location.LiveTrackingClientSettings;

/* JADX INFO: loaded from: classes4.dex */
@a
public final class r extends c implements com.google.android.libraries.navigation.internal.it.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f23097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f23098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f23099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f23100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f23101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f23102g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f23103h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f23104i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f23105j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f23106k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f23107l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f23108m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f23109n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final long f23110o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final double f23111p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final double f23112r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f23113s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final String f23114t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f23115u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f23116v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final long f23117w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final long f23118x;

    public r(o oVar) {
        this.f23096a = oVar.f22703a;
        this.f23097b = oVar.f22704b;
        this.f23098c = oVar.f22705c;
        this.f23099d = oVar.t() ? oVar.f22707e : Double.NaN;
        this.f23100e = oVar.u() ? oVar.f() : Float.NaN;
        this.f23101f = oVar.y() ? oVar.f22708f : Float.NaN;
        this.f23102g = oVar.s() ? oVar.f22706d : Float.NaN;
        this.f23103h = oVar.z() ? oVar.h() : Float.NaN;
        this.f23104i = oVar.v() ? oVar.g() : Float.NaN;
        this.f23105j = oVar.B() ? oVar.i() : Float.NaN;
        this.f23106k = oVar.C();
        this.f23108m = oVar.o().f22599c;
        this.f23107l = oVar.o().f22611o;
        this.f23109n = oVar.o().d();
        this.f23110o = oVar.o().f22614r;
        this.f23117w = oVar.k();
        this.f23118x = oVar.o().f22607k;
        long j7 = oVar.o().f22606j;
        this.f23116v = oVar.o().f22603g;
        w wVar = oVar.o().f22605i;
        if (j7 < 0 || !wVar.g(j7)) {
            this.f23111p = Double.NaN;
            this.f23112r = Double.NaN;
        } else {
            this.f23111p = wVar.c(j7);
            this.f23112r = wVar.e(j7);
        }
        this.f23113s = oVar.o().f22612p;
        d dVar = oVar.f22715m;
        this.f23114t = dVar != null ? dVar.f31051b.f() : null;
        this.f23115u = dVar != null ? dVar.f31052c : Integer.MIN_VALUE;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.c
    public final f c() {
        f fVarG = new f("expected-location").k(com.umeng.analytics.pro.f.M, this.f23096a).a(com.umeng.analytics.pro.f.C, this.f23097b).a(com.umeng.analytics.pro.f.D, this.f23098c).i("altitude", this.f23099d).j("bearing", this.f23100e).j(DirectionsCriteria.ANNOTATION_SPEED, this.f23101f).j(LiveTrackingClientSettings.ACCURACY, this.f23102g).j("speedAcc", this.f23103h).j("bearingAcc", this.f23104i).j("vertAcc", this.f23105j).h("onRoad", this.f23106k).h("sc", this.f23108m).l("failsafes", this.f23107l).h("inTunnel", this.f23109n).g("tileVer", this.f23110o).i("routeConf", this.f23111p).i("routeDist", this.f23112r).l("patched", this.f23113s).k("levelId", this.f23114t).g("etms", this.f23117w).g("cpuMs", this.f23118x);
        int i7 = this.f23116v;
        if (i7 != -1) {
            fVarG.d("laneNum", i7);
        }
        int i8 = this.f23115u;
        if (i8 != Integer.MIN_VALUE) {
            fVarG.d("levelNum", i8);
        }
        return fVarG;
    }

    public final String toString() {
        ak akVarB = al.b(this);
        akVarB.h();
        akVarB.g("lanes", null);
        akVarB.g(com.umeng.analytics.pro.f.M, this.f23096a);
        ak akVarE = akVarB.a(com.umeng.analytics.pro.f.C, this.f23097b).a(com.umeng.analytics.pro.f.D, this.f23098c).a("altitude", this.f23099d).b("bearing", this.f23100e).b(DirectionsCriteria.ANNOTATION_SPEED, this.f23101f).b(LiveTrackingClientSettings.ACCURACY, this.f23102g).b("speedAcc", this.f23103h).b("bearingAcc", this.f23104i).b("vertAcc", this.f23105j).e("onRoad", this.f23106k).e("inStartupConfusion", this.f23108m).e("failsafesGenerated", this.f23107l).e("inTunnel", this.f23109n).d("tileDataVersion", this.f23110o).a("onSelectedRouteConfidence", this.f23111p).a("modalDistanceAlongSelectedRouteMeters", this.f23112r).e("patched", this.f23113s);
        akVarE.g("levelId", this.f23114t);
        return akVarE.c("levelNum", this.f23115u).c("laneNum", this.f23116v).d("elapsedRealtimeMs", this.f23117w).d("cpuMs", this.f23118x).toString();
    }
}

package com.google.android.libraries.navigation.internal.re;

import com.google.android.libraries.geo.mapcore.api.model.an;
import com.google.android.libraries.geo.mapcore.api.model.r;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.geo.navcore.guider.jni.RouteGuiderJni;
import com.google.android.libraries.navigation.internal.abi.am;
import com.google.android.libraries.navigation.internal.abi.f;
import com.google.android.libraries.navigation.internal.abi.j;
import com.google.android.libraries.navigation.internal.abi.l;
import com.google.android.libraries.navigation.internal.abi.p;
import com.google.android.libraries.navigation.internal.abi.u;
import com.google.android.libraries.navigation.internal.abt.aj;
import com.google.android.libraries.navigation.internal.adh.ar;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cc;
import com.google.android.libraries.navigation.internal.bs.al;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.bs.bs;
import com.google.android.libraries.navigation.internal.bs.i;
import com.google.android.libraries.navigation.internal.di.m;
import com.google.android.libraries.navigation.internal.di.o;
import com.google.android.libraries.navigation.internal.di.w;
import com.google.android.libraries.navigation.internal.gk.q;
import com.google.android.libraries.navigation.internal.kd.ag;
import com.google.android.libraries.navigation.internal.kd.y;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import j$.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f34022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.rg.b f34023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RouteGuiderJni f34024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final bd f34025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private w f34026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final er f34027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final er f34028g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kc.a f34029h;

    /* JADX WARN: Multi-variable type inference failed */
    public e(bd bdVar, q qVar, o oVar, com.google.android.libraries.navigation.internal.kc.a aVar) {
        this.f34025d = bdVar;
        this.f34024c = new RouteGuiderJni(bdVar, oVar, qVar.a());
        er erVarP = er.p(bdVar.Z());
        this.f34027f = erVarP;
        ArrayList arrayList = new ArrayList();
        int i7 = ((lr) erVarP).f40144c;
        for (int i8 = 0; i8 < i7; i8++) {
            arrayList.addAll(((bn) erVarP.get(i8)).A);
        }
        this.f34028g = er.o(arrayList);
        this.f34029h = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final d s(com.google.android.libraries.navigation.internal.abi.q qVar) {
        a aVar;
        Iterator it;
        com.google.android.libraries.navigation.internal.abi.b bVar;
        w wVar;
        com.google.android.libraries.navigation.internal.abi.q qVar2 = qVar;
        a aVar2 = new a();
        int i7 = 0;
        aVar2.a(false);
        Iterator it2 = qVar2.f10636b.iterator();
        while (it2.hasNext()) {
            p pVar = (p) it2.next();
            if (com.google.android.libraries.navigation.internal.abi.o.a(pVar.f10632b) == 2) {
                f fVar = pVar.f10632b == 1 ? (f) pVar.f10633c : f.f10606a;
                aVar2.f34015a = new com.google.android.libraries.navigation.internal.rf.b((bs) this.f34028g.get(fVar.f10608b), fVar.f10609c, fVar.f10610d, fVar.f10611e, this.f34026e, fVar.f10612f);
            } else {
                if (com.google.android.libraries.navigation.internal.abi.o.a(pVar.f10632b) == 3) {
                    com.google.android.libraries.navigation.internal.abi.b bVar2 = pVar.f10632b == 2 ? (com.google.android.libraries.navigation.internal.abi.b) pVar.f10633c : com.google.android.libraries.navigation.internal.abi.b.f10594a;
                    w wVar2 = this.f34026e;
                    if (wVar2 != null) {
                        double d7 = bVar2.f10599e;
                        ArrayList arrayList = new ArrayList();
                        er erVar = wVar2.f22739e;
                        int size = erVar.size();
                        int i8 = i7;
                        while (i8 < size) {
                            com.google.android.libraries.navigation.internal.di.b bVar3 = (com.google.android.libraries.navigation.internal.di.b) erVar.get(i8);
                            double d8 = ((double) bVar3.f22639c) * d7;
                            Iterator it3 = it2;
                            m mVar = bVar3.f22638b;
                            arrayList.add(new com.google.android.libraries.navigation.internal.di.b(bVar3.f22637a, new m(mVar.f22676a + d8, mVar.f22677b), bVar3.f22639c, bVar3.f22640d, (float) (((double) bVar3.f22641e) + d8), (float) (((double) bVar3.f22642f) + d8), bVar3.f22643g, bVar3.f22644h));
                            i8++;
                            it2 = it3;
                            d7 = d7;
                            erVar = erVar;
                            size = size;
                            aVar2 = aVar2;
                            bVar2 = bVar2;
                            wVar2 = wVar2;
                        }
                        aVar = aVar2;
                        it = it2;
                        bVar = bVar2;
                        w wVar3 = wVar2;
                        wVar = new w(wVar3.f22736b, wVar3.f22737c, wVar3.f22738d, arrayList);
                    } else {
                        aVar = aVar2;
                        it = it2;
                        bVar = bVar2;
                        wVar = wVar2;
                    }
                    com.google.android.libraries.navigation.internal.abi.b bVar4 = bVar;
                    a aVar3 = aVar;
                    aVar3.f34016b = new com.google.android.libraries.navigation.internal.rf.a((bs) this.f34028g.get(bVar4.f10596b), bVar4.f10597c, wVar, bVar4.f10598d);
                    aVar2 = aVar3;
                    it2 = it;
                    i7 = 0;
                }
                qVar2 = qVar;
            }
        }
        a aVar4 = aVar2;
        com.google.android.libraries.navigation.internal.abi.q qVar3 = qVar2;
        aVar4.a(qVar3.f10637c);
        if (this.f34029h != null) {
            y yVar = null;
            for (j jVar : qVar3.f10638d) {
                int iA = l.a(jVar.f10622b);
                if (iA == 0) {
                    iA = l.f10627a;
                }
                int i9 = iA - 1;
                if (iA == 0) {
                    throw null;
                }
                if (i9 == 1) {
                    yVar = ag.f27352v;
                }
                if (yVar != null) {
                    ((com.google.android.libraries.navigation.internal.kb.j) this.f34029h.a(yVar)).c(jVar.f10623c, jVar.f10624d);
                }
            }
        }
        if (aVar4.f34018d == 1) {
            return new b(aVar4.f34015a, aVar4.f34016b, aVar4.f34017c);
        }
        throw new IllegalStateException("Missing required properties: usedProjectionFallback");
    }

    public final double a() {
        RouteGuiderJni routeGuiderJni = this.f34024c;
        routeGuiderJni.b();
        return routeGuiderJni.nativeGetMetersFromStart(routeGuiderJni.f5326a);
    }

    public final double b() {
        RouteGuiderJni routeGuiderJni = this.f34024c;
        routeGuiderJni.b();
        return routeGuiderJni.nativeGetRemainingMetersToNextDestination(routeGuiderJni.f5326a);
    }

    public final double c() {
        RouteGuiderJni routeGuiderJni = this.f34024c;
        routeGuiderJni.b();
        return routeGuiderJni.nativeGetSecondsToFinalDestination(routeGuiderJni.f5326a);
    }

    public final double d() {
        RouteGuiderJni routeGuiderJni = this.f34024c;
        routeGuiderJni.b();
        return routeGuiderJni.nativeGetSecondsToNextDestination(routeGuiderJni.f5326a);
    }

    public final double e() {
        RouteGuiderJni routeGuiderJni = this.f34024c;
        routeGuiderJni.b();
        return routeGuiderJni.nativeGetSecondsUntilNextEventRelevance(routeGuiderJni.f5326a);
    }

    public final int f() {
        RouteGuiderJni routeGuiderJni = this.f34024c;
        routeGuiderJni.b();
        return routeGuiderJni.nativeGetCurrentStepIndex(routeGuiderJni.f5326a);
    }

    public final void finalize() {
        this.f34024c.c();
    }

    public final int g() {
        RouteGuiderJni routeGuiderJni = this.f34024c;
        routeGuiderJni.b();
        return routeGuiderJni.nativeGetLastPassedViapointIndex(routeGuiderJni.f5326a);
    }

    public final int h() {
        RouteGuiderJni routeGuiderJni = this.f34024c;
        routeGuiderJni.b();
        return routeGuiderJni.nativeGetStepIndexFromLastUpdate(routeGuiderJni.f5326a);
    }

    public final an i() {
        u uVar;
        RouteGuiderJni routeGuiderJni = this.f34024c;
        routeGuiderJni.b();
        byte[] bArrNativeGetCurrentProjection = routeGuiderJni.nativeGetCurrentProjection(routeGuiderJni.f5326a);
        an anVar = null;
        if (bArrNativeGetCurrentProjection != null) {
            try {
                bi biVarV = bi.v(u.f10642a, bArrNativeGetCurrentProjection, 0, bArrNativeGetCurrentProjection.length, ar.b());
                bi.I(biVarV);
                uVar = (u) biVarV;
            } catch (cc e7) {
                throw new IllegalArgumentException(e7);
            }
        } else {
            uVar = null;
        }
        if (uVar != null) {
            com.google.android.libraries.navigation.internal.aed.b bVar = uVar.f10645c;
            double d7 = (bVar == null ? com.google.android.libraries.navigation.internal.aed.b.f16060a : bVar).f16062b;
            if (bVar == null) {
                bVar = com.google.android.libraries.navigation.internal.aed.b.f16060a;
            }
            anVar = new an(z.A(d7, bVar.f16063c), (uVar.f10644b & 2) != 0 ? uVar.f10646d : 0.0d, uVar.f10647e, uVar.f10648f);
        }
        return anVar;
    }

    public final d j(o oVar) {
        double dG;
        d dVarS;
        w wVar = oVar.o().f22605i;
        this.f34026e = wVar;
        if (wVar.f22739e.isEmpty()) {
            this.f34026e = null;
        }
        this.f34022a = oVar.p();
        this.f34023b = null;
        aj ajVar = oVar.o().G;
        if (ajVar != null) {
            RouteGuiderJni routeGuiderJni = this.f34024c;
            boolean z6 = oVar.n().f22728b;
            routeGuiderJni.b();
            dVarS = s(RouteGuiderJni.a(routeGuiderJni.nativeOnLocationChanged1(routeGuiderJni.f5326a, ajVar.m(), z6)));
        } else {
            RouteGuiderJni routeGuiderJni2 = this.f34024c;
            double d7 = oVar.f22704b;
            double d8 = oVar.f22705c;
            double d9 = oVar.s() ? oVar.f22706d : Double.POSITIVE_INFINITY;
            double d10 = oVar.y() ? oVar.f22708f : 0.0d;
            double dF = oVar.u() ? oVar.f() : 0.0d;
            if (oVar.u()) {
                dG = oVar.v() ? oVar.g() : 10.0d;
            } else {
                dG = Double.POSITIVE_INFINITY;
            }
            com.google.android.libraries.geo.navcore.guider.jni.a aVar = new com.google.android.libraries.geo.navcore.guider.jni.a(d7, d8, d9, d10, dF, dG, oVar.o().f22599c, oVar.f22715m, oVar.n().f22728b);
            com.google.android.libraries.navigation.internal.pb.d dVar = aVar.f5334h;
            routeGuiderJni2.b();
            dVarS = s(RouteGuiderJni.a(routeGuiderJni2.nativeOnLocationChanged2(routeGuiderJni2.f5326a, aVar.f5327a, aVar.f5328b, aVar.f5329c, aVar.f5330d, aVar.f5331e, aVar.f5332f, aVar.f5333g, dVar == null ? new byte[0] : dVar.d().m(), aVar.f5335i)));
        }
        if (((b) dVarS).f34019a) {
            this.f34026e = null;
        }
        return dVarS;
    }

    public final d k() {
        RouteGuiderJni routeGuiderJni = this.f34024c;
        routeGuiderJni.b();
        return s(RouteGuiderJni.a(routeGuiderJni.nativeResumeGeneratingGuidanceEvents(routeGuiderJni.f5326a)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final com.google.android.libraries.navigation.internal.rg.b l() {
        if (this.f34023b == null) {
            RouteGuiderJni routeGuiderJni = this.f34024c;
            routeGuiderJni.b();
            byte[] bArrNativeBuildTripGuidanceState = routeGuiderJni.nativeBuildTripGuidanceState(routeGuiderJni.f5326a);
            try {
                bi biVarV = bi.v(am.f10541a, bArrNativeBuildTripGuidanceState, 0, bArrNativeBuildTripGuidanceState.length, ar.b());
                bi.I(biVarV);
                am amVar = (am) biVarV;
                com.google.android.libraries.navigation.internal.rg.a aVar = new com.google.android.libraries.navigation.internal.rg.a(this.f34025d);
                aVar.f34050k = amVar.f10548g;
                aVar.f34051l = amVar.f10547f;
                aVar.f34043d = amVar.f10544c;
                int i7 = amVar.f10546e;
                int i8 = amVar.f10545d;
                if (i8 >= 0) {
                    bn bnVar = (bn) this.f34027f.get(i8);
                    aVar.f34041b = bnVar;
                    int i9 = i7 + 1;
                    bs bsVarD = bnVar.d();
                    aVar.f34042c = bsVarD == null || i9 > bsVarD.f21078f;
                    aVar.f34044e = amVar.f10549h;
                    aVar.f34046g = amVar.f10550i;
                    int i10 = amVar.f10551j;
                    bd bdVar = this.f34025d;
                    aVar.f34047h = (i10 + bdVar.H) - bdVar.i();
                    aVar.f34045f = amVar.f10552k;
                    com.google.android.libraries.navigation.internal.abi.d dVar = amVar.f10553l;
                    if (dVar == null) {
                        dVar = com.google.android.libraries.navigation.internal.abi.d.f10601a;
                    }
                    i iVar = new i();
                    iVar.b(com.google.android.libraries.navigation.internal.zc.a.a(dVar.f10604c));
                    double d7 = dVar.f10605d;
                    if (d7 >= 0.0d) {
                        iVar.f21113a = com.google.android.libraries.navigation.internal.zc.a.a(d7);
                    }
                    aVar.f34049j = iVar.a();
                    bd bdVar2 = this.f34025d;
                    int i11 = bdVar2.i() - amVar.f10552k;
                    al alVar = bdVar2.f20989q;
                    al alVar2 = bdVar2.f20990r;
                    i iVar2 = new i();
                    double d8 = i11;
                    iVar2.b(alVar != null ? com.google.android.libraries.navigation.internal.zc.a.a(alVar.a(d8)) : Duration.ZERO);
                    if (alVar2 != null) {
                        iVar2.f21113a = com.google.android.libraries.navigation.internal.zc.a.a(alVar2.a(d8));
                    }
                    aVar.f34048i = iVar2.a();
                }
                w wVar = this.f34026e;
                if (wVar != null) {
                    aVar.f34052m = wVar;
                }
                this.f34023b = new com.google.android.libraries.navigation.internal.rg.b(aVar);
            } catch (cc e7) {
                throw new IllegalArgumentException(e7);
            }
        }
        return this.f34023b;
    }

    public final void m() {
        RouteGuiderJni routeGuiderJni = this.f34024c;
        routeGuiderJni.b();
        routeGuiderJni.nativePauseGeneratingGuidanceEvents(routeGuiderJni.f5326a);
    }

    public final boolean n() {
        RouteGuiderJni routeGuiderJni = this.f34024c;
        routeGuiderJni.b();
        return routeGuiderJni.nativeRouteCompletedSuccessfully(routeGuiderJni.f5326a);
    }

    public final boolean o() {
        RouteGuiderJni routeGuiderJni = this.f34024c;
        routeGuiderJni.b();
        return routeGuiderJni.nativeHasEverBeenOnRoute(routeGuiderJni.f5326a);
    }

    public final boolean p() {
        RouteGuiderJni routeGuiderJni = this.f34024c;
        routeGuiderJni.b();
        return routeGuiderJni.nativeIsLastLocationGpsAccurate(routeGuiderJni.f5326a);
    }

    public final boolean q() {
        RouteGuiderJni routeGuiderJni = this.f34024c;
        routeGuiderJni.b();
        return routeGuiderJni.nativeIsViable(routeGuiderJni.f5326a);
    }

    public final boolean r() {
        RouteGuiderJni routeGuiderJni = this.f34024c;
        routeGuiderJni.b();
        return routeGuiderJni.nativeIsOnRouteWithConfidenceThreshold(routeGuiderJni.f5326a, 0.8d, 35.0d);
    }
}

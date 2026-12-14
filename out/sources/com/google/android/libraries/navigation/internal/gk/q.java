package com.google.android.libraries.navigation.internal.gk;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bs;
import com.google.android.libraries.navigation.internal.aef.Cdo;
import com.google.android.libraries.navigation.internal.aef.bk;
import com.google.android.libraries.navigation.internal.aef.cv;
import com.google.android.libraries.navigation.internal.aef.cw;
import com.google.android.libraries.navigation.internal.aef.cx;
import com.google.android.libraries.navigation.internal.aef.cy;
import com.google.android.libraries.navigation.internal.aef.cz;
import com.google.android.libraries.navigation.internal.aef.db;
import com.google.android.libraries.navigation.internal.aef.dd;
import com.google.android.libraries.navigation.internal.aef.de;
import com.google.android.libraries.navigation.internal.aef.dl;
import com.google.android.libraries.navigation.internal.aef.dn;
import com.google.android.libraries.navigation.internal.aef.gk;
import com.google.android.libraries.navigation.internal.aef.go;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bw;
import com.google.android.libraries.navigation.internal.yc.bn;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.nk;
import com.google.android.libraries.navigation.internal.zp.aa;
import com.google.android.libraries.navigation.internal.zp.ac;
import com.google.android.libraries.navigation.internal.zp.ad;
import com.google.android.libraries.navigation.internal.zp.ag;
import com.google.android.libraries.navigation.internal.zp.t;
import com.google.android.libraries.navigation.internal.zp.x;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f25034b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final br f25035c = bw.a(new o());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Cdo f25036a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final br f25037d = bw.a(new m(this));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final br f25038e = bw.a(new n(this));

    public q(Cdo cdo) {
        this.f25036a = cdo;
    }

    public static void E(List list, db dbVar, boolean z6, boolean z7, float f7, float f8, float f9, float f10, float f11, float f12) {
        cz czVar = (cz) de.f16647a.q();
        if (!czVar.f15117b.G()) {
            czVar.x();
        }
        bi biVar = czVar.f15117b;
        de deVar = (de) biVar;
        deVar.f16650c = dbVar.f16635e;
        deVar.f16649b |= 1;
        if (!biVar.G()) {
            czVar.x();
        }
        bi biVar2 = czVar.f15117b;
        de deVar2 = (de) biVar2;
        deVar2.f16649b |= 2;
        deVar2.f16651d = z6;
        if (!biVar2.G()) {
            czVar.x();
        }
        de deVar3 = (de) czVar.f15117b;
        deVar3.f16649b |= 4;
        deVar3.f16652e = z7;
        T(list, czVar, dbVar, dd.f16638b, f7);
        T(list, czVar, dbVar, dd.f16639c, f8);
        T(list, czVar, dbVar, dd.f16640d, f9);
        T(list, czVar, dbVar, dd.f16644h, f10);
        T(list, czVar, dbVar, dd.f16641e, f11);
        T(list, czVar, dbVar, dd.f16642f, f12);
    }

    private static final double R(int i7) {
        return ((double) i7) * 1.0E-6d;
    }

    private final List S() {
        return this.f25036a.L.isEmpty() ? (List) f25035c.a() : this.f25036a.L;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0051  */
    private static void T(List list, cz czVar, db dbVar, int i7, float f7) {
        cv cvVar = (cv) cw.f16615a.q();
        if (!czVar.f15117b.G()) {
            czVar.x();
        }
        de deVar = (de) czVar.f15117b;
        de deVar2 = de.f16647a;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        deVar.f16653f = i8;
        deVar.f16649b |= 8;
        de deVar3 = (de) czVar.v();
        if (!cvVar.f15117b.G()) {
            cvVar.x();
        }
        cw cwVar = (cw) cvVar.f15117b;
        deVar3.getClass();
        cwVar.f16618c = deVar3;
        cwVar.f16617b |= 1;
        float f8 = 0.0f;
        if (dbVar == db.CAMERA_3D) {
            if (i7 == dd.f16638b || i7 == dd.f16639c) {
                f8 = 65.0f;
            } else if (i7 == dd.f16640d) {
                f8 = 55.0f;
            } else if (i7 == dd.f16644h) {
                f8 = 65.0f;
            } else if (i7 == dd.f16641e) {
                f8 = 40.0f;
            }
        }
        cx cxVar = (cx) cy.f16620a.q();
        if (!cxVar.f15117b.G()) {
            cxVar.x();
        }
        bi biVar = cxVar.f15117b;
        cy cyVar = (cy) biVar;
        cyVar.f16622b |= 1;
        cyVar.f16623c = f8;
        if (!biVar.G()) {
            cxVar.x();
        }
        cy cyVar2 = (cy) cxVar.f15117b;
        cyVar2.f16622b |= 2;
        cyVar2.f16624d = f7;
        cy cyVar3 = (cy) cxVar.v();
        if (!cvVar.f15117b.G()) {
            cvVar.x();
        }
        cw cwVar2 = (cw) cvVar.f15117b;
        cyVar3.getClass();
        cwVar2.f16619d = cyVar3;
        cwVar2.f16617b |= 2;
        list.add((cw) cvVar.v());
    }

    public final bk A() {
        bk bkVar = this.f25036a.aO;
        return bkVar == null ? bk.f16477a : bkVar;
    }

    public final dn B() {
        dn dnVar = this.f25036a.aF;
        return dnVar == null ? dn.f16669a : dnVar;
    }

    public final go C() {
        go goVar = this.f25036a.aQ;
        return goVar == null ? go.f17000a : goVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Map D(boolean z6) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("NavigationParameters.getCameraParametersMap");
        try {
            HashMap map = new HashMap();
            List<cw> listS = z6 ? (List) f25035c.a() : S();
            for (cw cwVar : listS) {
                de deVar = cwVar.f16618c;
                if (deVar == null) {
                    deVar = de.f16647a;
                }
                db dbVarB = db.b(deVar.f16650c);
                if (dbVarB == null) {
                    dbVarB = db.UNKNOWN_CAMERA_TYPE;
                }
                boolean z7 = deVar.f16651d;
                boolean z8 = deVar.f16652e;
                int iB = dd.b(deVar.f16653f);
                if (iB == 0) {
                    iB = dd.f16637a;
                }
                map.put(new p(dbVarB, z7, z8, iB), cwVar);
            }
            if (!z6) {
                gk gkVar = this.f25036a.aV;
                if (gkVar == null) {
                    gkVar = gk.f16986a;
                }
                for (ag agVar : gkVar.f16988b) {
                    if (new bs(agVar.f42541e, ag.f42536a).contains(com.google.android.libraries.navigation.internal.zp.b.LEGACY_CAMERA_SURFACE)) {
                        final ad adVar = agVar.f42539c;
                        if (adVar == null) {
                            adVar = ad.f42529a;
                        }
                        int iA = aa.a(adVar.f42531b);
                        if (iA == 0) {
                            iA = aa.f42514a;
                        }
                        if (iA == 0) {
                            throw null;
                        }
                        int i7 = iA - 1;
                        er erVar = (er) (i7 != 1 ? i7 != 2 ? er.q(db.UNKNOWN_CAMERA_TYPE) : er.r(db.CAMERA_2D_HEADING_UP, db.CAMERA_2D_NORTH_UP) : er.q(db.CAMERA_3D)).stream().map(new Function() { // from class: com.google.android.libraries.navigation.internal.gk.l
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                int i8;
                                db dbVar = (db) obj;
                                int i9 = q.f25034b;
                                cz czVar = (cz) de.f16647a.q();
                                if (!czVar.f15117b.G()) {
                                    czVar.x();
                                }
                                ad adVar2 = adVar;
                                bi biVar = czVar.f15117b;
                                de deVar2 = (de) biVar;
                                deVar2.f16650c = dbVar.f16635e;
                                deVar2.f16649b |= 1;
                                boolean z9 = adVar2.f42532c;
                                if (!biVar.G()) {
                                    czVar.x();
                                }
                                de deVar3 = (de) czVar.f15117b;
                                deVar3.f16649b |= 2;
                                deVar3.f16651d = z9;
                                int iA2 = t.a(adVar2.f42534e);
                                if (iA2 == 0) {
                                    iA2 = t.f42617a;
                                }
                                boolean z10 = iA2 == t.f42619c;
                                if (!czVar.f15117b.G()) {
                                    czVar.x();
                                }
                                de deVar4 = (de) czVar.f15117b;
                                deVar4.f16649b |= 4;
                                deVar4.f16652e = z10;
                                int iA3 = ac.a(adVar2.f42533d);
                                if (iA3 == 0) {
                                    iA3 = ac.f42519a;
                                }
                                int i10 = iA3 - 1;
                                if (iA3 == 0) {
                                    throw null;
                                }
                                if (i10 == 1) {
                                    i8 = dd.f16638b;
                                } else if (i10 == 2) {
                                    i8 = dd.f16639c;
                                } else if (i10 == 3) {
                                    i8 = dd.f16640d;
                                } else if (i10 == 4) {
                                    i8 = dd.f16641e;
                                } else if (i10 == 5) {
                                    i8 = dd.f16642f;
                                } else if (i10 != 11) {
                                    i8 = i10 != 12 ? dd.f16637a : dd.f16644h;
                                } else {
                                    i8 = dd.f16643g;
                                }
                                if (!czVar.f15117b.G()) {
                                    czVar.x();
                                }
                                de deVar5 = (de) czVar.f15117b;
                                int i11 = i8 - 1;
                                if (i8 == 0) {
                                    throw null;
                                }
                                deVar5.f16653f = i11;
                                deVar5.f16649b |= 8;
                                return (de) czVar.v();
                            }
                        }).collect(bn.f39750a);
                        x xVar = agVar.f42540d;
                        if (xVar == null) {
                            xVar = x.f42632a;
                        }
                        cx cxVar = (cx) cy.f16620a.q();
                        float f7 = xVar.f42634b;
                        if (!cxVar.f15117b.G()) {
                            cxVar.x();
                        }
                        bi biVar = cxVar.f15117b;
                        cy cyVar = (cy) biVar;
                        cyVar.f16622b |= 1;
                        cyVar.f16623c = f7;
                        float f8 = xVar.f42635c;
                        if (!biVar.G()) {
                            cxVar.x();
                        }
                        cy cyVar2 = (cy) cxVar.f15117b;
                        cyVar2.f16622b |= 2;
                        cyVar2.f16624d = f8;
                        cy cyVar3 = (cy) cxVar.v();
                        nk it = erVar.iterator();
                        while (it.hasNext()) {
                            de deVar2 = (de) it.next();
                            cv cvVar = (cv) cw.f16615a.q();
                            if (!cvVar.f15117b.G()) {
                                cvVar.x();
                            }
                            cw cwVar2 = (cw) cvVar.f15117b;
                            deVar2.getClass();
                            cwVar2.f16618c = deVar2;
                            cwVar2.f16617b |= 1;
                            if (!cvVar.f15117b.G()) {
                                cvVar.x();
                            }
                            cw cwVar3 = (cw) cvVar.f15117b;
                            cyVar3.getClass();
                            cwVar3.f16619d = cyVar3;
                            cwVar3.f16617b |= 2;
                            cw cwVar4 = (cw) cvVar.v();
                            db dbVarB2 = db.b(deVar2.f16650c);
                            if (dbVarB2 == null) {
                                dbVarB2 = db.UNKNOWN_CAMERA_TYPE;
                            }
                            boolean z9 = deVar2.f16651d;
                            boolean z10 = deVar2.f16652e;
                            int iB2 = dd.b(deVar2.f16653f);
                            if (iB2 == 0) {
                                iB2 = dd.f16637a;
                            }
                            map.put(new p(dbVarB2, z9, z10, iB2), cwVar4);
                        }
                    }
                }
            }
            if (dVarB != null) {
                Trace.endSection();
            }
            listS.size();
            map.size();
            return map;
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final boolean F() {
        return this.f25036a.f16696v;
    }

    public final boolean G() {
        return this.f25036a.aB;
    }

    public final boolean H() {
        return this.f25036a.aw;
    }

    public final boolean I() {
        return this.f25036a.P;
    }

    public final boolean J() {
        return this.f25036a.at;
    }

    public final boolean K() {
        return this.f25036a.Q;
    }

    public final boolean L() {
        return this.f25036a.av;
    }

    public final boolean M() {
        return this.f25036a.ac;
    }

    public final boolean N() {
        return this.f25036a.ad;
    }

    public final boolean O() {
        return this.f25036a.ae;
    }

    public final boolean P() {
        return this.f25036a.ah;
    }

    public final cw Q(db dbVar, boolean z6, boolean z7, int i7) {
        Map map = (Map) this.f25037d.a();
        p pVar = new p(dbVar, z6, z7, i7);
        cw cwVar = (cw) map.get(pVar);
        if (cwVar != null) {
            return cwVar;
        }
        cw cwVar2 = (cw) ((Map) this.f25038e.a()).get(pVar);
        ar.q(cwVar2);
        return cwVar2;
    }

    public final double a() {
        return R(this.f25036a.f16690p);
    }

    public final int b() {
        return this.f25036a.G;
    }

    public final int c() {
        return Math.max(0, this.f25036a.ar);
    }

    public final int d() {
        return Math.max(0, this.f25036a.aq);
    }

    public final int e() {
        return this.f25036a.as;
    }

    public final int f() {
        return Math.max(0, this.f25036a.S);
    }

    public final int g() {
        return Math.max(0, this.f25036a.ag);
    }

    public final int h() {
        return Math.max(1, this.f25036a.U);
    }

    public final int i() {
        return Math.max(1, this.f25036a.aj);
    }

    public final int j() {
        return Math.max(1, this.f25036a.ao);
    }

    public final int k() {
        return this.f25036a.az;
    }

    public final int l() {
        return Math.max(o() + 100, this.f25036a.W);
    }

    public final int m() {
        return Math.max(0, this.f25036a.ab);
    }

    public final int n() {
        return Math.min(100, Math.max(0, this.f25036a.af));
    }

    public final int o() {
        return Math.max(500, this.f25036a.V);
    }

    public final int p() {
        return Math.max(0, this.f25036a.ai);
    }

    public final int q() {
        return Math.max(1, this.f25036a.Y);
    }

    public final int r() {
        return Math.max(1, this.f25036a.Z);
    }

    public final int s() {
        return Math.max(0, this.f25036a.X);
    }

    public final int t() {
        return Math.max(0, this.f25036a.ap);
    }

    public final String toString() {
        ak akVarC = al.b(this).a("hmmBaselineTransitionLikelihood", Math.pow(10.0d, ((double) (-this.f25036a.f16676b)) * 0.1d)).a("hmmOffTheRoadLikelihoodThreshold", R(this.f25036a.f16677c)).c("hmmNumCandidatesToKeep", this.f25036a.f16678d).c("hmmMaxRoadNetworkRadiusMeters", this.f25036a.f16679e).c("hmmConnectivityToleranceWorld", this.f25036a.f16680f).c("hmmRouteMatchingToleranceWorld", this.f25036a.f16681g).c("hmmRoadNetworkBearingErrorStdDeg", this.f25036a.f16682h).a("hmmRouteLikelihoodWeight", R(this.f25036a.f16683i)).a("hmmTunnelEmissionLikelihood", R(this.f25036a.f16684j)).c("bearingNoiseThresholdCentimetersPerSec", this.f25036a.f16685k).c("bearingNoiseSpeedFalloffMs", this.f25036a.f16686l).c("gpsMinUpdateIntervalMs", this.f25036a.f16687m).c("navFirstTripUpdateIntervalSeconds", x()).c("navTripUpdateIntervalSeconds", z()).c("maxNavTripUpdateIntervalSeconds", this.f25036a.J).c("navTrafficValidityPeriodSeconds", y()).c("navTrafficStatusDistanceKm", this.f25036a.f16689o).a("navOnRouteConfidenceThreshold", a()).c("prefetcherMaxKm", this.f25036a.f16691q).c("prefetcherMaxTilesPerRequest", this.f25036a.f16692r).c("prefetcherCacheProcessingDelayMs", this.f25036a.f16693s).c("prefetcherFetchProcessingDelayMs", this.f25036a.f16694t).c("vectorMinIconHeightForScalingPx", this.f25036a.f16695u).e("controllerUseAnimation", F()).c("voiceRmiEnablePercent", this.f25036a.f16697w).c("offlineReroutingEnablePercent", this.f25036a.f16698x).e("disablePowerManager", this.f25036a.f16700z).c("polylineSnappingRerouteBaseMeters", this.f25036a.A).e("rasterMaps", this.f25036a.B).e("disableIndoorMaps", this.f25036a.C).e("disableImplicitDirectionSearch", this.f25036a.D).c("betterTripPromptTimeoutSeconds", b()).c("estimatedBatteryLifeSeconds", this.f25036a.H).c("predictedBatteryDrainPercentToTriggerPowerSavings", this.f25036a.I).c("maxUseTrafficInSavedDirectionsSeconds", this.f25036a.K);
        akVarC.g("cameraParameters", S());
        ak akVarE = akVarC.e("enableGreyOutSelectedRoute", this.f25036a.aH).e("enableNavToAddAStop", this.f25036a.aI).e("enableCompassInNavigation", this.f25036a.M);
        dl dlVarB = dl.b(this.f25036a.aL);
        if (dlVarB == null) {
            dlVarB = dl.UNKNOWN_NAVIGATION_SDK_LOG_MECHANISM;
        }
        akVarE.g("getNavigationSdkLogMechanism", dlVarB);
        return akVarE.toString();
    }

    public final int u() {
        return Math.max(1, this.f25036a.R);
    }

    public final int v() {
        return Math.max(0, this.f25036a.aa);
    }

    public final int w() {
        return Math.max(1, this.f25036a.T);
    }

    public final int x() {
        return this.f25036a.F;
    }

    public final int y() {
        return this.f25036a.f16688n;
    }

    public final int z() {
        return this.f25036a.E;
    }
}

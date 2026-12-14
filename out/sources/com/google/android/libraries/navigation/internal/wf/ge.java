package com.google.android.libraries.navigation.internal.wf;

import com.google.android.libraries.navigation.AlternateRoutesStrategy;
import com.google.android.libraries.navigation.RoutingOptions;
import com.google.android.libraries.navigation.internal.aco.in;
import com.google.android.libraries.navigation.internal.aco.ir;
import com.google.android.libraries.navigation.internal.aco.is;
import com.google.android.libraries.navigation.internal.aco.js;
import com.google.android.libraries.navigation.internal.aco.ju;
import com.google.android.libraries.navigation.internal.aco.jy;
import com.google.android.libraries.navigation.internal.aef.hs;
import com.google.android.libraries.navigation.internal.aef.hu;
import com.google.android.libraries.navigation.internal.aef.hv;

/* JADX INFO: loaded from: classes4.dex */
public final class ge {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.acv.v f38570a;

    static {
        com.google.android.libraries.navigation.internal.acv.q qVar = (com.google.android.libraries.navigation.internal.acv.q) com.google.android.libraries.navigation.internal.acv.v.f14867a.q();
        qVar.d(com.google.android.libraries.navigation.internal.acv.u.f14858a);
        qVar.d(com.google.android.libraries.navigation.internal.acv.u.f14861d);
        qVar.d(com.google.android.libraries.navigation.internal.acv.u.f14862e);
        qVar.d(com.google.android.libraries.navigation.internal.acv.u.f14863f);
        qVar.d(com.google.android.libraries.navigation.internal.acv.u.f14860c);
        qVar.c(com.google.android.libraries.navigation.internal.acv.s.SVG);
        qVar.c(com.google.android.libraries.navigation.internal.acv.s.PNG);
        f38570a = (com.google.android.libraries.navigation.internal.acv.v) qVar.v();
    }

    public static com.google.android.libraries.navigation.internal.aco.c a() {
        com.google.android.libraries.navigation.internal.aco.c cVar = (com.google.android.libraries.navigation.internal.aco.c) com.google.android.libraries.navigation.internal.aco.d.f13604a.q();
        int i7 = com.google.android.libraries.navigation.internal.acv.af.f14753a;
        if (!cVar.f15117b.G()) {
            cVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar = cVar.f15117b;
        com.google.android.libraries.navigation.internal.aco.d dVar = (com.google.android.libraries.navigation.internal.aco.d) biVar;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        dVar.f13607c = i8;
        dVar.f13606b |= 1;
        int i9 = com.google.android.libraries.navigation.internal.acv.ah.f14758b;
        if (!biVar.G()) {
            cVar.x();
        }
        com.google.android.libraries.navigation.internal.aco.d dVar2 = (com.google.android.libraries.navigation.internal.aco.d) cVar.f15117b;
        if (i9 == 0) {
            throw null;
        }
        dVar2.f13608d = i9;
        dVar2.f13606b |= 2;
        return cVar;
    }

    public static hv b(RoutingOptions routingOptions, boolean z6, boolean z7, com.google.android.libraries.navigation.internal.bm.b bVar) {
        com.google.android.libraries.navigation.internal.acv.al alVar;
        int i7;
        int travelMode = routingOptions.getTravelMode();
        if (travelMode == 0) {
            alVar = com.google.android.libraries.navigation.internal.acv.al.DRIVE;
        } else if (travelMode == 1) {
            alVar = com.google.android.libraries.navigation.internal.acv.al.BICYCLE;
        } else if (travelMode == 2) {
            alVar = com.google.android.libraries.navigation.internal.acv.al.WALK;
        } else if (travelMode == 3) {
            alVar = com.google.android.libraries.navigation.internal.acv.al.TWO_WHEELER;
        } else {
            if (travelMode != 4) {
                throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.b(travelMode, "Unsupported travel mode: "));
            }
            alVar = com.google.android.libraries.navigation.internal.acv.al.TAXICAB;
        }
        int routingStrategy = routingOptions.getRoutingStrategy();
        if (routingStrategy == 0) {
            i7 = hu.f17140b;
        } else if (routingStrategy == 1) {
            i7 = hu.f17141c;
        } else {
            if (routingStrategy != 2) {
                throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.b(routingStrategy, "Unsupported routing strategy: "));
            }
            i7 = hu.f17142d;
        }
        int i8 = ju.f14290c;
        hs hsVar = (hs) hv.f17144a.q();
        jy jyVarC = c(alVar, i8);
        if (!hsVar.f15117b.G()) {
            hsVar.x();
        }
        hv hvVar = (hv) hsVar.f15117b;
        jyVarC.getClass();
        hvVar.f17150f = jyVarC;
        hvVar.f17146b |= 1;
        com.google.android.libraries.navigation.internal.aco.c cVarA = a();
        if (!hsVar.f15117b.G()) {
            hsVar.x();
        }
        hv hvVar2 = (hv) hsVar.f15117b;
        com.google.android.libraries.navigation.internal.aco.d dVar = (com.google.android.libraries.navigation.internal.aco.d) cVarA.v();
        dVar.getClass();
        hvVar2.f17162r = dVar;
        hvVar2.f17146b |= 134217728;
        com.google.android.libraries.navigation.internal.aco.by byVar = com.google.android.libraries.navigation.internal.aco.by.f13522a;
        com.google.android.libraries.navigation.internal.aco.bt btVar = (com.google.android.libraries.navigation.internal.aco.bt) byVar.q();
        in inVar = (in) is.f14196a.q();
        int i9 = ir.f14193c;
        if (!inVar.f15117b.G()) {
            inVar.x();
        }
        is isVar = (is) inVar.f15117b;
        int i10 = i9 - 1;
        if (i9 == 0) {
            throw null;
        }
        isVar.f14200d = i10;
        isVar.f14198b |= 64;
        if (!btVar.f15117b.G()) {
            btVar.x();
        }
        com.google.android.libraries.navigation.internal.aco.by byVar2 = (com.google.android.libraries.navigation.internal.aco.by) btVar.f15117b;
        is isVar2 = (is) inVar.v();
        isVar2.getClass();
        byVar2.f13527e = isVar2;
        byVar2.f13524b |= 512;
        if (!hsVar.f15117b.G()) {
            hsVar.x();
        }
        hv hvVar3 = (hv) hsVar.f15117b;
        com.google.android.libraries.navigation.internal.aco.by byVar3 = (com.google.android.libraries.navigation.internal.aco.by) btVar.v();
        byVar3.getClass();
        hvVar3.f17152h = byVar3;
        hvVar3.f17146b |= 4;
        if (!hsVar.f15117b.G()) {
            hsVar.x();
        }
        hv.h((hv) hsVar.f15117b);
        if (!hsVar.f15117b.G()) {
            hsVar.x();
        }
        hv.e((hv) hsVar.f15117b);
        if (!hsVar.f15117b.G()) {
            hsVar.x();
        }
        hv.g((hv) hsVar.f15117b);
        if (!hsVar.f15117b.G()) {
            hsVar.x();
        }
        hv.i((hv) hsVar.f15117b);
        if (!hsVar.f15117b.G()) {
            hsVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar = hsVar.f15117b;
        hv hvVar4 = (hv) biVar;
        hvVar4.f17146b |= 4096;
        hvVar4.f17158n = true;
        com.google.android.libraries.navigation.internal.acv.v vVar = f38570a;
        if (!biVar.G()) {
            hsVar.x();
        }
        hv hvVar5 = (hv) hsVar.f15117b;
        vVar.getClass();
        hvVar5.f17159o = vVar;
        hvVar5.f17146b |= 1048576;
        if (!hsVar.f15117b.G()) {
            hsVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar2 = hsVar.f15117b;
        hv hvVar6 = (hv) biVar2;
        int i11 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        hvVar6.f17157m = i11;
        hvVar6.f17146b |= 2048;
        if (!biVar2.G()) {
            hsVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar3 = hsVar.f15117b;
        hv hvVar7 = (hv) biVar3;
        hvVar7.f17147c |= 131072;
        hvVar7.f17165u = z6;
        if (!biVar3.G()) {
            hsVar.x();
        }
        hv hvVar8 = (hv) hsVar.f15117b;
        hvVar8.f17147c |= 262144;
        hvVar8.f17166v = z7;
        boolean avoidFerries = routingOptions.getAvoidFerries();
        if (!hsVar.f15117b.G()) {
            hsVar.x();
        }
        hv hvVar9 = (hv) hsVar.f15117b;
        hvVar9.f17146b |= 4096;
        hvVar9.f17158n = avoidFerries;
        if (i7 == hu.f17142d) {
            int iIntValue = routingOptions.getTargetDistancesMeters().get(0).intValue();
            if (!hsVar.f15117b.G()) {
                hsVar.x();
            }
            hv hvVar10 = (hv) hsVar.f15117b;
            hvVar10.f17146b |= 1024;
            hvVar10.f17156l = iIntValue;
        }
        if (alVar == com.google.android.libraries.navigation.internal.acv.al.DRIVE || alVar == com.google.android.libraries.navigation.internal.acv.al.TAXI || alVar == com.google.android.libraries.navigation.internal.acv.al.TAXICAB) {
            com.google.android.libraries.navigation.internal.aco.by byVar4 = ((hv) hsVar.f15117b).f17152h;
            if (byVar4 == null) {
                byVar4 = byVar;
            }
            com.google.android.libraries.navigation.internal.aco.bt btVar2 = (com.google.android.libraries.navigation.internal.aco.bt) byVar.r(byVar4);
            boolean avoidHighways = routingOptions.getAvoidHighways();
            if (!btVar2.f15117b.G()) {
                btVar2.x();
            }
            com.google.android.libraries.navigation.internal.aco.by byVar5 = (com.google.android.libraries.navigation.internal.aco.by) btVar2.f15117b;
            byVar5.f13524b |= 1;
            byVar5.f13525c = avoidHighways;
            boolean avoidTolls = routingOptions.getAvoidTolls();
            if (!btVar2.f15117b.G()) {
                btVar2.x();
            }
            com.google.android.libraries.navigation.internal.aco.by byVar6 = (com.google.android.libraries.navigation.internal.aco.by) btVar2.f15117b;
            byVar6.f13524b |= 2;
            byVar6.f13526d = avoidTolls;
            if (!hsVar.f15117b.G()) {
                hsVar.x();
            }
            hv hvVar11 = (hv) hsVar.f15117b;
            com.google.android.libraries.navigation.internal.aco.by byVar7 = (com.google.android.libraries.navigation.internal.aco.by) btVar2.v();
            byVar7.getClass();
            hvVar11.f17152h = byVar7;
            hvVar11.f17146b |= 4;
        } else if (alVar == com.google.android.libraries.navigation.internal.acv.al.TWO_WHEELER) {
            jy jyVar = ((hv) hsVar.f15117b).f17150f;
            if (jyVar == null) {
                jyVar = jy.f14297a;
            }
            js jsVar = (js) jy.f14297a.r(jyVar);
            if (!jsVar.f15117b.G()) {
                jsVar.x();
            }
            jy jyVar2 = (jy) jsVar.f15117b;
            jyVar2.f14299b |= 256;
            jyVar2.f14303f = true;
            if (!hsVar.f15117b.G()) {
                hsVar.x();
            }
            hv hvVar12 = (hv) hsVar.f15117b;
            jy jyVar3 = (jy) jsVar.v();
            jyVar3.getClass();
            hvVar12.f17150f = jyVar3;
            hvVar12.f17146b |= 1;
        }
        if (!com.google.android.libraries.navigation.internal.bm.c.c(((com.google.android.libraries.navigation.internal.bm.a) bVar).a())) {
            com.google.android.libraries.navigation.internal.aco.by byVar8 = ((hv) hsVar.f15117b).f17152h;
            if (byVar8 == null) {
                byVar8 = byVar;
            }
            com.google.android.libraries.navigation.internal.aco.bt btVar3 = (com.google.android.libraries.navigation.internal.aco.bt) byVar.r(byVar8);
            com.google.android.libraries.navigation.internal.aco.bu buVar = (com.google.android.libraries.navigation.internal.aco.bu) com.google.android.libraries.navigation.internal.aco.bx.f13518a.q();
            com.google.android.libraries.navigation.internal.aco.bw bwVarA = bVar.a();
            if (!buVar.f15117b.G()) {
                buVar.x();
            }
            com.google.android.libraries.navigation.internal.aco.bx bxVar = (com.google.android.libraries.navigation.internal.aco.bx) buVar.f15117b;
            bxVar.f13521c = bwVarA.f13517t;
            bxVar.f13520b |= 1;
            btVar3.c((com.google.android.libraries.navigation.internal.aco.bx) buVar.v());
            if (!hsVar.f15117b.G()) {
                hsVar.x();
            }
            hv hvVar13 = (hv) hsVar.f15117b;
            com.google.android.libraries.navigation.internal.aco.by byVar9 = (com.google.android.libraries.navigation.internal.aco.by) btVar3.v();
            byVar9.getClass();
            hvVar13.f17152h = byVar9;
            hvVar13.f17146b |= 4;
        }
        if (routingOptions.getAlternateRoutesStrategy().equals(AlternateRoutesStrategy.SHOW_NONE)) {
            if (!hsVar.f15117b.G()) {
                hsVar.x();
            }
            hv hvVar14 = (hv) hsVar.f15117b;
            hvVar14.f17146b |= 256;
            hvVar14.f17155k = 1;
        } else if (routingOptions.getAlternateRoutesStrategy().equals(AlternateRoutesStrategy.SHOW_ONE)) {
            if (!hsVar.f15117b.G()) {
                hsVar.x();
            }
            hv hvVar15 = (hv) hsVar.f15117b;
            hvVar15.f17146b |= 256;
            hvVar15.f17155k = 2;
        }
        return (hv) hsVar.v();
    }

    public static jy c(com.google.android.libraries.navigation.internal.acv.al alVar, int i7) {
        js jsVar = (js) jy.f14297a.q();
        if (!jsVar.f15117b.G()) {
            jsVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar = jsVar.f15117b;
        jy jyVar = (jy) biVar;
        jyVar.f14300c = alVar.f14776k;
        jyVar.f14299b |= 1;
        if (!biVar.G()) {
            jsVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar2 = jsVar.f15117b;
        jy jyVar2 = (jy) biVar2;
        if (i7 == 0) {
            throw null;
        }
        jyVar2.f14301d = i7;
        jyVar2.f14299b |= 2;
        if (!biVar2.G()) {
            jsVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar3 = jsVar.f15117b;
        jy jyVar3 = (jy) biVar3;
        jyVar3.f14299b |= 32;
        jyVar3.f14302e = false;
        if (!biVar3.G()) {
            jsVar.x();
        }
        jy.c((jy) jsVar.f15117b);
        boolean zEquals = com.google.android.libraries.navigation.internal.acv.al.TWO_WHEELER.equals(alVar);
        if (!jsVar.f15117b.G()) {
            jsVar.x();
        }
        jy jyVar4 = (jy) jsVar.f15117b;
        jyVar4.f14299b |= 256;
        jyVar4.f14303f = zEquals;
        return (jy) jsVar.v();
    }
}

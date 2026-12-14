package com.google.android.libraries.navigation.internal.sc;

import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.acn.bc;
import com.google.android.libraries.navigation.internal.aco.jy;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.aef.gy;
import com.google.android.libraries.navigation.internal.aef.hv;
import com.google.android.libraries.navigation.internal.aef.id;
import com.google.android.libraries.navigation.internal.aef.im;
import com.google.android.libraries.navigation.internal.aef.in;
import com.google.android.libraries.navigation.internal.bs.cc;
import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.ro.eu;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final in f35191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.bx.c f35192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.bl.q f35193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hi.d f35194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f35195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hv.d f35196f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f35197g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.vt.a f35198h;

    static {
        im imVar = (im) in.f17230a.q();
        int i7 = bc.f13231c;
        if (!imVar.f15117b.G()) {
            imVar.x();
        }
        in inVar = (in) imVar.f15117b;
        if (i7 == 0) {
            throw null;
        }
        inVar.f17233c = i7;
        inVar.f17232b |= 1;
        f35191a = (in) imVar.v();
    }

    public ak(com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.bx.c cVar, com.google.android.libraries.navigation.internal.bl.q qVar, com.google.android.libraries.navigation.internal.hv.d dVar2, com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.vt.a aVar2) {
        this.f35194d = dVar;
        this.f35192b = cVar;
        this.f35193c = qVar;
        this.f35196f = dVar2;
        this.f35197g = aVar;
        this.f35198h = aVar2;
        this.f35195e = dVar.x(com.google.android.libraries.navigation.internal.hi.y.cg, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static er c(@Nullable er erVar) {
        em emVar = new em();
        if (erVar != null) {
            int size = erVar.size();
            for (int i7 = 0; i7 < size; i7++) {
                com.google.android.libraries.navigation.internal.uw.a aVar = (com.google.android.libraries.navigation.internal.uw.a) erVar.get(i7);
                emVar.h(cc.d(aVar.b(), aVar.a()));
            }
        }
        return emVar.g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final com.google.android.libraries.navigation.internal.bv.b a(@Nullable com.google.android.libraries.navigation.internal.di.o oVar, hv hvVar, boolean z6, er erVar, boolean z7, er erVar2, @Nullable com.google.android.libraries.navigation.internal.acr.s sVar, @Nullable Integer num, boolean z8) {
        com.google.android.libraries.navigation.internal.bv.a aVar = new com.google.android.libraries.navigation.internal.bv.a();
        aVar.f21308e = oVar == null ? null : oVar.r();
        aVar.f21310g = z6;
        aVar.f21309f = com.google.android.libraries.navigation.internal.hw.c.e(this.f35198h);
        com.google.android.libraries.navigation.internal.bx.c cVar = this.f35192b;
        jy jyVar = hvVar.f17150f;
        if (jyVar == null) {
            jyVar = jy.f14297a;
        }
        com.google.android.libraries.navigation.internal.acv.al alVarB = com.google.android.libraries.navigation.internal.acv.al.b(jyVar.f14300c);
        if (alVarB == null) {
            alVarB = com.google.android.libraries.navigation.internal.acv.al.MIXED;
        }
        aVar.f21304a = cVar.a(hvVar, alVarB).a();
        aVar.f21312i = null;
        com.google.android.libraries.navigation.internal.acv.c cVar2 = (com.google.android.libraries.navigation.internal.acv.c) com.google.android.libraries.navigation.internal.acv.h.f14831a.q();
        int i7 = com.google.android.libraries.navigation.internal.acv.e.f14795e;
        if (!cVar2.f15117b.G()) {
            cVar2.x();
        }
        bi biVar = cVar2.f15117b;
        com.google.android.libraries.navigation.internal.acv.h hVar = (com.google.android.libraries.navigation.internal.acv.h) biVar;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        hVar.f14834c = i8;
        hVar.f14833b |= 1;
        int i9 = com.google.android.libraries.navigation.internal.acv.g.f14809e;
        if (!biVar.G()) {
            cVar2.x();
        }
        com.google.android.libraries.navigation.internal.acv.h hVar2 = (com.google.android.libraries.navigation.internal.acv.h) cVar2.f15117b;
        int i10 = i9 - 1;
        if (i9 == 0) {
            throw null;
        }
        hVar2.f14835d = i10;
        hVar2.f14833b |= 2;
        aVar.f21306c = (com.google.android.libraries.navigation.internal.acv.h) cVar2.v();
        aVar.f21311h = this.f35195e;
        if (z8) {
            aVar.f21307d = com.google.android.libraries.navigation.internal.sw.a.a(oVar);
        }
        aVar.b(cg.M(null, oVar == null ? null : oVar.p()));
        for (int i11 = (!z7 || erVar.size() <= 0) ? 0 : 1; i11 < erVar.size(); i11++) {
            aVar.b((cg) erVar.get(i11));
        }
        if (num != null) {
            if (num.intValue() >= -1) {
                erVar2.size();
            }
        } else if (!erVar2.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            int size = erVar2.size();
            for (int i12 = 0; i12 < size; i12++) {
                cc ccVar = (cc) erVar2.get(i12);
                arrayList.add(cc.d(ccVar.c(), ccVar.a()));
            }
            aVar.f21305b.clear();
            aVar.f21305b.addAll(arrayList);
        }
        return aVar.a();
    }

    public final com.google.android.libraries.navigation.internal.bv.b b(ab abVar) {
        com.google.android.libraries.navigation.internal.di.o oVarB = abVar.b();
        hv hvVarJ = abVar.j();
        Objects.requireNonNull(hvVarJ);
        boolean zR = abVar.r();
        er erVarD = abVar.d();
        Objects.requireNonNull(erVarD);
        er erVarC = c(abVar.c());
        abVar.e();
        return a(oVarB, hvVarJ, zR, erVarD, false, erVarC, null, null, false);
    }

    public final id d(com.google.android.libraries.navigation.internal.bv.b bVar) {
        fu fuVar = com.google.android.libraries.navigation.internal.bu.g.f21250a;
        er erVarS = er.s(gy.SVG_LIGHT, gy.SVG_DARK, gy.SVG_INCIDENT_LIGHT);
        this.f35196f.b();
        er erVar = lr.f40142a;
        return this.f35193c.a(bVar, null, erVarS, null, ((eu) this.f35197g.a()).e(), true);
    }
}

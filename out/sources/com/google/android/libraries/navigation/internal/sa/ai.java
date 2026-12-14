package com.google.android.libraries.navigation.internal.sa;

import com.google.android.libraries.navigation.internal.aco.dv;
import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.aco.fn;
import com.google.android.libraries.navigation.internal.aco.iv;
import com.google.android.libraries.navigation.internal.aco.iw;
import com.google.android.libraries.navigation.internal.aco.ix;
import com.google.android.libraries.navigation.internal.aco.iy;
import com.google.android.libraries.navigation.internal.aco.iz;
import com.google.android.libraries.navigation.internal.aco.jc;
import com.google.android.libraries.navigation.internal.aco.jd;
import com.google.android.libraries.navigation.internal.aco.je;
import com.google.android.libraries.navigation.internal.aco.kl;
import com.google.android.libraries.navigation.internal.aco.ko;
import com.google.android.libraries.navigation.internal.aco.kp;
import com.google.android.libraries.navigation.internal.aco.kr;
import com.google.android.libraries.navigation.internal.aco.ks;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class ai extends com.google.android.libraries.navigation.internal.ir.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f34949e;

    public ai(int i7, Class cls, ag agVar, com.google.android.libraries.navigation.internal.io.ap apVar) {
        super(cls, agVar, apVar);
        this.f34949e = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        com.google.android.libraries.navigation.internal.re.e eVar;
        com.google.android.libraries.navigation.internal.adh.x xVar;
        int i7;
        int i8 = 2;
        com.google.android.libraries.navigation.internal.bs.bd bdVar = null;
        switch (this.f34949e) {
            case 0:
                ((ag) this.f26733b).G(null, false, false);
                return;
            case 1:
                ag agVar = (ag) this.f26733b;
                com.google.android.libraries.navigation.internal.acv.i iVar = (com.google.android.libraries.navigation.internal.acv.i) com.google.android.libraries.navigation.internal.acv.n.f14844a.q();
                iVar.c(((com.google.android.libraries.navigation.internal.rx.d) aVar).c());
                agVar.m((com.google.android.libraries.navigation.internal.acv.n) iVar.v());
                return;
            case 2:
                ag agVar2 = (ag) this.f26733b;
                com.google.android.libraries.navigation.internal.acv.i iVar2 = (com.google.android.libraries.navigation.internal.acv.i) com.google.android.libraries.navigation.internal.acv.n.f14844a.q();
                com.google.android.libraries.navigation.internal.acv.l lVar = (com.google.android.libraries.navigation.internal.acv.l) com.google.android.libraries.navigation.internal.acv.m.f14840a.q();
                if (!lVar.f15117b.G()) {
                    lVar.x();
                }
                com.google.android.libraries.navigation.internal.acv.m mVar = (com.google.android.libraries.navigation.internal.acv.m) lVar.f15117b;
                mVar.f14842b |= 1;
                mVar.f14843c = true;
                com.google.android.libraries.navigation.internal.acv.m mVar2 = (com.google.android.libraries.navigation.internal.acv.m) lVar.v();
                if (!iVar2.f15117b.G()) {
                    iVar2.x();
                }
                com.google.android.libraries.navigation.internal.acv.n nVar = (com.google.android.libraries.navigation.internal.acv.n) iVar2.f15117b;
                mVar2.getClass();
                nVar.f14848d = mVar2;
                nVar.f14846b |= 1;
                agVar2.m((com.google.android.libraries.navigation.internal.acv.n) iVar2.v());
                return;
            case 3:
                ((ag) this.f26733b).F();
                return;
            case 4:
                ag agVar3 = (ag) this.f26733b;
                com.google.android.libraries.navigation.internal.re.e eVar2 = agVar3.F.f34891c;
                if (eVar2 != null) {
                    iv ivVar = (iv) je.f14241a.q();
                    iw iwVar = (iw) ix.f14207a.q();
                    jd jdVar = jd.f14236a;
                    jc jcVar = (jc) jdVar.q();
                    if (!jcVar.f15117b.G()) {
                        jcVar.x();
                    }
                    com.google.android.libraries.navigation.internal.adh.bi biVar = jcVar.f15117b;
                    jd jdVar2 = (jd) biVar;
                    jdVar2.f14238b |= 1;
                    jdVar2.f14239c = 100;
                    if (!biVar.G()) {
                        jcVar.x();
                    }
                    jd.c((jd) jcVar.f15117b);
                    if (!iwVar.f15117b.G()) {
                        iwVar.x();
                    }
                    ix ixVar = (ix) iwVar.f15117b;
                    jd jdVar3 = (jd) jcVar.v();
                    jdVar3.getClass();
                    ixVar.f14210c = jdVar3;
                    ixVar.f14209b |= 1;
                    jc jcVar2 = (jc) jdVar.q();
                    if (!jcVar2.f15117b.G()) {
                        jcVar2.x();
                    }
                    com.google.android.libraries.navigation.internal.adh.bi biVar2 = jcVar2.f15117b;
                    jd jdVar4 = (jd) biVar2;
                    jdVar4.f14238b |= 1;
                    jdVar4.f14239c = 0;
                    if (!biVar2.G()) {
                        jcVar2.x();
                    }
                    jd.c((jd) jcVar2.f15117b);
                    if (!iwVar.f15117b.G()) {
                        iwVar.x();
                    }
                    ix ixVar2 = (ix) iwVar.f15117b;
                    jd jdVar5 = (jd) jcVar2.v();
                    jdVar5.getClass();
                    ixVar2.f14211d = jdVar5;
                    ixVar2.f14209b = 2 | ixVar2.f14209b;
                    if (!ivVar.f15117b.G()) {
                        ivVar.x();
                    }
                    je jeVar = (je) ivVar.f15117b;
                    ix ixVar3 = (ix) iwVar.v();
                    ixVar3.getClass();
                    jeVar.f14251j = ixVar3;
                    jeVar.f14243b |= 64;
                    dv dvVar = (dv) ej.f13728a.q();
                    fn fnVar = fn.ON_ROUTE_PROBLEM;
                    if (!dvVar.f15117b.G()) {
                        dvVar.x();
                    }
                    ej ejVar = (ej) dvVar.f15117b;
                    ejVar.f13735g = fnVar.L;
                    ejVar.f13730b |= 8;
                    dvVar.c(com.google.android.libraries.navigation.internal.bu.s.a("Test prompt title"));
                    dvVar.d(com.google.android.libraries.navigation.internal.bu.s.a("Test subtitle"));
                    if (!ivVar.f15117b.G()) {
                        ivVar.x();
                    }
                    je jeVar2 = (je) ivVar.f15117b;
                    ej ejVar2 = (ej) dvVar.v();
                    ejVar2.getClass();
                    jeVar2.f14250i = ejVar2;
                    jeVar2.f14243b |= 32;
                    com.google.android.libraries.navigation.internal.adh.x xVarV = com.google.android.libraries.navigation.internal.adh.x.v("\b\u0001");
                    if (!ivVar.f15117b.G()) {
                        ivVar.x();
                    }
                    je jeVar3 = (je) ivVar.f15117b;
                    jeVar3.f14243b |= 8;
                    jeVar3.f14248g = xVarV;
                    com.google.android.libraries.navigation.internal.aco.k kVar = (com.google.android.libraries.navigation.internal.aco.k) com.google.android.libraries.navigation.internal.aco.n.f14512a.q();
                    if (!kVar.f15117b.G()) {
                        kVar.x();
                    }
                    com.google.android.libraries.navigation.internal.aco.n.c((com.google.android.libraries.navigation.internal.aco.n) kVar.f15117b);
                    ivVar.c(kVar);
                    iy iyVar = (iy) iz.f14214a.q();
                    if (!iyVar.f15117b.G()) {
                        iyVar.x();
                    }
                    iz izVar = (iz) iyVar.f15117b;
                    izVar.f14216b = 1 | izVar.f14216b;
                    izVar.f14217c = 86400;
                    if (!ivVar.f15117b.G()) {
                        ivVar.x();
                    }
                    je jeVar4 = (je) ivVar.f15117b;
                    iz izVar2 = (iz) iyVar.v();
                    izVar2.getClass();
                    jeVar4.f14252k = izVar2;
                    jeVar4.f14243b |= 128;
                    agVar3.o((je) ivVar.v(), eVar2.f34025d.f20979g);
                    return;
                }
                return;
            case 5:
                throw null;
            case 6:
                ad adVar = ((ag) this.f26733b).F;
                if (adVar.f34891c == null || adVar.f34890b.size() < 2) {
                    return;
                }
                com.google.android.libraries.navigation.internal.re.e eVar3 = null;
                for (com.google.android.libraries.navigation.internal.re.e eVar4 : adVar.f34890b) {
                    if (eVar4 == adVar.f34891c && (eVar3 == null || eVar4.d() < eVar3.d())) {
                        eVar3 = eVar4;
                    }
                }
                if (eVar3 != null) {
                    ag agVar4 = adVar.f34892d;
                    com.google.android.libraries.navigation.internal.re.e eVar5 = adVar.f34891c;
                    com.google.android.libraries.navigation.internal.ya.ar.q(eVar5);
                    kp kpVar = (kp) ks.f14393a.q();
                    int i9 = kr.f14391c;
                    if (!kpVar.f15117b.G()) {
                        kpVar.x();
                    }
                    ks ksVar = (ks) kpVar.f15117b;
                    if (i9 == 0) {
                        throw null;
                    }
                    ksVar.f14396c = i9;
                    ksVar.f14395b = 1 | ksVar.f14395b;
                    kl klVar = (kl) ko.f14379a.q();
                    iv ivVar2 = (iv) je.f14241a.q();
                    com.google.android.libraries.navigation.internal.aco.k kVar2 = (com.google.android.libraries.navigation.internal.aco.k) com.google.android.libraries.navigation.internal.aco.n.f14512a.q();
                    int i10 = com.google.android.libraries.navigation.internal.aco.m.f14510d;
                    if (!kVar2.f15117b.G()) {
                        kVar2.x();
                    }
                    com.google.android.libraries.navigation.internal.aco.n nVar2 = (com.google.android.libraries.navigation.internal.aco.n) kVar2.f15117b;
                    int i11 = i10 - 1;
                    if (i10 == 0) {
                        throw null;
                    }
                    nVar2.f14516d = i11;
                    nVar2.f14514b |= 2;
                    ivVar2.c(kVar2);
                    if (!klVar.f15117b.G()) {
                        klVar.x();
                    }
                    ko koVar = (ko) klVar.f15117b;
                    je jeVar5 = (je) ivVar2.v();
                    jeVar5.getClass();
                    koVar.f14384e = jeVar5;
                    koVar.f14381b |= 4;
                    ko koVar2 = (ko) klVar.v();
                    if (!kpVar.f15117b.G()) {
                        kpVar.x();
                    }
                    ks ksVar2 = (ks) kpVar.f15117b;
                    koVar2.getClass();
                    ksVar2.f14397d = koVar2;
                    ksVar2.f14395b = 2 | ksVar2.f14395b;
                    agVar4.s(eVar5, eVar3.f34025d, (ks) kpVar.v());
                    return;
                }
                return;
            case 7:
                ag agVar5 = (ag) this.f26733b;
                long jC = agVar5.f34900d.c();
                long millis = TimeUnit.SECONDS.toMillis(ag.d(agVar5.f34911o, agVar5.f34903g.x()));
                long j7 = agVar5.f34921y;
                if ((agVar5.f34919w + j7) - jC > millis) {
                    agVar5.f34919w = (jC + millis) - j7;
                    return;
                }
                return;
            case 8:
                ag agVar6 = (ag) this.f26733b;
                if (agVar6.f34922z == null || (eVar = agVar6.F.f34891c) == null) {
                    return;
                }
                agVar6.l(eVar, null, false);
                return;
            case 9:
                ag agVar7 = (ag) this.f26733b;
                com.google.android.libraries.navigation.internal.re.e eVar6 = agVar7.F.f34891c;
                if (agVar7.f34922z == null || eVar6 == null) {
                    return;
                }
                agVar7.l(eVar6, null, true);
                return;
            case 10:
                com.google.android.libraries.navigation.internal.re.e eVar7 = ((ag) this.f26733b).F.f34891c;
                eVar7.getClass();
                com.google.android.libraries.navigation.internal.acv.al alVar = eVar7.f34025d.f20980h;
                throw null;
            case 11:
                ag agVar8 = (ag) this.f26733b;
                com.google.android.libraries.navigation.internal.rw.c cVar = (com.google.android.libraries.navigation.internal.rw.c) aVar;
                ae aeVar = agVar8.A;
                if (aeVar == null) {
                    i7 = 3;
                } else {
                    agVar8.A = null;
                    boolean z6 = cVar.f34817a;
                    com.google.android.libraries.navigation.internal.bs.bd bdVar2 = aeVar.f34893a;
                    ko koVar3 = aeVar.f34894b;
                    if (z6) {
                        if (agVar8.x() && cVar.f34818b) {
                            agVar8.r(com.google.android.libraries.navigation.internal.rs.b.DING_DEE, "");
                        }
                        xVar = koVar3.f14385f;
                        agVar8.A(bdVar2.W, cVar.f34819c);
                        i8 = 1;
                    } else {
                        xVar = koVar3.f14386g;
                    }
                    com.google.android.libraries.navigation.internal.re.e eVar8 = agVar8.F.f34891c;
                    if (eVar8 != null) {
                        eVar8.f34025d.S = xVar;
                    }
                    i7 = i8;
                    bdVar = bdVar2;
                }
                agVar8.f34901e.a(new com.google.android.libraries.navigation.internal.sb.b(i7, cVar.f34818b, bdVar));
                return;
            default:
                ag agVar9 = (ag) this.f26733b;
                agVar9.f34902f.c();
                com.google.android.libraries.navigation.internal.re.e eVar9 = agVar9.F.f34891c;
                if (eVar9 == null) {
                    return;
                }
                agVar9.f34902f.d(agVar9.f34901e, eVar9.f34025d, eVar9.a());
                return;
        }
    }
}

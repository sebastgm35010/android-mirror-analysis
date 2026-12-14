package com.google.android.libraries.navigation.internal.sm;

import com.google.android.libraries.navigation.internal.aco.ig;
import com.google.android.libraries.navigation.internal.acv.ad;
import com.google.android.libraries.navigation.internal.adh.am;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bq;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yu.bc;
import com.google.android.libraries.navigation.internal.yv.br;
import com.google.android.libraries.navigation.internal.yv.bu;
import com.google.android.libraries.navigation.internal.yv.bv;
import com.google.android.libraries.navigation.internal.yv.bw;
import com.google.android.libraries.navigation.internal.yv.bx;
import com.google.android.libraries.navigation.internal.yv.by;
import com.google.android.libraries.navigation.internal.yv.ca;
import com.google.android.libraries.navigation.internal.yv.cb;
import com.google.android.libraries.navigation.internal.yv.co;
import com.google.android.libraries.navigation.internal.yv.cp;
import com.google.android.libraries.navigation.internal.yv.cr;
import com.google.android.libraries.navigation.internal.yv.cv;
import com.google.android.libraries.navigation.internal.yv.cx;
import com.google.android.libraries.navigation.internal.yv.ew;
import com.google.android.libraries.navigation.internal.yv.ex;
import com.google.android.libraries.navigation.internal.yv.fk;
import com.google.android.libraries.navigation.internal.yv.fl;
import com.google.android.libraries.navigation.internal.yv.fo;
import com.google.android.libraries.navigation.internal.yv.fp;
import j$.time.Duration;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends com.google.android.libraries.navigation.internal.ir.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f35808e;

    public q(int i7, Class cls, p pVar, ap apVar) {
        super(cls, pVar, apVar);
        this.f35808e = i7;
    }

    /* JADX WARN: Code duplicated, block: B:284:0x07d3  */
    /* JADX WARN: Code duplicated, block: B:286:0x07e9  */
    /* JADX WARN: Code duplicated, block: B:317:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        ex exVar;
        cv cvVar;
        int i7;
        cv cvVarA;
        boolean z6 = false;
        switch (this.f35808e) {
            case 0:
                p pVar = (p) this.f26733b;
                com.google.android.libraries.navigation.internal.sk.d dVar = (com.google.android.libraries.navigation.internal.sk.d) aVar;
                if (pVar.i("onLoggerEvent")) {
                    cx cxVar = dVar.f35663a;
                    z zVar = pVar.f35787d;
                    bb bbVar = (bb) cxVar.H(5);
                    bbVar.z(cxVar);
                    zVar.c((cv) bbVar);
                    return;
                }
                return;
            case 1:
                p pVar2 = (p) this.f26733b;
                com.google.android.libraries.navigation.internal.rw.a aVar2 = (com.google.android.libraries.navigation.internal.rw.a) aVar;
                if (!pVar2.i("onActivityRecognitionEvent") || (i = (exVar = pVar2.f35786c.f35689a).F) <= 0) {
                    return;
                }
                long millis = TimeUnit.SECONDS.toMillis(exVar.E);
                if (millis > 0) {
                    long j7 = aVar2.f34816a.f28345c;
                    if (j7 >= pVar2.f35801r + ((millis * 9) / 10)) {
                        pVar2.f35801r = j7;
                        com.google.android.libraries.navigation.internal.yv.o oVar = (com.google.android.libraries.navigation.internal.yv.o) com.google.android.libraries.navigation.internal.yv.r.f41954a.q();
                        int i8 = aVar2.f34816a.f28346d;
                        if (!oVar.f15117b.G()) {
                            oVar.x();
                        }
                        com.google.android.libraries.navigation.internal.yv.r rVar = (com.google.android.libraries.navigation.internal.yv.r) oVar.f15117b;
                        rVar.f41956b |= 1;
                        rVar.f41959e = i8;
                        for (com.google.android.libraries.navigation.internal.lm.d dVar2 : aVar2.f34816a.f28343a) {
                            com.google.android.libraries.navigation.internal.yv.q qVar = (com.google.android.libraries.navigation.internal.yv.q) p.f35782a.getOrDefault(Integer.valueOf(dVar2.a()), com.google.android.libraries.navigation.internal.yv.q.UNKNOWN);
                            if (!oVar.f15117b.G()) {
                                oVar.x();
                            }
                            com.google.android.libraries.navigation.internal.yv.r rVar2 = (com.google.android.libraries.navigation.internal.yv.r) oVar.f15117b;
                            qVar.getClass();
                            bq bqVar = rVar2.f41957c;
                            if (!bqVar.c()) {
                                rVar2.f41957c = bi.w(bqVar);
                            }
                            rVar2.f41957c.h(qVar.f41953w);
                            int i9 = dVar2.f28349b;
                            if (!oVar.f15117b.G()) {
                                oVar.x();
                            }
                            com.google.android.libraries.navigation.internal.yv.r rVar3 = (com.google.android.libraries.navigation.internal.yv.r) oVar.f15117b;
                            bq bqVar2 = rVar3.f41958d;
                            if (!bqVar2.c()) {
                                rVar3.f41958d = bi.w(bqVar2);
                            }
                            rVar3.f41958d.h(i9);
                            int i10 = i10 - 1;
                            if (i10 <= 0) {
                                if (((com.google.android.libraries.navigation.internal.yv.r) oVar.f15117b).f41957c.size() != 0) {
                                    cvVar = (cv) cx.f41661a.q();
                                    com.google.android.libraries.navigation.internal.yv.r rVar4 = (com.google.android.libraries.navigation.internal.yv.r) oVar.v();
                                    if (!cvVar.f15117b.G()) {
                                        cvVar.x();
                                    }
                                    cx cxVar2 = (cx) cvVar.f15117b;
                                    rVar4.getClass();
                                    cxVar2.f41665d = rVar4;
                                    cxVar2.f41664c = 27;
                                    ((com.google.android.libraries.navigation.internal.yv.r) oVar.f15117b).f41957c.size();
                                    pVar2.f35787d.c(cvVar);
                                    return;
                                }
                                return;
                            }
                        }
                        if (((com.google.android.libraries.navigation.internal.yv.r) oVar.f15117b).f41957c.size() != 0) {
                            cvVar = (cv) cx.f41661a.q();
                            com.google.android.libraries.navigation.internal.yv.r rVar5 = (com.google.android.libraries.navigation.internal.yv.r) oVar.v();
                            if (!cvVar.f15117b.G()) {
                                cvVar.x();
                            }
                            cx cxVar3 = (cx) cvVar.f15117b;
                            rVar5.getClass();
                            cxVar3.f41665d = rVar5;
                            cxVar3.f41664c = 27;
                            ((com.google.android.libraries.navigation.internal.yv.r) oVar.f15117b).f41957c.size();
                            pVar2.f35787d.c(cvVar);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ap.NAVIGATION_INTERNAL.f();
                return;
            case 3:
                p pVar3 = (p) this.f26733b;
                ap.NAVIGATION_INTERNAL.f();
                com.google.android.libraries.navigation.internal.di.o oVarD = ((com.google.android.libraries.navigation.internal.di.p) aVar).d();
                if (oVarD != null) {
                    int iA = ew.a(pVar3.f35786c.f35689a.f41841z);
                    if (iA == 0) {
                        iA = ew.f41811a;
                    }
                    if (iA != ew.f41812b) {
                        pVar3.f35788e.b(oVarD);
                        pVar3.d("onLocationChanged", oVarD, false);
                        return;
                    }
                    return;
                }
                return;
            case 4:
                p pVar4 = (p) this.f26733b;
                ap.NAVIGATION_INTERNAL.f();
                cv cvVar2 = (cv) cx.f41661a.q();
                cr crVarC = ((com.google.android.libraries.navigation.internal.rw.h) aVar).c();
                if (!cvVar2.f15117b.G()) {
                    cvVar2.x();
                }
                cx cxVar4 = (cx) cvVar2.f15117b;
                crVarC.getClass();
                cxVar4.f41665d = crVarC;
                cxVar4.f41664c = 41;
                pVar4.f35787d.c(cvVar2);
                return;
            case 5:
                p pVar5 = (p) this.f26733b;
                com.google.android.libraries.navigation.internal.sb.c cVar = (com.google.android.libraries.navigation.internal.sb.c) aVar;
                ap.NAVIGATION_INTERNAL.f();
                boolean zF = pVar5.f35788e.f(cVar.f35119b);
                if (pVar5.i("onBetterRoutePromptNavigation")) {
                    com.google.android.libraries.navigation.internal.yv.k kVar = (com.google.android.libraries.navigation.internal.yv.k) com.google.android.libraries.navigation.internal.yv.l.f41922a.q();
                    com.google.android.libraries.navigation.internal.rg.b bVarC = cVar.f35119b.c();
                    bd bdVar = cVar.f35118a;
                    fo foVar = (fo) fp.f41892a.q();
                    int i11 = bVarC.f34061i;
                    int i12 = bdVar.i();
                    if (i11 != -1) {
                        int i13 = i12 - i11;
                        if (!foVar.f15117b.G()) {
                            foVar.x();
                        }
                        fp fpVar = (fp) foVar.f15117b;
                        fpVar.f41894b |= 4;
                        fpVar.f41897e = i13;
                    }
                    Duration duration = ((com.google.android.libraries.navigation.internal.bs.j) bVarC.f34062j).f21115a;
                    Duration durationOfSeconds = Duration.ofSeconds(bdVar.L);
                    if (!duration.equals(com.google.android.libraries.navigation.internal.rg.b.f34053a) && durationOfSeconds.getSeconds() > 0) {
                        am amVarB = p.b(durationOfSeconds.minus(duration));
                        if (!foVar.f15117b.G()) {
                            foVar.x();
                        }
                        fp fpVar2 = (fp) foVar.f15117b;
                        amVarB.getClass();
                        fpVar2.f41895c = amVarB;
                        fpVar2.f41894b |= 1;
                    }
                    Duration duration2 = ((com.google.android.libraries.navigation.internal.bs.j) bVarC.f34062j).f21116b;
                    if (duration2 != null) {
                        Duration durationOfSeconds2 = Duration.ofSeconds(bdVar.j());
                        if (durationOfSeconds2.getSeconds() > 0) {
                            am amVarB2 = p.b(durationOfSeconds2.minus(duration2));
                            if (!foVar.f15117b.G()) {
                                foVar.x();
                            }
                            fp fpVar3 = (fp) foVar.f15117b;
                            amVarB2.getClass();
                            fpVar3.f41896d = amVarB2;
                            fpVar3.f41894b |= 2;
                        }
                    }
                    ig.a aVarE = bVarC.e();
                    if (!foVar.f15117b.G()) {
                        foVar.x();
                    }
                    fp fpVar4 = (fp) foVar.f15117b;
                    fpVar4.f41898f = aVarE.f14168e;
                    fpVar4.f41894b |= 8;
                    ig.a aVarI = bdVar.I();
                    if (!foVar.f15117b.G()) {
                        foVar.x();
                    }
                    fp fpVar5 = (fp) foVar.f15117b;
                    fpVar5.f41899g = aVarI.f14168e;
                    fpVar5.f41894b |= 16;
                    fp fpVar6 = (fp) foVar.v();
                    if (!kVar.f15117b.G()) {
                        kVar.x();
                    }
                    com.google.android.libraries.navigation.internal.yv.l lVar = (com.google.android.libraries.navigation.internal.yv.l) kVar.f15117b;
                    fpVar6.getClass();
                    lVar.f41925c = fpVar6;
                    lVar.f41924b |= 1;
                    if (cVar.f35118a.D().g()) {
                        Object objC = cVar.f35118a.D().c();
                        if (!kVar.f15117b.G()) {
                            kVar.x();
                        }
                        com.google.android.libraries.navigation.internal.yv.l lVar2 = (com.google.android.libraries.navigation.internal.yv.l) kVar.f15117b;
                        lVar2.f41926d = ((ad) objC).f14751e;
                        lVar2.f41924b |= 2;
                    }
                    cv cvVar3 = (cv) cx.f41661a.q();
                    if (!cvVar3.f15117b.G()) {
                        cvVar3.x();
                    }
                    cx cxVar5 = (cx) cvVar3.f15117b;
                    com.google.android.libraries.navigation.internal.yv.l lVar3 = (com.google.android.libraries.navigation.internal.yv.l) kVar.v();
                    lVar3.getClass();
                    cxVar5.f41665d = lVar3;
                    cxVar5.f41664c = 11;
                    pVar5.f35787d.d(cvVar3, null, false, cVar.f35118a, null);
                }
                pVar5.f35787d.f(zF);
                return;
            case 6:
                p pVar6 = (p) this.f26733b;
                com.google.android.libraries.navigation.internal.sb.b bVar = (com.google.android.libraries.navigation.internal.sb.b) aVar;
                ap.NAVIGATION_INTERNAL.f();
                if (pVar6.i("onBetterRoutePromptActionHandled")) {
                    com.google.android.libraries.navigation.internal.yv.i iVar = (com.google.android.libraries.navigation.internal.yv.i) com.google.android.libraries.navigation.internal.yv.j.f41917a.q();
                    bd bdVar2 = bVar.f35116b;
                    if (bdVar2 != null && bdVar2.D().g()) {
                        Object objC2 = bdVar2.D().c();
                        if (!iVar.f15117b.G()) {
                            iVar.x();
                        }
                        com.google.android.libraries.navigation.internal.yv.j jVar = (com.google.android.libraries.navigation.internal.yv.j) iVar.f15117b;
                        jVar.f41921d = ((ad) objC2).f14751e;
                        jVar.f41919b |= 2;
                    }
                    int i14 = bVar.f35117c - 1;
                    if (i14 == 0) {
                        pVar6.f35799p = bdVar2 == null || !bdVar2.A;
                        if (bVar.f35115a) {
                            int i15 = com.google.android.libraries.navigation.internal.yv.h.f41912c;
                            if (!iVar.f15117b.G()) {
                                iVar.x();
                            }
                            com.google.android.libraries.navigation.internal.yv.j jVar2 = (com.google.android.libraries.navigation.internal.yv.j) iVar.f15117b;
                            int i16 = i15 - 1;
                            if (i15 == 0) {
                                throw null;
                            }
                            jVar2.f41920c = i16;
                            jVar2.f41919b |= 1;
                        } else {
                            int i17 = com.google.android.libraries.navigation.internal.yv.h.f41914e;
                            if (!iVar.f15117b.G()) {
                                iVar.x();
                            }
                            com.google.android.libraries.navigation.internal.yv.j jVar3 = (com.google.android.libraries.navigation.internal.yv.j) iVar.f15117b;
                            int i18 = i17 - 1;
                            if (i17 == 0) {
                                throw null;
                            }
                            jVar3.f41920c = i18;
                            jVar3.f41919b |= 1;
                        }
                    } else if (i14 == 2) {
                        int i19 = com.google.android.libraries.navigation.internal.yv.h.f41911b;
                        if (!iVar.f15117b.G()) {
                            iVar.x();
                        }
                        com.google.android.libraries.navigation.internal.yv.j jVar4 = (com.google.android.libraries.navigation.internal.yv.j) iVar.f15117b;
                        int i20 = i19 - 1;
                        if (i19 == 0) {
                            throw null;
                        }
                        jVar4.f41920c = i20;
                        jVar4.f41919b |= 1;
                    } else if (bVar.f35115a) {
                        int i21 = com.google.android.libraries.navigation.internal.yv.h.f41913d;
                        if (!iVar.f15117b.G()) {
                            iVar.x();
                        }
                        com.google.android.libraries.navigation.internal.yv.j jVar5 = (com.google.android.libraries.navigation.internal.yv.j) iVar.f15117b;
                        int i22 = i21 - 1;
                        if (i21 == 0) {
                            throw null;
                        }
                        jVar5.f41920c = i22;
                        jVar5.f41919b |= 1;
                    } else {
                        int i23 = com.google.android.libraries.navigation.internal.yv.h.f41915f;
                        if (!iVar.f15117b.G()) {
                            iVar.x();
                        }
                        com.google.android.libraries.navigation.internal.yv.j jVar6 = (com.google.android.libraries.navigation.internal.yv.j) iVar.f15117b;
                        int i24 = i23 - 1;
                        if (i23 == 0) {
                            throw null;
                        }
                        jVar6.f41920c = i24;
                        jVar6.f41919b |= 1;
                    }
                    cv cvVar4 = (cv) cx.f41661a.q();
                    if (!cvVar4.f15117b.G()) {
                        cvVar4.x();
                    }
                    cx cxVar6 = (cx) cvVar4.f15117b;
                    com.google.android.libraries.navigation.internal.yv.j jVar7 = (com.google.android.libraries.navigation.internal.yv.j) iVar.v();
                    jVar7.getClass();
                    cxVar6.f41665d = jVar7;
                    cxVar6.f41664c = 12;
                    pVar6.f35787d.d(cvVar4, null, false, bVar.f35116b, null);
                    return;
                }
                return;
            case 7:
                p pVar7 = (p) this.f26733b;
                com.google.android.libraries.navigation.internal.sk.b bVar2 = (com.google.android.libraries.navigation.internal.sk.b) aVar;
                ap.NAVIGATION_INTERNAL.f();
                if (bVar2.f35659b == null) {
                    pVar7.f35799p = !bVar2.f35658a.A;
                    if (pVar7.i("onAlternateRouteAccepted")) {
                        com.google.android.libraries.navigation.internal.yv.m mVar = (com.google.android.libraries.navigation.internal.yv.m) com.google.android.libraries.navigation.internal.yv.n.f41927a.q();
                        cv cvVar5 = (cv) cx.f41661a.q();
                        if (!cvVar5.f15117b.G()) {
                            cvVar5.x();
                        }
                        cx cxVar7 = (cx) cvVar5.f15117b;
                        com.google.android.libraries.navigation.internal.yv.n nVar = (com.google.android.libraries.navigation.internal.yv.n) mVar.v();
                        nVar.getClass();
                        cxVar7.f41665d = nVar;
                        cxVar7.f41664c = 13;
                        pVar7.f35787d.d(cvVar5, null, false, bVar2.f35658a, null);
                        return;
                    }
                    return;
                }
                return;
            case 8:
                p pVar8 = (p) this.f26733b;
                com.google.android.libraries.navigation.internal.rq.e eVar = (com.google.android.libraries.navigation.internal.rq.e) aVar;
                ap.NAVIGATION_INTERNAL.f();
                if (pVar8.i("onGuidanceAlertStartedEvent")) {
                    String str = eVar.f34730e;
                    eVar.f34727b.f21035c.E();
                    bw bwVar = (bw) bx.f41568a.q();
                    am amVarA = com.google.android.libraries.navigation.internal.adj.a.a(eVar.f34726a);
                    if (!bwVar.f15117b.G()) {
                        bwVar.x();
                    }
                    bx bxVar = (bx) bwVar.f15117b;
                    amVarA.getClass();
                    bxVar.f41572d = amVarA;
                    bxVar.f41570b |= 4;
                    if (str != null) {
                        int iB = com.google.android.libraries.navigation.internal.ut.a.b(str);
                        if (!bwVar.f15117b.G()) {
                            bwVar.x();
                        }
                        bx bxVar2 = (bx) bwVar.f15117b;
                        bxVar2.f41570b |= 1;
                        bxVar2.f41571c = iB;
                    }
                    int i25 = eVar.f34729d;
                    cv cvVar6 = (cv) cx.f41661a.q();
                    if (!cvVar6.f15117b.G()) {
                        cvVar6.x();
                    }
                    cx cxVar8 = (cx) cvVar6.f15117b;
                    bx bxVar3 = (bx) bwVar.v();
                    bxVar3.getClass();
                    cxVar8.f41665d = bxVar3;
                    cxVar8.f41664c = 6;
                    pVar8.f35787d.d(cvVar6, null, pVar8.g(i25), null, eVar.f34727b);
                    return;
                }
                return;
            case 9:
                p pVar9 = (p) this.f26733b;
                com.google.android.libraries.navigation.internal.rq.c cVar2 = (com.google.android.libraries.navigation.internal.rq.c) aVar;
                ap.NAVIGATION_INTERNAL.f();
                if (pVar9.i("onGuidanceAlertEndedEvent")) {
                    by byVar = (by) cb.f41580a.q();
                    int iB2 = com.google.android.libraries.navigation.internal.ut.a.b(cVar2.f34722c);
                    if (!byVar.f15117b.G()) {
                        byVar.x();
                    }
                    bi biVar = byVar.f15117b;
                    cb cbVar = (cb) biVar;
                    cbVar.f41582b |= 1;
                    cbVar.f41583c = iB2;
                    int i26 = cVar2.f34723d;
                    int i27 = i26 - 1;
                    if (i26 == 0) {
                        throw null;
                    }
                    if (i27 == 0) {
                        i7 = ca.f41575b;
                    } else if (i27 == 1) {
                        i7 = ca.f41576c;
                    } else if (i27 != 2) {
                        i7 = i27 != 3 ? ca.f41574a : ca.f41578e;
                    } else {
                        i7 = ca.f41577d;
                    }
                    if (!biVar.G()) {
                        byVar.x();
                    }
                    cb cbVar2 = (cb) byVar.f15117b;
                    int i28 = i7 - 1;
                    if (i7 == 0) {
                        throw null;
                    }
                    cbVar2.f41584d = i28;
                    cbVar2.f41582b |= 2;
                    cv cvVar7 = (cv) cx.f41661a.q();
                    if (!cvVar7.f15117b.G()) {
                        cvVar7.x();
                    }
                    cx cxVar9 = (cx) cvVar7.f15117b;
                    cb cbVar3 = (cb) byVar.v();
                    cbVar3.getClass();
                    cxVar9.f41665d = cbVar3;
                    cxVar9.f41664c = 7;
                    pVar9.f35787d.d(cvVar7, null, pVar9.g(cVar2.f34721b), null, cVar2.f34720a);
                    return;
                }
                return;
            case 10:
                p pVar10 = (p) this.f26733b;
                ap.NAVIGATION_INTERNAL.f();
                er erVar = ((com.google.android.libraries.navigation.internal.sb.i) aVar).f35120a;
                er erVar2 = pVar10.f35800q;
                pVar10.f35787d.f(true);
                pVar10.f35786c.c(erVar);
                fk fkVar = (fk) fl.f41886a.q();
                er erVar3 = pVar10.f35800q;
                if (!fkVar.f15117b.G()) {
                    fkVar.x();
                }
                fl flVar = (fl) fkVar.f15117b;
                bz bzVar = flVar.f41888b;
                if (!bzVar.c()) {
                    flVar.f41888b = bi.y(bzVar);
                }
                com.google.android.libraries.navigation.internal.adh.b.n(erVar3, flVar.f41888b);
                if (!fkVar.f15117b.G()) {
                    fkVar.x();
                }
                fl flVar2 = (fl) fkVar.f15117b;
                bz bzVar2 = flVar2.f41889c;
                if (!bzVar2.c()) {
                    flVar2.f41889c = bi.y(bzVar2);
                }
                com.google.android.libraries.navigation.internal.adh.b.n(erVar, flVar2.f41889c);
                cv cvVar8 = (cv) cx.f41661a.q();
                if (!cvVar8.f15117b.G()) {
                    cvVar8.x();
                }
                cx cxVar10 = (cx) cvVar8.f15117b;
                fl flVar3 = (fl) fkVar.v();
                flVar3.getClass();
                cxVar10.f41665d = flVar3;
                cxVar10.f41664c = 36;
                pVar10.f35787d.c(cvVar8);
                pVar10.f35800q = erVar;
                return;
            case 11:
                p pVar11 = (p) this.f26733b;
                com.google.android.libraries.navigation.internal.dd.d dVar3 = (com.google.android.libraries.navigation.internal.dd.d) aVar;
                ap.NAVIGATION_INTERNAL.f();
                bu buVar = (bu) bv.f41563a.q();
                boolean z7 = dVar3.f22431a;
                if (!buVar.f15117b.G()) {
                    buVar.x();
                }
                bi biVar2 = buVar.f15117b;
                bv bvVar = (bv) biVar2;
                bvVar.f41565b |= 1;
                bvVar.f41566c = z7;
                boolean z8 = dVar3.f22432b;
                if (!biVar2.G()) {
                    buVar.x();
                }
                bv bvVar2 = (bv) buVar.f15117b;
                bvVar2.f41565b |= 2;
                bvVar2.f41567d = z8;
                bv bvVar3 = (bv) buVar.v();
                bv bvVar4 = pVar11.f35794k;
                if (bvVar4 == null || !bvVar4.equals(bvVar3)) {
                    pVar11.f35794k = bvVar3;
                    pVar11.f35795l = pVar11.f35785b.c();
                    return;
                }
                return;
            case 12:
                p pVar12 = (p) this.f26733b;
                ap.NAVIGATION_INTERNAL.f();
                com.google.android.libraries.navigation.internal.yv.bq bqVar3 = (com.google.android.libraries.navigation.internal.yv.bq) br.f41557a.q();
                boolean z9 = ((com.google.android.libraries.navigation.internal.sp.b) aVar).f36022c;
                if (!bqVar3.f15117b.G()) {
                    bqVar3.x();
                }
                br brVar = (br) bqVar3.f15117b;
                brVar.f41559b |= 1;
                brVar.f41560c = z9;
                br brVar2 = (br) bqVar3.v();
                br brVar3 = pVar12.f35792i;
                if (brVar3 == null || !brVar3.equals(brVar2)) {
                    pVar12.f35792i = brVar2;
                    pVar12.f35793j = pVar12.f35785b.c();
                    return;
                }
                return;
            case 13:
                p pVar13 = (p) this.f26733b;
                com.google.android.libraries.navigation.internal.dd.f fVar = (com.google.android.libraries.navigation.internal.dd.f) aVar;
                ap.NAVIGATION_INTERNAL.f();
                if (!pVar13.i("onLocationProviderStatus") || (cvVarA = pVar13.f35791h.a(fVar.f22434a)) == null) {
                    return;
                }
                pVar13.f35787d.c(cvVarA);
                return;
            case 14:
                p pVar14 = (p) this.f26733b;
                com.google.android.libraries.navigation.internal.rw.b bVar3 = (com.google.android.libraries.navigation.internal.rw.b) aVar;
                ap.NAVIGATION_INTERNAL.f();
                if (pVar14.i("onAssistantEvent")) {
                    pVar14.j();
                    return;
                } else {
                    pVar14.f35796m.push(bVar3);
                    pVar14.f35797n.push(Long.valueOf(pVar14.f35785b.c()));
                    return;
                }
            case 15:
                p pVar15 = (p) this.f26733b;
                com.google.android.libraries.navigation.internal.dd.j jVar8 = (com.google.android.libraries.navigation.internal.dd.j) aVar;
                ap.NAVIGATION_INTERNAL.f();
                if (pVar15.f35785b.c() - pVar15.f35803t > 1000) {
                    pVar15.f35803t = pVar15.f35785b.c();
                    try {
                        String strB = com.google.android.libraries.navigation.internal.lz.b.b(pVar15.f35805v.f35772a.getContentResolver(), "network_location_opt_in");
                        if (strB != null) {
                            try {
                                if (Integer.parseInt(strB) == 1) {
                                    z6 = true;
                                }
                            } catch (NumberFormatException unused) {
                            }
                        }
                    } catch (RuntimeException unused2) {
                        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 614)).s("%s Swallowed exception on location service opt in check. See b/26710136 and b/31244960.", com.google.android.libraries.navigation.internal.hp.b.class.getCanonicalName());
                    }
                    pVar15.f35802s = z6;
                }
                if (pVar15.f35802s && pVar15.i("onMapVersusSensorInconsistencyEvent")) {
                    cv cvVar9 = (cv) cx.f41661a.q();
                    co coVar = (co) cp.f41627a.q();
                    bc bcVar = jVar8.f22448a;
                    if (!coVar.f15117b.G()) {
                        coVar.x();
                    }
                    cp cpVar = (cp) coVar.f15117b;
                    bcVar.getClass();
                    cpVar.f41630c = bcVar;
                    cpVar.f41629b |= 1;
                    if (!cvVar9.f15117b.G()) {
                        cvVar9.x();
                    }
                    cx cxVar11 = (cx) cvVar9.f15117b;
                    cp cpVar2 = (cp) coVar.v();
                    cpVar2.getClass();
                    cxVar11.f41665d = cpVar2;
                    cxVar11.f41664c = 33;
                    pVar15.f35787d.d(cvVar9, null, true, null, null);
                    return;
                }
                return;
            default:
                throw null;
        }
    }
}

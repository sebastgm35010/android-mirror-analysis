package com.google.android.libraries.navigation.internal.bp;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.be;
import com.google.android.libraries.navigation.internal.bs.bh;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class ar extends com.google.android.libraries.navigation.internal.ir.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f20640e;

    public ar(int i7, Class cls, ap apVar, com.google.android.libraries.navigation.internal.io.ap apVar2) {
        super(cls, apVar, apVar2);
        this.f20640e = i7;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0045  */
    /* JADX WARN: Code duplicated, block: B:27:0x0066  */
    /* JADX WARN: Code duplicated, block: B:30:0x0075  */
    /* JADX WARN: Code duplicated, block: B:32:0x008b  */
    /* JADX WARN: Code duplicated, block: B:35:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:44:0x0109  */
    /* JADX WARN: Code duplicated, block: B:47:0x0123  */
    /* JADX WARN: Code duplicated, block: B:50:0x013b  */
    /* JADX WARN: Code duplicated, block: B:74:0x014a A[EDGE_INSN: B:74:0x014a->B:52:0x014a BREAK  A[LOOP:1: B:25:0x005b->B:51:0x0141], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x014a A[EDGE_INSN: B:75:0x014a->B:52:0x014a BREAK  A[LOOP:1: B:25:0x005b->B:51:0x0141], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0141 A[SYNTHETIC] */
    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        com.google.android.libraries.navigation.internal.bw.h hVarB;
        com.google.android.libraries.navigation.internal.abf.q qVar;
        int i7;
        be beVar;
        com.google.android.libraries.navigation.internal.abf.l lVar;
        com.google.android.libraries.navigation.internal.abf.m mVar;
        com.google.android.libraries.navigation.internal.abf.u uVar;
        com.google.android.libraries.navigation.internal.abf.r rVar;
        bz bzVar;
        if (this.f20640e == 0) {
            ap apVar = (ap) this.f26733b;
            bh bhVar = (bh) aVar;
            apVar.E = bhVar;
            synchronized (apVar.T) {
                try {
                    an anVar = apVar.U;
                    if (anVar != null) {
                        anVar.f20607a.f(bhVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        ap apVar2 = (ap) this.f26733b;
        com.google.android.libraries.navigation.internal.di.p pVar = (com.google.android.libraries.navigation.internal.di.p) aVar;
        com.google.android.libraries.navigation.internal.di.o oVarD = pVar.d();
        if (oVarD != null) {
            synchronized (apVar2.Q) {
                try {
                    Iterator it = apVar2.f20636z.iterator();
                    while (it.hasNext()) {
                        ((com.google.android.libraries.navigation.internal.nu.p) it.next()).c(oVarD);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            com.google.android.libraries.navigation.internal.di.p pVar2 = apVar2.H;
            if (pVar2 != null) {
                com.google.android.libraries.navigation.internal.ya.ar.q(pVar2);
                com.google.android.libraries.navigation.internal.di.o oVarD2 = pVar2.d();
                com.google.android.libraries.navigation.internal.ya.ar.q(oVarD2);
                if (oVarD.d(oVarD2) > 20.0f) {
                    if (apVar2.J != null && (hVarB = apVar2.b()) != null) {
                        qVar = (com.google.android.libraries.navigation.internal.abf.q) com.google.android.libraries.navigation.internal.abf.r.f10452a.q();
                        i7 = 0;
                        while (true) {
                            beVar = ((com.google.android.libraries.navigation.internal.bw.b) hVarB).f21358a;
                            if (i7 < beVar.d()) {
                                break;
                            }
                            lVar = apVar2.J;
                            com.google.android.libraries.navigation.internal.ya.ar.q(lVar);
                            if (i7 >= lVar.f10438b.size()) {
                                break;
                            }
                            bd bdVarE = beVar.e(i7);
                            mVar = (com.google.android.libraries.navigation.internal.abf.m) com.google.android.libraries.navigation.internal.abf.n.f10440a.q();
                            long j7 = bdVarE.W;
                            if (!mVar.f15117b.G()) {
                                mVar.x();
                            }
                            com.google.android.libraries.navigation.internal.abf.n nVar = (com.google.android.libraries.navigation.internal.abf.n) mVar.f15117b;
                            nVar.f10442b |= 1;
                            nVar.f10443c = j7;
                            uVar = (com.google.android.libraries.navigation.internal.abf.u) com.google.android.libraries.navigation.internal.abf.v.f10458a.q();
                            if (!uVar.f15117b.G()) {
                                uVar.x();
                            }
                            com.google.android.libraries.navigation.internal.abf.v vVar = (com.google.android.libraries.navigation.internal.abf.v) uVar.f15117b;
                            vVar.f10460b |= 1;
                            vVar.f10461c = 0;
                            int iA = apVar2.a(bdVarE);
                            if (!uVar.f15117b.G()) {
                                uVar.x();
                            }
                            com.google.android.libraries.navigation.internal.abf.v vVar2 = (com.google.android.libraries.navigation.internal.abf.v) uVar.f15117b;
                            vVar2.f10460b |= 2;
                            vVar2.f10462d = iA;
                            if (!mVar.f15117b.G()) {
                                mVar.x();
                            }
                            com.google.android.libraries.navigation.internal.abf.n nVar2 = (com.google.android.libraries.navigation.internal.abf.n) mVar.f15117b;
                            com.google.android.libraries.navigation.internal.abf.v vVar3 = (com.google.android.libraries.navigation.internal.abf.v) uVar.v();
                            vVar3.getClass();
                            nVar2.f10444d = vVar3;
                            nVar2.f10442b |= 2;
                            com.google.android.libraries.navigation.internal.abf.l lVar2 = apVar2.J;
                            com.google.android.libraries.navigation.internal.ya.ar.q(lVar2);
                            com.google.android.libraries.navigation.internal.abg.j jVar = (com.google.android.libraries.navigation.internal.abg.j) lVar2.f10438b.get(i7);
                            if (!mVar.f15117b.G()) {
                                mVar.x();
                            }
                            com.google.android.libraries.navigation.internal.abf.n nVar3 = (com.google.android.libraries.navigation.internal.abf.n) mVar.f15117b;
                            jVar.getClass();
                            nVar3.f10445e = jVar;
                            nVar3.f10442b |= 4;
                            if (!qVar.f15117b.G()) {
                                qVar.x();
                            }
                            rVar = (com.google.android.libraries.navigation.internal.abf.r) qVar.f15117b;
                            com.google.android.libraries.navigation.internal.abf.n nVar4 = (com.google.android.libraries.navigation.internal.abf.n) mVar.v();
                            nVar4.getClass();
                            bzVar = rVar.f10454b;
                            if (!bzVar.c()) {
                                rVar.f10454b = bi.y(bzVar);
                            }
                            rVar.f10454b.add(nVar4);
                            i7++;
                        }
                        apVar2.ae.a((com.google.android.libraries.navigation.internal.abf.r) qVar.v());
                    }
                }
            } else if (apVar2.J != null) {
                qVar = (com.google.android.libraries.navigation.internal.abf.q) com.google.android.libraries.navigation.internal.abf.r.f10452a.q();
                i7 = 0;
                while (true) {
                    beVar = ((com.google.android.libraries.navigation.internal.bw.b) hVarB).f21358a;
                    if (i7 < beVar.d()) {
                        break;
                        break;
                    }
                    lVar = apVar2.J;
                    com.google.android.libraries.navigation.internal.ya.ar.q(lVar);
                    if (i7 >= lVar.f10438b.size()) {
                        break;
                        break;
                    }
                    bd bdVarE2 = beVar.e(i7);
                    mVar = (com.google.android.libraries.navigation.internal.abf.m) com.google.android.libraries.navigation.internal.abf.n.f10440a.q();
                    long j8 = bdVarE2.W;
                    if (!mVar.f15117b.G()) {
                        mVar.x();
                    }
                    com.google.android.libraries.navigation.internal.abf.n nVar5 = (com.google.android.libraries.navigation.internal.abf.n) mVar.f15117b;
                    nVar5.f10442b |= 1;
                    nVar5.f10443c = j8;
                    uVar = (com.google.android.libraries.navigation.internal.abf.u) com.google.android.libraries.navigation.internal.abf.v.f10458a.q();
                    if (!uVar.f15117b.G()) {
                        uVar.x();
                    }
                    com.google.android.libraries.navigation.internal.abf.v vVar4 = (com.google.android.libraries.navigation.internal.abf.v) uVar.f15117b;
                    vVar4.f10460b |= 1;
                    vVar4.f10461c = 0;
                    int iA2 = apVar2.a(bdVarE2);
                    if (!uVar.f15117b.G()) {
                        uVar.x();
                    }
                    com.google.android.libraries.navigation.internal.abf.v vVar5 = (com.google.android.libraries.navigation.internal.abf.v) uVar.f15117b;
                    vVar5.f10460b |= 2;
                    vVar5.f10462d = iA2;
                    if (!mVar.f15117b.G()) {
                        mVar.x();
                    }
                    com.google.android.libraries.navigation.internal.abf.n nVar6 = (com.google.android.libraries.navigation.internal.abf.n) mVar.f15117b;
                    com.google.android.libraries.navigation.internal.abf.v vVar6 = (com.google.android.libraries.navigation.internal.abf.v) uVar.v();
                    vVar6.getClass();
                    nVar6.f10444d = vVar6;
                    nVar6.f10442b |= 2;
                    com.google.android.libraries.navigation.internal.abf.l lVar3 = apVar2.J;
                    com.google.android.libraries.navigation.internal.ya.ar.q(lVar3);
                    com.google.android.libraries.navigation.internal.abg.j jVar2 = (com.google.android.libraries.navigation.internal.abg.j) lVar3.f10438b.get(i7);
                    if (!mVar.f15117b.G()) {
                        mVar.x();
                    }
                    com.google.android.libraries.navigation.internal.abf.n nVar7 = (com.google.android.libraries.navigation.internal.abf.n) mVar.f15117b;
                    jVar2.getClass();
                    nVar7.f10445e = jVar2;
                    nVar7.f10442b |= 4;
                    if (!qVar.f15117b.G()) {
                        qVar.x();
                    }
                    rVar = (com.google.android.libraries.navigation.internal.abf.r) qVar.f15117b;
                    com.google.android.libraries.navigation.internal.abf.n nVar8 = (com.google.android.libraries.navigation.internal.abf.n) mVar.v();
                    nVar8.getClass();
                    bzVar = rVar.f10454b;
                    if (!bzVar.c()) {
                        rVar.f10454b = bi.y(bzVar);
                    }
                    rVar.f10454b.add(nVar8);
                    i7++;
                }
                apVar2.ae.a((com.google.android.libraries.navigation.internal.abf.r) qVar.v());
            }
            apVar2.H = pVar;
        }
    }
}

package com.google.android.libraries.geo.navcore.guidance.impl;

import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.aef.hx;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.ze.bh;
import java.util.Arrays;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements com.google.android.libraries.navigation.internal.rc.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.sa.ag f5303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExecutorService f5304b;

    public m(ExecutorService executorService, com.google.android.libraries.navigation.internal.sa.ag agVar) {
        this.f5304b = executorService;
        this.f5303a = agVar;
    }

    @Override // com.google.android.libraries.navigation.internal.rc.k
    public final void a(final com.google.android.libraries.navigation.internal.di.o oVar) {
        this.f5304b.submit(new Callable() { // from class: com.google.android.libraries.geo.navcore.guidance.impl.l
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Boolean.valueOf(this.f5301a.f5303a.z(oVar));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.rc.k
    public final void b(cg cgVar) {
        bd bdVar;
        boolean zA;
        bd bdVar2;
        int iN;
        bh bhVar;
        final com.google.android.libraries.navigation.internal.sa.ag agVar = this.f5303a;
        com.google.android.libraries.navigation.internal.re.e eVar = agVar.F.f34891c;
        if (eVar == null || (bdVar = eVar.f34025d) == null) {
            return;
        }
        er erVarF = bdVar.F();
        for (int i7 = 1; i7 < erVarF.size(); i7++) {
            cg cgVar2 = (cg) erVarF.get(i7);
            if (cgVar2.s() == cgVar.s() && com.google.android.libraries.navigation.internal.ya.am.a(cgVar2.x(), cgVar.x()) && com.google.android.libraries.navigation.internal.ya.am.a(cgVar2.m(), cgVar.m()) && com.google.android.libraries.navigation.internal.ya.am.a(cgVar2.n(), cgVar.n()) && com.google.android.libraries.navigation.internal.ya.am.a(cgVar2.f(), cgVar.f()) && com.google.android.libraries.navigation.internal.ya.am.a(cgVar2.k(), cgVar.k()) && com.google.android.libraries.navigation.internal.ya.am.a(cgVar2.o(), cgVar.o()) && com.google.android.libraries.navigation.internal.ya.am.a(cgVar2.q(), cgVar.q()) && Arrays.equals(cgVar2.F(), cgVar.F()) && Arrays.equals(cgVar2.E(), cgVar.E()) && com.google.android.libraries.navigation.internal.ya.am.a(cgVar2.u(), cgVar.u()) && cgVar2.A() == cgVar.A() && com.google.android.libraries.navigation.internal.ya.am.a(cgVar2.t(), cgVar.t())) {
                if (cgVar2.U() && cgVar.U()) {
                    com.google.android.libraries.navigation.internal.acn.t tVarP = cgVar2.P();
                    com.google.android.libraries.navigation.internal.ya.ar.q(tVarP);
                    bb bbVar = (bb) tVarP.H(5);
                    bbVar.z(tVarP);
                    com.google.android.libraries.navigation.internal.acn.s sVar = (com.google.android.libraries.navigation.internal.acn.s) bbVar;
                    if (!sVar.f15117b.G()) {
                        sVar.x();
                    }
                    com.google.android.libraries.navigation.internal.acn.t tVar = (com.google.android.libraries.navigation.internal.acn.t) sVar.f15117b;
                    tVar.f13291b &= -3;
                    com.google.android.libraries.navigation.internal.acn.t tVar2 = com.google.android.libraries.navigation.internal.acn.t.f13289a;
                    tVar.f13292c = tVar2.f13292c;
                    com.google.android.libraries.navigation.internal.acn.t tVar3 = (com.google.android.libraries.navigation.internal.acn.t) sVar.v();
                    com.google.android.libraries.navigation.internal.acn.t tVarP2 = cgVar.P();
                    com.google.android.libraries.navigation.internal.ya.ar.q(tVarP2);
                    bb bbVar2 = (bb) tVarP2.H(5);
                    bbVar2.z(tVarP2);
                    com.google.android.libraries.navigation.internal.acn.s sVar2 = (com.google.android.libraries.navigation.internal.acn.s) bbVar2;
                    if (!sVar2.f15117b.G()) {
                        sVar2.x();
                    }
                    com.google.android.libraries.navigation.internal.acn.t tVar4 = (com.google.android.libraries.navigation.internal.acn.t) sVar2.f15117b;
                    tVar4.f13291b &= -3;
                    tVar4.f13292c = tVar2.f13292c;
                    zA = com.google.android.libraries.navigation.internal.ya.am.a(tVar3, (com.google.android.libraries.navigation.internal.acn.t) sVar2.v());
                } else {
                    zA = com.google.android.libraries.navigation.internal.ya.am.a(cgVar2.g(), cgVar.g());
                }
                if (zA && cgVar2.K() == cgVar.K() && cgVar2.a() == cgVar.a()) {
                    com.google.android.libraries.navigation.internal.re.e eVar2 = agVar.F.f34891c;
                    if (eVar2 == null || (iN = (bdVar2 = eVar2.f34025d).n()) <= 2 || i7 > iN) {
                        return;
                    }
                    em emVar = new em();
                    er erVarF2 = bdVar2.F();
                    boolean z6 = false;
                    for (int i8 = 1; i8 < erVarF2.size(); i8++) {
                        cg cgVar3 = (cg) erVarF2.get(i8);
                        if (z6) {
                            z6 = true;
                        } else {
                            if (i8 == i7) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                        }
                        emVar.h(cgVar3);
                    }
                    if (z6) {
                        final er erVarG = emVar.g();
                        com.google.android.libraries.navigation.internal.re.e eVar3 = agVar.F.f34891c;
                        if (eVar3 == null) {
                            bhVar = null;
                        } else {
                            agVar.k();
                            final com.google.android.libraries.navigation.internal.adh.x xVarI = agVar.i();
                            final boolean zA2 = agVar.f34906j.a().a();
                            com.google.android.libraries.navigation.internal.yr.o oVar = new com.google.android.libraries.navigation.internal.yr.o();
                            oVar.b(agVar.C);
                            final bd bdVar3 = eVar3.f34025d;
                            com.google.android.libraries.navigation.internal.yr.q qVarA = oVar.a(new br() { // from class: com.google.android.libraries.navigation.internal.sa.u
                                @Override // com.google.android.libraries.navigation.internal.ya.br
                                public final Object a() {
                                    ag agVar2 = agVar;
                                    hx hxVarC = agVar2.f34907k.c(true);
                                    return agVar2.f34908l.a(agVar2.f34922z, erVarG, bdVar3, xVarI, zA2, hxVarC);
                                }
                            }, new com.google.android.libraries.navigation.internal.yr.b(), new com.google.android.libraries.navigation.internal.sa.r(agVar));
                            agVar.f34914r = qVarA;
                            agVar.q(qVarA, agVar.f34922z);
                            agVar.f34909m.f();
                            bhVar = agVar.f34914r;
                        }
                        if (bhVar != null) {
                            com.google.android.libraries.navigation.internal.ze.j.i(bhVar, new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.sa.t
                                @Override // com.google.android.libraries.navigation.internal.ze.t
                                public final com.google.android.libraries.navigation.internal.ze.bh a(Object obj) {
                                    com.google.android.libraries.navigation.internal.sc.ae aeVar = (com.google.android.libraries.navigation.internal.sc.ae) obj;
                                    com.google.android.libraries.navigation.internal.ye.j jVar = ag.f34897a;
                                    boolean z7 = false;
                                    if (aeVar != null && aeVar.b()) {
                                        z7 = true;
                                    }
                                    return com.google.android.libraries.navigation.internal.ze.ax.g(Boolean.valueOf(z7));
                                }
                            }, agVar.C);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.rc.k
    public final void c(final long j7) {
        this.f5304b.submit(new Callable() { // from class: com.google.android.libraries.geo.navcore.guidance.impl.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f5299a.d(j7);
            }
        });
    }

    final /* synthetic */ Boolean d(long j7) throws Exception {
        com.google.android.libraries.navigation.internal.io.ap.NAVIGATION_INTERNAL.f();
        com.google.android.libraries.navigation.internal.sa.ag agVar = this.f5303a;
        agVar.f34910n.b();
        return Boolean.valueOf(agVar.A(j7, null));
    }
}

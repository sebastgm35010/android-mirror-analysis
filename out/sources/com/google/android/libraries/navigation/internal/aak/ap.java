package com.google.android.libraries.navigation.internal.aak;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import com.google.android.libraries.navigation.internal.aaf.ed;
import com.google.android.libraries.navigation.internal.aaf.ee;
import com.google.android.libraries.navigation.internal.ow.gi;
import com.google.android.libraries.navigation.internal.ow.gn;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class ap implements ee {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.oe.j f7280a;

    public ap(com.google.android.libraries.navigation.internal.oe.j jVar) {
        this.f7280a = jVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ee
    public final com.google.android.libraries.navigation.internal.v.c a() {
        com.google.android.libraries.navigation.internal.v.c cVar = this.f7280a.f29860e;
        com.google.android.libraries.navigation.internal.ya.ar.q(cVar);
        return cVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ee
    public final com.google.android.libraries.navigation.internal.gb.f b() {
        com.google.android.libraries.navigation.internal.oe.k kVar = this.f7280a.f29856a;
        com.google.android.libraries.navigation.internal.ya.ar.q(kVar);
        return kVar.u();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ee
    public final com.google.android.libraries.navigation.internal.gf.a c() {
        com.google.android.libraries.navigation.internal.gf.a aVar = this.f7280a.f29863h;
        com.google.android.libraries.navigation.internal.ya.ar.q(aVar);
        return aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ee
    public final com.google.android.libraries.navigation.internal.no.i d() {
        com.google.android.libraries.navigation.internal.no.i iVar = this.f7280a.f29859d;
        com.google.android.libraries.navigation.internal.ya.ar.q(iVar);
        return iVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ee
    public final com.google.android.libraries.navigation.internal.np.f e() {
        return this.f7280a.a();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ee
    public final com.google.android.libraries.navigation.internal.oq.s g() {
        return this.f7280a.f29858c;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ee
    public final com.google.android.libraries.navigation.internal.qd.ce h() {
        com.google.android.libraries.navigation.internal.qd.ce ceVar = this.f7280a.f29861f;
        com.google.android.libraries.navigation.internal.ya.ar.q(ceVar);
        return ceVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.ee
    public final ed i() {
        final com.google.android.libraries.navigation.internal.oe.j jVar = this.f7280a;
        Objects.requireNonNull(jVar);
        return new ed() { // from class: com.google.android.libraries.navigation.internal.aak.ao
            @Override // java.lang.Runnable
            public final void run() {
                com.google.android.libraries.navigation.internal.oe.j jVar2 = jVar;
                String str = jVar2.f29864i;
                Integer num = jVar2.f29865j;
                boolean z6 = jVar2.f29866k;
                com.google.android.libraries.navigation.internal.ya.ar.q(jVar2.f29856a);
                final com.google.android.libraries.navigation.internal.oe.k kVar = jVar2.f29856a;
                com.google.android.libraries.navigation.internal.hi.d dVarY = kVar.y();
                jVar2.f29863h = kVar.v();
                Context contextR = kVar.r();
                Resources resourcesS = kVar.s();
                com.google.android.libraries.navigation.internal.gb.f fVarU = kVar.u();
                com.google.android.libraries.navigation.internal.kc.b bVarE = kVar.E();
                com.google.android.libraries.navigation.internal.mb.b bVarF = kVar.F();
                com.google.android.libraries.navigation.internal.my.a aVarG = kVar.G();
                com.google.android.libraries.navigation.internal.jx.d dVarD = kVar.D();
                com.google.android.libraries.navigation.internal.ir.e eVarB = kVar.B();
                com.google.android.libraries.navigation.internal.dq.c cVarT = kVar.t();
                com.google.android.libraries.navigation.internal.jp.n nVarC = kVar.C();
                com.google.android.libraries.navigation.internal.ih.e eVarA = kVar.A();
                com.google.android.libraries.navigation.internal.ze.bl blVarQ = kVar.Q();
                com.google.android.libraries.navigation.internal.ze.bl blVarT = kVar.T();
                com.google.android.libraries.navigation.internal.ze.bl blVarS = kVar.S();
                Executor executorAc = kVar.ac();
                com.google.android.libraries.navigation.internal.ze.bl blVarR = kVar.R();
                final com.google.android.libraries.navigation.internal.nq.a aVarA = jVar2.f29856a.a();
                com.google.android.libraries.navigation.internal.pn.d dVarJ = aVarA.j();
                com.google.android.libraries.navigation.internal.oo.e eVarH = aVarA.h();
                com.google.android.libraries.navigation.internal.ps.cm cmVarL = aVarA.l();
                com.google.android.libraries.navigation.internal.qj.c.f33751b = kVar.N();
                com.google.android.libraries.navigation.internal.qj.c.f33752c = kVar.K();
                com.google.android.libraries.navigation.internal.qj.c.f33753d = kVar.P();
                com.google.android.libraries.navigation.internal.qj.c.f33754e = kVar.L();
                com.google.android.libraries.navigation.internal.qj.c.f33755f = kVar.O();
                com.google.android.libraries.navigation.internal.qj.c.f33756g = kVar.M();
                final com.google.android.libraries.navigation.internal.hl.v vVarZ = kVar.z();
                com.google.android.libraries.navigation.internal.np.l lVarG = com.google.android.libraries.navigation.internal.np.m.g();
                if (jVar2.f29867l) {
                    lVarG.c();
                }
                ((com.google.android.libraries.navigation.internal.np.c) lVarG).f29419b = new com.google.android.libraries.navigation.internal.ow.bh();
                com.google.android.libraries.navigation.internal.np.m mVarB = lVarG.b();
                com.google.android.libraries.navigation.internal.qb.a aVar = new com.google.android.libraries.navigation.internal.qb.a();
                com.google.android.libraries.navigation.internal.my.a aVarG2 = kVar.G();
                final com.google.android.libraries.navigation.internal.nv.p pVarH = kVar.H();
                Objects.requireNonNull(pVarH);
                com.google.android.libraries.geo.mapcore.renderer.ax axVar = new com.google.android.libraries.geo.mapcore.renderer.ax(contextR, bVarE, aVarG2, new com.google.android.libraries.navigation.internal.aff.a() { // from class: com.google.android.libraries.navigation.internal.oe.a
                    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
                    public final Object a() {
                        return pVarH.b();
                    }
                }, resourcesS);
                com.google.android.libraries.navigation.internal.ya.br brVarQ = aVarA.q();
                com.google.android.libraries.navigation.internal.qh.h hVarO = aVarA.o();
                com.google.android.libraries.navigation.internal.ps.x xVarK = aVarA.k();
                com.google.android.libraries.navigation.internal.qd.ce ceVarN = aVarA.n();
                jVar2.f29861f = ceVarN;
                com.google.android.libraries.navigation.internal.jx.c cVarA = dVarD.a(com.google.android.libraries.navigation.internal.jx.b.f27201a);
                dd ddVarD = jVar2.f29856a.d();
                if (ddVarD != null) {
                    cVarA.a(new com.google.android.libraries.navigation.internal.oe.i(ddVarD));
                }
                com.google.android.libraries.navigation.internal.pz.al alVar = new com.google.android.libraries.navigation.internal.pz.al(resourcesS, contextR, bVarF, aVarG, axVar, cmVarL, cVarA, blVarT, eVarB, bVarE, new com.google.android.libraries.navigation.internal.aei.a() { // from class: com.google.android.libraries.navigation.internal.oe.b
                    @Override // com.google.android.libraries.navigation.internal.aei.a
                    public final Object a() {
                        return kVar.W();
                    }
                }, kVar.J());
                com.google.android.libraries.navigation.internal.pa.y yVar = new com.google.android.libraries.navigation.internal.pa.y(new com.google.android.libraries.navigation.internal.pa.k());
                gn gnVar = new gn(com.google.android.libraries.navigation.internal.iv.a.c(axVar));
                com.google.android.libraries.navigation.internal.pl.k kVar2 = new com.google.android.libraries.navigation.internal.pl.k(bVarE, com.google.android.libraries.navigation.internal.ke.a.PRIMARY_MAP, null, jVar2.f29870o);
                jVar2.f29862g = new com.google.android.libraries.navigation.internal.no.c(new com.google.android.libraries.navigation.internal.ya.bv(new com.google.android.libraries.geo.mapcore.api.model.r(47.6062d, -122.3321d)), new com.google.android.libraries.navigation.internal.om.b(bVarF, kVar.v(), null, new com.google.android.libraries.navigation.internal.aff.a() { // from class: com.google.android.libraries.navigation.internal.oe.c
                    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
                    public final Object a() {
                        return kVar.Y();
                    }
                }, dVarY, nVarC, blVarQ), bVarE, com.google.android.libraries.navigation.internal.iv.a.c(kVar2), new com.google.android.libraries.navigation.internal.aff.a() { // from class: com.google.android.libraries.navigation.internal.oe.d
                    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
                    public final Object a() {
                        return kVar.Z();
                    }
                }, kVar.v(), dVarY, nVarC, blVarQ);
                jVar2.f29856a.e();
                if (str == null) {
                    str = "";
                }
                com.google.android.libraries.navigation.internal.acg.an anVar = com.google.android.libraries.navigation.internal.acg.an.GMM_VECTOR_TRAFFIC_V2;
                com.google.android.libraries.navigation.internal.iv.a aVarC = com.google.android.libraries.navigation.internal.iv.a.c(axVar);
                com.google.android.libraries.navigation.internal.iv.a aVarC2 = com.google.android.libraries.navigation.internal.iv.a.c(alVar);
                com.google.android.libraries.navigation.internal.iv.a aVarC3 = com.google.android.libraries.navigation.internal.iv.a.c(jVar2.a());
                com.google.android.libraries.navigation.internal.nv.p pVarH2 = kVar.H();
                com.google.android.libraries.navigation.internal.ou.c cVarI = aVarA.i();
                com.google.android.libraries.navigation.internal.oq.s sVar = jVar2.f29858c;
                com.google.android.libraries.navigation.internal.ou.a aVar2 = new com.google.android.libraries.navigation.internal.ou.a();
                com.google.android.libraries.navigation.internal.qj.a aVarP = aVarA.p();
                com.google.android.libraries.navigation.internal.ov.g gVar = jVar2.f29857b;
                Objects.requireNonNull(vVarZ);
                com.google.android.libraries.navigation.internal.np.r rVar = new com.google.android.libraries.navigation.internal.np.r() { // from class: com.google.android.libraries.navigation.internal.oe.e
                    @Override // com.google.android.libraries.navigation.internal.np.r
                    public final void a() {
                        vVarZ.a();
                    }
                };
                com.google.android.libraries.navigation.internal.ql.e eVar = new com.google.android.libraries.navigation.internal.ql.e(nVarC);
                com.google.android.libraries.geo.mapcore.api.model.ba baVarG = aVarA.g();
                resourcesS.getClass();
                xVarK.getClass();
                contextR.getClass();
                anVar.getClass();
                fVarU.getClass();
                bVarE.getClass();
                pVarH2.getClass();
                cVarI.getClass();
                bVarF.getClass();
                eVarA.getClass();
                aVarG.getClass();
                eVarB.getClass();
                cVarA.getClass();
                dVarJ.getClass();
                dVarY.getClass();
                cVarT.getClass();
                hVarO.getClass();
                aVarP.getClass();
                ceVarN.getClass();
                eVarH.getClass();
                cmVarL.getClass();
                brVarQ.getClass();
                baVarG.getClass();
                com.google.android.libraries.navigation.internal.no.i iVar = new com.google.android.libraries.navigation.internal.no.i(com.google.android.libraries.navigation.internal.iv.a.c(new gi(str, num, resourcesS, xVarK, mVarB, contextR, yVar, anVar, aVarC, gnVar, aVarC2, aVarC3, kVar2, contextR, fVarU, bVarE, pVarH2, cVarI, bVarF, eVarA, aVarG, sVar, eVarB, cVarA, dVarJ, dVarY, cVarT, hVarO, aVar2, aVarP, vVarZ, blVarT, blVarQ, blVarS, executorAc, blVarR, ceVarN, eVarH, cmVarL, gVar, brVarQ, rVar, aVar, eVar, baVarG, z6)), mVarB, com.google.android.libraries.navigation.internal.iv.a.c(cmVarL), com.google.android.libraries.navigation.internal.iv.a.c(ceVarN), yVar, com.google.android.libraries.navigation.internal.ph.c.PHONES_AND_TABLETS, com.google.android.libraries.navigation.internal.iv.a.c(axVar), gnVar, com.google.android.libraries.navigation.internal.iv.a.c(jVar2.a()), jVar2.f29858c, kVar2, aVar, bVarE, bVarF, eVarA, aVarA.m(), dVarJ, blVarQ, blVarS, new com.google.android.libraries.navigation.internal.aff.a() { // from class: com.google.android.libraries.navigation.internal.oe.f
                    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
                    public final Object a() {
                        return kVar.H().e();
                    }
                }, new com.google.android.libraries.navigation.internal.aff.a() { // from class: com.google.android.libraries.navigation.internal.oe.g
                    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
                    public final Object a() {
                        return kVar.H().b();
                    }
                }, new com.google.android.libraries.navigation.internal.aei.a() { // from class: com.google.android.libraries.navigation.internal.oe.h
                    @Override // com.google.android.libraries.navigation.internal.aei.a
                    public final Object a() {
                        return aVarA.i();
                    }
                }, aVarA.g(), new com.google.android.libraries.navigation.internal.np.u());
                jVar2.f29859d = iVar;
                com.google.android.libraries.navigation.internal.v.c cVar = new com.google.android.libraries.navigation.internal.v.c(eVarB, iVar);
                jVar2.f29860e = cVar;
                cVar.a();
                com.google.android.libraries.navigation.internal.ya.ar.q(jVar2.f29859d);
                jVar2.f29859d.i(new Point(0, 0));
            }
        };
    }
}

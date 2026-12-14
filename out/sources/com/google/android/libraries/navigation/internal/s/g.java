package com.google.android.libraries.navigation.internal.s;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.util.SparseArray;
import com.google.android.libraries.geo.mapcore.api.model.r;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.abv.i;
import com.google.android.libraries.navigation.internal.ace.cw;
import com.google.android.libraries.navigation.internal.ace.cx;
import com.google.android.libraries.navigation.internal.ace.dq;
import com.google.android.libraries.navigation.internal.ace.dt;
import com.google.android.libraries.navigation.internal.ace.dw;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.ace.ev;
import com.google.android.libraries.navigation.internal.ace.jn;
import com.google.android.libraries.navigation.internal.acj.ai;
import com.google.android.libraries.navigation.internal.acj.aj;
import com.google.android.libraries.navigation.internal.acj.v;
import com.google.android.libraries.navigation.internal.acj.x;
import com.google.android.libraries.navigation.internal.acn.ad;
import com.google.android.libraries.navigation.internal.acn.ae;
import com.google.android.libraries.navigation.internal.acn.ah;
import com.google.android.libraries.navigation.internal.adh.bh;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.no.j;
import com.google.android.libraries.navigation.internal.np.p;
import com.google.android.libraries.navigation.internal.nt.h;
import com.google.android.libraries.navigation.internal.nu.af;
import com.google.android.libraries.navigation.internal.nu.ag;
import com.google.android.libraries.navigation.internal.nu.t;
import com.google.android.libraries.navigation.internal.nw.k;
import com.google.android.libraries.navigation.internal.nw.l;
import com.google.android.libraries.navigation.internal.nw.m;
import com.google.android.libraries.navigation.internal.nw.q;
import com.google.android.libraries.navigation.internal.oq.s;
import com.google.android.libraries.navigation.internal.ow.bc;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.yc.ea;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.yc.md;
import com.google.android.libraries.navigation.internal.yc.nk;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements com.google.android.libraries.navigation.internal.t.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f34867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f34868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f34869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f34870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Resources f34871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final an f34872f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f34873g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final an f34874h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f34875i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f34876j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final md f34877k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final SparseArray f34878l = new SparseArray();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final z f34879m = z.A(0.0d, 0.0d);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private er f34880n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final j f34881o;

    public g(Resources resources, j jVar, s sVar, an anVar, com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.aei.a aVar2, an anVar2, com.google.android.libraries.navigation.internal.aei.a aVar3, com.google.android.libraries.navigation.internal.aei.a aVar4, com.google.android.libraries.navigation.internal.aei.a aVar5) {
        int i7 = er.f39868d;
        this.f34880n = lr.f40142a;
        this.f34871e = resources;
        this.f34881o = jVar;
        this.f34867a = aVar;
        this.f34868b = aVar2;
        this.f34872f = anVar2;
        this.f34869c = aVar3;
        this.f34870d = sVar;
        this.f34874h = anVar;
        this.f34875i = aVar4;
        this.f34876j = aVar5;
        this.f34877k = new ea();
        this.f34873g = new com.google.android.libraries.navigation.internal.aei.a() { // from class: com.google.android.libraries.navigation.internal.s.a
            @Override // com.google.android.libraries.navigation.internal.aei.a
            public final Object a() {
                return new q(((com.google.android.libraries.navigation.internal.rk.d) this.f34855a.f34869c).f34079a);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Object h(p pVar, Object obj, h hVar, z zVar, boolean z6) {
        dw dwVarB = hVar.b();
        com.google.android.libraries.navigation.internal.ace.c cVar = (com.google.android.libraries.navigation.internal.ace.c) com.google.android.libraries.navigation.internal.ace.d.f11756a.q();
        com.google.android.libraries.navigation.internal.ace.f fVarA = k.a(zVar);
        if (!cVar.f15117b.G()) {
            cVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.d dVar = (com.google.android.libraries.navigation.internal.ace.d) cVar.f15117b;
        fVarA.getClass();
        dVar.f11759c = fVarA;
        dVar.f11758b |= 1;
        if (!dwVarB.f15117b.G()) {
            dwVarB.x();
        }
        ed edVar = (ed) dwVarB.f15117b;
        com.google.android.libraries.navigation.internal.ace.d dVar2 = (com.google.android.libraries.navigation.internal.ace.d) cVar.v();
        ed edVar2 = ed.f11866a;
        dVar2.getClass();
        edVar.f11871e = dVar2;
        edVar.f11868b |= 8;
        dq dqVar = (dq) dt.f11815a.q();
        dqVar.d(hVar.a(obj));
        if (!dwVarB.f15117b.G()) {
            dwVarB.x();
        }
        ed edVar3 = (ed) dwVarB.f15117b;
        dt dtVar = (dt) dqVar.v();
        dtVar.getClass();
        edVar3.f11869c = dtVar;
        edVar3.f11868b |= 1;
        if (!dwVarB.f15117b.G()) {
            dwVarB.x();
        }
        bi biVar = dwVarB.f15117b;
        ed edVar4 = (ed) biVar;
        edVar4.f11868b |= 256;
        edVar4.f11875i = Integer.MAX_VALUE;
        if (!biVar.G()) {
            dwVarB.x();
        }
        ed edVar5 = (ed) dwVarB.f15117b;
        edVar5.f11868b |= 128;
        edVar5.f11874h = 1;
        bh bhVar = com.google.android.libraries.navigation.internal.acj.k.f12999a;
        v vVar = (v) x.f13031a.q();
        ai aiVar = (ai) aj.f12947a.q();
        if (!aiVar.f15117b.G()) {
            aiVar.x();
        }
        aj ajVar = (aj) aiVar.f15117b;
        ajVar.f12949b |= 1;
        ajVar.f12950c = z6;
        if (!vVar.f15117b.G()) {
            vVar.x();
        }
        x xVar = (x) vVar.f15117b;
        aj ajVar2 = (aj) aiVar.v();
        ajVar2.getClass();
        xVar.f13035d = ajVar2;
        xVar.f13034c = 2;
        if (!vVar.f15117b.G()) {
            vVar.x();
        }
        x.c((x) vVar.f15117b);
        dwVarB.E(bhVar, (x) vVar.v());
        int iM = pVar.m() - 1;
        if (!dwVarB.f15117b.G()) {
            dwVarB.x();
        }
        ed edVar6 = (ed) dwVarB.f15117b;
        edVar6.f11868b |= 32768;
        edVar6.f11880n = iM;
        if (!pVar.h().isEmpty()) {
            i iVar = (i) com.google.android.libraries.navigation.internal.abv.j.f11151a.q();
            er erVarH = pVar.h();
            int i7 = ((lr) erVarH).f40144c;
            for (int i8 = 0; i8 < i7; i8++) {
                com.google.android.libraries.navigation.internal.pb.d dVar3 = (com.google.android.libraries.navigation.internal.pb.d) erVarH.get(i8);
                com.google.android.libraries.navigation.internal.abv.g gVar = (com.google.android.libraries.navigation.internal.abv.g) com.google.android.libraries.navigation.internal.abv.h.f11146a.q();
                String strF = dVar3.f31051b.f();
                if (!gVar.f15117b.G()) {
                    gVar.x();
                }
                bi biVar2 = gVar.f15117b;
                com.google.android.libraries.navigation.internal.abv.h hVar2 = (com.google.android.libraries.navigation.internal.abv.h) biVar2;
                hVar2.f11148b |= 1;
                hVar2.f11149c = strF;
                int i9 = dVar3.f31052c;
                if (!biVar2.G()) {
                    gVar.x();
                }
                com.google.android.libraries.navigation.internal.abv.h hVar3 = (com.google.android.libraries.navigation.internal.abv.h) gVar.f15117b;
                hVar3.f11148b |= 2;
                hVar3.f11150d = i9;
                com.google.android.libraries.navigation.internal.abv.h hVar4 = (com.google.android.libraries.navigation.internal.abv.h) gVar.v();
                if (!iVar.f15117b.G()) {
                    iVar.x();
                }
                com.google.android.libraries.navigation.internal.abv.j jVar = (com.google.android.libraries.navigation.internal.abv.j) iVar.f15117b;
                hVar4.getClass();
                bz bzVar = jVar.f11153b;
                if (!bzVar.c()) {
                    jVar.f11153b = bi.y(bzVar);
                }
                jVar.f11153b.add(hVar4);
            }
            dwVarB.E(com.google.android.libraries.navigation.internal.ace.bh.W, (com.google.android.libraries.navigation.internal.abv.j) iVar.v());
        }
        if (pVar.c() != 0) {
            bh bhVar2 = com.google.android.libraries.navigation.internal.ace.bh.V;
            cw cwVar = (cw) cx.f11733a.q();
            long jC = pVar.c();
            if (!cwVar.f15117b.G()) {
                cwVar.x();
            }
            cx cxVar = (cx) cwVar.f15117b;
            cxVar.f11735b |= 32;
            cxVar.f11740g = jC;
            dwVarB.E(bhVar2, (cx) cwVar.v());
            bh bhVar3 = com.google.android.libraries.navigation.internal.ace.bh.M;
            com.google.android.libraries.navigation.internal.acl.i iVar2 = (com.google.android.libraries.navigation.internal.acl.i) com.google.android.libraries.navigation.internal.acl.j.f13067a.q();
            ae aeVar = (ae) ah.f13160a.q();
            aeVar.e(ad.f13136y);
            ah ahVar = (ah) aeVar.v();
            if (!iVar2.f15117b.G()) {
                iVar2.x();
            }
            com.google.android.libraries.navigation.internal.acl.j jVar2 = (com.google.android.libraries.navigation.internal.acl.j) iVar2.f15117b;
            ahVar.getClass();
            jVar2.f13070c = ahVar;
            jVar2.f13069b |= 1;
            dwVarB.E(bhVar3, (com.google.android.libraries.navigation.internal.acl.j) iVar2.v());
        } else {
            pVar.g();
        }
        pVar.q();
        pVar.o();
        return hVar.d();
    }

    private final Bitmap i(com.google.android.libraries.navigation.internal.np.s sVar, int i7) {
        SparseArray sparseArray = this.f34878l;
        int iA = this.f34881o.a(sVar, i7);
        Bitmap bitmap = (Bitmap) sparseArray.get(iA);
        if (bitmap != null) {
            return bitmap;
        }
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(this.f34871e, iA);
        this.f34878l.put(iA, bitmapDecodeResource);
        return bitmapDecodeResource;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.google.android.libraries.navigation.internal.nw.l, java.lang.Object] */
    private final synchronized er j(Iterable iterable, Iterable iterable2, boolean z6) {
        em emVar;
        an anVarI;
        an anVarI2;
        l lVarA;
        l lVarC;
        f fVar;
        try {
            emVar = new em();
            fu fuVarN = fu.n(this.f34877k.x());
            d(iterable2);
            nk it = ((er) iterable).iterator();
            while (it.hasNext()) {
                p pVar = (p) it.next();
                boolean z7 = !fuVarN.contains(pVar);
                z zVarZ = z.z(pVar.e());
                if (pVar.a() > 0) {
                    anVarI = an.i(((q) this.f34873g.a()).b(pVar.j().intValue()));
                } else {
                    anVarI = com.google.android.libraries.navigation.internal.ya.a.f39427a;
                }
                an anVar = anVarI;
                if (anVar.g()) {
                    com.google.android.libraries.navigation.internal.nu.j jVarC = ((com.google.android.libraries.navigation.internal.rk.f) this.f34876j).f34080a.c(pVar.e().f3765a, pVar.e().f3766b, 100, 2.0f, false, anVar.c().a(), false, true, 1);
                    com.google.android.libraries.navigation.internal.nu.i iVarC = jVarC.c();
                    iVarC.e(pVar.a(), pVar.e().f3765a);
                    jVarC.d(iVarC);
                    ((com.google.android.libraries.navigation.internal.rk.b) this.f34867a).f34077a.e(jVarC);
                    anVarI2 = an.i(jVarC);
                } else {
                    anVarI2 = com.google.android.libraries.navigation.internal.ya.a.f39427a;
                }
                com.google.android.libraries.navigation.internal.np.s sVarD = pVar.d();
                com.google.android.libraries.navigation.internal.np.s sVar = com.google.android.libraries.navigation.internal.np.s.NAMED_STYLE;
                if (sVarD == sVar) {
                    lVarA = ((q) this.f34873g.a()).b(pVar.k().intValue());
                } else {
                    lVarA = ((q) this.f34873g.a()).a(pVar.l() ? com.google.android.libraries.navigation.internal.ace.b.TOP : com.google.android.libraries.navigation.internal.ace.b.CENTER);
                }
                l lVar = lVarA;
                if (pVar.d() == com.google.android.libraries.navigation.internal.np.s.NORMAL && pVar.b() == Integer.MIN_VALUE) {
                    lVarC = new m(((q) this.f34873g.a()).f29685a.f(ev.LEGEND_STYLE_SPOTLIGHT_PIN));
                } else if (pVar.d() == sVar) {
                    lVarC = ((q) this.f34873g.a()).b(pVar.i().intValue());
                } else {
                    com.google.android.libraries.navigation.internal.np.s sVarD2 = pVar.d();
                    pVar.n();
                    lVarC = ((q) this.f34873g.a()).c(i(sVarD2, pVar.b()));
                }
                ed edVar = (ed) h(pVar, lVarC.a(), h.f(lVar.a()), zVarZ, z6);
                com.google.android.libraries.navigation.internal.aei.a aVar = this.f34868b;
                jn jnVar = jn.WORLD_ENCODING_LAT_LNG_E7;
                ag agVar = ((com.google.android.libraries.navigation.internal.rk.c) aVar).f34078a;
                t tVarB = agVar.b(edVar, jnVar);
                tVarB.o(new b(this, zVarZ, pVar));
                agVar.k(tVarB);
                if (z7) {
                    c cVar = new c();
                    synchronized (tVarB) {
                        try {
                            if (!((bc) tVarB).f30396g && ((bc) tVarB).f30395d) {
                                ((bc) tVarB).f30394c.c((bc) tVarB);
                            }
                            ((bc) tVarB).f30394c.f30577a.put(tVarB, cVar);
                            ((com.google.android.libraries.navigation.internal.ow.ah) ((bc) tVarB)).f30311e.g();
                            ((bc) tVarB).f30396g = true;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                fVar = new f(this, tVarB, anVarI2, lVarC, lVar, anVar);
                synchronized (this) {
                    this.f34877k.t(pVar, fVar);
                }
            }
            return emVar.g();
        } catch (Throwable th2) {
            throw th2;
        }
        emVar.h(fVar);
    }

    @Override // com.google.android.libraries.navigation.internal.t.b
    public final synchronized r a() {
        md mdVar = this.f34877k;
        if (mdVar.A()) {
            return null;
        }
        return ((p) Collections.min(mdVar.x(), new d())).e();
    }

    @Override // com.google.android.libraries.navigation.internal.t.b
    public final void b() {
        com.google.android.libraries.navigation.internal.qj.c.f33751b.f();
        d(this.f34880n);
        int i7 = er.f39868d;
        this.f34880n = lr.f40142a;
        this.f34879m.J(0, 0);
        ((com.google.android.libraries.navigation.internal.rk.c) this.f34868b).f34078a.j(null);
    }

    public final synchronized void c(com.google.android.libraries.navigation.internal.t.a aVar) {
        Map.Entry entry;
        try {
            Iterator it = this.f34877k.u().iterator();
            do {
                if (!it.hasNext()) {
                    entry = null;
                    break;
                }
                entry = (Map.Entry) it.next();
            } while (entry.getValue() != aVar);
            if (entry != null) {
                ((e) entry.getValue()).a();
                this.f34877k.C(entry.getKey(), entry.getValue());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.t.b
    public final synchronized void d(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            c((com.google.android.libraries.navigation.internal.t.a) it.next());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.t.b
    public final void e(p pVar) {
        af afVarD;
        com.google.android.libraries.navigation.internal.qj.c.f33751b.f();
        z zVarZ = z.z(pVar.e());
        boolean zG = com.google.android.libraries.geo.mapcore.api.model.j.g(pVar.c());
        ag agVar = ((com.google.android.libraries.navigation.internal.rk.c) this.f34868b).f34078a;
        if (zG) {
            afVarD = agVar.c(pVar.c(), zVarZ.b(), zVarZ.d());
        } else {
            pVar.f();
            afVarD = agVar.d(zVarZ);
        }
        agVar.j(afVarD);
        if (zVarZ.equals(this.f34879m)) {
            return;
        }
        this.f34879m.U(zVarZ);
        this.f34880n = j(er.q(pVar), this.f34880n, true);
    }

    @Override // com.google.android.libraries.navigation.internal.t.b
    public final synchronized void f(p pVar, Rect rect) {
        if (pVar == null) {
            try {
                md mdVar = this.f34877k;
                pVar = !mdVar.A() ? (p) mdVar.x().iterator().next() : p.f29444f;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (pVar.d() == com.google.android.libraries.navigation.internal.np.s.NAMED_STYLE) {
            pVar = p.f29444f;
        }
        com.google.android.libraries.navigation.internal.np.s sVarD = pVar.d();
        pVar.n();
        Bitmap bitmapI = i(sVarD, pVar.b());
        int width = bitmapI.getWidth();
        int i7 = (-width) / 2;
        rect.set(i7, -bitmapI.getHeight(), width + i7, 0);
    }

    @Override // com.google.android.libraries.navigation.internal.t.b
    public final synchronized er g(Iterable iterable, Iterable iterable2) {
        return j(iterable, iterable2, false);
    }
}

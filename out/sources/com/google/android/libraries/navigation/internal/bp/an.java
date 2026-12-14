package com.google.android.libraries.navigation.internal.bp;

import android.graphics.Rect;
import com.google.android.libraries.navigation.internal.ace.jn;
import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.aco.fe;
import com.google.android.libraries.navigation.internal.aco.ff;
import com.google.android.libraries.navigation.internal.cr.bw;
import com.google.android.libraries.navigation.internal.cs.ax;
import com.google.android.libraries.navigation.internal.ow.di;
import com.google.android.libraries.navigation.internal.ya.aw;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.fs;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.yc.lw;
import com.google.android.libraries.navigation.internal.yc.nj;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class an {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.br.g f20607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final er f20608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.br.ab f20609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final er f20610d;

    public an(com.google.android.libraries.navigation.internal.br.g gVar, er erVar, com.google.android.libraries.navigation.internal.br.ab abVar, er erVar2) {
        this.f20607a = gVar;
        this.f20608b = erVar;
        this.f20609c = abVar;
        this.f20610d = erVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.google.android.libraries.navigation.internal.nx.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v2, types: [com.google.android.libraries.navigation.internal.nx.b, java.lang.Object] */
    public final void a() {
        com.google.android.libraries.navigation.internal.br.g gVar = this.f20607a;
        gVar.c();
        final com.google.android.libraries.navigation.internal.br.t tVar = gVar.f20815c;
        if (tVar != null) {
            tVar.f20852b.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.br.p
                @Override // java.lang.Runnable
                public final void run() {
                    tVar.a();
                }
            });
        }
        gVar.f20819g = false;
        er erVar = this.f20608b;
        int size = erVar.size();
        for (int i7 = 0; i7 < size; i7++) {
            com.google.android.libraries.navigation.internal.br.at atVar = (com.google.android.libraries.navigation.internal.br.at) erVar.get(i7);
            atVar.g();
            er erVarD = atVar.d();
            int i8 = ((lr) erVarD).f40144c;
            for (int i9 = 0; i9 < i8; i9++) {
                ((aw) atVar.f20799s).f39454a.n((com.google.android.libraries.navigation.internal.oc.j) erVarD.get(i9));
            }
            atVar.f20781a.c();
        }
        com.google.android.libraries.navigation.internal.br.ab abVar = this.f20609c;
        if (abVar != null) {
            abVar.f20745b = lw.f40155b;
            abVar.a();
            com.google.android.libraries.navigation.internal.oc.j jVar = abVar.f20748e;
            abVar.f20748e = null;
            if (jVar != null) {
                ((aw) abVar.f20749f).f39454a.n(jVar);
            }
        }
        er erVar2 = this.f20610d;
        int size2 = erVar2.size();
        for (int i10 = 0; i10 < size2; i10++) {
            ((com.google.android.libraries.navigation.internal.br.l) erVar2.get(i10)).a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        com.google.android.libraries.navigation.internal.br.g gVar = this.f20607a;
        com.google.android.libraries.navigation.internal.br.u uVar = gVar.f20817e;
        if (uVar != null) {
            uVar.f20866a.d().e(uVar.f20869d);
            uVar.f20866a.d().e(uVar.f20870e);
            com.google.android.libraries.navigation.internal.br.u uVar2 = gVar.f20817e;
            uVar2.f20866a.d().c(uVar2.f20869d);
            uVar2.f20866a.d().c(uVar2.f20870e);
            uVar2.f20866a.e().k(uVar2.f20867b);
            uVar2.f20866a.e().k(uVar2.f20868c);
        }
        gVar.f20814b = true;
        synchronized (gVar.f20816d) {
            try {
                gVar.b();
                com.google.android.libraries.navigation.internal.cs.at atVar = gVar.f20820h;
                if (atVar != null) {
                    atVar.h();
                    gVar.f20820h = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        er erVar = this.f20608b;
        int size = erVar.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((com.google.android.libraries.navigation.internal.br.at) erVar.get(i7)).f();
        }
        com.google.android.libraries.navigation.internal.br.ab abVar = this.f20609c;
        if (abVar != null) {
            abVar.f20745b = lw.f40155b;
            abVar.a();
            abVar.f20746c.e();
            er erVar2 = abVar.f20756m;
            int i8 = ((lr) erVar2).f40144c;
            for (int i9 = 0; i9 < i8; i9++) {
                com.google.android.libraries.navigation.internal.nu.p pVar = (com.google.android.libraries.navigation.internal.nu.p) erVar2.get(i9);
                abVar.f20752i.e(pVar);
                abVar.f20752i.c(pVar);
            }
            abVar.f20756m = lr.f40142a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4, types: [com.google.android.libraries.navigation.internal.nx.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v10, types: [com.google.android.libraries.navigation.internal.nx.b, java.lang.Object] */
    public final void c() {
        com.google.android.libraries.navigation.internal.cs.u uVar;
        er erVarO;
        com.google.android.libraries.navigation.internal.br.g gVar = this.f20607a;
        final com.google.android.libraries.navigation.internal.br.t tVar = gVar.f20815c;
        if (tVar != null) {
            tVar.f20852b.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.br.r
                @Override // java.lang.Runnable
                public final void run() {
                    t tVar2 = tVar;
                    tVar2.a();
                    while (tVar2.f20855e.size() < 3 && tVar2.d()) {
                    }
                    if (tVar2.e()) {
                        tVar2.c();
                    }
                }
            });
        }
        gVar.f20819g = true;
        synchronized (gVar.f20816d) {
            gVar.c();
            gVar.a();
        }
        er erVar = this.f20608b;
        int size = erVar.size();
        for (int i7 = 0; i7 < size; i7++) {
            com.google.android.libraries.navigation.internal.br.at atVar = (com.google.android.libraries.navigation.internal.br.at) erVar.get(i7);
            atVar.e();
            er erVarD = atVar.d();
            int i8 = ((lr) erVarD).f40144c;
            for (int i9 = 0; i9 < i8; i9++) {
                ((aw) atVar.f20799s).f39454a.i((com.google.android.libraries.navigation.internal.oc.j) erVarD.get(i9));
            }
            bw bwVar = atVar.f20781a;
            synchronized (bwVar) {
                erVarO = er.o(bwVar.f21723c);
                bwVar.f21723c.clear();
            }
            int size2 = erVarO.size();
            for (int i10 = 0; i10 < size2; i10++) {
                ((com.google.android.libraries.navigation.internal.oc.k) erVarO.get(i10)).c();
            }
            synchronized (bwVar) {
                bwVar.f21724d.addAll(erVarO);
            }
        }
        com.google.android.libraries.navigation.internal.br.ab abVar = this.f20609c;
        if (abVar != null) {
            ev evVar = new ev();
            List<ej> list = abVar.f20757n;
            int size3 = list.size();
            int i11 = 0;
            for (ej ejVar : list) {
                if (i11 == size3) {
                    break;
                }
                fe feVar = (ejVar.f13731c == 22 ? (ff) ejVar.f13732d : ff.f13822a).f13833k;
                if (feVar == null) {
                    feVar = fe.f13816a;
                }
                com.google.android.libraries.geo.mapcore.api.model.ak akVarK = com.google.android.libraries.geo.mapcore.api.model.ak.k(feVar.f13819c == 1 ? (com.google.android.libraries.navigation.internal.aco.ab) feVar.f13820d : com.google.android.libraries.navigation.internal.aco.ab.f13331a);
                if (abVar.c(ejVar)) {
                    evVar.e(ejVar, new com.google.android.libraries.navigation.internal.cs.u(akVarK));
                    i11++;
                }
            }
            abVar.f20745b = evVar.d();
            fs fsVar = new fs();
            nj njVarListIterator = abVar.f20745b.keySet().listIterator();
            while (njVarListIterator.hasNext()) {
                fsVar.k(com.google.android.libraries.navigation.internal.bu.l.c((ej) njVarListIterator.next()));
            }
            com.google.android.libraries.navigation.internal.oc.j jVarC = com.google.android.libraries.navigation.internal.oc.j.c(com.google.android.libraries.navigation.internal.cs.u.a(fsVar.i()));
            ((aw) abVar.f20749f).f39454a.i(jVarC);
            abVar.f20748e = jVarC;
            abVar.a();
            em emVar = new em();
            for (ej ejVar2 : abVar.f20757n) {
                if (abVar.c(ejVar2) && (uVar = (com.google.android.libraries.navigation.internal.cs.u) abVar.f20745b.get(ejVar2)) != null) {
                    er erVar2 = lr.f40142a;
                    ax axVar = new ax(true, uVar, erVar2, new com.google.android.libraries.navigation.internal.cs.ao(new Rect(), erVar2), com.google.android.libraries.navigation.internal.cs.p.f22091a);
                    fe feVar2 = (ejVar2.f13731c == 22 ? (ff) ejVar2.f13732d : ff.f13822a).f13833k;
                    if (feVar2 == null) {
                        feVar2 = fe.f13816a;
                    }
                    int iA = com.google.android.libraries.navigation.internal.cs.t.a(ejVar2, com.google.android.libraries.navigation.internal.bt.e.b(feVar2, abVar.f20753j).f21236c, false);
                    if (abVar.f20760q) {
                        com.google.android.libraries.navigation.internal.nt.c cVarB = abVar.f20746c.b();
                        if (cVarB != null && abVar.b(cVarB, ejVar2)) {
                            com.google.android.libraries.navigation.internal.cz.a aVar = new com.google.android.libraries.navigation.internal.cz.a() { // from class: com.google.android.libraries.navigation.internal.br.w
                            };
                            com.google.android.libraries.navigation.internal.pt.aj ajVarJ = com.google.android.libraries.navigation.internal.pt.ak.j();
                            ajVarJ.d(((com.google.android.libraries.navigation.internal.nt.b) cVarB).d());
                            ((com.google.android.libraries.navigation.internal.pt.c) ajVarJ).f32860a = axVar;
                            ajVarJ.h(com.google.android.libraries.navigation.internal.pt.af.JAMCIDENTS);
                            ajVarJ.f(iA);
                            er erVar3 = com.google.android.libraries.navigation.internal.cs.ah.f21897b;
                            ajVarJ.g(erVar3);
                            ajVarJ.e((com.google.android.libraries.navigation.internal.ace.b) erVar3.get(0));
                            com.google.android.libraries.navigation.internal.pt.ak akVarI = ajVarJ.i();
                            com.google.android.libraries.navigation.internal.pt.al alVar = abVar.f20750g;
                            com.google.android.libraries.navigation.internal.ya.ar.q(alVar);
                            com.google.android.libraries.navigation.internal.ya.ar.q(null);
                            emVar.h(new com.google.android.libraries.navigation.internal.pt.aw(alVar, akVarI, null, aVar));
                        }
                    } else {
                        com.google.android.libraries.navigation.internal.nt.c cVarC = abVar.f20746c.c();
                        if (cVarC != null && abVar.b(cVarC, ejVar2)) {
                            com.google.android.libraries.navigation.internal.ow.ab abVarL = ((di) abVar.f20754k).l(((com.google.android.libraries.navigation.internal.nt.a) cVarC).e(), jn.WORLD_ENCODING_LAT_LNG_E7);
                            abVarL.o(new com.google.android.libraries.navigation.internal.br.y(abVar, ejVar2, abVarL));
                            com.google.android.libraries.navigation.internal.pt.f fVarG = com.google.android.libraries.navigation.internal.pt.g.g();
                            fVarG.b(abVarL);
                            ((com.google.android.libraries.navigation.internal.pt.a) fVarG).f32783a = axVar;
                            fVarG.e(com.google.android.libraries.navigation.internal.pt.af.JAMCIDENTS);
                            fVarG.c(iA);
                            fVarG.d(com.google.android.libraries.navigation.internal.cs.ah.f21897b);
                            emVar.h(new com.google.android.libraries.navigation.internal.pt.av(abVar.f20755l, fVarG.f()));
                        }
                    }
                }
            }
            abVar.f20747d = emVar.g();
            er erVar4 = abVar.f20747d;
            int i12 = ((lr) erVar4).f40144c;
            for (int i13 = 0; i13 < i12; i13++) {
                ((com.google.android.libraries.navigation.internal.pt.ax) erVar4.get(i13)).f();
            }
        }
        er erVar5 = this.f20610d;
        int size4 = erVar5.size();
        for (int i14 = 0; i14 < size4; i14++) {
            ((com.google.android.libraries.navigation.internal.br.l) erVar5.get(i14)).b();
        }
    }
}

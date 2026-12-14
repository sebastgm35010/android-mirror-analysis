package com.google.android.libraries.navigation.internal.pl;

import androidx.tracing.Trace;
import com.google.android.libraries.geo.mapcore.api.model.aw;
import com.google.android.libraries.geo.mapcore.api.model.ba;
import com.google.android.libraries.geo.mapcore.renderer.ax;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.adh.bh;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.afc.ha;
import com.google.android.libraries.navigation.internal.afc.hc;
import com.google.android.libraries.navigation.internal.nu.ag;
import com.google.android.libraries.navigation.internal.ps.bx;
import com.google.android.libraries.navigation.internal.ps.ca;
import com.google.android.libraries.navigation.internal.ps.cm;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.ya.as;
import com.google.android.libraries.navigation.internal.ya.br;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends x implements com.google.android.libraries.navigation.internal.pa.p {
    private static final aw P = aw.a();
    private final ag Q;
    private com.google.android.libraries.navigation.internal.pa.o R;
    private volatile com.google.android.libraries.navigation.internal.pq.f S;
    private com.google.android.libraries.navigation.internal.pa.k T;
    private final Object U;
    private final List V;
    private final br W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final as f31977a;

    public i(ax axVar, com.google.android.libraries.navigation.internal.oj.t tVar, aw awVar, ca caVar, com.google.android.libraries.navigation.internal.qe.k kVar, com.google.android.libraries.navigation.internal.po.j jVar, k kVar2, com.google.android.libraries.navigation.internal.pn.d dVar, com.google.android.libraries.navigation.internal.mb.b bVar, ScheduledExecutorService scheduledExecutorService, com.google.android.libraries.navigation.internal.ql.f fVar, com.google.android.libraries.navigation.internal.oo.f fVar2, cm cmVar, int i7, ag agVar, com.google.android.libraries.navigation.internal.qb.a aVar, ba baVar, boolean z6, com.google.android.libraries.navigation.internal.aei.a aVar2, boolean z7, br brVar) {
        super(axVar, tVar, awVar, caVar, kVar, jVar, kVar2, dVar, bVar, scheduledExecutorService, fVar, new h(fVar2, cmVar, brVar), null, null, i7, true, 256, false, true, null, aVar, baVar, z6, aVar2, false, false, null, com.google.android.libraries.navigation.internal.ya.a.f39427a);
        this.S = null;
        this.U = new Object();
        this.V = new ArrayList();
        this.f31977a = new as() { // from class: com.google.android.libraries.navigation.internal.pl.g
            @Override // com.google.android.libraries.navigation.internal.ya.as
            public final boolean a(Object obj) {
                return this.f31973a.r((ed) obj);
            }
        };
        this.Q = agVar;
        this.W = brVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pa.p
    public final void b(com.google.android.libraries.navigation.internal.pa.k kVar) {
        if (this.R == null) {
            return;
        }
        synchronized (this.U) {
            this.T = kVar;
            com.google.android.libraries.navigation.internal.pa.o oVar = this.R;
            synchronized (oVar.f30994c) {
                oVar.f30993b = kVar;
            }
            oVar.f30992a = true;
        }
        this.B.o();
    }

    @Override // com.google.android.libraries.navigation.internal.pl.x
    public final x g(ca caVar, com.google.android.libraries.navigation.internal.qe.k kVar) {
        com.google.android.libraries.navigation.internal.pa.k kVar2;
        com.google.android.libraries.navigation.internal.po.j jVarC = this.f32052g.c(caVar, kVar);
        h hVar = (h) this.f32067v;
        com.google.android.libraries.navigation.internal.oo.f fVar = hVar.f31974a;
        cm cmVar = hVar.f31975b;
        int i7 = this.f32054i;
        ag agVar = this.Q;
        k kVar3 = this.A;
        com.google.android.libraries.navigation.internal.qb.a aVar = this.O;
        com.google.android.libraries.navigation.internal.pn.d dVar = this.E;
        ba baVar = this.H;
        ax axVar = this.B;
        com.google.android.libraries.navigation.internal.mb.b bVar = this.f32056k;
        boolean z6 = this.K;
        i iVar = new i(axVar, this.I, this.f32049d, caVar, kVar, jVarC, kVar3, dVar, bVar, this.D, this.f32051f, fVar, cmVar, i7, agVar, aVar, baVar, z6, this.L, false, this.W);
        synchronized (this.U) {
            kVar2 = this.T;
        }
        if (kVar2 == null) {
            return iVar;
        }
        iVar.x();
        iVar.b(kVar2);
        return iVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pl.x, com.google.android.libraries.navigation.internal.pl.d
    public final void k() {
        super.k();
        this.Q.e(this.f31977a);
    }

    @Override // com.google.android.libraries.navigation.internal.pl.x, com.google.android.libraries.navigation.internal.pl.d
    public final void l() {
        super.l();
        this.Q.i(this.f31977a);
    }

    @Override // com.google.android.libraries.navigation.internal.pl.x, com.google.android.libraries.navigation.internal.pl.d
    public final void m(com.google.android.libraries.navigation.internal.pz.f fVar, boolean z6) {
        if (n(fVar)) {
            super.m(fVar, z6);
            this.S = null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pl.x
    protected final com.google.android.libraries.navigation.internal.pq.e o(bx bxVar, long j7, com.google.android.libraries.navigation.internal.pq.f fVar) {
        com.google.android.libraries.navigation.internal.pq.e eVarO = super.o(bxVar, j7, fVar);
        if (eVarO != null) {
            return eVarO;
        }
        if (this.S == null && fVar != null) {
            this.S = new com.google.android.libraries.navigation.internal.pq.b(P, fVar.c(), fVar.d(), fVar.b(), fVar.e(), null);
        }
        return this.f32052g.d(bxVar, j7, this.S);
    }

    @Override // com.google.android.libraries.navigation.internal.pl.x
    protected final void p(com.google.android.libraries.navigation.internal.oo.d dVar) {
        this.R = (com.google.android.libraries.navigation.internal.pa.o) dVar;
        super.p(dVar);
    }

    @Override // com.google.android.libraries.navigation.internal.pl.x
    protected final boolean q(List list, int i7, com.google.android.libraries.geo.mapcore.api.model.z zVar, long j7, Set set) {
        com.google.android.libraries.navigation.internal.pb.c cVarA;
        this.V.clear();
        com.google.android.libraries.navigation.internal.pa.o oVar = this.R;
        if (oVar != null) {
            List list2 = this.V;
            synchronized (oVar.f30995d) {
                list2.clear();
                list2.addAll(oVar.f30995d.f30988c);
            }
        }
        list.addAll(this.V);
        boolean zQ = super.q(list, i7, zVar, j7, set);
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("IndoorTileOverlay.updateFocusForGLTiles");
        try {
            synchronized (this.U) {
                try {
                    if (this.T != null) {
                        synchronized (this.U) {
                            com.google.android.libraries.navigation.internal.pa.k kVar = this.T;
                            cVarA = kVar.a(kVar.f30982a);
                        }
                        ha haVar = new ha((hc) set);
                        while (haVar.hasNext()) {
                            com.google.android.libraries.navigation.internal.pq.d dVar = (com.google.android.libraries.navigation.internal.pq.d) haVar.next();
                            com.google.android.libraries.navigation.internal.pb.d dVar2 = dVar.a().f32588d;
                            if (dVar2 != null) {
                                ((com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.ab) dVar).u(cVarA == null ? false : cVarA.a().equals(dVar2.f31051b));
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (dVarB != null) {
                Trace.endSection();
            }
            return zQ;
        } catch (Throwable th2) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    final /* synthetic */ boolean r(ed edVar) {
        com.google.android.libraries.navigation.internal.pa.k kVar;
        bh bhVar = com.google.android.libraries.navigation.internal.ace.bh.W;
        bh bhVarS = bi.s(bhVar);
        edVar.h(bhVarS);
        if (!edVar.A.n(bhVarS.f15126d) || com.google.android.libraries.navigation.internal.acj.w.a(com.google.android.libraries.navigation.internal.qk.a.d(edVar).f13034c) == 3) {
            return false;
        }
        bh bhVarS2 = bi.s(bhVar);
        edVar.h(bhVarS2);
        Object objK = edVar.A.k(bhVarS2.f15126d);
        Iterator it = ((com.google.android.libraries.navigation.internal.abv.j) (objK == null ? bhVarS2.f15124b : bhVarS2.c(objK))).f11153b.iterator();
        while (it.hasNext()) {
            com.google.android.libraries.geo.mapcore.api.model.i iVarA = com.google.android.libraries.geo.mapcore.api.model.i.a(((com.google.android.libraries.navigation.internal.abv.h) it.next()).f11149c);
            synchronized (this.U) {
                kVar = this.T;
            }
            if (kVar != null && iVarA != null) {
                Iterator it2 = kVar.f30984c.iterator();
                while (it2.hasNext()) {
                    com.google.android.libraries.navigation.internal.pb.c cVarA = kVar.a(((com.google.android.libraries.navigation.internal.pb.b) it2.next()).f31040b);
                    if (cVarA != null && am.a(iVarA, cVarA.a())) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.pl.x
    protected final void s(Set set) {
        com.google.android.libraries.navigation.internal.pa.o oVar = this.R;
        if (oVar == null) {
            return;
        }
        synchronized (oVar.f30995d) {
            set.clear();
            set.addAll(oVar.f30995d.f30989d);
        }
    }
}

package com.google.android.libraries.navigation.internal.sa;

import com.google.android.libraries.navigation.internal.aef.ez;
import com.google.android.libraries.navigation.internal.bs.cf;
import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.fv;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements com.google.android.libraries.navigation.internal.ru.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f35029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hi.d f35030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final as f35031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final aw f35032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ak f35033e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final am f35034f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gk.d f35035g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.jp.n f35036h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final l f35037i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Executor f35038j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.az.a f35039k;

    public h(com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.az.a aVar, com.google.android.libraries.navigation.internal.jp.n nVar, as asVar, aw awVar, ak akVar, am amVar, l lVar, com.google.android.libraries.navigation.internal.gk.d dVar2, Executor executor) {
        this.f35029a = eVar;
        this.f35030b = dVar;
        this.f35039k = aVar;
        this.f35036h = nVar;
        this.f35031c = asVar;
        this.f35032d = awVar;
        this.f35033e = akVar;
        this.f35034f = amVar;
        this.f35037i = lVar;
        this.f35035g = dVar2;
        this.f35038j = executor;
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void a(com.google.android.libraries.navigation.internal.ru.c cVar) {
        fv fvVar = new fv();
        com.google.android.libraries.navigation.internal.io.ap apVar = com.google.android.libraries.navigation.internal.io.ap.NAVIGATION_INTERNAL;
        fvVar.b(com.google.android.libraries.navigation.internal.dd.d.class, new j(0, com.google.android.libraries.navigation.internal.dd.d.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.rw.e.class, new j(1, com.google.android.libraries.navigation.internal.rw.e.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.rw.j.class, new j(2, com.google.android.libraries.navigation.internal.rw.j.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.sb.g.class, new j(3, com.google.android.libraries.navigation.internal.sb.g.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.rl.h.class, new j(4, com.google.android.libraries.navigation.internal.rl.h.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.sb.h.class, new j(5, com.google.android.libraries.navigation.internal.sb.h.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.rw.p.class, new j(6, com.google.android.libraries.navigation.internal.rw.p.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.rx.e.class, new j(7, com.google.android.libraries.navigation.internal.rx.e.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.rw.i.class, new j(8, com.google.android.libraries.navigation.internal.rw.i.class, this, apVar));
        this.f35029a.c(this, fvVar.a());
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void b(boolean z6) {
        this.f35029a.e(this);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x007b  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void c(com.google.android.libraries.navigation.internal.sn.p pVar) {
        boolean zE;
        cf cfVarH = cg.L().h(pVar.f35887a.d().t());
        com.google.android.libraries.navigation.internal.bs.q qVar = (com.google.android.libraries.navigation.internal.bs.q) cfVarH;
        qVar.f21142a = pVar.f35887a.e();
        qVar.f21143b = pVar.f35887a.c();
        qVar.f21146e = pVar.f35887a.e();
        cfVarH.A(true);
        cg cgVarI = cfVarH.I();
        em emVar = new em();
        emVar.h(cgVarI);
        if ((pVar instanceof com.google.android.libraries.navigation.internal.sn.o) || (pVar instanceof com.google.android.libraries.navigation.internal.sn.n)) {
            er erVarE = pVar.f35888b.f34054b.E();
            int size = erVarE.size();
            int i7 = 0;
            while (i7 < size) {
                cg cgVar = (cg) erVarE.get(i7);
                if (cgVar.V() && cgVarI.V()) {
                    com.google.android.libraries.geo.mapcore.api.model.j jVarM = cgVar.m();
                    com.google.android.libraries.geo.mapcore.api.model.j jVar = ((com.google.android.libraries.navigation.internal.bs.r) cgVarI).f21169c;
                    if (jVar == null || jVarM.f3756c != jVar.f3756c) {
                        zE = com.google.android.libraries.geo.mapcore.api.model.r.e(cgVar.n(), ((com.google.android.libraries.navigation.internal.bs.r) cgVarI).f21170d);
                    } else {
                        zE = true;
                    }
                } else {
                    zE = com.google.android.libraries.geo.mapcore.api.model.r.e(cgVar.n(), ((com.google.android.libraries.navigation.internal.bs.r) cgVarI).f21170d);
                }
                i7++;
                if (zE) {
                    this.f35029a.a(new com.google.android.libraries.navigation.internal.rw.m(pVar));
                    return;
                }
            }
            com.google.android.libraries.navigation.internal.bs.bd bdVar = pVar.f35888b.f34054b;
            for (int iMax = Math.max(1, bdVar.n() - 8); iMax < bdVar.n(); iMax++) {
                emVar.h(bdVar.z(iMax));
            }
        }
        com.google.android.libraries.navigation.internal.rg.b bVar = pVar.f35888b;
        final l lVar = this.f35037i;
        final er erVarG = emVar.g();
        com.google.android.libraries.navigation.internal.io.ap.NAVIGATION_INTERNAL.f();
        lVar.f35058b.c();
        final com.google.android.libraries.navigation.internal.adh.x xVarD = lVar.f35064h.d();
        final com.google.android.libraries.navigation.internal.di.o oVarB = ((com.google.android.libraries.navigation.internal.dd.a) lVar.f35057a.a()).b();
        com.google.android.libraries.navigation.internal.ze.bh bhVarA = oVarB == null ? lVar.f35063g.a() : com.google.android.libraries.navigation.internal.ze.ax.g(oVarB);
        final com.google.android.libraries.navigation.internal.bs.bd bdVar2 = bVar.f34054b;
        com.google.android.libraries.navigation.internal.ze.ax.m(com.google.android.libraries.navigation.internal.ze.j.i(bhVarA, new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.sa.k
            @Override // com.google.android.libraries.navigation.internal.ze.t
            public final com.google.android.libraries.navigation.internal.ze.bh a(Object obj) {
                l lVar2 = lVar;
                boolean zA = lVar2.f35059c.a().a();
                return lVar2.f35060d.a(oVarB, erVarG, bdVar2, xVarD, zA, lVar2.f35061e.c(true));
            }
        }, lVar.f35062f), new g(this, pVar), this.f35038j);
    }

    final void d(boolean z6) {
        com.google.android.libraries.navigation.internal.io.ap.NAVIGATION_INTERNAL.f();
        if (this.f35034f.l()) {
            this.f35033e.a(new com.google.android.libraries.navigation.internal.sn.q());
        }
    }

    public final void e(com.google.android.libraries.navigation.internal.rl.h hVar) {
        if (hVar.f() != null) {
            String str = hVar.f().f26945e;
            if (hVar.h() && str != null) {
                this.f35036h.m(ez.SEARCH, str);
            }
        }
        com.google.android.libraries.navigation.internal.sn.m mVarD = this.f35034f.d();
        com.google.android.libraries.navigation.internal.ya.ar.q(mVarD);
        com.google.android.libraries.navigation.internal.sn.o oVar = new com.google.android.libraries.navigation.internal.sn.o(hVar, mVarD.c());
        c(oVar);
        this.f35033e.a(oVar);
    }

    public final boolean f() {
        return com.google.android.libraries.navigation.internal.az.a.b().a();
    }
}

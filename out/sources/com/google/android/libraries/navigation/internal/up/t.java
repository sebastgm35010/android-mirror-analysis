package com.google.android.libraries.navigation.internal.up;

import android.content.Context;
import com.google.android.libraries.navigation.internal.aco.dm;
import com.google.android.libraries.navigation.internal.acr.w;
import com.google.android.libraries.navigation.internal.acr.y;
import com.google.android.libraries.navigation.internal.ju.ab;
import com.google.android.libraries.navigation.internal.mk.at;
import com.google.android.libraries.navigation.internal.sn.x;
import com.google.android.libraries.navigation.internal.tz.aa;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ys.cf;
import com.google.android.libraries.navigation.internal.ze.bl;
import j$.time.Duration;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class t extends aa<x> implements com.google.android.libraries.navigation.internal.uq.d {
    protected static final int B = w.f14701f;
    protected static final int C = w.f14699d;
    private static final long D = Duration.ofSeconds(45).toMillis();
    public final com.google.android.libraries.navigation.internal.rt.a A;
    private final com.google.android.libraries.navigation.internal.hi.d E;
    private boolean F;
    private y G;
    private com.google.android.libraries.navigation.internal.uq.c H;
    private com.google.android.libraries.navigation.internal.uq.c I;
    private final com.google.android.libraries.navigation.internal.aei.a J;
    private final com.google.android.libraries.navigation.internal.qh.h K;
    private final com.google.android.libraries.navigation.internal.eg.h L;
    private final com.google.android.libraries.navigation.internal.eg.k M;
    private boolean N;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected final at f37734y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f37735z;

    static {
        Duration.ofSeconds(5L).toMillis();
    }

    protected t(com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.rp.d dVar, com.google.android.libraries.navigation.internal.rr.h hVar, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.jp.n nVar, com.google.android.libraries.navigation.internal.jp.h hVar2, bl blVar, Executor executor, com.google.android.libraries.navigation.internal.tx.m mVar, at atVar, com.google.android.libraries.navigation.internal.rt.a aVar, com.google.android.libraries.navigation.internal.gk.d dVar2, com.google.android.libraries.navigation.internal.hi.d dVar3, com.google.android.libraries.navigation.internal.cq.a aVar2, com.google.android.libraries.navigation.internal.aei.a aVar3, com.google.android.libraries.navigation.internal.qh.h hVar3, com.google.android.libraries.navigation.internal.eg.h hVar4, com.google.android.libraries.navigation.internal.eg.k kVar, Context context, x xVar) {
        super(xVar, context, eVar, dVar2, dVar, hVar, context.getResources(), bVar, nVar, hVar2, blVar, executor, mVar, D, aVar2);
        this.f37735z = 0L;
        this.G = y.UNKNOWN_INCIDENT_TYPE;
        this.N = false;
        this.f37734y = atVar;
        this.A = aVar;
        this.E = dVar3;
        this.J = aVar3;
        this.K = hVar3;
        this.L = hVar4;
        this.M = kVar;
    }

    private static ab ac(cf cfVar, com.google.android.libraries.navigation.internal.sx.d dVar) {
        com.google.android.libraries.navigation.internal.ju.y yVar = new com.google.android.libraries.navigation.internal.ju.y();
        yVar.f27003c = cfVar;
        com.google.android.libraries.navigation.internal.yt.i iVar = (com.google.android.libraries.navigation.internal.yt.i) com.google.android.libraries.navigation.internal.yt.l.f40919a.q();
        int i7 = com.google.android.libraries.navigation.internal.yt.k.f40917c;
        if (!iVar.f15117b.G()) {
            iVar.x();
        }
        com.google.android.libraries.navigation.internal.yt.l lVar = (com.google.android.libraries.navigation.internal.yt.l) iVar.f15117b;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        lVar.f40922c = i8;
        lVar.f40921b |= 1;
        yVar.e((com.google.android.libraries.navigation.internal.yt.l) iVar.v());
        yVar.d(dVar.z());
        return yVar.a();
    }

    @Override // com.google.android.libraries.navigation.internal.uq.d
    public com.google.android.libraries.navigation.internal.uq.c Y() {
        return this.H;
    }

    @Override // com.google.android.libraries.navigation.internal.uq.d
    public com.google.android.libraries.navigation.internal.uq.c Z() {
        return this.I;
    }

    @Override // com.google.android.libraries.navigation.internal.uq.d
    public Boolean aa() {
        return Boolean.valueOf(this.F);
    }

    protected final void ab(int i7, long j7, List list, boolean z6) {
        com.google.android.libraries.navigation.internal.mz.i.b();
        if (this.N) {
            return;
        }
        com.google.android.libraries.navigation.internal.aei.a aVar = this.J;
        an anVarI = com.google.android.libraries.navigation.internal.ya.a.f39427a;
        com.google.android.libraries.navigation.internal.di.o oVarB = ((com.google.android.libraries.navigation.internal.dd.a) aVar.a()).b();
        if (oVarB != null) {
            anVarI = an.i(Boolean.valueOf(oVarB.f22717o));
        }
        an anVar = anVarI;
        if (this.A != null) {
            this.N = true;
            this.f37734y.a(this);
            this.A.g(this.f37735z, this.G, i7, j7, list, z6, anVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.tz.y, com.google.android.libraries.navigation.internal.ua.d
    public com.google.android.libraries.navigation.internal.ua.d.c f() {
        return com.google.android.libraries.navigation.internal.ua.d.c.VOTABLE_INCIDENT;
    }

    @Override // com.google.android.libraries.navigation.internal.tz.aa
    protected final void g() {
        com.google.android.libraries.navigation.internal.sx.d dVar = ((x) this.f37200a).f35923b;
        dm dmVarM = dVar.m();
        if (dmVarM == null) {
            dmVarM = dm.INCIDENT_OTHER;
        }
        y yVarA = com.google.android.libraries.navigation.internal.sx.e.a(dmVarM);
        if (yVarA == null) {
            yVarA = y.UNKNOWN_INCIDENT_TYPE;
        }
        this.G = yVarA;
        final boolean zA = dVar.A();
        this.f37212m = zA ? dVar.p() : dVar.s();
        if (this.A != null) {
            long jB = dVar.b();
            this.f37735z = jB;
            if (this.A.e(jB)) {
                this.f37213n = null;
                Q(this.L.i(this.f37206g));
            } else {
                CharSequence charSequenceK = this.L.k(this.f37206g, dVar);
                if (Objects.equals(dVar.m(), dm.INCIDENT_SPEED_LIMIT)) {
                    this.F = true;
                    this.f37213n = dVar.s();
                    Q(new CharSequence[0]);
                } else {
                    com.google.android.libraries.navigation.internal.eg.a aVar = this.L.f23892b;
                    this.f37213n = charSequenceK;
                    com.google.android.libraries.navigation.internal.hi.d dVar2 = this.E;
                    com.google.android.libraries.navigation.internal.hi.r rVar = com.google.android.libraries.navigation.internal.hi.y.bR;
                    int iA = dVar2.a(rVar, 0);
                    if (iA < 3) {
                        Q(this.L.l(this.f37206g));
                        this.E.p(rVar, iA + 1);
                    } else {
                        Q(new CharSequence[0]);
                    }
                }
                final long jLongValue = ((Long) an.h(dVar.n()).e(0L)).longValue();
                final List listK = dVar.K();
                this.H = new o(this.f37734y, this.f37201b, ac(com.google.android.libraries.navigation.internal.adz.i.E, dVar), new p(this), com.google.android.libraries.navigation.internal.mu.j.c(this.L.h(this.f37206g)), com.google.android.libraries.navigation.internal.ef.c.f23742a, com.google.android.libraries.navigation.internal.ef.c.f23744c, new com.google.android.libraries.navigation.internal.uq.c.a() { // from class: com.google.android.libraries.navigation.internal.up.q
                    @Override // com.google.android.libraries.navigation.internal.uq.c.a
                    public final void a() {
                        this.f37725a.ab(t.B, 1 + jLongValue, listK, zA);
                    }
                }, new r(this));
                this.I = new o(this.f37734y, this.f37201b, ac(com.google.android.libraries.navigation.internal.adz.i.F, dVar), new p(this), com.google.android.libraries.navigation.internal.mu.j.c(this.L.j(this.f37206g)), com.google.android.libraries.navigation.internal.ef.c.f23743b, com.google.android.libraries.navigation.internal.ef.c.f23745d, new com.google.android.libraries.navigation.internal.uq.c.a() { // from class: com.google.android.libraries.navigation.internal.up.s
                    @Override // com.google.android.libraries.navigation.internal.uq.c.a
                    public final void a() {
                        this.f37730a.ab(t.C, jLongValue, listK, zA);
                    }
                }, new r(this));
            }
        }
        this.f37216q = ac(com.google.android.libraries.navigation.internal.adz.i.H, dVar);
        com.google.android.libraries.navigation.internal.tz.m mVarX = X();
        mVarX.f37177f = ac(com.google.android.libraries.navigation.internal.adz.i.G, dVar);
        J(mVarX.a());
    }
}

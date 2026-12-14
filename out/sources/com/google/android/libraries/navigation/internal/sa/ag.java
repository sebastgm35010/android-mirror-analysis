package com.google.android.libraries.navigation.internal.sa;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.util.LongSparseArray;
import androidx.tracing.Trace;
import com.google.android.libraries.geo.navcore.guider.jni.RouteGuiderJni;
import com.google.android.libraries.navigation.internal.abd.cq;
import com.google.android.libraries.navigation.internal.aco.dm;
import com.google.android.libraries.navigation.internal.aco.dv;
import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.aco.gq;
import com.google.android.libraries.navigation.internal.aco.gt;
import com.google.android.libraries.navigation.internal.aco.ie;
import com.google.android.libraries.navigation.internal.aco.ig;
import com.google.android.libraries.navigation.internal.aco.ih;
import com.google.android.libraries.navigation.internal.aco.ii;
import com.google.android.libraries.navigation.internal.aco.il;
import com.google.android.libraries.navigation.internal.aco.im;
import com.google.android.libraries.navigation.internal.aco.iz;
import com.google.android.libraries.navigation.internal.aco.je;
import com.google.android.libraries.navigation.internal.aco.kg;
import com.google.android.libraries.navigation.internal.aco.kl;
import com.google.android.libraries.navigation.internal.aco.ko;
import com.google.android.libraries.navigation.internal.aco.kr;
import com.google.android.libraries.navigation.internal.aco.ks;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.aef.eh;
import com.google.android.libraries.navigation.internal.aef.hp;
import com.google.android.libraries.navigation.internal.aef.hu;
import com.google.android.libraries.navigation.internal.aef.hx;
import com.google.android.libraries.navigation.internal.aef.id;
import com.google.android.libraries.navigation.internal.aef.in;
import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.fv;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class ag implements com.google.android.libraries.navigation.internal.ru.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f34897a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.sa.ag");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final long f34898b = TimeUnit.SECONDS.toMillis(10);
    public ae A;
    com.google.android.libraries.navigation.internal.bf.a B;
    public final Executor C;
    public final com.google.android.libraries.navigation.internal.sh.u D;
    public final Executor E;
    public final ad F;
    private final com.google.android.libraries.navigation.internal.aei.a G;
    private final Context H;
    private final com.google.android.libraries.geo.navcore.guidance.impl.v I;
    private final com.google.android.libraries.navigation.internal.dd.a J;
    private final Handler K;
    private final Runnable L;
    private final h N;
    private final bd O;
    private final com.google.android.libraries.navigation.internal.jp.n P;
    private com.google.android.libraries.navigation.internal.ze.bh Q;
    private final long S;
    private com.google.android.libraries.navigation.internal.adh.x T;
    private com.google.android.libraries.navigation.internal.bs.bd V;
    private BroadcastReceiver W;
    private BroadcastReceiver X;
    private final bi Y;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kc.b f34899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f34900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f34901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f34902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gk.q f34903g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final cq f34904h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f34905i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.au.k f34906j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.sh.x f34907k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.sc.ah f34908l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final am f34909m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ak f34910n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hi.d f34911o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final bk f34912p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f34913q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ze.bh f34914r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    boolean f34915s;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f34919w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f34920x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f34921y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.di.o f34922z;
    private com.google.android.libraries.navigation.internal.ze.bh R = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f34916t = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    long f34917u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f34918v = -1;
    private boolean U = false;
    private final aj M = null;

    public ag(Application application, com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.kc.b bVar, com.google.android.libraries.navigation.internal.mb.b bVar2, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.geo.navcore.guidance.impl.v vVar, com.google.android.libraries.navigation.internal.dd.a aVar2, n nVar, com.google.android.libraries.navigation.internal.gk.q qVar, cq cqVar, aj ajVar, final com.google.android.libraries.navigation.internal.rt.b bVar3, com.google.android.libraries.navigation.internal.au.k kVar, com.google.android.libraries.navigation.internal.sh.x xVar, com.google.android.libraries.navigation.internal.bz.a aVar3, com.google.android.libraries.navigation.internal.sc.ah ahVar, h hVar, am amVar, ak akVar, com.google.android.libraries.navigation.internal.hi.d dVar, bi biVar, com.google.android.libraries.navigation.internal.jp.n nVar2, bd bdVar, Executor executor, com.google.android.libraries.navigation.internal.aei.a aVar4, com.google.android.libraries.navigation.internal.sh.u uVar, Executor executor2) {
        this.G = aVar;
        this.f34899c = bVar;
        this.f34900d = bVar2;
        this.H = application;
        this.f34901e = eVar;
        this.I = vVar;
        this.J = aVar2;
        this.f34902f = nVar;
        this.f34903g = qVar;
        this.f34904h = cqVar;
        this.f34906j = kVar;
        this.f34907k = xVar;
        this.f34908l = ahVar;
        this.N = hVar;
        this.f34909m = amVar;
        this.f34910n = akVar;
        this.f34911o = dVar;
        this.Y = biVar;
        this.O = bdVar;
        this.P = nVar2;
        this.D = uVar;
        this.E = executor2;
        this.f34912p = new bk(eVar);
        this.f34919w = e(dVar, qVar);
        this.C = executor;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.S = timeUnit.toMillis(qVar.f25036a.aE);
        timeUnit.toMillis(qVar.f25036a.aJ);
        this.f34905i = aVar4;
        this.K = new Handler(Looper.getMainLooper());
        this.L = new Runnable() { // from class: com.google.android.libraries.navigation.internal.sa.p
            @Override // java.lang.Runnable
            public final void run() {
                com.google.android.libraries.navigation.internal.ye.j jVar = ag.f34897a;
                bVar3.b(true);
            }
        };
        this.F = new ad(this, aVar3);
    }

    private final void J() {
        this.f34918v = -1L;
        com.google.android.libraries.navigation.internal.ze.bh bhVar = this.R;
        if (bhVar == null || bhVar.isDone()) {
            return;
        }
        bhVar.cancel(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void K(com.google.android.libraries.navigation.internal.re.e eVar, com.google.android.libraries.navigation.internal.bs.bd bdVar) {
        com.google.android.libraries.navigation.internal.bs.bd bdVar2 = eVar.f34025d;
        if (bdVar2.f20977e.b() == bdVar.f20977e.b()) {
            for (int i7 = 0; i7 < bdVar.f20977e.b(); i7++) {
                bdVar2.f20977e.c(i7).f20930c = bdVar.f20977e.c(i7).f20930c;
            }
        }
        if (bdVar2.f20977e.b() == bdVar.f20977e.b()) {
            for (int i8 = 0; i8 < bdVar.f20977e.b(); i8++) {
                bdVar2.f20977e.c(i8).f20931d = bdVar.f20977e.c(i8).f20931d;
            }
        }
        em emVar = new em();
        if (bdVar2.f20986n.size() == bdVar.f20986n.size()) {
            for (int i9 = 0; i9 < bdVar2.f20986n.size(); i9++) {
                if (com.google.android.libraries.navigation.internal.ya.am.a(((cg) bdVar2.f20986n.get(i9)).Q(), ((cg) bdVar.f20986n.get(i9)).Q())) {
                    emVar.h((cg) bdVar2.f20986n.get(i9));
                } else {
                    emVar.h(((cg) bdVar2.f20986n.get(i9)).c().E(((cg) bdVar.f20986n.get(i9)).Q()).F(((cg) bdVar.f20986n.get(i9)).O()).I());
                }
            }
            bdVar2.f20986n = emVar.g();
        }
        this.f34900d.c();
    }

    private static boolean L(com.google.android.libraries.navigation.internal.sc.ae aeVar) {
        return aeVar.f35154b.k() && aeVar.f35154b.f().O == com.google.android.libraries.navigation.internal.bs.bc.OFFLINE;
    }

    public static int c(com.google.android.libraries.navigation.internal.bs.be beVar) {
        for (int i7 = 0; i7 < beVar.d(); i7++) {
            if (beVar.e(i7).T()) {
                return i7;
            }
        }
        return -1;
    }

    public static long d(com.google.android.libraries.navigation.internal.hi.d dVar, int i7) {
        String strI = dVar.i(com.google.android.libraries.navigation.internal.hi.y.G, "0");
        if (!"0".equals(strI)) {
            try {
                return (long) Math.ceil(i7 / Float.parseFloat(strI));
            } catch (NullPointerException | NumberFormatException unused) {
            }
        }
        return i7;
    }

    public static long e(com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.gk.q qVar) {
        return TimeUnit.SECONDS.toMillis(d(dVar, qVar.z()));
    }

    public static com.google.android.libraries.navigation.internal.sc.ae f(com.google.android.libraries.navigation.internal.sc.y yVar) {
        return com.google.android.libraries.navigation.internal.sc.ae.c(yVar.f35318a, yVar.f35319b, null, yVar.f35320c, yVar.f35321d, yVar.f35323f);
    }

    public final boolean A(long j7, com.google.android.libraries.navigation.internal.acv.ad adVar) {
        com.google.android.libraries.navigation.internal.re.e eVar;
        ad adVar2 = this.F;
        com.google.android.libraries.navigation.internal.re.e eVar2 = adVar2.f34891c;
        Iterator it = adVar2.f34890b.iterator();
        do {
            if (!it.hasNext()) {
                eVar = null;
                break;
            }
            eVar = (com.google.android.libraries.navigation.internal.re.e) it.next();
        } while (eVar.f34025d.W != j7);
        if (eVar == null || eVar2 == null) {
            return false;
        }
        if (adVar != null) {
            com.google.android.libraries.navigation.internal.jp.n nVar = this.P;
            com.google.android.libraries.navigation.internal.mb.b bVar = this.f34900d;
            double d7 = eVar2.d();
            RoundingMode roundingMode = RoundingMode.HALF_UP;
            nVar.e(new com.google.android.libraries.navigation.internal.jv.e(bVar, com.google.android.libraries.navigation.internal.yy.b.b(d7, roundingMode), com.google.android.libraries.navigation.internal.yy.b.b(eVar.d(), roundingMode), adVar));
        }
        this.f34901e.a(new com.google.android.libraries.navigation.internal.sk.b(eVar.f34025d, eVar2.d(), eVar.d(), adVar, this.f34900d.c()));
        I(eVar, false, adVar == null, com.google.android.libraries.navigation.internal.rc.v.f33987b);
        return true;
    }

    final /* synthetic */ com.google.android.libraries.navigation.internal.ze.bh E(com.google.android.libraries.navigation.internal.di.o oVar, com.google.android.libraries.navigation.internal.bs.bd bdVar, int i7, com.google.android.libraries.navigation.internal.adh.x xVar, boolean z6, boolean z7, EnumMap enumMap) {
        hx hxVarC = this.f34907k.c(true);
        com.google.android.libraries.navigation.internal.adh.x xVar2 = this.T;
        com.google.android.libraries.navigation.internal.sc.ah ahVar = this.f34908l;
        if (!ahVar.b()) {
            com.google.android.libraries.navigation.internal.sc.af afVar = ahVar.f35172c;
            id idVarF = afVar.f(oVar, bdVar, xVar2, xVar, z6, enumMap, hxVarC);
            com.google.android.libraries.navigation.internal.sc.n nVarA = afVar.f35161d.a(oVar, ((com.google.android.libraries.navigation.internal.kb.m) afVar.f35160c.a(com.google.android.libraries.navigation.internal.kd.ag.f27332b)).a(), ((com.google.android.libraries.navigation.internal.kb.m) afVar.f35160c.a(com.google.android.libraries.navigation.internal.kd.ag.f27331a)).a());
            nVarA.g(idVarF, com.google.android.libraries.navigation.internal.sc.af.e(oVar), z7, false);
            return nVarA.a();
        }
        com.google.android.libraries.navigation.internal.sc.a aVar = new com.google.android.libraries.navigation.internal.sc.a();
        aVar.f35121a = bdVar;
        aVar.f35122b = xVar;
        aVar.f35132l = xVar2;
        aVar.f35133m = enumMap;
        aVar.f35123c = oVar;
        aVar.f35130j = com.google.android.libraries.navigation.internal.sc.ak.f35191a;
        aVar.c(z6);
        aVar.f35124d = hxVarC;
        aVar.f35134n = Integer.valueOf(i7);
        aVar.b(z7);
        aVar.f35135o = Long.valueOf(com.google.android.libraries.navigation.internal.sc.ah.f35170a);
        return ahVar.f35175f.a(aVar.d());
    }

    public final void F() {
        ad adVar = this.F;
        com.google.android.libraries.geo.navcore.guidance.impl.v vVar = this.I;
        com.google.android.libraries.navigation.internal.sn.m mVarB = adVar.b();
        vVar.c(mVarB);
        this.f34910n.b();
        this.f34909m.i(mVarB);
    }

    public final void G(com.google.android.libraries.navigation.internal.bf.a aVar, boolean z6, boolean z7) {
        com.google.android.libraries.navigation.internal.ze.bh bhVarH;
        com.google.android.libraries.navigation.internal.io.ap.NAVIGATION_INTERNAL.f();
        com.google.android.libraries.navigation.internal.re.e eVar = this.F.f34891c;
        if (eVar == null) {
            return;
        }
        if (this.f34922z == null) {
            ((com.google.android.libraries.navigation.internal.ye.h) f34897a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1585)).p("Attempted to reroute but current location was unavailable.");
            return;
        }
        com.google.android.libraries.navigation.internal.bs.bd bdVar = this.V;
        com.google.android.libraries.navigation.internal.ze.bh bhVar = this.f34914r;
        boolean z8 = (bhVar == null || bhVar.isDone()) ? false : true;
        boolean z9 = eVar.f34025d.O == com.google.android.libraries.navigation.internal.bs.bc.OFFLINE;
        long jC = this.f34900d.c();
        long j7 = this.f34918v;
        boolean z10 = (bdVar == null || this.f34915s || y() || z9 || !((j7 > (-1L) ? 1 : (j7 == (-1L) ? 0 : -1)) == 0 || ((jC - j7) > f34898b ? 1 : ((jC - j7) == f34898b ? 0 : -1)) > 0)) ? false : true;
        boolean z11 = z9 || (z10 && (this.f34918v > (-1L) ? 1 : (this.f34918v == (-1L) ? 0 : -1)) != 0) || !(this.f34915s || aVar == null);
        boolean z12 = aVar == null;
        if (aVar != null) {
            com.google.android.libraries.navigation.internal.bf.a aVar2 = this.B;
            if (aVar2 == null) {
                this.B = aVar;
            } else {
                aVar2.f20461a.putAll(aVar.f20461a);
                aVar2.f20462b = false;
            }
        }
        boolean z13 = (z8 && !z10 && this.B == null) ? false : true;
        if (z10 || z13) {
            if (x() && z6 && (this.f34915s || this.f34916t)) {
                long j8 = this.f34917u;
                if (j8 == -1 || jC - j8 > this.S) {
                    r(com.google.android.libraries.navigation.internal.rs.b.DRING_DRING, (this.f34903g.f25036a.aG && this.f34911o.x(com.google.android.libraries.navigation.internal.hi.y.ca, false) && h() == com.google.android.libraries.navigation.internal.acv.al.WALK) ? this.H.getString(com.google.android.libraries.navigation.internal.ef.h.T) : "");
                    this.f34917u = jC;
                }
            }
            this.f34916t = this.f34915s;
            boolean z14 = !z12;
            this.f34909m.g(this.F.b(), z14);
            boolean z15 = z6;
            int i7 = com.google.android.libraries.geo.navcore.guidance.impl.am.f5249a;
            if (z15) {
                i7 = com.google.android.libraries.geo.navcore.guidance.impl.am.f5250b;
            } else if (z14) {
                i7 = com.google.android.libraries.geo.navcore.guidance.impl.am.f5251c;
            } else if (z7) {
                i7 = com.google.android.libraries.geo.navcore.guidance.impl.am.f5252d;
            }
            com.google.android.libraries.geo.navcore.guidance.impl.v vVar = this.I;
            com.google.android.libraries.geo.navcore.guidance.impl.f fVar = (com.google.android.libraries.geo.navcore.guidance.impl.f) com.google.android.libraries.geo.navcore.guidance.impl.h.f5293a.q();
            com.google.android.libraries.geo.navcore.guidance.impl.ak akVar = (com.google.android.libraries.geo.navcore.guidance.impl.ak) com.google.android.libraries.geo.navcore.guidance.impl.an.f5254a.q();
            if (!akVar.f15117b.G()) {
                akVar.x();
            }
            com.google.android.libraries.geo.navcore.guidance.impl.an anVar = (com.google.android.libraries.geo.navcore.guidance.impl.an) akVar.f15117b;
            int i8 = i7 - 1;
            if (i7 == 0) {
                throw null;
            }
            anVar.f5257c = i8;
            anVar.f5256b |= 1;
            com.google.android.libraries.geo.navcore.guidance.impl.an anVar2 = (com.google.android.libraries.geo.navcore.guidance.impl.an) akVar.v();
            if (!fVar.f15117b.G()) {
                fVar.x();
            }
            com.google.android.libraries.geo.navcore.guidance.impl.h hVar = (com.google.android.libraries.geo.navcore.guidance.impl.h) fVar.f15117b;
            anVar2.getClass();
            hVar.f5296c = anVar2;
            hVar.f5295b = 3;
            vVar.g((com.google.android.libraries.geo.navcore.guidance.impl.h) fVar.v());
            if (z10) {
                com.google.android.libraries.navigation.internal.di.o oVar = this.f34922z;
                com.google.android.libraries.navigation.internal.bs.bd bdVar2 = this.V;
                com.google.android.libraries.navigation.internal.ya.ar.q(bdVar2);
                eh ehVar = this.f34903g.f25036a.f16699y;
                if (ehVar == null) {
                    ehVar = eh.f16765a;
                }
                com.google.android.libraries.navigation.internal.sc.ah ahVar = this.f34908l;
                com.google.android.libraries.navigation.internal.adh.x xVar = this.T;
                com.google.android.libraries.navigation.internal.adh.x xVarI = i();
                if (ahVar.b()) {
                    com.google.android.libraries.navigation.internal.sc.a aVar3 = new com.google.android.libraries.navigation.internal.sc.a();
                    aVar3.f35121a = bdVar2;
                    aVar3.f35122b = xVarI;
                    aVar3.f35132l = xVar;
                    aVar3.f35123c = oVar;
                    aVar3.f35130j = com.google.android.libraries.navigation.internal.sc.ak.f35191a;
                    aVar3.c(false);
                    aVar3.f35134n = -1;
                    aVar3.f35136p = ehVar;
                    aVar3.b(true);
                    aVar3.f35135o = Long.valueOf(com.google.android.libraries.navigation.internal.sc.ah.f35170a);
                    bhVarH = ahVar.f35175f.a(aVar3.d());
                } else {
                    bhVarH = com.google.android.libraries.navigation.internal.ze.j.h(ahVar.f35172c.b(oVar, bdVar2, ehVar, ahVar.f35173d, xVar, xVarI), new com.google.android.libraries.navigation.internal.sc.ag(), ahVar.f35174e);
                }
                this.R = bhVarH;
                com.google.android.libraries.navigation.internal.ze.ax.m(bhVarH, new aa(this), this.C);
            }
            com.google.android.libraries.navigation.internal.ze.bh bhVar2 = this.f34914r;
            com.google.android.libraries.navigation.internal.ze.bh bhVar3 = this.Q;
            if (bhVar2 != null && !bhVar2.isDone()) {
                bhVar2.cancel(false);
            } else if (bhVar3 != null && !bhVar3.isDone()) {
                bhVar3.cancel(false);
            }
            final com.google.android.libraries.navigation.internal.bs.bd bdVar3 = eVar.f34025d;
            final int iG = eVar.g();
            com.google.android.libraries.navigation.internal.bf.a aVar4 = this.B;
            final EnumMap enumMap = aVar4 != null ? aVar4.f20461a : null;
            final com.google.android.libraries.navigation.internal.adh.x xVarI2 = i();
            final boolean zA = this.f34906j.a().a();
            final com.google.android.libraries.navigation.internal.di.o oVar2 = this.f34922z;
            Objects.requireNonNull(oVar2);
            com.google.android.libraries.navigation.internal.yr.o oVar3 = new com.google.android.libraries.navigation.internal.yr.o();
            oVar3.b(this.C);
            final boolean z16 = z11;
            com.google.android.libraries.navigation.internal.yr.q qVarA = oVar3.a(new br() { // from class: com.google.android.libraries.navigation.internal.sa.s
                @Override // com.google.android.libraries.navigation.internal.ya.br
                public final Object a() {
                    return this.f35096a.E(oVar2, bdVar3, iG, xVarI2, zA, z16, enumMap);
                }
            }, new com.google.android.libraries.navigation.internal.yr.b(), new r(this));
            this.f34914r = qVarA;
            q(qVarA, this.f34922z);
        }
    }

    public final void H(int i7, com.google.android.libraries.navigation.internal.sc.ae aeVar) {
        com.google.android.libraries.geo.navcore.guidance.impl.f fVar = (com.google.android.libraries.geo.navcore.guidance.impl.f) com.google.android.libraries.geo.navcore.guidance.impl.h.f5293a.q();
        com.google.android.libraries.geo.navcore.guidance.impl.ao aoVar = (com.google.android.libraries.geo.navcore.guidance.impl.ao) com.google.android.libraries.geo.navcore.guidance.impl.ar.f5263a.q();
        if (!aoVar.f15117b.G()) {
            aoVar.x();
        }
        com.google.android.libraries.geo.navcore.guidance.impl.ar arVar = (com.google.android.libraries.geo.navcore.guidance.impl.ar) aoVar.f15117b;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        arVar.f5266c = i8;
        arVar.f5265b |= 1;
        if (!fVar.f15117b.G()) {
            fVar.x();
        }
        com.google.android.libraries.geo.navcore.guidance.impl.v vVar = this.I;
        com.google.android.libraries.geo.navcore.guidance.impl.h hVar = (com.google.android.libraries.geo.navcore.guidance.impl.h) fVar.f15117b;
        com.google.android.libraries.geo.navcore.guidance.impl.ar arVar2 = (com.google.android.libraries.geo.navcore.guidance.impl.ar) aoVar.v();
        arVar2.getClass();
        hVar.f5296c = arVar2;
        hVar.f5295b = 4;
        vVar.g((com.google.android.libraries.geo.navcore.guidance.impl.h) fVar.v());
        try {
            this.f34909m.m(i7, this.F.b());
        } catch (IllegalArgumentException unused) {
        }
        if (aeVar != null) {
            aeVar.f35153a.ordinal();
        }
    }

    final void I(com.google.android.libraries.navigation.internal.re.e eVar, boolean z6, boolean z7, int i7) {
        com.google.android.libraries.navigation.internal.di.o oVar;
        com.google.android.libraries.navigation.internal.di.o oVarB;
        ad adVar = this.F;
        com.google.android.libraries.navigation.internal.re.e eVar2 = adVar.f34891c;
        if (eVar2 == eVar && this.f34913q) {
            return;
        }
        if (eVar2 != null && adVar.f34892d.f34913q) {
            eVar2.m();
        }
        com.google.android.libraries.navigation.internal.bs.bd bdVar = eVar.f34025d;
        adVar.f34891c = eVar;
        adVar.f34892d.f34913q = true;
        if (bdVar.O == com.google.android.libraries.navigation.internal.bs.bc.ONLINE) {
            j();
        }
        if (bdVar.O != com.google.android.libraries.navigation.internal.bs.bc.REROUTING) {
            if (bdVar.f20980h == com.google.android.libraries.navigation.internal.acv.al.DRIVE) {
                this.V = bdVar;
            } else {
                this.V = null;
            }
        }
        this.A = null;
        if (z7 || this.U) {
            kg kgVar = bdVar.f20977e.f21096a;
            this.T = (kgVar.f14341b & 4194304) != 0 ? kgVar.f14360u : null;
        }
        this.I.h(this.F.b(), i7, true);
        if (this.f34922z == null && (oVarB = this.J.b()) != null) {
            this.f34922z = oVarB;
        }
        this.f34909m.h(this.F.b(), this.f34922z);
        if (z6 && (oVar = this.f34922z) != null) {
            this.f34912p.a(eVar.j(oVar));
        }
        this.f34902f.c();
        this.f34902f.d(this.f34901e, bdVar, eVar.a());
        this.f34912p.a(eVar.k());
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void a(com.google.android.libraries.navigation.internal.ru.c cVar) {
        com.google.android.libraries.navigation.internal.rt.d dVar = cVar.f34814c;
        if (dVar != null) {
            this.U = dVar.f34808d;
            this.f34910n.f34951b = false;
        }
        x xVar = new x(this);
        this.W = xVar;
        this.H.registerReceiver(xVar, new IntentFilter("android.intent.action.LOCALE_CHANGED"));
        z zVar = new z(this);
        this.X = zVar;
        this.H.registerReceiver(zVar, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        com.google.android.libraries.navigation.internal.ir.e eVar = this.f34901e;
        fv fvVar = new fv();
        com.google.android.libraries.navigation.internal.io.ap apVar = com.google.android.libraries.navigation.internal.io.ap.NAVIGATION_INTERNAL;
        fvVar.b(com.google.android.libraries.navigation.internal.sb.l.class, new ai(0, com.google.android.libraries.navigation.internal.sb.l.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.rx.d.class, new ai(1, com.google.android.libraries.navigation.internal.rx.d.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.rx.f.class, new ai(2, com.google.android.libraries.navigation.internal.rx.f.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.sb.j.class, new ai(3, com.google.android.libraries.navigation.internal.sb.j.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.sb.m.class, new ai(4, com.google.android.libraries.navigation.internal.sb.m.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.kh.g.class, new ai(5, com.google.android.libraries.navigation.internal.kh.g.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.sb.k.class, new ai(6, com.google.android.libraries.navigation.internal.sb.k.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.rw.g.class, new ai(7, com.google.android.libraries.navigation.internal.rw.g.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.fy.a.class, new ai(8, com.google.android.libraries.navigation.internal.fy.a.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.sb.n.class, new ai(9, com.google.android.libraries.navigation.internal.sb.n.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.bf.b.class, new ai(10, com.google.android.libraries.navigation.internal.bf.b.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.rw.c.class, new ai(11, com.google.android.libraries.navigation.internal.rw.c.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.sb.a.class, new ai(12, com.google.android.libraries.navigation.internal.sb.a.class, this, apVar));
        eVar.c(this, fvVar.a());
    }

    @Override // com.google.android.libraries.navigation.internal.ru.b
    public final void b(boolean z6) {
        com.google.android.libraries.navigation.internal.io.ap.NAVIGATION_INTERNAL.f();
        this.f34901e.e(this);
        BroadcastReceiver broadcastReceiver = this.W;
        if (broadcastReceiver != null) {
            this.H.unregisterReceiver(broadcastReceiver);
        }
        BroadcastReceiver broadcastReceiver2 = this.X;
        if (broadcastReceiver2 != null) {
            this.H.unregisterReceiver(broadcastReceiver2);
        }
        this.K.removeCallbacks(this.L);
        w();
        com.google.android.libraries.geo.navcore.guidance.impl.v vVar = this.I;
        int i7 = com.google.android.libraries.geo.navcore.guidance.impl.t.f5312a;
        com.google.android.libraries.geo.navcore.guidance.impl.f fVar = (com.google.android.libraries.geo.navcore.guidance.impl.f) com.google.android.libraries.geo.navcore.guidance.impl.h.f5293a.q();
        com.google.android.libraries.geo.navcore.guidance.impl.r rVar = (com.google.android.libraries.geo.navcore.guidance.impl.r) com.google.android.libraries.geo.navcore.guidance.impl.u.f5316a.q();
        if (!rVar.f15117b.G()) {
            rVar.x();
        }
        com.google.android.libraries.geo.navcore.guidance.impl.u uVar = (com.google.android.libraries.geo.navcore.guidance.impl.u) rVar.f15117b;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        uVar.f5319c = i8;
        uVar.f5318b |= 1;
        if (!fVar.f15117b.G()) {
            fVar.x();
        }
        com.google.android.libraries.geo.navcore.guidance.impl.h hVar = (com.google.android.libraries.geo.navcore.guidance.impl.h) fVar.f15117b;
        com.google.android.libraries.geo.navcore.guidance.impl.u uVar2 = (com.google.android.libraries.geo.navcore.guidance.impl.u) rVar.v();
        uVar2.getClass();
        hVar.f5296c = uVar2;
        hVar.f5295b = 2;
        vVar.g((com.google.android.libraries.geo.navcore.guidance.impl.h) fVar.v());
    }

    final /* synthetic */ com.google.android.libraries.navigation.internal.ze.bh g(boolean z6, com.google.android.libraries.navigation.internal.bs.bd bdVar, double d7, com.google.android.libraries.navigation.internal.di.o oVar, com.google.android.libraries.navigation.internal.adh.x xVar, boolean z7, in inVar, com.google.android.libraries.navigation.internal.acv.n nVar, com.google.android.libraries.navigation.internal.acr.s sVar, boolean z8, boolean z9) {
        hx hxVarC = this.f34907k.c(z6);
        com.google.android.libraries.navigation.internal.sc.ah ahVar = this.f34908l;
        if (!ahVar.b()) {
            com.google.android.libraries.navigation.internal.sc.af afVar = ahVar.f35172c;
            com.google.android.libraries.navigation.internal.bx.b bVarA = afVar.f35162e.a(bdVar.N, bdVar.f20980h);
            bVarA.f21420a = xVar;
            bVarA.c(bdVar.S, d7);
            bVarA.f21421b = nVar;
            id idVarD = afVar.d(afVar.a(oVar, bdVar, bVarA.a(), null, z7, afVar.c(), afVar.f35163f).a(), inVar, hxVarC);
            com.google.android.libraries.navigation.internal.sc.n nVarA = afVar.f35161d.a(null, ((com.google.android.libraries.navigation.internal.kb.m) afVar.f35160c.a(com.google.android.libraries.navigation.internal.kd.ag.f27333c)).a(), ((com.google.android.libraries.navigation.internal.kb.m) afVar.f35160c.a(com.google.android.libraries.navigation.internal.kd.ag.f27334d)).a());
            nVarA.g(idVarD, false, z8, true);
            return nVarA.a();
        }
        com.google.android.libraries.navigation.internal.sc.a aVar = new com.google.android.libraries.navigation.internal.sc.a();
        aVar.f35121a = bdVar;
        aVar.f35122b = xVar;
        aVar.f35128h = Double.valueOf(d7);
        aVar.f35129i = nVar;
        aVar.f35123c = oVar;
        aVar.c(z7);
        aVar.f35124d = hxVarC;
        aVar.f35130j = inVar;
        aVar.f35131k = null;
        aVar.b(z8);
        aVar.f35135o = Long.valueOf(com.google.android.libraries.navigation.internal.sc.ah.f35171b);
        return ahVar.f35175f.a(aVar.d());
    }

    public final com.google.android.libraries.navigation.internal.acv.al h() {
        com.google.android.libraries.navigation.internal.re.e eVar = this.F.f34891c;
        if (eVar == null) {
            return null;
        }
        return eVar.f34025d.f20980h;
    }

    public final com.google.android.libraries.navigation.internal.adh.x i() {
        this.f34910n.c();
        return this.Y.d();
    }

    final void j() {
        k();
        J();
    }

    public final void k() {
        com.google.android.libraries.navigation.internal.ze.bh bhVar = this.f34914r;
        if (bhVar != null && !bhVar.isDone()) {
            bhVar.cancel(false);
        }
        com.google.android.libraries.navigation.internal.ze.bh bhVar2 = this.Q;
        if (bhVar2 == null || bhVar2.isDone()) {
            return;
        }
        bhVar2.cancel(false);
    }

    public final void l(com.google.android.libraries.navigation.internal.re.e eVar, final com.google.android.libraries.navigation.internal.acv.n nVar, final boolean z6) {
        if (this.f34922z != null) {
            com.google.android.libraries.navigation.internal.ze.bh bhVar = this.f34914r;
            if (bhVar == null || bhVar.isDone()) {
                com.google.android.libraries.navigation.internal.ze.bh bhVar2 = this.Q;
                if ((bhVar2 == null || bhVar2.isDone()) && eVar.q() && eVar.f34025d.U()) {
                    com.google.android.libraries.navigation.internal.bs.bd bdVar = eVar.f34025d;
                    final boolean z7 = bdVar.O == com.google.android.libraries.navigation.internal.bs.bc.OFFLINE;
                    final in inVar = z7 ? com.google.android.libraries.navigation.internal.sc.af.f35158b : com.google.android.libraries.navigation.internal.sc.af.f35157a;
                    com.google.android.libraries.navigation.internal.acv.al alVar = bdVar.f20980h;
                    com.google.android.libraries.geo.mapcore.api.model.an anVarI = eVar.i();
                    if (anVarI != null) {
                        com.google.android.libraries.navigation.internal.di.n nVarM = com.google.android.libraries.navigation.internal.di.o.m(this.f34922z);
                        com.google.android.libraries.geo.mapcore.api.model.z zVar = anVarI.f3646a;
                        nVarM.u(zVar.b(), zVar.d());
                        nVarM.f22684g = (float) anVarI.f3647b;
                        com.google.android.libraries.navigation.internal.di.o oVarC = nVarM.c();
                        this.f34922z = oVarC;
                        this.f34901e.a(new com.google.android.libraries.navigation.internal.di.af(new com.google.android.libraries.navigation.internal.di.ae(oVarC)));
                    } else {
                        this.f34901e.a(new com.google.android.libraries.navigation.internal.di.af(null));
                    }
                    final com.google.android.libraries.navigation.internal.bs.bd bdVar2 = eVar.f34025d;
                    final double dA = eVar.i() == null ? -1.0d : eVar.a() - ((double) eVar.f34025d.T);
                    final com.google.android.libraries.navigation.internal.adh.x xVarI = i();
                    final boolean zA = this.f34906j.a().a();
                    final com.google.android.libraries.navigation.internal.di.o oVar = this.f34922z;
                    Objects.requireNonNull(oVar);
                    com.google.android.libraries.navigation.internal.yr.o oVar2 = new com.google.android.libraries.navigation.internal.yr.o();
                    oVar2.b(this.C);
                    final com.google.android.libraries.navigation.internal.acr.s sVar = null;
                    final boolean z8 = false;
                    com.google.android.libraries.navigation.internal.yr.q qVarA = oVar2.a(new br(z7, bdVar2, dA, oVar, xVarI, zA, inVar, nVar, sVar, z6, z8) { // from class: com.google.android.libraries.navigation.internal.sa.q

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ boolean f35084b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ com.google.android.libraries.navigation.internal.bs.bd f35085c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ double f35086d;

                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                        public final /* synthetic */ com.google.android.libraries.navigation.internal.di.o f35087e;

                        /* JADX INFO: renamed from: f, reason: collision with root package name */
                        public final /* synthetic */ com.google.android.libraries.navigation.internal.adh.x f35088f;

                        /* JADX INFO: renamed from: g, reason: collision with root package name */
                        public final /* synthetic */ boolean f35089g;

                        /* JADX INFO: renamed from: h, reason: collision with root package name */
                        public final /* synthetic */ in f35090h;

                        /* JADX INFO: renamed from: i, reason: collision with root package name */
                        public final /* synthetic */ com.google.android.libraries.navigation.internal.acv.n f35091i;

                        /* JADX INFO: renamed from: k, reason: collision with root package name */
                        public final /* synthetic */ boolean f35093k;

                        /* JADX INFO: renamed from: j, reason: collision with root package name */
                        public final /* synthetic */ com.google.android.libraries.navigation.internal.acr.s f35092j = null;

                        /* JADX INFO: renamed from: l, reason: collision with root package name */
                        public final /* synthetic */ boolean f35094l = false;

                        {
                            this.f35093k = z6;
                        }

                        @Override // com.google.android.libraries.navigation.internal.ya.br
                        public final Object a() {
                            return this.f35083a.g(this.f35084b, this.f35085c, this.f35086d, this.f35087e, this.f35088f, this.f35089g, this.f35090h, this.f35091i, null, this.f35093k, false);
                        }
                    }, new com.google.android.libraries.navigation.internal.yr.b(), new r(this));
                    this.Q = qVarA;
                    com.google.android.libraries.navigation.internal.ze.ax.m(qVarA, new ac(this, bdVar2), this.C);
                    this.f34920x = this.f34900d.c();
                }
            }
        }
    }

    public final void m(com.google.android.libraries.navigation.internal.acv.n nVar) {
        com.google.android.libraries.navigation.internal.re.e eVar = this.F.f34891c;
        if (this.f34922z == null || eVar == null) {
            return;
        }
        com.google.android.libraries.navigation.internal.acv.m mVar = nVar.f14848d;
        if (mVar == null) {
            mVar = com.google.android.libraries.navigation.internal.acv.m.f14840a;
        }
        if (mVar.f14843c || nVar.f14847c.size() != 0) {
            l(eVar, nVar, false);
        }
    }

    public final void n() {
        com.google.android.libraries.navigation.internal.re.e eVar = this.F.f34891c;
        if (eVar == null || this.f34900d.c() - this.f34920x < this.f34919w) {
            return;
        }
        l(eVar, null, false);
    }

    public final void o(je jeVar, long j7) {
        je jeVarC = this.Y.c(jeVar, j7);
        if (jeVarC != null) {
            h hVar = this.N;
            com.google.android.libraries.navigation.internal.io.ap.NAVIGATION_INTERNAL.f();
            if (hVar.f35034f.l()) {
                com.google.android.libraries.navigation.internal.sn.m mVarD = hVar.f35034f.d();
                com.google.android.libraries.navigation.internal.ya.ar.q(mVarD);
                hVar.f35033e.a(new com.google.android.libraries.navigation.internal.sn.y(jeVarC, mVarD.f35882a, j7));
            }
        }
    }

    public final void p(com.google.android.libraries.navigation.internal.sc.ae aeVar, com.google.android.libraries.navigation.internal.gh.j jVar) {
        if (this.F.f34891c == null || L(aeVar) || jVar == com.google.android.libraries.navigation.internal.gh.j.SINGLE_REQUEST_FATAL_ERROR) {
            return;
        }
        this.f34915s = true;
    }

    public final void q(com.google.android.libraries.navigation.internal.ze.bh bhVar, com.google.android.libraries.navigation.internal.di.o oVar) {
        com.google.android.libraries.navigation.internal.ze.ax.m(bhVar, new ab(this, oVar), this.C);
    }

    public final void r(com.google.android.libraries.navigation.internal.rs.b bVar, String str) {
        ((com.google.android.libraries.navigation.internal.rp.d) this.G.a()).i(new com.google.android.libraries.navigation.internal.rs.d(com.google.android.libraries.navigation.internal.ya.aq.c(str) ? com.google.android.libraries.navigation.internal.rs.c.PREROLL_SOUND_ONLY : com.google.android.libraries.navigation.internal.rs.c.OTHER, null, str, null, null, com.google.android.libraries.navigation.internal.rs.d.a(bVar)), com.google.android.libraries.navigation.internal.rp.g.f34672f, null);
    }

    final void s(com.google.android.libraries.navigation.internal.re.e eVar, com.google.android.libraries.navigation.internal.bs.bd bdVar, ks ksVar) {
        if (ksVar == null) {
            return;
        }
        int iA = kr.a(ksVar.f14396c);
        if (iA == 0) {
            iA = kr.f14390b;
        }
        if (iA == kr.f14391c) {
            ko koVar = ksVar.f14397d;
            if (koVar == null) {
                koVar = ko.f14379a;
            }
            int i7 = eVar.f34025d.T;
            if ((koVar.f14381b & 4) != 0) {
                com.google.android.libraries.navigation.internal.adh.bb bbVar = (com.google.android.libraries.navigation.internal.adh.bb) koVar.H(5);
                bbVar.z(koVar);
                kl klVar = (kl) bbVar;
                je jeVar = koVar.f14384e;
                if (jeVar == null) {
                    jeVar = je.f14241a;
                }
                je jeVarJ = com.google.android.libraries.navigation.internal.bs.bd.J(jeVar, i7);
                if (!klVar.f15117b.G()) {
                    klVar.x();
                }
                ko koVar2 = (ko) klVar.f15117b;
                jeVarJ.getClass();
                koVar2.f14384e = jeVarJ;
                koVar2.f14381b |= 4;
                koVar = (ko) klVar.v();
            }
            ko koVar3 = koVar;
            je jeVar2 = koVar3.f14384e;
            if (jeVar2 == null) {
                jeVar2 = je.f14241a;
            }
            if (jeVar2.f14247f.size() == 0) {
                return;
            }
            this.A = new ae(bdVar, koVar3);
            com.google.android.libraries.navigation.internal.sn.m mVarB = this.F.b();
            com.google.android.libraries.navigation.internal.rg.b bVarB = mVarB.b();
            if (bVarB == null) {
                return;
            }
            this.f34901e.a(new com.google.android.libraries.navigation.internal.sb.c(mVarB, bdVar));
            long j7 = mVarB.a().f20979g;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            je jeVar3 = koVar3.f14384e;
            if (jeVar3 == null) {
                jeVar3 = je.f14241a;
            }
            iz izVar = jeVar3.f14252k;
            if (izVar == null) {
                izVar = iz.f14214a;
            }
            com.google.android.libraries.navigation.internal.sn.b bVar = new com.google.android.libraries.navigation.internal.sn.b(koVar3, mVarB.f35882a, bVarB.f34054b, timeUnit.toMillis(izVar.f14217c) + j7);
            this.f34909m.k(mVarB);
            this.f34910n.a(bVar);
        }
    }

    public final void t(com.google.android.libraries.navigation.internal.sc.ae aeVar, com.google.android.libraries.navigation.internal.di.o oVar) {
        com.google.android.libraries.navigation.internal.re.e eVar = this.F.f34891c;
        if (eVar == null) {
            return;
        }
        L(aeVar);
        eVar.c();
        if (aeVar.b()) {
            J();
            com.google.android.libraries.navigation.internal.bs.be beVarJ = aeVar.f35154b;
            Iterator it = beVarJ.iterator();
            while (it.hasNext()) {
                String str = ((com.google.android.libraries.navigation.internal.bs.bd) it.next()).f20988p;
            }
            boolean z6 = false;
            if (!beVarJ.k()) {
                beVarJ = beVarJ.j(0);
            }
            com.google.android.libraries.navigation.internal.bs.be beVar = beVarJ;
            com.google.android.libraries.navigation.internal.bs.bd bdVar = eVar.f34025d;
            com.google.android.libraries.navigation.internal.bs.bd bdVarF = beVar.f();
            com.google.android.libraries.navigation.internal.bs.bc bcVar = bdVar.O;
            com.google.android.libraries.navigation.internal.bs.bc bcVar2 = com.google.android.libraries.navigation.internal.bs.bc.REROUTING;
            if (bcVar == bcVar2 && bdVarF.O != bcVar2) {
                z6 = true;
            }
            this.F.c(beVar, z6, false, com.google.android.libraries.navigation.internal.rc.v.f33986a, oVar);
        } else {
            H(com.google.android.libraries.geo.navcore.guidance.impl.aq.f5259a, aeVar);
        }
        com.google.android.libraries.navigation.internal.re.e eVar2 = this.F.f34891c;
        com.google.android.libraries.navigation.internal.ya.ar.q(eVar2);
        eVar2.c();
        this.B = null;
    }

    /* JADX WARN: Code duplicated, block: B:162:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:175:0x0408  */
    /* JADX WARN: Code duplicated, block: B:178:0x0417  */
    /* JADX WARN: Code duplicated, block: B:181:0x041d  */
    /* JADX WARN: Code duplicated, block: B:183:0x042b  */
    /* JADX WARN: Code duplicated, block: B:186:0x0431  */
    public final void u(com.google.android.libraries.navigation.internal.sc.ae aeVar, com.google.android.libraries.navigation.internal.bs.bd bdVar) {
        int i7;
        int iA;
        int iA2;
        com.google.android.libraries.navigation.internal.re.e eVar = this.F.f34891c;
        if (eVar != null && eVar.f34025d == bdVar && aeVar.b() && this.f34922z != null) {
            com.google.android.libraries.navigation.internal.bs.ac acVar = aeVar.f35155c;
            com.google.android.libraries.navigation.internal.ya.ar.q(acVar);
            ks ksVar = acVar.f20880b.f17100j;
            if (ksVar == null) {
                ksVar = ks.f14393a;
            }
            com.google.android.libraries.navigation.internal.ya.ar.q(ksVar);
            com.google.android.libraries.navigation.internal.bs.be beVar = aeVar.f35154b;
            com.google.android.libraries.navigation.internal.bs.bd bdVar2 = eVar.f34025d;
            com.google.android.libraries.navigation.internal.bs.bc bcVar = com.google.android.libraries.navigation.internal.bs.bc.OFFLINE;
            boolean z6 = beVar.k() && beVar.f().O == bcVar;
            com.google.android.libraries.navigation.internal.bs.bc bcVar2 = bdVar2.O;
            eVar.f34025d.f20987o.isEmpty();
            if (bcVar2 == bcVar) {
                if (!z6) {
                    int iA3 = kr.a(ksVar.f14396c);
                    if (iA3 == 0) {
                        iA3 = kr.f14390b;
                    }
                    int iC = c(beVar);
                    if (iA3 == 0) {
                        throw null;
                    }
                    if (iA3 != 1) {
                        if (iA3 != 3) {
                            if (beVar.e(0).C == null) {
                                this.N.d(true);
                            }
                        } else if (iC < 0 || iC >= beVar.d()) {
                        }
                        iC = 0;
                    } else {
                        if (iC < 0 || iC >= beVar.d()) {
                            iC = 0;
                        }
                        if (beVar.e(iC).C == null) {
                            this.N.d(false);
                        }
                    }
                    this.F.c(beVar.j(iC), true, false, com.google.android.libraries.navigation.internal.rc.v.f33986a, null);
                    i7 = 0;
                    iA = hu.a(beVar.e(i7).N.f17157m);
                    if (iA == 0) {
                        iA = hu.f17140b;
                    }
                    if (iA != hu.f17141c) {
                        iA2 = hu.a(beVar.e(i7).N.f17157m);
                        if (iA2 == 0) {
                            iA2 = hu.f17140b;
                        }
                        if (iA2 != hu.f17142d) {
                            s(eVar, beVar.e(i7), ksVar);
                        }
                    }
                    long jC = this.f34900d.c();
                    this.f34921y = jC;
                    this.f34920x = jC;
                    this.f34919w = e(this.f34911o, this.f34903g);
                    return;
                }
                K(eVar, beVar.f());
            }
            if (!z6) {
                int iA4 = kr.a(ksVar.f14396c);
                if (iA4 == 0) {
                    iA4 = kr.f14390b;
                }
                if (iA4 == kr.f14390b) {
                    G(null, false, true);
                } else {
                    int iC2 = c(beVar);
                    if (iC2 == -1) {
                        ((com.google.android.libraries.navigation.internal.ye.h) f34897a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1578)).p("Server did not mark any routes as being reconstructed.");
                    } else {
                        com.google.android.libraries.navigation.internal.bs.bd bdVarE = beVar.e(iC2);
                        if (ksVar.f14398e) {
                            com.google.android.libraries.navigation.internal.bs.bd bdVar3 = eVar.f34025d;
                            bdVar3.f20979g = bdVarE.f20979g;
                            synchronized (bdVar3.Q) {
                                try {
                                    int i8 = bdVar3.H - bdVarE.H;
                                    if (i8 >= 0) {
                                        if (((lr) bdVarE.G).f40144c != ((lr) bdVar3.G).f40144c) {
                                            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.bs.bd.f20973a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(new IllegalStateException(String.format(Locale.US, "Reconstructed route has %d destinations, but current route has %d", Integer.valueOf(((lr) bdVarE.G).f40144c), Integer.valueOf(((lr) bdVar3.G).f40144c))))).F(80)).o();
                                        }
                                        bdVar3.G = bdVarE.G;
                                        ig igVar = bdVarE.f20991s;
                                        if (igVar != null) {
                                            ie ieVar = (ie) ig.f14151a.r(igVar);
                                            if (!ieVar.f15117b.G()) {
                                                ieVar.x();
                                            }
                                            com.google.android.libraries.navigation.internal.adh.bi biVar = ieVar.f15117b;
                                            dj djVar = dj.f15216a;
                                            ((ig) biVar).f14154c = djVar;
                                            if (!biVar.G()) {
                                                ieVar.x();
                                            }
                                            com.google.android.libraries.navigation.internal.adh.bi biVar2 = ieVar.f15117b;
                                            ((ig) biVar2).f14156e = djVar;
                                            if (!biVar2.G()) {
                                                ieVar.x();
                                            }
                                            com.google.android.libraries.navigation.internal.adh.bi biVar3 = ieVar.f15117b;
                                            ((ig) biVar3).f14157f = djVar;
                                            if (!biVar3.G()) {
                                                ieVar.x();
                                            }
                                            ig igVar2 = (ig) ieVar.f15117b;
                                            igVar2.f14160i = null;
                                            igVar2.f14153b &= -17;
                                            for (gt gtVar : igVar.f14154c) {
                                                gq gqVar = (gq) gt.f13999a.r(gtVar);
                                                int i9 = gtVar.f14002c + i8;
                                                if (!gqVar.f15117b.G()) {
                                                    gqVar.x();
                                                }
                                                gt gtVar2 = (gt) gqVar.f15117b;
                                                gtVar2.f14001b |= 1;
                                                gtVar2.f14002c = i9;
                                                ieVar.d(gqVar);
                                            }
                                            im imVar = igVar.f14160i;
                                            if (imVar == null) {
                                                imVar = im.f14181a;
                                            }
                                            ih ihVar = (ih) im.f14181a.q();
                                            for (il ilVar : imVar.f14183b) {
                                                ii iiVar = (ii) il.f14175a.r(ilVar);
                                                int i10 = ilVar.f14179d + i8;
                                                if (!iiVar.f15117b.G()) {
                                                    iiVar.x();
                                                }
                                                il ilVar2 = (il) iiVar.f15117b;
                                                ilVar2.f14177b |= 2;
                                                ilVar2.f14179d = i10;
                                                if (!ihVar.f15117b.G()) {
                                                    ihVar.x();
                                                }
                                                im imVar2 = (im) ihVar.f15117b;
                                                il ilVar3 = (il) iiVar.v();
                                                ilVar3.getClass();
                                                bz bzVar = imVar2.f14183b;
                                                if (!bzVar.c()) {
                                                    imVar2.f14183b = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
                                                }
                                                imVar2.f14183b.add(ilVar3);
                                            }
                                            im imVar3 = (im) ihVar.v();
                                            if (!ieVar.f15117b.G()) {
                                                ieVar.x();
                                            }
                                            ig igVar3 = (ig) ieVar.f15117b;
                                            imVar3.getClass();
                                            igVar3.f14160i = imVar3;
                                            igVar3.f14153b |= 16;
                                            Iterator it = igVar.f14156e.iterator();
                                            while (it.hasNext()) {
                                                dv dvVarH = com.google.android.libraries.navigation.internal.bs.bd.H((ej) it.next(), i8);
                                                if (!ieVar.f15117b.G()) {
                                                    ieVar.x();
                                                }
                                                ig igVar4 = (ig) ieVar.f15117b;
                                                ej ejVar = (ej) dvVarH.v();
                                                ejVar.getClass();
                                                bz bzVar2 = igVar4.f14156e;
                                                if (!bzVar2.c()) {
                                                    igVar4.f14156e = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar2);
                                                }
                                                igVar4.f14156e.add(ejVar);
                                            }
                                            Iterator it2 = igVar.f14157f.iterator();
                                            while (it2.hasNext()) {
                                                dv dvVarH2 = com.google.android.libraries.navigation.internal.bs.bd.H((ej) it2.next(), i8);
                                                if (!ieVar.f15117b.G()) {
                                                    ieVar.x();
                                                }
                                                ig igVar5 = (ig) ieVar.f15117b;
                                                ej ejVar2 = (ej) dvVarH2.v();
                                                ejVar2.getClass();
                                                bz bzVar3 = igVar5.f14157f;
                                                if (!bzVar3.c()) {
                                                    igVar5.f14157f = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar3);
                                                }
                                                igVar5.f14157f.add(ejVar2);
                                            }
                                            bdVar3.O((ig) ieVar.v(), i8);
                                        }
                                        hp hpVar = bdVarE.f20975c.f17219c;
                                        if (hpVar == null) {
                                            hpVar = hp.f17126a;
                                        }
                                        bdVar3.N(hpVar.f17131e, bdVarE.f20976d, bdVarE.f20977e.h(), com.google.android.libraries.navigation.internal.bs.bd.p(bdVarE.f20975c), true);
                                        je jeVar = bdVarE.C;
                                        if (jeVar != null) {
                                            bdVar3.C = com.google.android.libraries.navigation.internal.bs.bd.J(jeVar, i8);
                                        } else {
                                            bdVar3.C = null;
                                        }
                                        bdVar3.S = bdVarE.S;
                                        bdVar3.T = i8;
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            bdVar3.f20978f = bdVarE.f20978f;
                            bdVar3.f20994v = bdVarE.f20994v;
                            bdVar3.f20995w = bdVarE.f20995w;
                            K(eVar, bdVarE);
                            eVar.f34023b = null;
                            ig igVar6 = eVar.f34025d.f20991s;
                            if (igVar6 == null) {
                                eVar.f34024c.d(null, -1, -1);
                            } else {
                                RouteGuiderJni routeGuiderJni = eVar.f34024c;
                                com.google.android.libraries.navigation.internal.bs.bd bdVar4 = eVar.f34025d;
                                routeGuiderJni.d(igVar6, bdVar4.n(), bdVar4.i());
                            }
                            bd bdVar5 = this.O;
                            bdVar5.f34997i.b(eVar);
                            bdVar5.f34998j.b(eVar);
                            this.I.f(this.F.b());
                        } else {
                            this.F.c(beVar.j(iC2), true, false, com.google.android.libraries.navigation.internal.rc.v.f33989d, null);
                        }
                    }
                }
                ad adVar = this.F;
                com.google.android.libraries.navigation.internal.di.o oVar = this.f34922z;
                com.google.android.libraries.navigation.internal.re.e eVar2 = adVar.f34891c;
                com.google.android.libraries.navigation.internal.ya.ar.q(eVar2);
                if (!eVar2.q() || eVar2.n() || beVar.l()) {
                    i7 = 0;
                } else {
                    com.google.android.libraries.navigation.internal.bs.bd bdVar6 = eVar2.f34025d;
                    adVar.f34890b.clear();
                    adVar.f34890b.add(eVar2);
                    String str = bdVar6.f20988p;
                    com.google.android.libraries.geo.mapcore.api.model.z zVarQ = oVar.q();
                    int iA5 = kr.a(ksVar.f14396c);
                    if (iA5 == 0) {
                        iA5 = kr.f14390b;
                    }
                    int i11 = kr.f14391c;
                    int i12 = 0;
                    boolean z7 = false;
                    while (i12 < beVar.d()) {
                        com.google.android.libraries.navigation.internal.bs.bd bdVarE2 = beVar.e(i12);
                        if (bdVarE2.k() != 0 && !bdVarE2.T()) {
                            if (iA5 == i11 && i12 == 0) {
                                i12 = 0;
                            } else if (!com.google.android.libraries.navigation.internal.bz.a.b(bdVar6, bdVarE2, zVarQ)) {
                            }
                            List list = adVar.f34890b;
                            ag agVar = adVar.f34892d;
                            list.add(new com.google.android.libraries.navigation.internal.re.e(bdVarE2, agVar.f34903g, null, agVar.f34899c));
                            z7 = true;
                        }
                        i12++;
                    }
                    if (z7) {
                        ad adVar2 = this.F;
                        com.google.android.libraries.geo.navcore.guidance.impl.v vVar = this.I;
                        com.google.android.libraries.navigation.internal.sn.m mVarB = adVar2.b();
                        i7 = 0;
                        vVar.h(mVarB, com.google.android.libraries.navigation.internal.rc.v.f33990e, false);
                        this.f34909m.k(mVarB);
                    } else {
                        i7 = 0;
                    }
                }
                iA = hu.a(beVar.e(i7).N.f17157m);
                if (iA == 0) {
                    iA = hu.f17140b;
                }
                if (iA != hu.f17141c) {
                    iA2 = hu.a(beVar.e(i7).N.f17157m);
                    if (iA2 == 0) {
                        iA2 = hu.f17140b;
                    }
                    if (iA2 != hu.f17142d) {
                        s(eVar, beVar.e(i7), ksVar);
                    }
                }
                long jC2 = this.f34900d.c();
                this.f34921y = jC2;
                this.f34920x = jC2;
                this.f34919w = e(this.f34911o, this.f34903g);
                return;
            }
            K(eVar, beVar.f());
        }
    }

    public final void v(com.google.android.libraries.navigation.internal.bs.be beVar, com.google.android.libraries.navigation.internal.adh.x xVar, boolean z6) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("NavigationInternal.startNavigating");
        try {
            com.google.android.libraries.navigation.internal.io.ap.NAVIGATION_INTERNAL.f();
            beVar.f();
            this.Y.e();
            this.F.c(beVar, false, z6, com.google.android.libraries.navigation.internal.rc.v.f33986a, null);
            this.f34901e.a(new com.google.android.libraries.navigation.internal.di.af(null));
            com.google.android.libraries.geo.navcore.guidance.impl.v vVar = this.I;
            com.google.android.libraries.geo.navcore.guidance.impl.f fVar = (com.google.android.libraries.geo.navcore.guidance.impl.f) com.google.android.libraries.geo.navcore.guidance.impl.h.f5293a.q();
            com.google.android.libraries.geo.navcore.guidance.impl.p pVar = (com.google.android.libraries.geo.navcore.guidance.impl.p) com.google.android.libraries.geo.navcore.guidance.impl.q.f5307a.q();
            com.google.android.libraries.geo.navcore.guidance.impl.ai aiVar = (com.google.android.libraries.geo.navcore.guidance.impl.ai) com.google.android.libraries.geo.navcore.guidance.impl.aj.f5246a.q();
            if (!pVar.f15117b.G()) {
                pVar.x();
            }
            com.google.android.libraries.geo.navcore.guidance.impl.q qVar = (com.google.android.libraries.geo.navcore.guidance.impl.q) pVar.f15117b;
            com.google.android.libraries.geo.navcore.guidance.impl.aj ajVar = (com.google.android.libraries.geo.navcore.guidance.impl.aj) aiVar.v();
            ajVar.getClass();
            qVar.f5310c = ajVar;
            qVar.f5309b |= 1;
            if (!fVar.f15117b.G()) {
                fVar.x();
            }
            com.google.android.libraries.geo.navcore.guidance.impl.h hVar = (com.google.android.libraries.geo.navcore.guidance.impl.h) fVar.f15117b;
            com.google.android.libraries.geo.navcore.guidance.impl.q qVar2 = (com.google.android.libraries.geo.navcore.guidance.impl.q) pVar.v();
            qVar2.getClass();
            hVar.f5296c = qVar2;
            hVar.f5295b = 1;
            vVar.g((com.google.android.libraries.geo.navcore.guidance.impl.h) fVar.v());
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final void w() {
        com.google.android.libraries.navigation.internal.io.ap.NAVIGATION_INTERNAL.f();
        j();
        this.f34901e.a(new com.google.android.libraries.navigation.internal.di.af(null));
        if (this.f34913q) {
            ad adVar = this.F;
            com.google.android.libraries.navigation.internal.re.e eVar = adVar.f34891c;
            if (eVar != null) {
                eVar.m();
            }
            adVar.f34891c = null;
            bk bkVar = adVar.f34892d.f34912p;
            bkVar.f35021b = -1L;
            bkVar.f35020a = -1;
            adVar.f34890b.clear();
            this.f34913q = false;
        }
    }

    public final boolean x() {
        return this.f34911o.x(com.google.android.libraries.navigation.internal.hi.y.aL, true);
    }

    final boolean y() {
        com.google.android.libraries.navigation.internal.ze.bh bhVar = this.R;
        return (bhVar == null || bhVar.isDone()) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x028c  */
    public final boolean z(com.google.android.libraries.navigation.internal.di.o oVar) {
        ej ejVarA;
        je jeVar;
        com.google.android.libraries.navigation.internal.io.ap.NAVIGATION_INTERNAL.f();
        this.f34922z = oVar;
        if (!this.f34913q) {
            return false;
        }
        com.google.android.libraries.navigation.internal.re.e eVar = this.F.f34891c;
        if (eVar == null) {
            return true;
        }
        if (eVar.n()) {
            ad adVar = this.F;
            ak akVar = this.f34910n;
            com.google.android.libraries.navigation.internal.sn.m mVarB = adVar.b();
            akVar.d(mVarB.f35885d);
            this.f34909m.j(mVarB, oVar, null);
            this.I.d(mVarB, oVar);
            return true;
        }
        ad adVar2 = this.F;
        ArrayList<com.google.android.libraries.navigation.internal.re.d> arrayList = new ArrayList();
        Iterator it = adVar2.f34890b.iterator();
        while (it.hasNext()) {
            arrayList.add(((com.google.android.libraries.navigation.internal.re.e) it.next()).j(oVar));
        }
        com.google.android.libraries.navigation.internal.rf.b bVarB = null;
        for (com.google.android.libraries.navigation.internal.re.d dVar : arrayList) {
            this.f34912p.a(dVar);
            if (dVar.b() != null) {
                bVarB = dVar.b();
            }
        }
        af afVarA = this.F.a();
        if (afVarA.f34895a) {
            G(afVarA.f34896b, true, false);
        }
        com.google.android.libraries.navigation.internal.re.e eVar2 = this.F.f34891c;
        com.google.android.libraries.navigation.internal.ya.ar.q(eVar2);
        ad adVar3 = this.F;
        int iF = eVar2.f();
        int iH = eVar2.h();
        com.google.android.libraries.navigation.internal.sn.m mVarB2 = adVar3.b();
        if (iF != -1 && iF != iH) {
            this.I.e(mVarB2, iH != -1 && iF == iH + 1);
        }
        this.f34910n.d(mVarB2.f35885d);
        this.f34909m.j(mVarB2, oVar, bVarB);
        this.I.d(mVarB2, oVar);
        LongSparseArray longSparseArray = new LongSparseArray();
        LongSparseArray longSparseArray2 = new LongSparseArray();
        LongSparseArray longSparseArray3 = new LongSparseArray();
        for (com.google.android.libraries.navigation.internal.re.e eVar3 : this.F.f34890b) {
            long j7 = eVar3.f34025d.W;
            double d7 = eVar3.d();
            double dB = eVar3.b();
            double dA = eVar3.a();
            longSparseArray.put(j7, Double.valueOf(d7));
            longSparseArray2.put(j7, Double.valueOf(dB));
            longSparseArray3.put(j7, Double.valueOf(dA));
        }
        this.f34901e.a(new com.google.android.libraries.navigation.internal.bs.bh(longSparseArray, longSparseArray2, longSparseArray3));
        if (eVar2.n()) {
            this.I.c(mVarB2);
            this.f34910n.b();
            this.f34909m.i(mVarB2);
            if (!this.f34904h.f10108b && this.f34906j.a().a()) {
                if (this.f34904h.f10110d) {
                    this.L.run();
                } else {
                    this.K.postDelayed(this.L, 5000L);
                }
            }
            j();
        }
        com.google.android.libraries.navigation.internal.re.e eVar4 = this.F.f34891c;
        if (eVar4 != null && (jeVar = eVar4.f34025d.C) != null && eVar4.p() && eVar4.r()) {
            o(jeVar, eVar4.f34025d.f20979g);
        }
        com.google.android.libraries.navigation.internal.re.e eVar5 = this.F.f34891c;
        if (eVar5 != null) {
            bd bdVar = this.O;
            if (bdVar.f34991c.H().f16710h) {
                if (bdVar.d().f16671b && (ejVarA = bdVar.f34998j.a(eVar5)) != null) {
                    long jC = bdVar.f34994f.c();
                    com.google.android.libraries.navigation.internal.sx.d dVarG = com.google.android.libraries.navigation.internal.sx.d.G(ejVarA);
                    com.google.android.libraries.navigation.internal.sx.b bVar = (com.google.android.libraries.navigation.internal.sx.b) dVarG;
                    if (!bdVar.f35000l.contains(Long.valueOf(bVar.f36216a)) && (!bdVar.f34993e.x(com.google.android.libraries.navigation.internal.hi.y.bN, true) || jC - bdVar.f34996h >= TimeUnit.SECONDS.toMillis(bdVar.d().f16672c))) {
                        bdVar.f34990b.a(new com.google.android.libraries.navigation.internal.sn.w(dVarG));
                        bdVar.f35000l.add(Long.valueOf(bVar.f36216a));
                        bdVar.f34996h = jC;
                    }
                }
                ej ejVarA2 = bdVar.f34997i.a(eVar5);
                if (ejVarA2 != null) {
                    com.google.android.libraries.navigation.internal.sx.d dVarG2 = com.google.android.libraries.navigation.internal.sx.d.G(ejVarA2);
                    long epochMilli = bdVar.f34994f.g().toEpochMilli();
                    com.google.android.libraries.navigation.internal.sx.b bVar2 = (com.google.android.libraries.navigation.internal.sx.b) dVarG2;
                    if (!bdVar.f34999k.contains(Long.valueOf(bVar2.f36216a))) {
                        dm dmVarB = dm.b(ejVarA2.f13749u);
                        if (dmVarB == null) {
                            dmVarB = dm.INCIDENT_OTHER;
                        }
                        if (!bdVar.f34993e.x(com.google.android.libraries.navigation.internal.hi.y.bN, true)) {
                            bdVar.f34989a.a(new com.google.android.libraries.navigation.internal.rw.p(dVarG2));
                            bdVar.f34999k.add(Long.valueOf(bVar2.f36216a));
                            bdVar.f34995g++;
                            com.google.android.libraries.navigation.internal.hi.d dVar2 = bdVar.f34993e;
                            com.google.android.libraries.navigation.internal.hi.v vVar = com.google.android.libraries.navigation.internal.hi.y.bI;
                            List listK = dVar2.k(vVar, new ArrayList());
                            listK.add(0, Long.toString(epochMilli));
                            bdVar.f34993e.t(vVar, listK.subList(0, Math.min(listK.size(), bdVar.c().f10281c)));
                        } else if ((!bdVar.f34992d.containsKey(dmVarB) || (epochMilli / 1000) % 100 < ((Integer) bdVar.f34992d.get(dmVarB)).intValue()) && bdVar.f34995g < bdVar.c().f10280b) {
                            long millis = epochMilli - TimeUnit.DAYS.toMillis(1L);
                            Iterator it2 = bdVar.f34993e.k(com.google.android.libraries.navigation.internal.hi.y.bI, new ArrayList()).iterator();
                            int i7 = 0;
                            while (it2.hasNext()) {
                                if (Long.parseLong((String) it2.next()) > millis) {
                                    i7++;
                                }
                            }
                            if (i7 < bdVar.c().f10281c) {
                                bdVar.f34989a.a(new com.google.android.libraries.navigation.internal.rw.p(dVarG2));
                                bdVar.f34999k.add(Long.valueOf(bVar2.f36216a));
                                bdVar.f34995g++;
                                com.google.android.libraries.navigation.internal.hi.d dVar3 = bdVar.f34993e;
                                com.google.android.libraries.navigation.internal.hi.v vVar2 = com.google.android.libraries.navigation.internal.hi.y.bI;
                                List listK2 = dVar3.k(vVar2, new ArrayList());
                                listK2.add(0, Long.toString(epochMilli));
                                bdVar.f34993e.t(vVar2, listK2.subList(0, Math.min(listK2.size(), bdVar.c().f10281c)));
                            }
                        }
                    }
                }
            }
        }
        com.google.android.libraries.navigation.internal.bs.bd bdVar2 = eVar2.f34025d;
        if (bdVar2.U() && bdVar2.f20991s != null && this.f34900d.c() - this.f34921y > ((long) this.f34903g.y()) * 1000) {
            em emVar = new em();
            for (int i8 = 0; i8 < ((lr) bdVar2.G).f40144c; i8++) {
                emVar.h(ig.a.DELAY_NODATA);
            }
            bdVar2.G = emVar.g();
            bdVar2.R = ig.a.DELAY_NODATA;
            synchronized (bdVar2.Q) {
                com.google.android.libraries.navigation.internal.bs.bb bbVar = bdVar2.Q;
                bbVar.f20967c = null;
                bbVar.f20968d = null;
                bdVar2.f20991s = null;
                bdVar2.f20996x = null;
                bdVar2.f20997y = -1;
                bdVar2.f20998z = "";
                bdVar2.A = false;
                bdVar2.B = -1;
            }
            ((com.google.android.libraries.navigation.internal.kb.i) this.f34899c.a(com.google.android.libraries.navigation.internal.kd.ag.f27339i)).a();
        }
        n();
        return true;
    }
}

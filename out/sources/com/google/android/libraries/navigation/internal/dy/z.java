package com.google.android.libraries.navigation.internal.dy;

import android.content.res.Resources;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.aef.bo;
import com.google.android.libraries.navigation.internal.aef.bs;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ow.gn;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.fv;
import j$.time.Duration;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class z implements com.google.android.libraries.navigation.internal.dz.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f23431a;
    public com.google.android.libraries.navigation.internal.di.o A;
    x B;
    private final com.google.android.libraries.navigation.internal.rc.n E;
    private final com.google.android.libraries.navigation.internal.ir.e G;
    private final com.google.android.libraries.navigation.internal.rc.f H;
    private final com.google.android.libraries.navigation.internal.dd.a I;
    private final com.google.android.libraries.navigation.internal.aei.a J;
    private final com.google.android.libraries.navigation.internal.em.b K;
    private final Executor L;
    private com.google.android.libraries.navigation.internal.dd.l Q;
    private ac R;
    private boolean S;
    private s V;
    private int X;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bs f23432b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f23434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.my.a f23435e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gc.e f23436f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hi.d f23437g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.no.i f23441k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f23442l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final m f23443m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ea.i f23444n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f23445o;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.dx.l f23448r;
    private final u F = new u(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f23438h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public an f23439i = com.google.android.libraries.navigation.internal.ya.a.f39427a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Set f23440j = Collections.newSetFromMap(new ConcurrentHashMap());
    private final com.google.android.libraries.navigation.internal.nh.t M = new q(this);
    private final com.google.android.libraries.navigation.internal.nh.p N = new com.google.android.libraries.navigation.internal.nh.p(new com.google.android.libraries.navigation.internal.dz.d());
    private final com.google.android.libraries.navigation.internal.nh.p O = new com.google.android.libraries.navigation.internal.nh.p(new com.google.android.libraries.navigation.internal.dz.a(-1.0f, -1.0f, Float.MAX_VALUE, -1.0f, -1000.0f, null, null, null, com.google.android.libraries.navigation.internal.dz.g.UNKNOWN));

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f23446p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ec.e f23447q = new com.google.android.libraries.navigation.internal.ec.e();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f23449s = -1.0f;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f23450t = Long.MIN_VALUE;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f23451u = -1.0f;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f23452v = Long.MIN_VALUE;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f23453w = -1.0f;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f23454x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f23455y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f23456z = -1;
    private final AtomicBoolean T = new AtomicBoolean(false);
    private final y W = new y(this);
    public final t C = new t(this);
    final r D = new r(this);
    private final ad P = new ad();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.dz.e f23433c = null;
    private final com.google.android.libraries.navigation.internal.nh.p U = null;

    static {
        Duration.ofSeconds(3L).toMillis();
        Duration.ofSeconds(5L).toMillis();
        f23431a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.dy.z");
    }

    public z(bs bsVar, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.rc.f fVar, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.my.a aVar, com.google.android.libraries.navigation.internal.gc.e eVar2, com.google.android.libraries.navigation.internal.dd.a aVar2, com.google.android.libraries.navigation.internal.aei.a aVar3, com.google.android.libraries.navigation.internal.em.b bVar2, Executor executor, m mVar, com.google.android.libraries.navigation.internal.rc.n nVar, com.google.android.libraries.navigation.internal.hi.d dVar) {
        this.V = new s(this);
        this.f23432b = bsVar;
        this.G = eVar;
        this.H = fVar;
        this.f23434d = bVar;
        this.f23435e = aVar;
        this.f23436f = eVar2;
        this.I = aVar2;
        this.J = aVar3;
        this.f23437g = dVar;
        this.K = bVar2;
        this.L = executor;
        this.f23443m = mVar;
        this.E = nVar;
        this.V = new s(this);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0016  */
    private final void y() {
        com.google.android.libraries.navigation.internal.dd.l lVar;
        if (this.f23442l) {
            if (!this.S || this.X == 1) {
                bs bsVar = this.f23432b;
                int i7 = com.google.android.libraries.navigation.internal.dl.w.f22862q;
                if (bsVar.f16509d) {
                    lVar = com.google.android.libraries.navigation.internal.dd.l.FAST;
                } else {
                    lVar = com.google.android.libraries.navigation.internal.dd.l.SLOW;
                }
            } else {
                lVar = com.google.android.libraries.navigation.internal.dd.l.FAST;
            }
            com.google.android.libraries.navigation.internal.dd.l lVar2 = this.Q;
            if (lVar != lVar2) {
                if (lVar2 != null) {
                    ((com.google.android.libraries.navigation.internal.dd.m) this.J.a()).b(this.W);
                }
                this.Q = lVar;
                ((com.google.android.libraries.navigation.internal.dd.m) this.J.a()).a(this.W, lVar);
                this.f23455y = true;
            }
        }
    }

    private final void z() {
        com.google.android.libraries.navigation.internal.dx.l lVar = this.f23448r;
        boolean z6 = false;
        if (this.f23443m.f23387m == com.google.android.libraries.navigation.internal.ec.c.LITE_NAV && this.X != 3) {
            z6 = true;
        }
        lVar.a(z6);
    }

    @Override // com.google.android.libraries.navigation.internal.dz.i
    public final float a() {
        float f7;
        synchronized (this.f23447q) {
            f7 = this.f23447q.f23679b;
        }
        return f7;
    }

    @Override // com.google.android.libraries.navigation.internal.dz.i
    public final com.google.android.libraries.geo.mapcore.api.model.z b() {
        com.google.android.libraries.geo.mapcore.api.model.z zVar;
        synchronized (this.f23447q) {
            zVar = this.f23447q.f23678a;
        }
        return zVar;
    }

    @Override // com.google.android.libraries.navigation.internal.dz.i
    public final void c(com.google.android.libraries.navigation.internal.dz.f fVar) {
        this.f23440j.add(fVar);
    }

    @Override // com.google.android.libraries.navigation.internal.dz.i
    public final void d(com.google.android.libraries.navigation.internal.no.i iVar, Resources resources) {
        this.f23439i = com.google.android.libraries.navigation.internal.ya.a.f39427a;
        this.f23441k = iVar;
        m mVar = this.f23443m;
        mVar.f23381g = iVar;
        mVar.f23382h = resources;
        mVar.f23387m = com.google.android.libraries.navigation.internal.ec.c.NONE;
        mVar.f23388n = false;
        mVar.f23389o = false;
        bo boVar = this.f23432b.f16511f;
        if (boVar == null) {
            boVar = bo.f16490a;
        }
        this.f23448r = new com.google.android.libraries.navigation.internal.dx.k(boVar);
        this.X = 3;
        synchronized (this) {
            com.google.android.libraries.navigation.internal.ea.i iVar2 = this.f23443m.f23386l;
            this.f23444n = iVar2;
            this.R = new ac(iVar2, this.D, iVar.B);
        }
        this.B = new x(this);
    }

    @Override // com.google.android.libraries.navigation.internal.dz.i
    public final void e() {
        m mVar = this.f23443m;
        com.google.android.libraries.navigation.internal.ea.ab abVar = mVar.f23384j;
        if (abVar != null) {
            Iterator it = abVar.f23483c.iterator();
            while (it.hasNext()) {
                ((com.google.android.libraries.navigation.internal.ea.d) it.next()).a();
            }
        }
        if (mVar.f23385k != null) {
            mVar.f23385k.d();
        }
        com.google.android.libraries.navigation.internal.ea.z zVar = mVar.f23383i;
        if (zVar != null) {
            zVar.c();
        }
        if (mVar.f23381g != null) {
            mVar.f23394t = false;
            mVar.f23389o = false;
        }
        this.f23441k = null;
    }

    @Override // com.google.android.libraries.navigation.internal.dz.i
    public final void f() {
        com.google.android.libraries.navigation.internal.no.i iVar = this.f23441k;
        if (iVar == null) {
            ((com.google.android.libraries.navigation.internal.ye.h) f23431a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 399)).p("mapContainer is null in onStart().");
            return;
        }
        this.f23442l = true;
        ac acVar = this.R;
        com.google.android.libraries.navigation.internal.oj.t tVarC = iVar.c();
        ar.q(tVarC);
        acVar.f23329a = tVarC;
        gn gnVar = this.f23441k.B;
        gnVar.a(this.R);
        gnVar.a(this.B);
        gnVar.d(this.B);
        i();
        y();
        this.f23448r.c();
        this.E.a(this.F, this.L);
        this.H.c(this.V, this.L);
        com.google.android.libraries.navigation.internal.ir.e eVar = this.G;
        t tVar = this.C;
        fv fvVar = new fv();
        ap apVar = ap.UI_THREAD;
        fvVar.b(com.google.android.libraries.navigation.internal.rw.k.class, new aa(0, com.google.android.libraries.navigation.internal.rw.k.class, tVar, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.di.p.class, new aa(1, com.google.android.libraries.navigation.internal.di.p.class, tVar, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.df.f.class, new aa(2, com.google.android.libraries.navigation.internal.df.f.class, tVar, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.df.b.class, new aa(3, com.google.android.libraries.navigation.internal.df.b.class, tVar, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.dz.b.class, new aa(4, com.google.android.libraries.navigation.internal.dz.b.class, tVar, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.df.a.class, new aa(5, com.google.android.libraries.navigation.internal.df.a.class, tVar, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.p002do.p.class, new aa(6, com.google.android.libraries.navigation.internal.p002do.p.class, tVar, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.p002do.a.class, new aa(7, com.google.android.libraries.navigation.internal.p002do.a.class, tVar, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.p002do.q.class, new aa(8, com.google.android.libraries.navigation.internal.p002do.q.class, tVar, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.p002do.o.class, new aa(9, com.google.android.libraries.navigation.internal.p002do.o.class, tVar, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.dd.d.class, new aa(10, com.google.android.libraries.navigation.internal.dd.d.class, tVar, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.db.d.class, new aa(11, com.google.android.libraries.navigation.internal.db.d.class, tVar, apVar));
        eVar.c(tVar, fvVar.a());
        com.google.android.libraries.navigation.internal.em.b bVar = this.K;
        bVar.a().e(this.M, this.L);
        this.f23441k.A();
        if (this.I.a().b() && this.T.compareAndSet(false, true)) {
            this.f23441k.f29386w.m();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.dz.i
    public final void g() {
        this.f23436f.e(null, this.I.a().a());
        this.K.a().h(this.M);
        this.E.b(this.F);
        this.H.d(this.V);
        this.G.e(this.C);
        com.google.android.libraries.navigation.internal.no.i iVar = this.f23441k;
        if (iVar == null) {
            ((com.google.android.libraries.navigation.internal.ye.h) f23431a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 400)).p("mapContainer is null in onStop().");
        } else {
            x xVar = this.B;
            gn gnVar = iVar.B;
            gnVar.e(xVar);
            gnVar.e(this.R);
        }
        q();
        if (this.Q != null) {
            ((com.google.android.libraries.navigation.internal.dd.m) this.J.a()).b(this.W);
            this.Q = null;
        }
        this.f23453w = -1.0f;
        this.f23454x = 0;
        this.f23448r.l(-1.0f);
        this.f23455y = false;
        bo boVar = this.f23432b.f16511f;
        if (boVar == null) {
            boVar = bo.f16490a;
        }
        if (boVar.f16492b) {
            this.f23448r.g();
        }
        this.f23442l = false;
    }

    @Override // com.google.android.libraries.navigation.internal.dz.i
    public final void h(com.google.android.libraries.navigation.internal.dz.f fVar) {
        this.f23440j.remove(fVar);
    }

    public final synchronized void i() {
        com.google.android.libraries.navigation.internal.ea.i iVar = this.f23443m.f23386l;
        if (iVar == null || !this.f23446p) {
            q();
            return;
        }
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("registerMyLocationEntities");
        try {
            if (this.f23441k == null) {
                ((com.google.android.libraries.navigation.internal.ye.h) f23431a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(401)).p("mapContainer is null in registerMyLocationEntities().");
                if (dVarB != null) {
                    Trace.endSection();
                }
            } else {
                q();
                this.f23444n = iVar;
                this.R.a(iVar);
                this.f23445o = true;
                if (dVarB != null) {
                    Trace.endSection();
                }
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

    /* JADX WARN: Code duplicated, block: B:69:0x00ce  */
    @Override // com.google.android.libraries.navigation.internal.dz.i
    public final void j(com.google.android.libraries.navigation.internal.ec.c cVar) {
        boolean zD;
        m mVar = this.f23443m;
        if (cVar != com.google.android.libraries.navigation.internal.ec.c.NONE && !cVar.f23673m) {
            ((com.google.android.libraries.navigation.internal.dq.c) mVar.f23380f.a()).c();
        }
        if (cVar != mVar.f23387m) {
            mVar.f23387m = cVar;
            switch (cVar) {
                case MAP:
                    bo boVar = mVar.f23375a.f16511f;
                    if (boVar == null) {
                        boVar = bo.f16490a;
                    }
                    zD = boVar.f16492b ? mVar.d(mVar.f23376b ? com.google.android.libraries.navigation.internal.ec.b.f23637d : com.google.android.libraries.navigation.internal.ec.b.f23636c) : mVar.d(mVar.f23376b ? com.google.android.libraries.navigation.internal.ec.b.f23635b : com.google.android.libraries.navigation.internal.ec.b.f23634a);
                    if (zD) {
                        i();
                    }
                    break;
                case DIRECTIONS_TWO_WHEELER:
                    zD = mVar.d(mVar.f23376b ? com.google.android.libraries.navigation.internal.ec.b.f23639f : com.google.android.libraries.navigation.internal.ec.b.f23638e);
                    if (zD) {
                        i();
                    }
                    break;
                case DIRECTIONS_DRIVE:
                    zD = mVar.d(mVar.f23376b ? com.google.android.libraries.navigation.internal.ec.b.f23641h : com.google.android.libraries.navigation.internal.ec.b.f23640g);
                    if (zD) {
                        i();
                    }
                    break;
                case DIRECTIONS_WALK:
                    zD = mVar.d(mVar.f23376b ? com.google.android.libraries.navigation.internal.ec.b.f23643j : com.google.android.libraries.navigation.internal.ec.b.f23642i);
                    if (zD) {
                        i();
                    }
                    break;
                case DIRECTIONS_BICYCLE:
                    zD = mVar.d(mVar.f23376b ? com.google.android.libraries.navigation.internal.ec.b.f23647n : com.google.android.libraries.navigation.internal.ec.b.f23646m);
                    if (zD) {
                        i();
                    }
                    break;
                case DIRECTIONS_TAXI:
                    zD = mVar.d(mVar.f23376b ? com.google.android.libraries.navigation.internal.ec.b.f23645l : com.google.android.libraries.navigation.internal.ec.b.f23644k);
                    if (zD) {
                        i();
                    }
                    break;
                case NAVIGATION:
                case NAVIGATION_CUSTOM_3D_CHEVRON:
                    zD = mVar.e();
                    if (zD) {
                        i();
                    }
                    break;
                case SAFETY_OFF_ROUTE_DRIVE:
                    zD = mVar.d(mVar.f23376b ? com.google.android.libraries.navigation.internal.ec.b.f23649p : com.google.android.libraries.navigation.internal.ec.b.f23648o);
                    if (zD) {
                        i();
                    }
                    break;
                case NONE:
                    if (mVar.f23386l != null) {
                        mVar.f23386l.b(false);
                    }
                    break;
                case INCOGNITO:
                    zD = mVar.d(com.google.android.libraries.navigation.internal.ec.b.f23650q);
                    if (zD) {
                        i();
                    }
                    break;
                case LITE_NAV:
                    zD = mVar.d(mVar.f23376b ? com.google.android.libraries.navigation.internal.ec.b.f23652s : com.google.android.libraries.navigation.internal.ec.b.f23651r);
                    if (zD) {
                        i();
                    }
                    break;
            }
        }
        z();
    }

    final void k(com.google.android.libraries.navigation.internal.dx.l lVar) {
        com.google.android.libraries.navigation.internal.dx.l lVar2 = this.f23448r;
        this.f23448r = lVar;
        if (lVar2 != null) {
            lVar2.close();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.dz.i
    public final void l(boolean z6) {
        this.S = z6;
        y();
    }

    @Override // com.google.android.libraries.navigation.internal.dz.i
    public final void m(boolean z6) {
        m mVar = this.f23443m;
        mVar.f23390p = z6;
        if (mVar.f23385k != null) {
            mVar.f23385k.f23509e = z6;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.dz.i
    public final void n() {
        this.f23448r.e();
    }

    @Override // com.google.android.libraries.navigation.internal.dz.i
    public final void o() {
        this.f23448r.f();
        s();
    }

    @Override // com.google.android.libraries.navigation.internal.dz.i
    public final void p() {
        this.f23448r.h();
        s();
    }

    public final synchronized void q() {
        if (this.f23445o) {
            if (this.f23441k == null) {
                ((com.google.android.libraries.navigation.internal.ye.h) f23431a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 402)).p("mapContainer is null in unregisterMyLocationEntities().");
                return;
            }
            com.google.android.libraries.navigation.internal.ea.i iVar = this.f23444n;
            if (iVar != null) {
                iVar.a();
            }
            this.f23444n = null;
            this.f23445o = false;
            this.R.a(null);
        }
    }

    public final void r(com.google.android.libraries.navigation.internal.dz.h hVar) {
        com.google.android.libraries.navigation.internal.nh.p pVar = this.O;
        if (pVar != null) {
            pVar.c(hVar);
        }
    }

    public final void s() {
        ac acVar = this.R;
        acVar.f23330b.d(acVar);
        acVar.f23330b.b();
    }

    @Override // com.google.android.libraries.navigation.internal.dz.i
    public final boolean t(com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        synchronized (this) {
            try {
                if (!this.f23446p) {
                    return false;
                }
                synchronized (this.f23447q) {
                    try {
                        if (!this.f23447q.f()) {
                            return false;
                        }
                        if (zVar != null) {
                            zVar.U(this.f23447q.f23678a);
                        }
                        return true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.dz.i
    public final int u() {
        return this.X;
    }

    @Override // com.google.android.libraries.navigation.internal.dz.i
    public final void v(int i7) {
        int i8 = this.X;
        if (i7 == i8) {
            return;
        }
        this.X = i7;
        int i9 = i7 - 1;
        if (i9 == 0) {
            if (i8 != 2) {
                k(new com.google.android.libraries.navigation.internal.dx.p(this.f23435e, false, null));
            }
            this.f23448r.d(false);
            if (i8 == 3) {
                synchronized (this.f23447q) {
                    this.f23447q.f23680c = false;
                }
            }
        } else if (i9 != 1) {
            bo boVar = this.f23432b.f16511f;
            if (boVar == null) {
                boVar = bo.f16490a;
            }
            k(new com.google.android.libraries.navigation.internal.dx.k(boVar));
        } else {
            if (i8 != 1) {
                k(new com.google.android.libraries.navigation.internal.dx.p(this.f23435e, false, null));
            }
            this.f23448r.d(true);
        }
        com.google.android.libraries.navigation.internal.di.o oVar = this.A;
        if (oVar != null) {
            this.f23448r.m(oVar);
        }
        z();
        y();
        s();
    }

    @Override // com.google.android.libraries.navigation.internal.dz.i
    public final void w() {
        m mVar = this.f23443m;
        if (mVar.f23385k != null) {
            mVar.f23385k.f23505a = 0.65f;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.dz.i
    public final void x() {
        this.f23448r.o();
    }
}

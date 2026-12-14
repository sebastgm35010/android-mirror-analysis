package com.google.android.libraries.navigation.internal.pf;

import android.os.SystemClock;
import androidx.tracing.Trace;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class bq implements bk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f31520a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.pf.bq");
    private final cb A;
    private final com.google.android.libraries.navigation.internal.nh.p B;
    private final com.google.android.libraries.navigation.internal.nh.p C;
    private final com.google.android.libraries.navigation.internal.nh.p D;
    private com.google.android.libraries.navigation.internal.nh.m E;
    private boolean F;
    private final com.google.android.libraries.navigation.internal.gb.f G;
    private final com.google.android.libraries.navigation.internal.kc.b H;
    private final com.google.android.libraries.navigation.internal.aff.a I;
    private final com.google.android.libraries.navigation.internal.ze.bk J;
    private final Executor K;
    private final bh L;
    private final com.google.android.libraries.navigation.internal.ya.an M;
    private final com.google.android.libraries.navigation.internal.nh.p N;
    private final com.google.android.libraries.navigation.internal.nu.au O;
    private final boolean P;
    private final boolean Q;
    private final com.google.android.libraries.navigation.internal.ow.dh R;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f31521b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f31522c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f31523d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kb.m f31524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final bt f31525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final bt f31526g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final cr f31527h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gb.o f31528i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f31529j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile boolean f31530k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f31531l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AtomicReference f31532m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final a f31533n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pk.g f31534o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final List f31535p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final List f31536q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.ol.d f31537r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.ol.d f31538s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nv.n f31539t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.my.a f31540u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final co f31541v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final AtomicBoolean f31542w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private bw f31543x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.oy.b f31544y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final bb f31545z;

    class a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final com.google.android.libraries.navigation.internal.ye.j f31546g = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.pf.bq$a");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f31547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f31548b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f31549c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public List f31550d = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public List f31551e = new ArrayList();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final com.google.android.libraries.navigation.internal.nh.p f31552f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f31553h;

        public a(com.google.android.libraries.navigation.internal.nh.p pVar, boolean z6) {
            this.f31552f = pVar;
            this.f31553h = z6;
        }

        final synchronized void a() {
            this.f31548b = true;
            this.f31547a = true;
            this.f31552f.c(Boolean.FALSE);
        }

        final synchronized void b() {
            this.f31549c = true;
            this.f31548b = false;
            this.f31547a = false;
            this.f31552f.c(Boolean.FALSE);
            List list = this.f31550d;
            this.f31550d = this.f31551e;
            this.f31551e = list;
            if (list.isEmpty()) {
                return;
            }
            ((com.google.android.libraries.navigation.internal.ye.h) f31546g.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 888)).p("Logic error in label pass completion; had pending listeners when starting a new pass");
            this.f31551e.clear();
        }

        final synchronized boolean c() {
            if (this.f31553h) {
                return (this.f31548b || this.f31549c || this.f31547a) ? false : true;
            }
            return (this.f31548b || this.f31549c) ? false : true;
        }
    }

    public bq(com.google.android.libraries.navigation.internal.oy.b bVar, com.google.android.libraries.navigation.internal.ow.dh dhVar, bb bbVar, cb cbVar, com.google.android.libraries.navigation.internal.gb.f fVar, com.google.android.libraries.navigation.internal.kc.b bVar2, com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.ze.bk bkVar, Executor executor, com.google.android.libraries.navigation.internal.pk.g gVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.my.a aVar3, com.google.android.libraries.navigation.internal.ql.f fVar2, boolean z6, com.google.android.libraries.navigation.internal.nu.au auVar, boolean z7, boolean z8) {
        bt btVar = new bt();
        this.f31525f = btVar;
        bt btVar2 = new bt();
        this.f31526g = btVar2;
        this.f31527h = new cr();
        this.f31528i = new bs();
        this.f31529j = new ArrayList();
        this.f31530k = true;
        this.f31542w = new AtomicBoolean(false);
        this.f31532m = new AtomicReference(null);
        Boolean bool = Boolean.FALSE;
        this.B = new com.google.android.libraries.navigation.internal.nh.p(bool);
        com.google.android.libraries.navigation.internal.nh.p pVar = new com.google.android.libraries.navigation.internal.nh.p(bool);
        this.C = pVar;
        this.D = new com.google.android.libraries.navigation.internal.nh.p(bool);
        this.F = false;
        this.f31535p = new ArrayList();
        this.f31536q = new ArrayList();
        this.M = com.google.android.libraries.navigation.internal.ya.a.f39427a;
        this.Q = false;
        this.f31544y = bVar;
        this.R = dhVar;
        this.f31545z = bbVar;
        this.A = cbVar;
        this.G = fVar;
        this.H = bVar2;
        this.I = aVar;
        com.google.android.libraries.navigation.internal.nv.n nVar = (com.google.android.libraries.navigation.internal.nv.n) aVar.a();
        this.f31539t = nVar;
        this.J = bkVar;
        this.K = executor;
        this.f31540u = aVar3;
        this.f31534o = gVar;
        this.L = new bh(gVar, aVar, aVar2, fVar2);
        this.N = new com.google.android.libraries.navigation.internal.nh.p(com.google.android.libraries.navigation.internal.nu.ad.f29465a);
        this.O = auVar;
        this.f31541v = new co(nVar.m(), bVar2);
        this.P = z7;
        this.f31533n = new a(pVar, z8);
        com.google.android.libraries.navigation.internal.kb.m mVar = (com.google.android.libraries.navigation.internal.kb.m) bVar2.a(com.google.android.libraries.navigation.internal.kd.q.f27551d);
        this.f31524e = mVar;
        btVar2.f31562g = z6 ? com.google.android.libraries.navigation.internal.ps.aq.f32417b : com.google.android.libraries.navigation.internal.ps.aq.f32416a;
        btVar.f31562g = z6 ? com.google.android.libraries.navigation.internal.ps.aq.f32417b : com.google.android.libraries.navigation.internal.ps.aq.f32416a;
        btVar2.f31567l = mVar.a();
        btVar.f31567l = mVar.a();
    }

    private final void A() {
        bw bwVar = this.f31543x;
        if (bwVar == null || !this.F) {
            return;
        }
        ce ceVar = new ce(this.f31543x.f31582a, this.I);
        com.google.android.libraries.navigation.internal.kc.b bVar = this.H;
        bw bwVar2 = this.f31543x;
        com.google.android.libraries.navigation.internal.oj.t tVar = bwVar2.f31583b;
        com.google.android.libraries.geo.mapcore.renderer.ax axVar = bwVar2.f31582a;
        com.google.android.libraries.navigation.internal.ow.dh dhVar = this.R;
        bb bbVar = this.f31545z;
        co coVar = this.f31541v;
        com.google.android.libraries.navigation.internal.my.a aVar = this.f31540u;
        this.I.a();
        cz czVar = new cz(bVar, tVar, axVar, dhVar, bbVar, coVar, aVar, this.B, this.D);
        bw bwVar3 = this.f31543x;
        if (bwVar3 != null) {
            bwVar3.f31582a.f4550f = czVar;
        }
        ec ecVar = new ec(czVar, ceVar, this.A, this.f31544y, new bj(this.G), new ep(this.G), this.R, this.f31541v, this.I, this.L, new cv(), this.N, this.f31525f.f31562g);
        ecVar.f31753d.f31683b = false;
        bu buVar = new bu(this, ecVar, this.J, this.K);
        this.f31525f.f31556a = bwVar.f31583b.u();
        this.f31525f.f31558c = bwVar.f31583b.q();
        this.f31525f.f31559d = bwVar.f31583b.p();
        this.f31525f.f31560e = bwVar.f31583b.l();
        com.google.android.libraries.navigation.internal.oj.k kVar = bwVar.f31583b.f30015b;
        if (kVar != null) {
            this.f31525f.f31564i = kVar.c();
        }
        bv bvVar = new bv(new com.google.android.libraries.navigation.internal.oj.t(bwVar.f31583b), ecVar, buVar, new Runnable() { // from class: com.google.android.libraries.navigation.internal.pf.bn
            @Override // java.lang.Runnable
            public final void run() {
                this.f31516a.z();
            }
        });
        this.f31532m.set(bvVar);
        this.f31543x.f31582a.f(bvVar.f31581d);
        bu buVar2 = bvVar.f31580c;
        buVar2.f31573e.aC(buVar2.f31572d.submit(buVar2));
        buVar2.f31569a = true;
        r();
    }

    private final void B(boolean z6) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        bv bvVar = (bv) this.f31532m.get();
        if (bvVar != null) {
            Runnable runnable = new Runnable() { // from class: com.google.android.libraries.navigation.internal.pf.bm
                @Override // java.lang.Runnable
                public final void run() {
                    countDownLatch.countDown();
                }
            };
            com.google.android.libraries.navigation.internal.ze.bk bkVar = this.J;
            bu buVar = bvVar.f31580c;
            if (buVar.f31569a) {
                buVar.f31573e.l(runnable, bkVar);
            } else {
                bkVar.execute(runnable);
            }
            bvVar.f31580c.b();
            try {
                countDownLatch.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            bvVar = null;
        }
        synchronized (this) {
            try {
                if (z6) {
                    synchronized (this.f31521b) {
                        try {
                            ArrayList arrayList = new ArrayList();
                            for (br brVar : this.f31522c) {
                                if (brVar.f31554a.X()) {
                                    brVar.a();
                                    this.f31528i.g(brVar);
                                } else {
                                    arrayList.add(brVar);
                                }
                            }
                            this.f31522c = arrayList;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    com.google.android.libraries.navigation.internal.yc.em emVar = new com.google.android.libraries.navigation.internal.yc.em();
                    int size = this.f31529j.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        cs csVar = (cs) this.f31529j.get(i7);
                        if (csVar.X()) {
                            ((cs) this.f31529j.get(i7)).d(this);
                            emVar.h(csVar);
                        }
                    }
                    this.f31529j.removeAll(emVar.g());
                } else {
                    int size2 = this.f31529j.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        ((cs) this.f31529j.get(i8)).d(this);
                    }
                    this.f31529j.clear();
                }
                this.f31531l = true;
                if (bvVar != null) {
                    bw bwVar = this.f31543x;
                    if (bwVar != null) {
                        bwVar.f31582a.n(bvVar.f31581d);
                    }
                    ct ctVar = bvVar.f31579b;
                    ((ec) ctVar).f31751b.j();
                    ((ec) ctVar).f31754e.b();
                    ((ec) ctVar).f31753d.b();
                    ((ec) ctVar).f31750a.c();
                    ((ec) ctVar).f31752c.a();
                    this.f31541v.c();
                    this.f31532m.set(null);
                }
                this.F = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z6) {
            return;
        }
        this.J.shutdown();
    }

    private final synchronized boolean C(com.google.android.libraries.navigation.internal.oj.t tVar) {
        com.google.android.libraries.navigation.internal.oj.k kVar;
        try {
            com.google.android.libraries.navigation.internal.oj.k kVar2 = tVar.f30015b;
            if (kVar2 == null || ((kVar = this.f31525f.f31564i) != null && kVar2.b().equals(kVar.b()) && kVar2.a().equals(kVar.a()))) {
                return false;
            }
            this.f31525f.f31564i = kVar2.c();
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.qi.g
    public final void a(com.google.android.libraries.navigation.internal.qi.k kVar) {
        if (!kVar.o() || kVar.c() == null) {
            return;
        }
        r();
    }

    @Override // com.google.android.libraries.navigation.internal.pf.bk
    public final synchronized com.google.android.libraries.navigation.internal.nh.m b() {
        try {
            if (this.E == null) {
                com.google.android.libraries.navigation.internal.nh.p pVar = this.C;
                com.google.android.libraries.navigation.internal.nh.p pVar2 = this.B;
                final com.google.android.libraries.navigation.internal.nh.o oVar = pVar.f29299a;
                final com.google.android.libraries.navigation.internal.nh.o oVar2 = pVar2.f29299a;
                this.E = new com.google.android.libraries.navigation.internal.nh.i(new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.pf.bl
                    @Override // com.google.android.libraries.navigation.internal.ya.br
                    public final Object a() {
                        Boolean bool = (Boolean) oVar.c();
                        Boolean bool2 = (Boolean) oVar2.c();
                        boolean z6 = false;
                        if (bool != null && bool2 != null && bool.booleanValue() && bool2.booleanValue()) {
                            z6 = true;
                        }
                        return Boolean.valueOf(z6);
                    }
                }, com.google.android.libraries.navigation.internal.ze.ac.INSTANCE, oVar2, oVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.E;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.bk
    public final synchronized com.google.android.libraries.navigation.internal.ph.d c() {
        return this.f31525f.f31561f;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.bk
    public final void d(com.google.android.libraries.navigation.internal.nu.ab abVar) {
        synchronized (this.f31535p) {
            try {
                if (!this.f31535p.contains(abVar)) {
                    this.f31535p.add(abVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pf.bk
    public final void e(com.google.android.libraries.navigation.internal.nu.ac acVar) {
        synchronized (this.f31536q) {
            try {
                if (!this.f31536q.contains(acVar)) {
                    this.f31536q.add(acVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pf.bk
    public final synchronized void f(com.google.android.libraries.navigation.internal.nu.ak akVar) {
        this.f31541v.f31643d.add(akVar);
    }

    @Override // com.google.android.libraries.navigation.internal.pf.bk
    public final void g(cs csVar) {
        synchronized (this.f31521b) {
            ArrayList arrayList = this.f31522c;
            br brVar = (br) this.f31528i.c();
            brVar.b(csVar, 1);
            arrayList.add(brVar);
        }
        r();
    }

    @Override // com.google.android.libraries.navigation.internal.pf.bk
    public final synchronized void h() {
        this.f31525f.f31563h = true;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.bk
    public final synchronized void i(com.google.android.libraries.navigation.internal.nu.af afVar) {
        bt btVar = this.f31525f;
        if (btVar.f31565j != afVar) {
            btVar.f31565j = afVar;
            r();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pf.bk
    public final void j() {
        B(false);
    }

    @Override // com.google.android.libraries.navigation.internal.pf.bk
    public final void k() {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("LabelControllerImpl.onGLContextChanged");
        try {
            B(true);
            synchronized (this) {
                try {
                    this.F = true;
                    A();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (dVarB != null) {
                Trace.endSection();
            }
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

    @Override // com.google.android.libraries.navigation.internal.pf.bk
    public final void l(cs csVar) {
        synchronized (this.f31521b) {
            ArrayList arrayList = this.f31522c;
            br brVar = (br) this.f31528i.c();
            brVar.b(csVar, 3);
            arrayList.add(brVar);
        }
        r();
    }

    @Override // com.google.android.libraries.navigation.internal.pf.bk
    public final void m(Runnable runnable, Executor executor) {
        boolean z6;
        a aVar = this.f31533n;
        synchronized (aVar) {
            try {
                z6 = false;
                if (aVar.f31547a) {
                    aVar.f31551e.add(new bp(runnable, executor));
                } else if (aVar.f31549c) {
                    aVar.f31550d.add(new bp(runnable, executor));
                } else {
                    z6 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z6) {
            executor.execute(runnable);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pf.bk
    public final void n(com.google.android.libraries.navigation.internal.nu.ab abVar) {
        synchronized (this.f31535p) {
            this.f31535p.remove(abVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pf.bk
    public final void o(com.google.android.libraries.navigation.internal.nu.ac acVar) {
        synchronized (this.f31536q) {
            this.f31536q.remove(acVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pf.bk
    public final void p(cs csVar) {
        synchronized (this.f31521b) {
            ArrayList arrayList = this.f31522c;
            br brVar = (br) this.f31528i.c();
            brVar.b(csVar, 2);
            arrayList.add(brVar);
        }
        r();
    }

    @Override // com.google.android.libraries.navigation.internal.pf.bk
    public final void q(cs csVar, cs csVar2) {
        synchronized (this.f31521b) {
            if (csVar != null) {
                try {
                    ArrayList arrayList = this.f31522c;
                    br brVar = (br) this.f31528i.c();
                    brVar.b(csVar, 2);
                    arrayList.add(brVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (csVar2 != null) {
                ArrayList arrayList2 = this.f31522c;
                br brVar2 = (br) this.f31528i.c();
                brVar2.b(csVar2, 1);
                arrayList2.add(brVar2);
            }
        }
        r();
    }

    @Override // com.google.android.libraries.navigation.internal.pf.bk
    public final void r() {
        if (this.f31542w.get()) {
            return;
        }
        this.f31533n.a();
        bv bvVar = (bv) this.f31532m.get();
        if (bvVar == null || bvVar.f31580c.f31573e.isDone()) {
            return;
        }
        boolean z6 = ((ec) bvVar.f31579b).f31755f;
        synchronized (this) {
            com.google.android.libraries.navigation.internal.kb.l lVar = this.f31525f.f31567l;
            com.google.android.libraries.navigation.internal.ya.ar.q(lVar);
            lVar.b();
            this.f31525f.f31566k = SystemClock.elapsedRealtime();
        }
        bvVar.f31580c.a();
    }

    @Override // com.google.android.libraries.navigation.internal.pf.bk
    public final synchronized void s(com.google.android.libraries.navigation.internal.ph.d dVar) {
        bt btVar = this.f31525f;
        if (btVar.f31561f != dVar) {
            btVar.f31561f = dVar;
            r();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pf.bk
    public final void t(boolean z6) {
        this.f31542w.set(z6);
    }

    @Override // com.google.android.libraries.navigation.internal.pf.bk
    public final synchronized void u(com.google.android.libraries.navigation.internal.ps.aq aqVar) {
        bt btVar = this.f31525f;
        if (btVar.f31562g != aqVar) {
            btVar.f31562g = aqVar;
            r();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pf.bk
    public final synchronized void v(com.google.android.libraries.geo.mapcore.renderer.ax axVar, com.google.android.libraries.navigation.internal.oj.t tVar) {
        try {
            if (this.f31543x != null) {
                return;
            }
            this.f31543x = new bw(axVar, tVar);
            com.google.android.libraries.navigation.internal.oj.k kVar = tVar.f30015b;
            if (kVar != null) {
                kVar.e(new bo(this));
            }
            A();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pf.bk
    public final boolean w() {
        if (!this.f31530k || this.f31542w.get()) {
            return true;
        }
        synchronized (this) {
            try {
                if (this.f31543x != null && this.F) {
                    bv bvVar = (bv) this.f31532m.get();
                    com.google.android.libraries.navigation.internal.ya.ar.q(bvVar);
                    if (((ec) bvVar.f31579b).f31753d.g()) {
                        return this.f31533n.c();
                    }
                    return false;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pf.bk
    public final void x() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.pf.bk
    public final void y() {
        if (!this.f31530k) {
            this.f31530k = true;
            r();
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005e A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:3:0x0001, B:6:0x0007, B:8:0x002b, B:10:0x0038, B:15:0x0046, B:20:0x005e, B:24:0x0072, B:18:0x0050, B:21:0x0069, B:23:0x006f), top: B:31:0x0001 }] */
    public final synchronized void z() {
        try {
            bw bwVar = this.f31543x;
            if (bwVar != null) {
                bt btVar = this.f31525f;
                com.google.android.libraries.navigation.internal.oj.t tVar = bwVar.f31583b;
                btVar.f31558c = tVar.q();
                this.f31525f.f31559d = tVar.p();
                this.f31525f.f31560e = tVar.l();
                this.f31525f.f31557b = tVar.f30014a;
                if (this.f31530k) {
                    com.google.android.libraries.navigation.internal.ol.d dVarU = tVar.u();
                    boolean z6 = false;
                    if (dVarU.equals(this.f31538s) && !this.f31538s.equals(this.f31537r)) {
                        z6 = true;
                    }
                    if (this.f31539t.q() && z6) {
                        C(tVar);
                        this.f31525f.f31556a = dVarU;
                        r();
                    } else {
                        bt btVar2 = this.f31525f;
                        if (bx.a(dVarU, btVar2.f31556a, btVar2.f31559d, btVar2.f31560e)) {
                            C(tVar);
                            this.f31525f.f31556a = dVarU;
                            r();
                        } else if (C(tVar)) {
                            r();
                        }
                    }
                    this.f31537r = this.f31538s;
                    this.f31538s = dVarU;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}

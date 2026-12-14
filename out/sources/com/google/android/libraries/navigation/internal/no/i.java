package com.google.android.libraries.navigation.internal.no;

import android.graphics.Point;
import android.view.View;
import androidx.tracing.Trace;
import com.google.android.libraries.geo.mapcore.api.model.ax;
import com.google.android.libraries.geo.mapcore.api.model.ba;
import com.google.android.libraries.navigation.internal.np.m;
import com.google.android.libraries.navigation.internal.np.n;
import com.google.android.libraries.navigation.internal.np.u;
import com.google.android.libraries.navigation.internal.oj.t;
import com.google.android.libraries.navigation.internal.oq.s;
import com.google.android.libraries.navigation.internal.ow.gn;
import com.google.android.libraries.navigation.internal.pl.k;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ze.by;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements n {
    public final Executor A;
    public final gn B;
    public final com.google.android.libraries.navigation.internal.qb.a C;
    private final com.google.android.libraries.navigation.internal.qc.a D;
    private final com.google.android.libraries.navigation.internal.ph.c E;
    private boolean F;
    private com.google.android.libraries.navigation.internal.oj.c J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kc.b f29364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f29365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ih.e f29366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pn.d f29367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aff.a f29368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aff.a f29369f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f29370g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ba f29371h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ax f29372i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f29373j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f29374k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f29375l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f29376m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f29380q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final s f29381r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final u f29382s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final m f29384u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.oy.b f29385v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final k f29386w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f29388y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ScheduledExecutorService f29389z;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final by f29377n = new by();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final List f29378o = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    boolean f29379p = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile boolean f29383t = false;
    private boolean G = false;
    private Set H = new HashSet();
    private final Object I = new Object();
    private final AtomicBoolean K = new AtomicBoolean(false);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final AtomicBoolean f29387x = new AtomicBoolean(false);

    public i(com.google.android.libraries.navigation.internal.aei.a aVar, m mVar, com.google.android.libraries.navigation.internal.aei.a aVar2, com.google.android.libraries.navigation.internal.aei.a aVar3, com.google.android.libraries.navigation.internal.oy.b bVar, com.google.android.libraries.navigation.internal.ph.c cVar, com.google.android.libraries.navigation.internal.aei.a aVar4, gn gnVar, com.google.android.libraries.navigation.internal.aei.a aVar5, s sVar, k kVar, com.google.android.libraries.navigation.internal.qb.a aVar6, com.google.android.libraries.navigation.internal.kc.b bVar2, com.google.android.libraries.navigation.internal.mb.b bVar3, com.google.android.libraries.navigation.internal.ih.e eVar, com.google.android.libraries.navigation.internal.qc.a aVar7, com.google.android.libraries.navigation.internal.pn.d dVar, ScheduledExecutorService scheduledExecutorService, Executor executor, com.google.android.libraries.navigation.internal.aff.a aVar8, com.google.android.libraries.navigation.internal.aff.a aVar9, com.google.android.libraries.navigation.internal.aei.a aVar10, ba baVar, u uVar) {
        this.f29373j = aVar;
        this.f29384u = mVar;
        this.f29374k = aVar2;
        this.f29375l = aVar3;
        this.f29385v = bVar;
        this.f29376m = aVar4;
        this.B = gnVar;
        this.f29364a = bVar2;
        this.f29365b = bVar3;
        this.f29366c = eVar;
        this.f29367d = dVar;
        this.E = cVar;
        this.f29380q = aVar5;
        this.f29381r = sVar;
        this.f29386w = kVar;
        this.C = aVar6;
        this.f29389z = scheduledExecutorService;
        this.A = executor;
        this.D = aVar7;
        this.f29368e = aVar8;
        this.f29369f = aVar9;
        this.f29370g = aVar10;
        this.f29371h = baVar;
        this.f29372i = new ax(baVar);
        new ArrayList();
        this.f29382s = uVar;
    }

    private final com.google.android.libraries.navigation.internal.og.a E() {
        return ((f) this.f29373j.a()).b();
    }

    private final synchronized void F() {
        if (!this.f29377n.isDone()) {
            com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("MapContainer.ensureMapStarted");
            try {
                b().g(E(), ((f) this.f29373j.a()).e());
                b().x(this.E);
                if (!((com.google.android.libraries.navigation.internal.np.f) this.f29380q.a()).e()) {
                    b().I(false);
                } else if (!this.G && !this.f29383t) {
                    com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("MapContainer.startTrackingLocation");
                    try {
                        this.f29383t = true;
                        if (dVarB2 != null) {
                            Trace.endSection();
                        }
                    } catch (Throwable th) {
                        if (dVarB2 != null) {
                            try {
                                Trace.endSection();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                }
                synchronized (this.I) {
                    try {
                        Set set = this.H;
                        if (set != null) {
                            this.H = null;
                            Iterator it = set.iterator();
                            while (it.hasNext()) {
                                f((com.google.android.libraries.navigation.internal.ok.d) it.next());
                            }
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                synchronized (this.f29378o) {
                    try {
                        this.f29379p = true;
                        Iterator it2 = this.f29378o.iterator();
                        while (it2.hasNext()) {
                            ((Runnable) it2.next()).run();
                        }
                        this.f29378o.clear();
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                this.f29377n.d(b());
                if (dVarB != null) {
                    Trace.endSection();
                }
            } catch (Throwable th5) {
                if (dVarB != null) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                }
                throw th5;
            }
        }
    }

    public final void A() {
        this.G = true;
        if (this.f29383t) {
            com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("MapContainer.stopTrackingLocation");
            try {
                this.f29383t = false;
                b().I(false);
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
    }

    public final boolean B(com.google.android.libraries.navigation.internal.np.h hVar) {
        return b().J(hVar);
    }

    public final boolean C() {
        return b().L();
    }

    public final void D(final com.google.android.libraries.navigation.internal.oj.c cVar) {
        if (!this.F) {
            this.J = cVar;
            return;
        }
        if (this.f29377n.isDone()) {
            View viewA = ((f) this.f29373j.a()).e().a();
            if (viewA.getWidth() > 0 && viewA.getHeight() > 0) {
                b().P(cVar);
                return;
            }
        }
        ((f) this.f29373j.a()).e().a().post(new Runnable() { // from class: com.google.android.libraries.navigation.internal.no.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f29362a.b().P(cVar);
            }
        });
    }

    public final View a() {
        return ((f) this.f29373j.a()).e().a();
    }

    public final e b() {
        return ((f) this.f29373j.a()).a();
    }

    @Override // com.google.android.libraries.navigation.internal.np.n
    public final t c() {
        return ((f) this.f29373j.a()).c();
    }

    public final com.google.android.libraries.navigation.internal.ol.d d() {
        return c().u();
    }

    public final com.google.android.libraries.geo.mapcore.renderer.ax e() {
        return (com.google.android.libraries.geo.mapcore.renderer.ax) this.f29376m.a();
    }

    public final void f(com.google.android.libraries.navigation.internal.ok.d dVar) {
        synchronized (this.I) {
            try {
                Set set = this.H;
                if (set == null) {
                    b().W(dVar);
                } else {
                    set.add(dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(com.google.android.libraries.navigation.internal.oj.c cVar) {
        D(cVar);
    }

    public final void h() {
        b().e();
    }

    public final void i(Point point) {
        this.f29382s.a(point);
    }

    public final void j() {
        if (this.f29377n.isDone()) {
            b().h();
        }
        synchronized (this.f29378o) {
            this.f29378o.clear();
        }
    }

    public final void k() {
        if (this.K.compareAndSet(false, true)) {
            this.f29386w.j();
        }
    }

    public final void l() {
        b().j();
    }

    public final void m() {
        this.F = true;
        F();
        b().k();
        com.google.android.libraries.navigation.internal.qc.a aVar = this.D;
        synchronized (aVar) {
            aVar.f33238a++;
        }
        aVar.b();
        com.google.android.libraries.navigation.internal.oj.c cVar = this.J;
        if (cVar != null) {
            D(cVar);
            this.J = null;
        }
    }

    public final void n() {
        c cVar;
        com.google.android.libraries.navigation.internal.np.i iVar;
        com.google.android.libraries.navigation.internal.ol.d dVarU = c().u();
        if (this.f29388y && (iVar = (cVar = (c) this.f29380q.a()).f29349b) != null) {
            iVar.b(dVarU, Boolean.TRUE.equals(cVar.f29352e));
        }
        com.google.android.libraries.navigation.internal.qc.a aVar = this.D;
        synchronized (aVar) {
            ar.k(aVar.f33238a > 0);
            aVar.f33238a--;
        }
        aVar.b();
        b().l();
        this.F = false;
    }

    public final void o(com.google.android.libraries.navigation.internal.ok.d dVar) {
        synchronized (this.I) {
            try {
                Set set = this.H;
                if (set == null) {
                    b().X(dVar);
                } else {
                    set.remove(dVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void p(final String str) {
        synchronized (this.f29378o) {
            try {
                if (this.f29379p) {
                    b().m(str);
                } else {
                    this.f29378o.add(new Runnable() { // from class: com.google.android.libraries.navigation.internal.no.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f29360a.p(str);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void q(com.google.android.libraries.navigation.internal.ok.b bVar) {
        ((f) this.f29373j.a()).d().e(bVar);
    }

    public final void r(com.google.android.libraries.navigation.internal.pu.a aVar) {
        com.google.android.libraries.navigation.internal.pm.j jVar = (com.google.android.libraries.navigation.internal.pm.j) E();
        jVar.f32165d = aVar;
        jVar.m();
        b().o(aVar);
    }

    public final void s(boolean z6) {
        b().t(z6);
    }

    public final void t(com.google.android.libraries.navigation.internal.np.h hVar, boolean z6) {
        b().y(hVar, z6);
    }

    public final void u() {
        b().B();
    }

    public final void v() {
        b().C();
    }

    public final void w() {
        b().D();
    }

    public final void x(boolean z6) {
        b().F(z6);
    }

    public final void y(boolean z6) {
        b().G(z6);
    }

    public final void z() {
        b().H();
    }
}

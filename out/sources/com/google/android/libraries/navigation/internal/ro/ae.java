package com.google.android.libraries.navigation.internal.ro;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.os.Vibrator;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class ae implements com.google.android.libraries.navigation.internal.rp.d, an, ds, dt {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f34209q = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f34210s = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ro.ae");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.rp.a f34211t = new z();
    private final com.google.android.libraries.navigation.internal.rp.p A;
    private final ex B;
    private final cn C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f34212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.rc.f f34213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f34214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hi.d f34215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ct f34216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ze.bl f34217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Deprecated
    public final com.google.android.libraries.navigation.internal.ze.bl f34218g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Executor f34219h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ao f34220i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public BroadcastReceiver f34221j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f34222k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f34223l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.rs.d f34224m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public dv f34225n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public dv f34226o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.rp.j f34227p;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ai f34228u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ai f34229v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final ai f34230w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gk.d f34231x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rr.h f34232y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.sl.c f34233z;

    static {
        EnumSet.of(com.google.android.libraries.navigation.internal.rs.c.PREPARE, com.google.android.libraries.navigation.internal.rs.c.ACT, com.google.android.libraries.navigation.internal.rs.c.SUCCESS, com.google.android.libraries.navigation.internal.rs.c.OTHER_WITH_LOCALIZED_NAME);
    }

    public ae(Application application, com.google.android.libraries.navigation.internal.rc.f fVar, com.google.android.libraries.navigation.internal.ze.bl blVar, com.google.android.libraries.navigation.internal.ze.bl blVar2, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.gk.d dVar2, cn cnVar, ct ctVar, com.google.android.libraries.navigation.internal.rp.p pVar, com.google.android.libraries.navigation.internal.sl.c cVar, com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.aei.a aVar2, com.google.android.libraries.navigation.internal.rr.h hVar) {
        ci ciVar = new ci(application.getResources(), cnVar, dVar);
        dw dwVar = new dw(application.getResources(), cnVar, dVar);
        et etVar = new et((Vibrator) application.getSystemService("vibrator"));
        ex exVar = new ex(eVar);
        this.f34227p = new aa(this);
        this.f34212a = application;
        this.f34213b = fVar;
        this.f34215d = dVar;
        this.f34231x = dVar2;
        this.f34217f = blVar;
        this.f34218g = blVar2;
        this.f34219h = new com.google.android.libraries.navigation.internal.ze.bx(blVar2);
        this.f34232y = hVar;
        this.f34228u = ciVar;
        this.f34229v = dwVar;
        this.f34230w = etVar;
        this.B = exVar;
        this.f34233z = cVar;
        this.f34216e = ctVar;
        this.f34214c = eVar;
        this.f34223l = aVar;
        this.f34222k = aVar2;
        this.A = pVar;
        this.C = cnVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.ds
    public final ai a() {
        return this.f34228u;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.ds
    public final ai b() {
        return this.f34229v;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.ds
    public final ai c() {
        return this.f34230w;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.ds
    public final dz d() {
        return (dz) this.f34223l.a();
    }

    @Override // com.google.android.libraries.navigation.internal.ro.ds
    public final ea e() {
        return (ea) this.f34222k.a();
    }

    @Override // com.google.android.libraries.navigation.internal.ro.ds
    public final ex f() {
        return this.B;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.an
    public final com.google.android.libraries.navigation.internal.rp.g g() {
        com.google.android.libraries.navigation.internal.ze.bh bhVarI = com.google.android.libraries.navigation.internal.ze.ax.i(new ad(this), this.f34219h);
        if (bhVarI.isDone()) {
            try {
                return (com.google.android.libraries.navigation.internal.rp.g) com.google.android.libraries.navigation.internal.ze.ax.l(bhVarI);
            } catch (ExecutionException unused) {
            }
        }
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.ds
    public final com.google.android.libraries.navigation.internal.sl.c h() {
        return this.f34233z;
    }

    @Override // com.google.android.libraries.navigation.internal.rp.d
    public final com.google.android.libraries.navigation.internal.ze.bh i(com.google.android.libraries.navigation.internal.rs.d dVar, final com.google.android.libraries.navigation.internal.rp.g gVar, final com.google.android.libraries.navigation.internal.rp.c cVar) {
        if (!o(gVar)) {
            com.google.android.libraries.navigation.internal.rp.p pVar = this.A;
            com.google.android.libraries.navigation.internal.rc.f fVar = this.f34213b;
            if (!pVar.f34703a || !pVar.a() || (fVar.b() == com.google.android.libraries.navigation.internal.rc.m.CRUISING && (gVar == com.google.android.libraries.navigation.internal.rp.g.f34667a || gVar == com.google.android.libraries.navigation.internal.rp.g.f34671e))) {
                com.google.android.libraries.navigation.internal.rp.p pVar2 = this.A;
                com.google.android.libraries.navigation.internal.rc.f fVar2 = this.f34213b;
                if (!pVar2.f34704b || (fVar2.b() == com.google.android.libraries.navigation.internal.rc.m.CRUISING && (gVar == com.google.android.libraries.navigation.internal.rp.g.f34667a || gVar == com.google.android.libraries.navigation.internal.rp.g.f34671e))) {
                    if (cVar != null) {
                        com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
                        cVar.b(com.google.android.libraries.navigation.internal.rp.b.f34661a);
                    }
                    return com.google.android.libraries.navigation.internal.ze.ax.g(f34211t);
                }
            }
        }
        if (dVar == null) {
            if (cVar != null) {
                com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
                cVar.b(com.google.android.libraries.navigation.internal.rp.b.f34661a);
            }
            return com.google.android.libraries.navigation.internal.ze.ax.g(f34211t);
        }
        com.google.android.libraries.navigation.internal.ze.bl blVar = this.f34217f;
        com.google.android.libraries.navigation.internal.ze.bl blVar2 = this.f34218g;
        ao aoVar = this.f34220i;
        Objects.requireNonNull(aoVar);
        ct ctVar = this.f34216e;
        com.google.android.libraries.navigation.internal.hi.d dVar2 = this.f34215d;
        Application application = this.f34212a;
        final dv dvVar = new dv(blVar, blVar2, aoVar, ctVar, dVar, dVar2, gVar, cVar, application.getApplicationContext(), application.getResources(), this.A, this.C, this.f34213b, this.f34231x, this, this);
        return com.google.android.libraries.navigation.internal.ze.ax.i(new Callable() { // from class: com.google.android.libraries.navigation.internal.ro.s
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ae aeVar = this.f34648a;
                dv dvVar2 = aeVar.f34225n;
                com.google.android.libraries.navigation.internal.rs.d dVar3 = dvVar2 != null ? dvVar2.f34503d : aeVar.f34224m;
                dv dvVar3 = dvVar;
                if (!gVar.a() && dVar3 != null && !dvVar3.i(dVar3)) {
                    final com.google.android.libraries.navigation.internal.rp.c cVar2 = cVar;
                    aeVar.f34217f.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i7 = ae.f34209q;
                            com.google.android.libraries.navigation.internal.rp.c cVar3 = cVar2;
                            if (cVar3 != null) {
                                cVar3.b(com.google.android.libraries.navigation.internal.rp.b.f34661a);
                            }
                        }
                    });
                } else if (aeVar.f34225n != null) {
                    aeVar.l();
                    aeVar.f34226o = dvVar3;
                } else {
                    aeVar.n(dvVar3);
                }
                return dvVar3;
            }
        }, this.f34219h);
    }

    @Override // com.google.android.libraries.navigation.internal.rp.d
    public final void j(final com.google.android.libraries.navigation.internal.rp.a aVar) {
        this.f34219h.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.u
            @Override // java.lang.Runnable
            public final void run() {
                com.google.android.libraries.navigation.internal.rp.a aVar2 = aVar;
                ae aeVar = this.f34653a;
                if (aVar2 == aeVar.f34226o) {
                    aeVar.l();
                } else if (aeVar.f34225n == aVar2) {
                    aeVar.k();
                }
            }
        });
    }

    public final void k() {
        final dv dvVar = this.f34225n;
        if (dvVar != null) {
            this.f34225n = null;
            this.f34217f.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.o
                @Override // java.lang.Runnable
                public final void run() {
                    dvVar.c();
                }
            });
        }
    }

    public final void l() {
        final com.google.android.libraries.navigation.internal.rp.c cVar;
        dv dvVar = this.f34226o;
        this.f34226o = null;
        if (dvVar == null || (cVar = dvVar.f34509j) == null) {
            return;
        }
        this.f34217f.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.w
            @Override // java.lang.Runnable
            public final void run() {
                int i7 = ae.f34209q;
                cVar.b(com.google.android.libraries.navigation.internal.rp.b.f34662b);
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.ro.dt
    public final void m() {
        com.google.android.libraries.navigation.internal.ze.ax.m(com.google.android.libraries.navigation.internal.ze.j.h(com.google.android.libraries.navigation.internal.ze.ax.i(new Callable() { // from class: com.google.android.libraries.navigation.internal.ro.x
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ae aeVar = this.f34659a;
                dv dvVar = aeVar.f34225n;
                if (dvVar != null) {
                    aeVar.f34224m = dvVar.f34503d;
                }
                dv dvVar2 = aeVar.f34226o;
                boolean z6 = true;
                if (dvVar2 != null && aeVar.o(dvVar2.f34510k)) {
                    z6 = false;
                }
                return Boolean.valueOf(z6);
            }
        }, this.f34219h), new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.ro.y
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                if (!((Boolean) obj).booleanValue()) {
                    return Boolean.TRUE;
                }
                ao aoVar = this.f34660a.f34220i;
                com.google.android.libraries.navigation.internal.ya.ar.q(aoVar);
                return Boolean.valueOf(aoVar.b());
            }
        }, this.f34217f), new ac(this), this.f34219h);
    }

    public final void n(final dv dvVar) {
        this.f34225n = dvVar;
        final int i7 = dvVar.f34510k.c() == 7 ? 5 : 6;
        this.f34218g.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.v
            @Override // java.lang.Runnable
            public final void run() {
                ao aoVar = this.f34655a.f34220i;
                com.google.android.libraries.navigation.internal.ya.ar.q(aoVar);
                aoVar.c(i7);
                dvVar.g();
            }
        });
    }

    public final boolean o(com.google.android.libraries.navigation.internal.rp.g gVar) {
        if (this.f34216e.e(gVar)) {
            return false;
        }
        if (this.f34213b.b() == com.google.android.libraries.navigation.internal.rc.m.CRUISING) {
            return (gVar == com.google.android.libraries.navigation.internal.rp.g.f34667a || gVar == com.google.android.libraries.navigation.internal.rp.g.f34671e) ? false : true;
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.an
    public final void p() {
        this.f34219h.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.p
            @Override // java.lang.Runnable
            public final void run() {
                ae aeVar = this.f34645a;
                if (aeVar.f34226o != null) {
                    aeVar.l();
                }
                if (aeVar.f34225n != null) {
                    aeVar.k();
                }
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.ro.an
    public final void q() {
        m();
    }

    @Override // com.google.android.libraries.navigation.internal.ro.an
    public final void r() {
        this.f34219h.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.q
            @Override // java.lang.Runnable
            public final void run() {
                dv dvVar = this.f34646a.f34225n;
                if (dvVar != null) {
                    dvVar.f();
                }
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.rp.d
    public final void s(final boolean z6) {
        this.f34219h.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.n
            @Override // java.lang.Runnable
            public final void run() {
                ae aeVar = this.f34642a;
                if (z6) {
                    dv dvVar = aeVar.f34226o;
                    if (dvVar != null && !dvVar.f34510k.b()) {
                        aeVar.l();
                    }
                    dv dvVar2 = aeVar.f34225n;
                    if (dvVar2 != null && !dvVar2.f34510k.b()) {
                        aeVar.k();
                    }
                }
                aeVar.f34225n = null;
                aeVar.f34224m = null;
            }
        });
        u();
        this.f34232y.f();
    }

    @Override // com.google.android.libraries.navigation.internal.rp.d
    public final void t(List list) {
        if (this.f34231x.O().f17368c) {
            for (int i7 = 0; i7 < list.size(); i7++) {
                if (i7 == 0) {
                    ((dz) this.f34223l.a()).e((com.google.android.libraries.navigation.internal.rs.d) list.get(0), com.google.android.libraries.navigation.internal.sz.c.SOON);
                } else {
                    ((dz) this.f34223l.a()).e((com.google.android.libraries.navigation.internal.rs.d) list.get(i7), com.google.android.libraries.navigation.internal.sz.c.PREFETCH);
                }
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.rp.d
    public final void u() {
        ((dz) this.f34223l.a()).b();
        this.f34232y.g();
    }
}

package com.google.android.libraries.navigation.internal.ro;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.IntentFilter;
import android.os.Vibrator;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class l implements com.google.android.libraries.navigation.internal.rp.d, an, ds, dt {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f34617k = 0;
    private dv A;
    private final com.google.android.libraries.navigation.internal.rp.j B;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Application f34619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.rc.f f34620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f34621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hi.d f34622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ze.bl f34623f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ze.bl f34624g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f34625h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f34626i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dv f34627j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final ai f34628m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ai f34629n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ai f34630o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gk.d f34631p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ct f34632q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rr.h f34633s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.sl.c f34634t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rp.p f34635u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ex f34636v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final cn f34637w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ao f34638x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private BroadcastReceiver f34639y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.rs.d f34640z;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.rp.a f34618l = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Set f34616a = EnumSet.of(com.google.android.libraries.navigation.internal.rs.c.PREPARE, com.google.android.libraries.navigation.internal.rs.c.ACT, com.google.android.libraries.navigation.internal.rs.c.SUCCESS, com.google.android.libraries.navigation.internal.rs.c.OTHER_WITH_LOCALIZED_NAME);

    public l(Application application, com.google.android.libraries.navigation.internal.rc.f fVar, com.google.android.libraries.navigation.internal.ze.bl blVar, com.google.android.libraries.navigation.internal.ze.bl blVar2, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.gk.d dVar2, cn cnVar, ct ctVar, com.google.android.libraries.navigation.internal.rp.p pVar, com.google.android.libraries.navigation.internal.sl.c cVar, com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.aei.a aVar2, com.google.android.libraries.navigation.internal.rr.h hVar) {
        ci ciVar = new ci(application.getResources(), cnVar, dVar);
        dw dwVar = new dw(application.getResources(), cnVar, dVar);
        et etVar = new et((Vibrator) application.getSystemService("vibrator"));
        ex exVar = new ex(eVar);
        this.B = new j(this);
        this.f34619b = application;
        this.f34620c = fVar;
        this.f34622e = dVar;
        this.f34631p = dVar2;
        this.f34623f = blVar;
        this.f34624g = blVar2;
        this.f34633s = hVar;
        this.f34628m = ciVar;
        this.f34629n = dwVar;
        this.f34630o = etVar;
        this.f34636v = exVar;
        this.f34634t = cVar;
        this.f34632q = ctVar;
        this.f34621d = eVar;
        this.f34626i = aVar;
        this.f34625h = aVar2;
        this.f34635u = pVar;
        this.f34637w = cnVar;
    }

    private final void A() {
        final dv dvVar = this.f34627j;
        if (dvVar != null) {
            this.f34627j = null;
            this.f34623f.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.h
                @Override // java.lang.Runnable
                public final void run() {
                    dvVar.c();
                }
            });
        }
    }

    private final void B() {
        final com.google.android.libraries.navigation.internal.rp.c cVar;
        dv dvVar = this.A;
        this.A = null;
        if (dvVar == null || (cVar = dvVar.f34509j) == null) {
            return;
        }
        this.f34623f.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.d
            @Override // java.lang.Runnable
            public final void run() {
                int i7 = l.f34617k;
                cVar.b(com.google.android.libraries.navigation.internal.rp.b.f34662b);
            }
        });
    }

    private final synchronized void C(final dv dvVar) {
        this.f34627j = dvVar;
        int iC = dvVar.f34510k.c();
        ao aoVar = this.f34638x;
        com.google.android.libraries.navigation.internal.ya.ar.q(aoVar);
        aoVar.c(iC == 7 ? 5 : 6);
        this.f34624g.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.g
            @Override // java.lang.Runnable
            public final void run() {
                dvVar.g();
            }
        });
    }

    private final boolean D(com.google.android.libraries.navigation.internal.rp.g gVar) {
        return v(gVar, this.f34632q, this.f34620c);
    }

    static void n(com.google.android.libraries.navigation.internal.rp.c cVar) {
        if (cVar != null) {
            com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
            cVar.b(com.google.android.libraries.navigation.internal.rp.b.f34661a);
        }
    }

    static boolean v(com.google.android.libraries.navigation.internal.rp.g gVar, ct ctVar, com.google.android.libraries.navigation.internal.rc.f fVar) {
        if (ctVar.e(gVar)) {
            return false;
        }
        if (fVar.b() == com.google.android.libraries.navigation.internal.rc.m.CRUISING) {
            return (gVar == com.google.android.libraries.navigation.internal.rp.g.f34667a || gVar == com.google.android.libraries.navigation.internal.rp.g.f34671e) ? false : true;
        }
        return true;
    }

    static boolean w(com.google.android.libraries.navigation.internal.rp.g gVar, com.google.android.libraries.navigation.internal.rp.p pVar, com.google.android.libraries.navigation.internal.rc.f fVar) {
        if (!pVar.f34703a || !pVar.a()) {
            return false;
        }
        if (fVar.b() == com.google.android.libraries.navigation.internal.rc.m.CRUISING) {
            return (gVar == com.google.android.libraries.navigation.internal.rp.g.f34667a || gVar == com.google.android.libraries.navigation.internal.rp.g.f34671e) ? false : true;
        }
        return true;
    }

    static boolean x(com.google.android.libraries.navigation.internal.rp.g gVar, com.google.android.libraries.navigation.internal.rp.p pVar, com.google.android.libraries.navigation.internal.rc.f fVar) {
        if (!pVar.f34704b) {
            return false;
        }
        if (fVar.b() == com.google.android.libraries.navigation.internal.rc.m.CRUISING) {
            return (gVar == com.google.android.libraries.navigation.internal.rp.g.f34667a || gVar == com.google.android.libraries.navigation.internal.rp.g.f34671e) ? false : true;
        }
        return true;
    }

    private final synchronized com.google.android.libraries.navigation.internal.rp.a y(com.google.android.libraries.navigation.internal.rs.d dVar, com.google.android.libraries.navigation.internal.rp.g gVar, com.google.android.libraries.navigation.internal.rp.c cVar) throws Throwable {
        dv dvVar;
        try {
            if (dVar == null) {
                if (cVar != null) {
                    com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
                    cVar.b(com.google.android.libraries.navigation.internal.rp.b.f34661a);
                }
                return f34618l;
            }
            com.google.android.libraries.navigation.internal.ze.bl blVar = this.f34623f;
            com.google.android.libraries.navigation.internal.ze.bl blVar2 = this.f34624g;
            ao aoVar = this.f34638x;
            Objects.requireNonNull(aoVar);
            ao aoVar2 = aoVar;
            ct ctVar = this.f34632q;
            com.google.android.libraries.navigation.internal.hi.d dVar2 = this.f34622e;
            Application application = this.f34619b;
            try {
                dv dvVar2 = new dv(blVar, blVar2, aoVar2, ctVar, dVar, dVar2, gVar, cVar, application.getApplicationContext(), application.getResources(), this.f34635u, this.f34637w, this.f34620c, this.f34631p, this, this);
                try {
                    dv dvVar3 = this.f34627j;
                    com.google.android.libraries.navigation.internal.rs.d dVar3 = dvVar3 != null ? dvVar3.f34503d : this.f34640z;
                    if (gVar.a() || dVar3 == null || dvVar2.i(dVar3)) {
                        dvVar = dvVar2;
                        if (this.f34627j != null) {
                            B();
                            this.A = dvVar;
                        } else {
                            C(dvVar);
                        }
                    } else {
                        dvVar = dvVar2;
                        if (cVar != null) {
                            com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
                            cVar.b(com.google.android.libraries.navigation.internal.rp.b.f34661a);
                        }
                    }
                    return dvVar;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private final synchronized com.google.android.libraries.navigation.internal.rp.g z() {
        dv dvVar = this.f34627j;
        if (dvVar == null) {
            return null;
        }
        return dvVar.f34510k;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.ds
    public final ai a() {
        return this.f34628m;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.ds
    public final ai b() {
        return this.f34629n;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.ds
    public final ai c() {
        return this.f34630o;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.ds
    public final dz d() {
        return (dz) this.f34626i.a();
    }

    @Override // com.google.android.libraries.navigation.internal.ro.ds
    public final ea e() {
        return (ea) this.f34625h.a();
    }

    @Override // com.google.android.libraries.navigation.internal.ro.ds
    public final ex f() {
        return this.f34636v;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.an
    public final com.google.android.libraries.navigation.internal.rp.g g() {
        return z();
    }

    @Override // com.google.android.libraries.navigation.internal.ro.ds
    public final com.google.android.libraries.navigation.internal.sl.c h() {
        return this.f34634t;
    }

    @Override // com.google.android.libraries.navigation.internal.rp.d
    public final com.google.android.libraries.navigation.internal.ze.bh i(com.google.android.libraries.navigation.internal.rs.d dVar, com.google.android.libraries.navigation.internal.rp.g gVar, com.google.android.libraries.navigation.internal.rp.c cVar) {
        if (D(gVar) || w(gVar, this.f34635u, this.f34620c) || x(gVar, this.f34635u, this.f34620c)) {
            return com.google.android.libraries.navigation.internal.ze.ax.g(y(dVar, gVar, cVar));
        }
        n(cVar);
        return com.google.android.libraries.navigation.internal.ze.ax.g(f34618l);
    }

    @Override // com.google.android.libraries.navigation.internal.rp.d
    public final synchronized void j(com.google.android.libraries.navigation.internal.rp.a aVar) {
        if (aVar == this.A) {
            B();
        } else if (this.f34627j == aVar) {
            A();
        }
    }

    public final synchronized void k() {
        try {
            if (this.A != null) {
                B();
            }
            if (this.f34627j != null) {
                A();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    final synchronized void l() {
        try {
            dv dvVar = this.f34627j;
            dv dvVar2 = this.A;
            if (dvVar2 != null && this.f34632q.e(dvVar2.f34510k)) {
                B();
            }
            if (dvVar == null || !this.f34632q.e(dvVar.f34510k)) {
                return;
            }
            A();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ro.dt
    public final synchronized void m() {
        try {
            dv dvVar = this.f34627j;
            if (dvVar != null) {
                this.f34640z = dvVar.f34503d;
            }
            dv dvVar2 = this.A;
            if (dvVar2 == null || !D(dvVar2.f34510k)) {
                ao aoVar = this.f34638x;
                com.google.android.libraries.navigation.internal.ya.ar.q(aoVar);
                if (!aoVar.b()) {
                    return;
                }
            }
            dv dvVar3 = this.A;
            if (dvVar3 != null) {
                this.A = null;
                C(dvVar3);
            } else {
                this.f34627j = null;
                ao aoVar2 = this.f34638x;
                com.google.android.libraries.navigation.internal.ya.ar.q(aoVar2);
                aoVar2.c(1);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    final synchronized void o(ao aoVar) {
        this.f34638x = aoVar;
        this.f34624g.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.f
            @Override // java.lang.Runnable
            public final void run() {
                l lVar = this.f34611a;
                lVar.f34626i.a();
                lVar.f34625h.a();
            }
        });
        k kVar = new k(this);
        this.f34639y = kVar;
        this.f34619b.registerReceiver(kVar, new IntentFilter("android.intent.action.LOCALE_CHANGED"));
        this.f34632q.b(this.B);
    }

    @Override // com.google.android.libraries.navigation.internal.ro.an
    public final void p() {
        k();
    }

    @Override // com.google.android.libraries.navigation.internal.ro.an
    public final void q() {
        m();
    }

    @Override // com.google.android.libraries.navigation.internal.ro.an
    public final void r() {
        this.f34624g.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ro.e
            @Override // java.lang.Runnable
            public final void run() {
                l lVar = this.f34525a;
                synchronized (lVar) {
                    try {
                        dv dvVar = lVar.f34627j;
                        if (dvVar != null) {
                            dvVar.f();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.rp.d
    public final synchronized void s(boolean z6) {
        if (z6) {
            try {
                dv dvVar = this.A;
                if (dvVar != null && !dvVar.f34510k.b()) {
                    B();
                }
                dv dvVar2 = this.f34627j;
                if (dvVar2 != null && !dvVar2.f34510k.b()) {
                    A();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f34627j = null;
        this.f34640z = null;
        u();
        this.f34633s.f();
    }

    @Override // com.google.android.libraries.navigation.internal.rp.d
    public final void t(List list) {
        if (this.f34631p.O().f17368c) {
            for (int i7 = 0; i7 < list.size(); i7++) {
                if (i7 == 0) {
                    ((dz) this.f34626i.a()).e((com.google.android.libraries.navigation.internal.rs.d) list.get(0), com.google.android.libraries.navigation.internal.sz.c.SOON);
                } else {
                    ((dz) this.f34626i.a()).e((com.google.android.libraries.navigation.internal.rs.d) list.get(i7), com.google.android.libraries.navigation.internal.sz.c.PREFETCH);
                }
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.rp.d
    public final void u() {
        synchronized (this) {
            ((dz) this.f34626i.a()).b();
        }
        this.f34633s.g();
    }
}

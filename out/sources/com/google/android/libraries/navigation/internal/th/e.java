package com.google.android.libraries.navigation.internal.th;

import android.animation.TimeInterpolator;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Bundle;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.tracing.Trace;
import com.google.android.libraries.geo.mapcore.api.model.au;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.aef.db;
import com.google.android.libraries.navigation.internal.aef.dd;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.oq.ac;
import com.google.android.libraries.navigation.internal.oq.s;
import com.google.android.libraries.navigation.internal.ti.r;
import com.google.android.libraries.navigation.internal.ti.t;
import com.google.android.libraries.navigation.internal.wf.bp;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.yv.aq;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.Executor;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e implements com.google.android.libraries.navigation.internal.to.c, com.google.android.libraries.navigation.internal.oq.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final AccelerateDecelerateInterpolator f36514a = new AccelerateDecelerateInterpolator();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final LinearInterpolator f36515b = new LinearInterpolator();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Float f36516c = Float.valueOf(15.5f);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f36517v = 0;
    private final com.google.android.libraries.navigation.internal.tl.b A;
    private com.google.android.libraries.navigation.internal.ti.g B;
    private boolean C;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.no.i f36518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final Optional f36519e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.q.a f36520f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final Resources f36521g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.dz.c f36522h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.to.d f36523i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public er f36524j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected com.google.android.libraries.navigation.internal.ti.p f36525k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.ti.f f36526l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected com.google.android.libraries.navigation.internal.ti.g f36527m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public db f36528n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.tl.c f36529o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final k f36530p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected al f36531q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected com.google.android.libraries.navigation.internal.di.o f36532r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected Float f36533s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f36534t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f36535u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Executor f36536w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final s f36537x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.tl.d f36538y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final d f36539z;

    public e(Resources resources, com.google.android.libraries.navigation.internal.no.i iVar, Optional optional, com.google.android.libraries.navigation.internal.q.a aVar, com.google.android.libraries.navigation.internal.dz.c cVar, Executor executor, s sVar, com.google.android.libraries.navigation.internal.tl.d dVar, com.google.android.libraries.navigation.internal.to.d dVar2, com.google.android.libraries.navigation.internal.ti.f fVar, com.google.android.libraries.navigation.internal.gk.d dVar3, com.google.android.libraries.navigation.internal.jp.h hVar, com.google.android.libraries.navigation.internal.rl.f fVar2, float f7, d dVar4, t tVar) {
        int i7 = er.f39868d;
        this.f36524j = lr.f40142a;
        this.A = new c();
        this.f36535u = true;
        this.f36519e = optional;
        this.f36518d = iVar;
        this.f36520f = aVar;
        this.f36522h = cVar;
        this.f36536w = executor;
        this.f36537x = sVar;
        this.f36538y = dVar;
        this.f36523i = dVar2;
        this.f36521g = resources;
        this.f36526l = fVar;
        this.f36539z = dVar4;
        com.google.android.libraries.navigation.internal.ti.g gVar = com.google.android.libraries.navigation.internal.ti.g.FREE_MOVEMENT;
        this.f36527m = gVar;
        this.B = gVar;
        this.f36530p = new k(dVar3, hVar, fVar2, iVar.c().f30016c, tVar, f7);
    }

    protected void A() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final void aA() {
        this.C = false;
        this.f36537x.d(this, this.f36536w);
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final void aB() {
        this.f36537x.n(this);
        p();
    }

    @Override // com.google.android.libraries.navigation.internal.oq.p
    public final void aD(ac acVar) {
        n(acVar);
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final void ax(Configuration configuration) {
        k(true);
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final void az(Bundle bundle) {
    }

    final com.google.android.libraries.navigation.internal.ol.d b(boolean z6, List list) {
        if (list.isEmpty()) {
            return null;
        }
        Point pointA = this.f36520f.a();
        return j().c(z6 ? this.f36532r : null, list, ((bp) this.f36520f).e(), pointA.x, pointA.y, this.f36521g.getDisplayMetrics().density);
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final void d(Bundle bundle) {
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final /* synthetic */ void e() {
    }

    protected final com.google.android.libraries.navigation.internal.ti.l j() {
        db dbVar;
        if (this.f36534t) {
            dbVar = db.CAMERA_2D_HEADING_UP;
        } else if (v()) {
            dbVar = db.CAMERA_2D_NORTH_UP;
        } else {
            db dbVar2 = this.f36528n;
            dbVar = (dbVar2 == null || dbVar2.equals(db.UNKNOWN_CAMERA_TYPE)) ? db.CAMERA_3D : this.f36528n;
        }
        k kVar = this.f36530p;
        boolean zB = this.f36518d.B(com.google.android.libraries.navigation.internal.np.h.f29432d);
        boolean z6 = this.f36531q == al.WALK;
        com.google.android.libraries.navigation.internal.ti.a aVar = new com.google.android.libraries.navigation.internal.ti.a();
        aVar.b(dbVar);
        aVar.c(zB);
        aVar.d(z6);
        com.google.android.libraries.navigation.internal.ti.l lVar = (com.google.android.libraries.navigation.internal.ti.l) kVar.f36568a.get(aVar.a());
        ar.q(lVar);
        return lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized com.google.android.libraries.navigation.internal.ti.n k(boolean z6) {
        com.google.android.libraries.navigation.internal.ti.n nVarL;
        com.google.android.libraries.navigation.internal.ol.d dVarB;
        com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("AbstractCameraController.updateCamera");
        try {
            if (this.C) {
                nVarL = com.google.android.libraries.navigation.internal.ti.n.f36635b;
            } else {
                int i7 = this.f36518d.c().f30014a;
                int iOrdinal = this.f36527m.ordinal();
                if (iOrdinal != 0) {
                    switch (iOrdinal) {
                        case 2:
                            if (i7 != 6 || this.B != com.google.android.libraries.navigation.internal.ti.g.OVERVIEW) {
                                s(z6);
                            }
                            break;
                        case 3:
                            t(z6);
                            break;
                        case 4:
                        case 5:
                            if (i7 != 6 && this.f36525k != null) {
                                throw null;
                            }
                            break;
                        case 6:
                            A();
                            break;
                        case 7:
                            if (!this.f36524j.isEmpty()) {
                                ArrayList arrayListE = ht.e(((lr) this.f36524j).f40144c);
                                er erVar = this.f36524j;
                                int i8 = ((lr) erVar).f40144c;
                                for (int i9 = 0; i9 < i8; i9++) {
                                    r rVar = (r) erVar.get(i9);
                                    bd bdVar = rVar.f36641a;
                                    au auVar = bdVar == null ? null : new au(bdVar.f20983k, bdVar.h(rVar.f36642b), bdVar.g(rVar.f36643c) + 1);
                                    if (auVar != null) {
                                        arrayListE.add(auVar);
                                    }
                                }
                                dVarB = arrayListE.isEmpty() ? null : b(false, arrayListE);
                            }
                            if (dVarB == null) {
                                this.f36523i.a();
                            } else {
                                x(z6, dVarB, null);
                            }
                            break;
                    }
                    this.B = this.f36527m;
                    com.google.android.libraries.navigation.internal.ti.m mVarE = com.google.android.libraries.navigation.internal.ti.n.e();
                    mVarE.b(j.c(this.f36527m));
                    mVarE.c(dd.f16637a);
                    ((com.google.android.libraries.navigation.internal.ti.c) mVarE).f36607a = new com.google.android.libraries.navigation.internal.ol.f().a();
                    mVarE.d(aq.f41463a);
                    nVarL = mVarE.a();
                } else {
                    this.B = this.f36527m;
                    nVarL = l(z6);
                }
            }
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
        return nVarL;
    }

    protected abstract com.google.android.libraries.navigation.internal.ti.n l(boolean z6);

    protected final void m() {
        this.f36522h.e(com.google.android.libraries.navigation.internal.pu.a.OFF);
    }

    public final void n(ac acVar) {
        int iOrdinal = acVar.f30150a.ordinal();
        if (iOrdinal == 0) {
            this.C = true;
        } else if (iOrdinal == 1 || iOrdinal == 2) {
            this.C = false;
        }
    }

    public final void o(db dbVar) {
        this.f36528n = dbVar;
    }

    final void p() {
        this.f36527m = com.google.android.libraries.navigation.internal.ti.g.FREE_MOVEMENT;
        this.f36529o = null;
        m();
    }

    public final void q(Float f7) {
        this.f36533s = f7;
    }

    public final synchronized void r() {
        k(false);
    }

    protected void s(boolean z6) {
        throw null;
    }

    protected void t(boolean z6) {
        throw null;
    }

    protected void u(al alVar) {
        ((com.google.android.libraries.navigation.internal.dy.k) this.f36522h).f23357g.v(alVar == al.WALK ? 2 : 1);
    }

    public final boolean v() {
        com.google.android.libraries.navigation.internal.tl.c cVar = this.f36529o;
        if (cVar != null) {
            return cVar == com.google.android.libraries.navigation.internal.tl.c.NORTH_UP || cVar == com.google.android.libraries.navigation.internal.tl.c.OVERVIEW;
        }
        return this.f36538y.a();
    }

    protected void w(com.google.android.libraries.navigation.internal.oj.c cVar) {
        this.f36518d.D(cVar);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x008b  */
    final void x(boolean z6, com.google.android.libraries.navigation.internal.ol.d dVar, TimeInterpolator timeInterpolator) {
        int i7;
        if (z6) {
            y(dVar, 0, null);
            return;
        }
        com.google.android.libraries.navigation.internal.ol.d dVar2 = (com.google.android.libraries.navigation.internal.ol.d) this.f36519e.map(new Function() { // from class: com.google.android.libraries.navigation.internal.th.a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                int i8 = e.f36517v;
                return com.google.android.libraries.navigation.internal.ol.d.c(((com.google.android.libraries.navigation.internal.qo.a) obj).a());
            }
        }).orElse(this.f36518d.d());
        if (am.a(dVar, dVar2)) {
            timeInterpolator = f36515b;
            i7 = 1600;
        } else {
            i7 = -1;
            if (dVar2 != null && Math.abs(dVar.f30062k - dVar2.f30062k) <= 0.3f && dVar.f30061j.i(dVar2.f30061j) <= 1000000.0f && Math.abs(dVar.f30063l - dVar2.f30063l) <= 5.0f && Math.abs(com.google.android.libraries.navigation.internal.hp.l.e(dVar.f30064m - dVar2.f30064m)) <= 5.0f) {
                com.google.android.libraries.navigation.internal.ol.e eVar = dVar.f30065n;
                com.google.android.libraries.navigation.internal.ol.e eVar2 = dVar2.f30065n;
                if (Math.abs(eVar.f30069b - eVar2.f30069b) <= 0.01f && Math.abs(eVar.f30070c - eVar2.f30070c) <= 0.01f) {
                    timeInterpolator = f36515b;
                    i7 = 1600;
                }
            }
        }
        y(dVar, i7, timeInterpolator);
    }

    public final void y(com.google.android.libraries.navigation.internal.ol.d dVar, int i7, TimeInterpolator timeInterpolator) {
        if (dVar.equals((com.google.android.libraries.navigation.internal.ol.d) this.f36519e.map(new Function() { // from class: com.google.android.libraries.navigation.internal.th.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                int i8 = e.f36517v;
                return com.google.android.libraries.navigation.internal.ol.d.c(((com.google.android.libraries.navigation.internal.qo.a) obj).a());
            }
        }).orElse(this.f36518d.d()))) {
            return;
        }
        com.google.android.libraries.navigation.internal.oj.d dVar2 = new com.google.android.libraries.navigation.internal.oj.d(dVar);
        dVar2.f29927a = i7;
        dVar2.f29928b = timeInterpolator;
        w(dVar2);
    }

    public final void z() {
    }
}

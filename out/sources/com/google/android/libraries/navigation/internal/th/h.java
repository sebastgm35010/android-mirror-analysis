package com.google.android.libraries.navigation.internal.th;

import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import androidx.tracing.Trace;
import com.google.android.libraries.geo.mapcore.api.model.as;
import com.google.android.libraries.navigation.internal.aef.db;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.to.aa;
import com.google.android.libraries.navigation.internal.to.s;
import com.google.android.libraries.navigation.internal.to.t;
import com.google.android.libraries.navigation.internal.wf.bp;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.fv;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class h implements com.google.android.libraries.navigation.internal.to.c, s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Float f36543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Float f36544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f36545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f36546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ir.e f36547f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.nh.p f36548g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.dz.c f36549h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.bc.e f36550i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public t f36551j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public n f36552k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.tg.a f36553l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.no.i f36554m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Executor f36555n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f36556o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f36557p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f36559r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ol.d f36560s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.tp.a f36561t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f36562u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f36563v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f36564w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public db f36542a = db.CAMERA_3D;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f36558q = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f36565x = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.dz.f f36566y = new com.google.android.libraries.navigation.internal.dz.f() { // from class: com.google.android.libraries.navigation.internal.th.g
        @Override // com.google.android.libraries.navigation.internal.dz.f
        public final void a() {
            final h hVar = this.f36541a;
            if (hVar.f36563v) {
                return;
            }
            Executor executor = hVar.f36555n;
            ar.q(executor);
            executor.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.th.f
                @Override // java.lang.Runnable
                public final void run() {
                    h hVar2 = hVar;
                    if (hVar2.f36564w) {
                        return;
                    }
                    hVar2.o(true);
                    com.google.android.libraries.navigation.internal.dz.c cVar = hVar2.f36549h;
                    ar.q(cVar);
                    ((com.google.android.libraries.navigation.internal.dy.k) cVar).f23357g.v(1);
                    com.google.android.libraries.navigation.internal.tg.a aVar = hVar2.f36553l;
                    ar.q(aVar);
                    aVar.c();
                    hVar2.p();
                }
            });
            hVar.f36563v = true;
        }
    };

    protected void a(com.google.android.libraries.navigation.internal.oj.c cVar) {
        com.google.android.libraries.navigation.internal.no.i iVar = this.f36554m;
        ar.q(iVar);
        iVar.g(cVar);
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final /* synthetic */ void aA() {
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final void aB() {
        ap.UI_THREAD.f();
        this.f36561t = null;
    }

    @Override // com.google.android.libraries.navigation.internal.to.s
    public final void aE(com.google.android.libraries.navigation.internal.tp.a aVar, com.google.android.libraries.navigation.internal.tp.a aVar2) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("CameraImpl.onNavigationUiStateChanged");
        try {
            ap.UI_THREAD.f();
            if (this.f36562u) {
                this.f36561t = aVar;
                if (aVar.c() != (aVar2 != null && aVar2.c())) {
                    o(false);
                }
                p();
            }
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

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final /* synthetic */ void ax(Configuration configuration) {
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final void az(Bundle bundle) {
        ap.UI_THREAD.f();
        bundle.putSerializable("navcore_camera_perspective", this.f36542a);
        bundle.putSerializable("navcore_camera_zoom_override", this.f36543b);
        bundle.putSerializable("navcore_camera_tilt_override", this.f36544c);
        bundle.putByte("navcore_camera_showing_route_overview", this.f36559r ? (byte) 1 : (byte) 0);
        bundle.putByte("navcore_camera_following", this.f36557p ? (byte) 1 : (byte) 0);
        com.google.android.libraries.navigation.internal.ol.d dVar = this.f36560s;
        if (dVar != null) {
            bundle.putSerializable("navcore_camera_position", dVar);
        }
    }

    public final void b() {
        if (this.f36562u) {
            t tVar = this.f36551j;
            ar.q(tVar);
            tVar.b();
            this.f36559r = false;
            this.f36558q = false;
            n(false);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final void d(Bundle bundle) {
        ap apVar = ap.UI_THREAD;
        apVar.f();
        if (this.f36565x && bundle != null) {
            db dbVar = (db) bundle.get("navcore_camera_perspective");
            if (dbVar == null) {
                dbVar = db.UNKNOWN_CAMERA_TYPE;
            }
            this.f36542a = dbVar;
            this.f36543b = (Float) bundle.get("navcore_camera_zoom_override");
            this.f36544c = (Float) bundle.get("navcore_camera_tilt_override");
            this.f36559r = bundle.getByte("navcore_camera_showing_route_overview") != 0;
            this.f36558q = bundle.getByte("navcore_camera_following") != 0;
            this.f36560s = (com.google.android.libraries.navigation.internal.ol.d) bundle.getSerializable("navcore_camera_position");
        }
        com.google.android.libraries.navigation.internal.dz.c cVar = this.f36549h;
        ar.q(cVar);
        ((com.google.android.libraries.navigation.internal.dy.k) cVar).f23357g.c(this.f36566y);
        com.google.android.libraries.navigation.internal.ir.e eVar = this.f36547f;
        ar.q(eVar);
        fv fvVar = new fv();
        fvVar.b(com.google.android.libraries.navigation.internal.eb.a.class, new i(0, com.google.android.libraries.navigation.internal.eb.a.class, this, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.pu.b.class, new i(1, com.google.android.libraries.navigation.internal.pu.b.class, this, apVar));
        eVar.c(this, fvVar.a());
        com.google.android.libraries.navigation.internal.tg.a aVar = this.f36553l;
        ar.q(aVar);
        aVar.c();
    }

    @Override // com.google.android.libraries.navigation.internal.to.c
    public final void e() {
        ap.UI_THREAD.f();
        com.google.android.libraries.navigation.internal.dz.c cVar = this.f36549h;
        ar.q(cVar);
        ((com.google.android.libraries.navigation.internal.dy.k) cVar).f23357g.h(this.f36566y);
        com.google.android.libraries.navigation.internal.ir.e eVar = this.f36547f;
        ar.q(eVar);
        eVar.e(this);
        this.f36564w = true;
    }

    public final void j(db dbVar, Float f7, Float f8) {
        this.f36542a = dbVar;
        this.f36543b = f7;
        this.f36544c = f8;
        this.f36559r = false;
        this.f36560s = null;
        this.f36565x = false;
        k(false);
    }

    public final void k(boolean z6) {
        com.google.android.libraries.navigation.internal.sn.h hVar;
        if (this.f36562u) {
            com.google.android.libraries.navigation.internal.tp.a aVar = this.f36561t;
            if (aVar == null || (hVar = aVar.f36738h) == null || hVar.f35872h) {
                com.google.android.libraries.navigation.internal.dz.c cVar = this.f36549h;
                ar.q(cVar);
                if (!((com.google.android.libraries.navigation.internal.dy.k) cVar).f23357g.t(null)) {
                    this.f36558q = true;
                    return;
                }
                com.google.android.libraries.navigation.internal.dz.c cVar2 = this.f36549h;
                ar.q(cVar2);
                db dbVar = this.f36542a;
                com.google.android.libraries.navigation.internal.ol.f fVar = new com.google.android.libraries.navigation.internal.ol.f();
                if (dbVar == db.CAMERA_3D) {
                    Float f7 = this.f36543b;
                    float fFloatValue = f7 == null ? this.f36545d : f7.floatValue();
                    Float f8 = this.f36544c;
                    float fFloatValue2 = f8 == null ? 45.0f : f8.floatValue();
                    fVar.f30076f = com.google.android.libraries.navigation.internal.ol.h.LOCATION_AND_BEARING;
                    fVar.f30072b = fFloatValue;
                    fVar.f30073c = fFloatValue2;
                } else if (dbVar == db.CAMERA_2D_NORTH_UP || dbVar == db.CAMERA_2D_HEADING_UP) {
                    Float f9 = this.f36543b;
                    float fFloatValue3 = f9 == null ? this.f36546e : f9.floatValue();
                    fVar.f30076f = com.google.android.libraries.navigation.internal.ol.h.LOCATION_ONLY;
                    fVar.f30072b = fFloatValue3;
                    fVar.f30073c = 0.0f;
                    fVar.f30074d = 0.0f;
                }
                com.google.android.libraries.navigation.internal.tg.a aVar2 = this.f36553l;
                if (aVar2 != null) {
                    Rect rectE = ((bp) aVar2).e();
                    Point pointA = this.f36553l.a();
                    fVar.f30075e = com.google.android.libraries.navigation.internal.ol.e.c(rectE.centerX(), rectE.centerY(), pointA.x, pointA.y);
                }
                cVar2.f(fVar.a(), z6);
            } else {
                n nVar = this.f36552k;
                ar.q(nVar);
                nVar.o(this.f36542a);
                if (this.f36543b != null) {
                    t tVar = this.f36551j;
                    ar.q(tVar);
                    tVar.m(this.f36543b);
                } else {
                    t tVar2 = this.f36551j;
                    ar.q(tVar2);
                    aa aaVar = (aa) tVar2;
                    com.google.android.libraries.navigation.internal.ej.c cVar3 = aaVar.f36655b;
                    com.google.android.libraries.navigation.internal.ti.j jVarA = cVar3.f23963c.a();
                    jVarA.d();
                    ((com.google.android.libraries.navigation.internal.tp.a.C0115a) cVar3).b(jVarA.a());
                    aaVar.f36656c = ((com.google.android.libraries.navigation.internal.tp.a.C0115a) aaVar.f36655b).a();
                }
                if (this.f36544c != null) {
                    t tVar3 = this.f36551j;
                    ar.q(tVar3);
                    tVar3.l(this.f36544c);
                } else {
                    t tVar4 = this.f36551j;
                    ar.q(tVar4);
                    aa aaVar2 = (aa) tVar4;
                    com.google.android.libraries.navigation.internal.ej.c cVar4 = aaVar2.f36655b;
                    com.google.android.libraries.navigation.internal.ti.j jVarA2 = cVar4.f23963c.a();
                    jVarA2.c();
                    ((com.google.android.libraries.navigation.internal.tp.a.C0115a) cVar4).b(jVarA2.a());
                    aaVar2.f36656c = ((com.google.android.libraries.navigation.internal.tp.a.C0115a) aaVar2.f36655b).a();
                }
            }
            t tVar5 = this.f36551j;
            ar.q(tVar5);
            aa aaVar3 = (aa) tVar5;
            aaVar3.p();
            aaVar3.q();
            this.f36559r = false;
            this.f36558q = false;
            n(true);
        }
    }

    public final void l() {
        ap.UI_THREAD.f();
        if (!this.f36557p) {
            m();
            return;
        }
        db dbVar = this.f36542a;
        db dbVar2 = db.CAMERA_3D;
        if (dbVar == dbVar2) {
            dbVar2 = db.CAMERA_2D_NORTH_UP;
        }
        j(dbVar2, this.f36543b, this.f36544c);
    }

    public final void m() {
        com.google.android.libraries.navigation.internal.no.i iVar = this.f36554m;
        ar.q(iVar);
        com.google.android.libraries.navigation.internal.ol.a aVar = new com.google.android.libraries.navigation.internal.ol.a(iVar.d());
        aVar.f30042d = 0.0f;
        aVar.f30043e = 0.0f;
        a(new com.google.android.libraries.navigation.internal.oj.d(aVar.a()));
    }

    public final void n(boolean z6) {
        if (z6 != this.f36557p) {
            this.f36557p = z6;
            if (z6) {
                this.f36558q = false;
                this.f36559r = false;
            }
            if (this.f36562u) {
                com.google.android.libraries.navigation.internal.nh.p pVar = this.f36548g;
                ar.q(pVar);
                pVar.b(Boolean.valueOf(this.f36557p));
            }
        }
    }

    public final void o(boolean z6) {
        if (this.f36562u) {
            if (this.f36560s != null && !q()) {
                com.google.android.libraries.navigation.internal.oj.d dVar = new com.google.android.libraries.navigation.internal.oj.d(this.f36560s);
                if (z6) {
                    dVar.f29927a = 0;
                }
                a(dVar);
                return;
            }
            if (!this.f36559r) {
                if (this.f36557p || q() || this.f36558q) {
                    k(z6);
                    return;
                }
                return;
            }
            if (q()) {
                t tVar = this.f36551j;
                ar.q(tVar);
                tVar.j();
                return;
            }
            com.google.android.libraries.navigation.internal.bc.e eVar = this.f36550i;
            ar.q(eVar);
            ap.UI_THREAD.f();
            com.google.android.libraries.navigation.internal.bp.n nVar = (com.google.android.libraries.navigation.internal.bp.n) eVar;
            as asVar = nVar.f20700m;
            if (asVar != null) {
                nVar.e(asVar, true);
            } else {
                nVar.f20699l = true;
            }
        }
    }

    public final void p() {
        com.google.android.libraries.navigation.internal.dz.c cVar;
        if (this.f36559r) {
            return;
        }
        boolean z6 = false;
        if (!q() ? !((cVar = this.f36549h) == null || (cVar.a() != com.google.android.libraries.navigation.internal.pu.a.COMPASS && this.f36549h.a() != com.google.android.libraries.navigation.internal.pu.a.TRACKING)) : this.f36561t.f23976c.f36630a == com.google.android.libraries.navigation.internal.ti.g.FOLLOWING) {
            z6 = true;
        }
        n(z6);
    }

    public final boolean q() {
        com.google.android.libraries.navigation.internal.tp.a aVar = this.f36561t;
        return aVar != null && aVar.c();
    }
}

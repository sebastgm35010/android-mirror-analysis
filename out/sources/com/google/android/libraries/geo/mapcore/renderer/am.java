package com.google.android.libraries.geo.mapcore.renderer;

import androidx.mediarouter.media.MediaRouter;

/* JADX INFO: loaded from: classes4.dex */
public class am implements ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final fc f4517a = new fc(0, 0, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private af f4519c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private fb f4521e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected af f4525i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dv f4526j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected br f4528l;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected x f4534r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f4518b = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4527k = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ec f4529m = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ev[] f4520d = new ev[8];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public dl f4530n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.qt.c f4531o = new com.google.android.libraries.navigation.internal.qt.c();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4532p = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.qt.c f4533q = new com.google.android.libraries.navigation.internal.qt.c();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f4535s = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f4522f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f4523g = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4536t = 519;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4537u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4538v = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f4539w = -1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f4540x = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f4524h = 1.0f;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final ag f4541y = new al(this);

    public am(dv dvVar, af afVar) {
        this.f4526j = dvVar;
        this.f4519c = afVar;
        this.f4525i = afVar;
    }

    public void A(int i7, ev evVar) {
        boolean z6 = this.f4535s;
        if (z6) {
            dx dxVar = dx.INVALID;
        }
        ev[] evVarArr = this.f4520d;
        ev evVar2 = evVarArr[i7];
        evVarArr[i7] = evVar;
        if (z6) {
            if (evVar2 != null) {
                evVar2.c(false);
            }
            br brVar = this.f4528l;
            com.google.android.libraries.navigation.internal.ya.ar.q(brVar);
            evVar.b(brVar);
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final void B(boolean z6) {
        if (this.f4535s) {
            dx dxVar = dx.INVALID;
        }
        this.f4527k = z6;
    }

    protected float[] C(w wVar) {
        if (this.f4532p || wVar.v() != this.f4534r) {
            com.google.android.libraries.navigation.internal.qt.c cVar = this.f4533q;
            com.google.android.libraries.navigation.internal.qw.f.c(cVar.f33885a, wVar.E(), this.f4531o.f33885a);
            this.f4533q.a();
            this.f4532p = false;
            this.f4534r = wVar.v();
        }
        return this.f4533q.f33885a;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final af D() {
        af afVar;
        synchronized (this.f4518b) {
            afVar = this.f4525i;
        }
        return afVar;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public fc E() {
        return f4517a;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public void F(ak akVar, ak akVar2, w wVar) {
        br brVar = this.f4528l;
        fb fbVar = this.f4521e;
        ec ecVar = this.f4529m;
        if (brVar == null || fbVar == null || ecVar == null) {
            return;
        }
        for (int i7 = 0; i7 < 8; i7++) {
            ev evVarC = c(i7);
            brVar.C(br.f4654p[i7], evVarC != null ? evVarC.f5035c : bs.f4679a);
        }
        brVar.j(ecVar.c());
        ecVar.b(brVar, this, wVar, this.f4531o.f33885a, wVar.E(), C(wVar));
        brVar.r(this.f4522f, this.f4523g);
        brVar.t(this.f4536t);
        brVar.u(1);
        brVar.x(this.f4537u, this.f4538v, this.f4539w, this.f4540x);
        brVar.w(0.0f, 0.0f);
        brVar.v(1.0f);
        fbVar.a();
        fbVar.b();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public void b(long j7) {
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public ev c(int i7) {
        return this.f4520d[i7];
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public void d(boolean z6) {
        if (this.f4535s) {
            fb fbVar = this.f4521e;
            if (fbVar != null) {
                fbVar.d(z6);
            }
            ev[] evVarArr = this.f4520d;
            for (int i7 = 0; i7 < 8; i7++) {
                ev evVar = evVarArr[i7];
                if (evVar != null) {
                    evVar.c(z6);
                }
            }
            ec ecVar = this.f4529m;
            if (ecVar != null) {
                ecVar.f();
            }
            this.f4528l = null;
            this.f4535s = false;
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final dl g() {
        return this.f4530n;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public int h() {
        return 0;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public ag i() {
        return this.f4541y;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final boolean n() {
        cp cpVar;
        for (int i7 = 0; i7 < 8; i7++) {
            ev evVar = this.f4520d[i7];
            if (evVar != null && (cpVar = evVar.f5034b) != null) {
                h hVar = cpVar.f4799d;
                if (hVar == null) {
                    ac acVar = cpVar.f4806k;
                    if (acVar != null && acVar.f4507a == null) {
                        return false;
                    }
                } else if (!hVar.d()) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final boolean o() {
        return this.f4535s;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public boolean p() {
        return this.f4521e != null && this.f4527k;
    }

    public final void s(int i7, int i8) {
        this.f4522f = i7;
        this.f4523g = i8;
    }

    public final void t(af afVar) {
        synchronized (this.f4518b) {
            this.f4519c = afVar;
        }
    }

    public final void u(ec ecVar) {
        boolean z6 = this.f4535s;
        if (z6) {
            dx dxVar = dx.INVALID;
        }
        ec ecVar2 = this.f4529m;
        this.f4529m = ecVar;
        if (z6) {
            if (ecVar2 != null) {
                ecVar2.f();
            }
            if (ecVar != null) {
                br brVar = this.f4528l;
                com.google.android.libraries.navigation.internal.ya.ar.q(brVar);
                ecVar.d(brVar);
            }
        }
    }

    public final void v(fb fbVar) {
        boolean z6 = this.f4535s;
        if (z6) {
            dx dxVar = dx.INVALID;
        }
        fb fbVar2 = this.f4521e;
        if (z6) {
            br brVar = this.f4528l;
            com.google.android.libraries.navigation.internal.ya.ar.q(brVar);
            if (fbVar2 != null) {
                fbVar2.d(false);
            }
            if (fbVar != null) {
                fbVar.c(brVar);
            }
        }
        this.f4521e = fbVar;
    }

    public final void w(int i7, int i8) {
        this.f4537u = true;
        this.f4538v = MediaRouter.GlobalMediaRouter.CallbackHandler.MSG_PROVIDER_REMOVED;
        this.f4539w = i7;
        this.f4540x = i8;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final dv x() {
        return this.f4526j;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final void y() {
        synchronized (this.f4518b) {
            try {
                af afVar = this.f4519c;
                if (afVar != null && !afVar.equals(this.f4525i)) {
                    this.f4525i = this.f4519c;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ak
    public final void z(br brVar) {
        if (this.f4535s) {
            return;
        }
        this.f4528l = brVar;
        fb fbVar = this.f4521e;
        if (fbVar != null) {
            fbVar.c(brVar);
        }
        ev[] evVarArr = this.f4520d;
        for (int i7 = 0; i7 < 8; i7++) {
            ev evVar = evVarArr[i7];
            if (evVar != null) {
                evVar.b(brVar);
            }
        }
        ec ecVar = this.f4529m;
        if (ecVar != null) {
            ecVar.d(brVar);
        }
        this.f4535s = true;
    }
}

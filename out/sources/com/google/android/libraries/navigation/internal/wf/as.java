package com.google.android.libraries.navigation.internal.wf;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class as extends com.google.android.libraries.navigation.internal.dy.k implements com.google.android.libraries.navigation.internal.oq.n {
    public com.google.android.libraries.navigation.internal.aaf.fh A;
    private final com.google.android.libraries.navigation.internal.aaf.ac B;
    private boolean C;
    private boolean D;
    private boolean E;
    private Boolean F;
    private final com.google.android.libraries.navigation.internal.aaf.bt G;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.oj.i f38274t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.oq.s f38275u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Executor f38276v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f38277w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f38278x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f38279y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f38280z;

    /* JADX WARN: Type inference failed for: r9v0, types: [com.google.android.libraries.navigation.internal.wf.ap] */
    public as(Executor executor, com.google.android.libraries.navigation.internal.oq.s sVar, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.my.a aVar, com.google.android.libraries.navigation.internal.dz.i iVar, com.google.android.libraries.navigation.internal.dd.a aVar2, com.google.android.libraries.navigation.internal.np.f fVar, com.google.android.libraries.navigation.internal.oj.i iVar2, com.google.android.libraries.navigation.internal.aaf.ac acVar, com.google.android.libraries.navigation.internal.aei.a aVar3) {
        super(executor, sVar, eVar, aVar, iVar, aVar2, fVar, aVar3, new Object() { // from class: com.google.android.libraries.navigation.internal.wf.ap
        });
        this.f38279y = true;
        this.G = new aq(this);
        this.B = acVar;
        this.f38274t = iVar2;
        this.f38275u = sVar;
        this.f38276v = executor;
    }

    @Override // com.google.android.libraries.navigation.internal.dy.k
    public final void b() {
        this.D = false;
        if (this.f38277w) {
            super.b();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.dy.k
    public final void c() {
        this.C = false;
        if (this.f38277w) {
            super.c();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.dy.k
    protected final synchronized void d(com.google.android.libraries.navigation.internal.ok.b bVar) {
        if (this.B != null) {
            this.f38274t.b(bVar);
            if (bVar instanceof com.google.android.libraries.navigation.internal.dy.p) {
                this.B.g(this.G);
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.dy.k
    public final void g() {
        this.D = true;
        if (this.f38277w) {
            super.g();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.dy.k
    public final void h() {
        this.C = true;
        if (this.f38277w) {
            super.h();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.oq.n
    public final void i(com.google.android.libraries.navigation.internal.oq.w wVar) {
        com.google.android.libraries.navigation.internal.aaf.fh fhVar;
        if (!(wVar instanceof com.google.android.libraries.navigation.internal.oq.ag) || (fhVar = this.A) == null) {
            return;
        }
        fhVar.i();
    }

    public final void j() {
        if (this.D) {
            super.b();
        }
        if (this.C) {
            super.c();
        }
        l();
        this.f38277w = false;
        this.f38278x = false;
    }

    public final void k() {
        com.google.android.libraries.navigation.internal.mz.i.b();
        if (!this.f38277w) {
            if (this.C) {
                super.h();
            }
            if (this.D) {
                super.g();
            }
            this.f38277w = true;
        }
        Boolean bool = this.F;
        boolean zBooleanValue = bool == null ? this.f38278x : bool.booleanValue();
        if (!Boolean.TRUE.equals(this.F)) {
            this.f38279y = true;
        }
        n(zBooleanValue);
    }

    public final void l() {
        this.f23357g.j(com.google.android.libraries.navigation.internal.ec.c.NONE);
        this.E = false;
    }

    public final void m() {
        if (this.f38280z) {
            this.f38275u.k(this);
            this.f38280z = false;
        }
        this.A = null;
        com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
        this.f23357g.e();
        this.f23362l = null;
        this.f23360j = null;
    }

    public final void n(boolean z6) {
        boolean z7;
        com.google.android.libraries.navigation.internal.ec.c cVar;
        if (!this.f38277w) {
            this.F = Boolean.valueOf(z6);
            return;
        }
        if (this.f38278x && !z6) {
            o(false);
            if (!this.E) {
                j();
                return;
            }
        }
        boolean z8 = this.f38278x || !z6 || this.f38279y;
        if (this.E || z8) {
            com.google.android.libraries.navigation.internal.dz.i iVar = this.f23357g;
            if (z6) {
                cVar = com.google.android.libraries.navigation.internal.ec.c.NAVIGATION;
                z7 = true;
            } else {
                z7 = false;
                cVar = com.google.android.libraries.navigation.internal.ec.c.MAP;
            }
            iVar.j(cVar);
            this.f23357g.v(z7 ? 1 : 3);
            this.E = true;
        }
        this.f38278x = z6;
        this.F = null;
    }

    public final void o(boolean z6) {
        d(new ar(z6, com.google.android.libraries.navigation.internal.ol.d.f30054c));
    }
}

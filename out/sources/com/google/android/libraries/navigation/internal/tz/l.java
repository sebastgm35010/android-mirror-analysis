package com.google.android.libraries.navigation.internal.tz;

import android.view.View;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.cy;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yw.ao;

/* JADX INFO: loaded from: classes4.dex */
public class l implements com.google.android.libraries.navigation.internal.ua.d.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.mu.t f37153a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final y f37155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.jp.n f37156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.mu.t f37157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.mu.t f37158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.ua.d.b.a f37159g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.ju.ab f37160h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final boolean f37161i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final boolean f37162j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final boolean f37163k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.tz.a f37167o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mk.c f37168p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ua.b f37169q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.jz.a f37154b = new com.google.android.libraries.navigation.internal.jz.a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f37164l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected boolean f37165m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected boolean f37166n = false;

    public final class a extends l implements com.google.android.libraries.navigation.internal.ua.d.InterfaceC0118d {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final com.google.android.libraries.navigation.internal.al.a f37171p;

        public a(m mVar) {
            super(mVar);
            com.google.android.libraries.navigation.internal.al.a aVar = mVar.f37182k;
            ar.r(aVar, "progressTimer");
            this.f37171p = aVar;
        }

        @Override // com.google.android.libraries.navigation.internal.al.a.InterfaceC0110a
        public cs.a a() {
            View view = this.f37154b.f27292a;
            com.google.android.libraries.navigation.internal.jp.d dVarA = view != null ? com.google.android.libraries.navigation.internal.jn.d.a(view) : null;
            if (this.f37160h != null && dVarA != null) {
                this.f37156d.d(dVarA, new com.google.android.libraries.navigation.internal.ju.ac(ao.ACTION_BY_TIMER), this.f37160h);
            }
            this.f37166n = true;
            return g();
        }

        @Override // com.google.android.libraries.navigation.internal.ua.d.InterfaceC0118d
        public com.google.android.libraries.navigation.internal.al.a b() {
            return this.f37171p;
        }

        @Override // com.google.android.libraries.navigation.internal.tz.l, com.google.android.libraries.navigation.internal.ua.d.b
        public cs.a c() {
            this.f37171p.c();
            return super.c();
        }
    }

    static {
        com.google.android.libraries.navigation.internal.mu.j.m(com.google.android.libraries.navigation.internal.ef.h.aq);
        f37153a = com.google.android.libraries.navigation.internal.mu.j.m(com.google.android.libraries.navigation.internal.ef.h.ar);
        com.google.android.libraries.navigation.internal.mu.j.m(com.google.android.libraries.navigation.internal.ef.h.ao);
        com.google.android.libraries.navigation.internal.mu.j.m(com.google.android.libraries.navigation.internal.ef.h.ap);
        com.google.android.libraries.navigation.internal.mu.j.m(com.google.android.libraries.navigation.internal.ef.h.am);
        com.google.android.libraries.navigation.internal.mu.j.m(com.google.android.libraries.navigation.internal.ef.h.an);
    }

    public l(m mVar) {
        y yVar = mVar.f37172a;
        ar.r(yVar, "owningPrompt");
        this.f37155c = yVar;
        com.google.android.libraries.navigation.internal.jp.n nVar = mVar.f37173b;
        ar.r(nVar, "reporter");
        this.f37156d = nVar;
        this.f37157e = mVar.f37174c;
        this.f37158f = mVar.f37175d;
        this.f37159g = mVar.f37176e;
        this.f37167o = mVar.f37183l;
        this.f37160h = mVar.f37177f;
        this.f37161i = mVar.f37179h;
        boolean z6 = mVar.f37180i;
        this.f37162j = z6;
        this.f37163k = mVar.f37181j;
        this.f37168p = new j(new k(this));
        this.f37169q = z6 ? new com.google.android.libraries.navigation.internal.ua.b() { // from class: com.google.android.libraries.navigation.internal.tz.l.1
            @Override // com.google.android.libraries.navigation.internal.ua.b
            public com.google.android.libraries.navigation.internal.ju.ab a() {
                return null;
            }

            @Override // com.google.android.libraries.navigation.internal.ua.b
            public com.google.android.libraries.navigation.internal.mu.t b() {
                return l.this.h();
            }

            @Override // com.google.android.libraries.navigation.internal.ua.b
            public com.google.android.libraries.navigation.internal.mu.x c() {
                return com.google.android.libraries.navigation.internal.y.a.b();
            }

            @Override // com.google.android.libraries.navigation.internal.ua.b
            public com.google.android.libraries.navigation.internal.mu.x d() {
                return com.google.android.libraries.navigation.internal.y.a.r();
            }

            @Override // com.google.android.libraries.navigation.internal.ua.b
            public com.google.android.libraries.navigation.internal.mu.x e() {
                return com.google.android.libraries.navigation.internal.y.a.r();
            }

            @Override // com.google.android.libraries.navigation.internal.ua.b
            public com.google.android.libraries.navigation.internal.mu.ah f() {
                return com.google.android.libraries.navigation.internal.mu.j.i(com.google.android.libraries.navigation.internal.fm.a.f24407a, com.google.android.libraries.navigation.internal.y.a.r());
            }

            @Override // com.google.android.libraries.navigation.internal.ua.b
            public Boolean g() {
                return Boolean.valueOf(l.this.f37164l);
            }

            @Override // com.google.android.libraries.navigation.internal.ua.b
            public Boolean h() {
                return Boolean.FALSE;
            }

            @Override // com.google.android.libraries.navigation.internal.ua.b
            public Boolean i() {
                return Boolean.TRUE;
            }

            @Override // com.google.android.libraries.navigation.internal.ua.b
            public String j() {
                return null;
            }
        } : null;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d.b
    public cs.a c() {
        this.f37166n = false;
        return g();
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d.b
    public com.google.android.libraries.navigation.internal.ju.ab d() {
        return this.f37160h;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d.b
    public com.google.android.libraries.navigation.internal.jz.a e() {
        return this.f37154b;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d.b
    public com.google.android.libraries.navigation.internal.mk.c f() {
        return this.f37168p;
    }

    protected final cs.a g() {
        if (!this.f37165m) {
            this.f37165m = true;
            if (m().booleanValue()) {
                cy.a(this.f37155c);
            } else {
                r();
            }
        }
        return cs.a.f28838a;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d.b
    public com.google.android.libraries.navigation.internal.mu.t h() {
        com.google.android.libraries.navigation.internal.mu.t tVar = this.f37158f;
        return tVar != null ? tVar : this.f37157e;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d.b
    public com.google.android.libraries.navigation.internal.mu.t i() {
        return this.f37157e;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d.b
    public com.google.android.libraries.navigation.internal.ua.b j() {
        return this.f37169q;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d.b
    public com.google.android.libraries.navigation.internal.ua.d.b.a k() {
        return this.f37159g;
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d.b
    public Boolean l() {
        return this.f37155c.u();
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d.b
    public Boolean m() {
        boolean z6 = false;
        if (this.f37155c.V() && this.f37165m && this.f37162j) {
            z6 = true;
        }
        return Boolean.valueOf(z6);
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d.b
    public Boolean n() {
        return Boolean.valueOf(this.f37162j);
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d.b
    public Boolean o() {
        return Boolean.valueOf(this.f37163k);
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d.b
    public Boolean p() {
        return Boolean.valueOf(this.f37161i);
    }

    @Override // com.google.android.libraries.navigation.internal.ua.d.b
    public String q() {
        return null;
    }

    protected final void r() {
        com.google.android.libraries.navigation.internal.tz.a aVar = this.f37167o;
        if (aVar != null) {
            boolean z6 = this.f37166n;
            com.google.android.libraries.navigation.internal.acv.ad adVarB = com.google.android.libraries.navigation.internal.acv.ad.b(((com.google.android.libraries.navigation.internal.sn.b) aVar.f37028b.f37200a).f35844a.f14382c);
            if (adVarB == null) {
                adVarB = com.google.android.libraries.navigation.internal.acv.ad.REROUTE_TYPE_BETTER_ETA;
            }
            aVar.f37028b.f37202c.a(new com.google.android.libraries.navigation.internal.rw.c(aVar.f37027a, z6, adVarB));
        }
        this.f37155c.K();
    }
}

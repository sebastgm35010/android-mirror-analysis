package com.google.android.libraries.navigation.internal.ow;

/* JADX INFO: loaded from: classes4.dex */
public class ah extends b implements com.google.android.libraries.navigation.internal.ox.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.libraries.geo.mapcore.api.model.z f30309c = new com.google.android.libraries.geo.mapcore.api.model.z(0, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nu.ag f30310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final de f30311e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.pf.ej f30312f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile com.google.android.libraries.navigation.internal.pf.dj f30313g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile com.google.android.libraries.navigation.internal.jp.e f30314h;

    public ah(de deVar, ag agVar, com.google.android.libraries.navigation.internal.pf.ej ejVar, com.google.android.libraries.navigation.internal.nu.ag agVar2) {
        this(deVar, agVar, ejVar, agVar2, true);
    }

    @Override // com.google.android.libraries.navigation.internal.ox.f
    public final com.google.android.libraries.navigation.internal.pf.ej D() {
        return this.f30312f;
    }

    @Override // com.google.android.libraries.navigation.internal.ox.f
    public final com.google.android.libraries.navigation.internal.ya.an E() {
        return com.google.android.libraries.navigation.internal.ya.an.h(this.f30313g);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ar
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public final com.google.android.libraries.navigation.internal.ace.ed r() {
        return ((com.google.android.libraries.navigation.internal.pf.b) this.f30312f).f31448a;
    }

    @Override // com.google.android.libraries.navigation.internal.ox.f
    public final void G(com.google.android.libraries.navigation.internal.jp.e eVar) {
        this.f30314h = eVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ox.f
    public final void H(com.google.android.libraries.navigation.internal.pf.dj djVar) {
        this.f30313g = djVar;
    }

    protected final boolean I() {
        return x(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.ae
            @Override // java.lang.Runnable
            public final void run() {
                boolean zB;
                ah ahVar = this.f30307a;
                de deVar = ahVar.f30311e;
                synchronized (deVar) {
                    try {
                        zB = ahVar instanceof ab ? deVar.f30560c.b((ab) ahVar) : deVar.f30558a.b(ahVar);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (zB) {
                    deVar.h(true);
                }
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.on.b
    public com.google.android.libraries.geo.mapcore.api.model.z a() {
        return f30309c;
    }

    @Override // com.google.android.libraries.navigation.internal.ox.d
    public void aq() {
        x(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.ad
            @Override // java.lang.Runnable
            public final void run() {
                ah ahVar = this.f30306a;
                ahVar.f30311e.i(ahVar);
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.nu.o
    public synchronized boolean ar() {
        return w();
    }

    @Override // com.google.android.libraries.navigation.internal.on.b
    public final com.google.android.libraries.navigation.internal.ya.an b() {
        return com.google.android.libraries.navigation.internal.ya.an.h(this.f30314h);
    }

    public void g() {
    }

    public void h() {
        synchronized (this) {
            this.f30384b = true;
            s();
        }
    }

    public void j() {
        I();
    }

    @Override // com.google.android.libraries.navigation.internal.nu.u
    public final void l() {
        this.f30310d.f(this);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.u
    public void m() {
        this.f30310d.h(this);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.u
    public final void q() {
        this.f30310d.k(this);
    }

    @Override // com.google.android.libraries.navigation.internal.ow.b
    protected final void y(int i7) {
        z(i7, this);
    }

    protected ah(de deVar, ag agVar, com.google.android.libraries.navigation.internal.pf.ej ejVar, com.google.android.libraries.navigation.internal.nu.ag agVar2, boolean z6) {
        super(null);
        this.f30311e = deVar;
        this.f30312f = ejVar;
        this.f30310d = agVar2;
        if (z6) {
            com.google.android.libraries.navigation.internal.ze.bh bhVarA = agVar.a(ejVar);
            if (bhVarA != null) {
                bhVarA.l(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.ac
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f30305a.u();
                    }
                }, com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
            } else {
                this.f30383a = true;
            }
        }
    }
}

package com.google.android.libraries.navigation.internal.dy;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.abd.cq;
import com.google.android.libraries.navigation.internal.wf.ap;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.Optional;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class k implements com.google.android.libraries.navigation.internal.dz.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f23351a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.dy.k");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f23353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.oq.s f23354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f23355e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.my.a f23356f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.dz.i f23357g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.dd.a f23358h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.np.f f23359i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.no.i f23360j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ai f23362l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p f23363m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f23364n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f23365o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.vu.a f23367q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f23370t;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final ap f23373w;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f23352b = new Object();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f23371u = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.pu.a f23361k = com.google.android.libraries.navigation.internal.pu.a.OFF;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Optional f23366p = Optional.empty();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.dz.f f23372v = new g(this);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final o f23368r = new i(this);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final j f23369s = new j(this);

    public k(Executor executor, com.google.android.libraries.navigation.internal.oq.s sVar, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.my.a aVar, com.google.android.libraries.navigation.internal.dz.i iVar, com.google.android.libraries.navigation.internal.dd.a aVar2, com.google.android.libraries.navigation.internal.np.f fVar, com.google.android.libraries.navigation.internal.aei.a aVar3, ap apVar) {
        this.f23353c = executor;
        this.f23354d = sVar;
        this.f23355e = eVar;
        this.f23356f = aVar;
        this.f23357g = iVar;
        this.f23358h = aVar2;
        this.f23359i = fVar;
        this.f23370t = aVar3;
        this.f23373w = apVar;
    }

    private final void i(com.google.android.libraries.navigation.internal.pu.a aVar) {
        this.f23357g.l(aVar == com.google.android.libraries.navigation.internal.pu.a.COMPASS);
        com.google.android.libraries.navigation.internal.no.i iVar = this.f23360j;
        if (iVar != null) {
            boolean z6 = aVar != com.google.android.libraries.navigation.internal.pu.a.OFF;
            if (!iVar.f29383t) {
                ((com.google.android.libraries.navigation.internal.np.f) iVar.f29380q.a()).d(z6);
            }
        }
        this.f23355e.a(new com.google.android.libraries.navigation.internal.pu.b(aVar));
    }

    private final void j(com.google.android.libraries.navigation.internal.pu.a aVar, com.google.android.libraries.navigation.internal.ol.i iVar, boolean z6) {
        boolean z7;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("MyLocationControllerImpl.setAutoPanModeAndRelativeCameraPosition");
        try {
            com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
            if (iVar != null) {
                aVar = iVar.f30082b.f30080c;
            }
            if (aVar == com.google.android.libraries.navigation.internal.pu.a.OFF) {
                iVar = null;
            }
            ar.q(aVar);
            boolean zT = this.f23357g.t(null);
            if ((aVar != com.google.android.libraries.navigation.internal.pu.a.COMPASS && aVar != com.google.android.libraries.navigation.internal.pu.a.TRACKING) || zT) {
                synchronized (this.f23352b) {
                    try {
                        if (this.f23361k != aVar) {
                            this.f23361k = aVar;
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                int iOrdinal = aVar.ordinal();
                if (iOrdinal == 0) {
                    this.f23357g.p();
                } else if (iOrdinal == 1 || iOrdinal == 2) {
                    p pVar = this.f23363m;
                    if (pVar != null && pVar.f(iVar, z6)) {
                        d(this.f23363m);
                    }
                    this.f23357g.o();
                    this.f23357g.n();
                }
                if ((z7 || !this.f23371u) && ((cq) this.f23370t.a()).f10113g) {
                    i(aVar);
                    this.f23371u = true;
                } else if (!((cq) this.f23370t.a()).f10113g) {
                    i(aVar);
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

    @Override // com.google.android.libraries.navigation.internal.dz.c
    public final com.google.android.libraries.navigation.internal.pu.a a() {
        com.google.android.libraries.navigation.internal.pu.a aVar;
        synchronized (this.f23352b) {
            aVar = this.f23361k;
        }
        return aVar;
    }

    public void b() {
        com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
    }

    public void c() {
        com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
        ai aiVar = this.f23362l;
        ar.q(aiVar);
        aiVar.f23342g = false;
        aiVar.f23337b.n(aiVar.f23343h);
        com.google.android.libraries.navigation.internal.vu.a aVar = this.f23367q;
        if (aVar != null) {
            aVar.c();
            this.f23367q = null;
        }
        this.f23357g.g();
        this.f23357g.h(this.f23372v);
    }

    protected void d(com.google.android.libraries.navigation.internal.ok.b bVar) {
        com.google.android.libraries.navigation.internal.no.i iVar = this.f23360j;
        if (iVar == null || bVar == null) {
            return;
        }
        iVar.q(bVar);
    }

    @Override // com.google.android.libraries.navigation.internal.dz.c
    public final void e(com.google.android.libraries.navigation.internal.pu.a aVar) {
        j(aVar, null, true);
    }

    @Override // com.google.android.libraries.navigation.internal.dz.c
    public final void f(com.google.android.libraries.navigation.internal.ol.i iVar, boolean z6) {
        if (iVar == null) {
            j(com.google.android.libraries.navigation.internal.pu.a.OFF, null, false);
        } else {
            j(null, iVar, z6);
        }
    }

    public void g() {
        com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
        synchronized (this.f23352b) {
            this.f23364n = false;
        }
    }

    public void h() {
        com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
        this.f23357g.c(this.f23372v);
        this.f23357g.f();
        com.google.android.libraries.navigation.internal.no.i iVar = this.f23360j;
        ar.q(iVar);
        iVar.A();
        ai aiVar = this.f23362l;
        ar.q(aiVar);
        aiVar.f23337b.d(aiVar.f23343h, aiVar.f23336a);
        aiVar.f23342g = true;
    }
}

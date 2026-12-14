package com.google.android.libraries.navigation.internal.to;

import android.os.Bundle;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.bs.af;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.fv;
import java.io.IOException;
import java.io.Serializable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class aa extends a<com.google.android.libraries.navigation.internal.tp.a, com.google.android.libraries.navigation.internal.tp.a.C0115a> implements t, s {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f36658m = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.to.aa");
    private final com.google.android.libraries.navigation.internal.rc.f A;
    private final y B;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f36659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.sd.a f36660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.sd.b f36661g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.sd.d f36662h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f36663i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ti.k f36664j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.tl.d f36665k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final x f36666l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ir.e f36667n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ic.h f36668o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final z f36669p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.em.b f36670q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nh.m f36671r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Executor f36672s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nh.t f36673t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nh.t f36674u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f36675v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f36676w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final an f36677x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final AtomicBoolean f36678y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nh.t f36679z;

    public aa(com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.ic.h hVar, com.google.android.libraries.navigation.internal.em.b bVar, Executor executor, com.google.android.libraries.navigation.internal.sd.d dVar2, com.google.android.libraries.navigation.internal.sd.b bVar2, com.google.android.libraries.navigation.internal.av.a aVar, r rVar, z zVar, com.google.android.libraries.navigation.internal.tl.d dVar3, com.google.android.libraries.navigation.internal.rc.f fVar, an anVar) {
        super(new com.google.android.libraries.navigation.internal.tp.a.C0115a());
        this.f36673t = new u(this);
        this.f36674u = new v(this);
        this.f36678y = new AtomicBoolean(false);
        this.f36679z = new w(this);
        this.f36666l = new x(this);
        this.B = new y(this);
        this.f36659e = rVar;
        this.f36667n = eVar;
        this.f36668o = hVar;
        this.f36669p = zVar;
        this.f36660f = new com.google.android.libraries.navigation.internal.sd.a(hVar);
        this.f36661g = bVar2;
        this.f36662h = dVar2;
        this.f36670q = bVar;
        this.f36671r = aVar.a();
        this.f36672s = executor;
        this.f36664j = new com.google.android.libraries.navigation.internal.ti.j(a.f36654a).a();
        this.f36665k = dVar3;
        this.A = fVar;
        com.google.android.libraries.navigation.internal.rc.m mVar = com.google.android.libraries.navigation.internal.rc.m.OFF;
        this.f36677x = anVar;
    }

    private final void r(com.google.android.libraries.navigation.internal.ti.k kVar) {
        if (kVar.f36630a == com.google.android.libraries.navigation.internal.ti.g.FOLLOWING && kVar.d() == null) {
            this.f36664j = kVar;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.to.d
    public final void a() {
        com.google.android.libraries.navigation.internal.ej.c cVar = this.f36655b;
        com.google.android.libraries.navigation.internal.ti.k kVar = cVar.f23963c;
        if (kVar.f36630a != com.google.android.libraries.navigation.internal.ti.g.INSPECT_ROUTE_SECTION) {
            return;
        }
        if (kVar instanceof com.google.android.libraries.navigation.internal.ti.q) {
            ((com.google.android.libraries.navigation.internal.tp.a.C0115a) cVar).b(((com.google.android.libraries.navigation.internal.ti.q) kVar).f36637g);
        } else {
            com.google.android.libraries.navigation.internal.ti.j jVar = new com.google.android.libraries.navigation.internal.ti.j();
            jVar.f36625a = com.google.android.libraries.navigation.internal.ti.g.FOLLOWING;
            ((com.google.android.libraries.navigation.internal.tp.a.C0115a) cVar).b(jVar.a());
        }
        q();
    }

    @Override // com.google.android.libraries.navigation.internal.to.a, com.google.android.libraries.navigation.internal.to.c
    public final void aA() {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("NavigationUiStateTracker.onHostStarted()");
        try {
            this.A.b();
            this.f36663i = false;
            com.google.android.libraries.navigation.internal.ir.e eVar = this.f36667n;
            y yVar = this.B;
            fv fvVar = new fv();
            ap apVar = ap.UI_THREAD;
            fvVar.b(com.google.android.libraries.navigation.internal.rw.e.class, new ac(0, com.google.android.libraries.navigation.internal.rw.e.class, yVar, apVar));
            fvVar.b(com.google.android.libraries.navigation.internal.rw.j.class, new ac(1, com.google.android.libraries.navigation.internal.rw.j.class, yVar, apVar));
            fvVar.b(com.google.android.libraries.navigation.internal.rl.g.class, new ac(2, com.google.android.libraries.navigation.internal.rl.g.class, yVar, apVar));
            fvVar.b(com.google.android.libraries.navigation.internal.rw.o.class, new ac(3, com.google.android.libraries.navigation.internal.rw.o.class, yVar, apVar));
            fvVar.b(com.google.android.libraries.navigation.internal.jg.a.class, new ac(4, com.google.android.libraries.navigation.internal.jg.a.class, yVar, apVar));
            eVar.c(yVar, fvVar.a());
            this.A.c(this.f36666l, this.f36672s);
            this.f36666l.a(this.A.a());
            this.f36670q.a().e(this.f36673t, this.f36672s);
            this.f36671r.e(this.f36674u, this.f36672s);
            if (this.f36678y.compareAndSet(false, true) && this.f36677x.g() && ((com.google.android.libraries.navigation.internal.dw.a) this.f36677x.c()).a() != null) {
                ((com.google.android.libraries.navigation.internal.dw.a) this.f36677x.c()).a().e(this.f36679z, this.f36672s);
            }
            if (ap.i(apVar)) {
                if (this.f36670q.a().i()) {
                    this.f36673t.a(this.f36670q.a());
                }
                if (this.f36671r.i()) {
                    this.f36674u.a(this.f36671r);
                }
                if (this.f36678y.get() && this.f36677x.g() && ((com.google.android.libraries.navigation.internal.dw.a) this.f36677x.c()).a() != null) {
                    this.f36679z.a(((com.google.android.libraries.navigation.internal.dw.a) this.f36677x.c()).a());
                }
            }
            super.aA();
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

    @Override // com.google.android.libraries.navigation.internal.to.a, com.google.android.libraries.navigation.internal.to.c
    public final void aB() {
        super.aB();
        this.f36671r.h(this.f36674u);
        this.f36670q.a().h(this.f36673t);
        this.A.d(this.f36666l);
        this.f36667n.e(this.B);
        this.f36663i = false;
        if (this.f36678y.compareAndSet(true, false) && this.f36677x.g() && ((com.google.android.libraries.navigation.internal.dw.a) this.f36677x.c()).a() != null) {
            ((com.google.android.libraries.navigation.internal.dw.a) this.f36677x.c()).a().h(this.f36679z);
        }
        com.google.android.libraries.navigation.internal.ej.c cVar = this.f36655b;
        com.google.android.libraries.navigation.internal.ti.j jVarA = cVar.f23963c.a();
        jVarA.f36628d = true;
        ((com.google.android.libraries.navigation.internal.tp.a.C0115a) cVar).b(jVarA.a());
    }

    @Override // com.google.android.libraries.navigation.internal.to.s
    public final void aE(com.google.android.libraries.navigation.internal.tp.a aVar, com.google.android.libraries.navigation.internal.tp.a aVar2) {
    }

    @Override // com.google.android.libraries.navigation.internal.to.a, com.google.android.libraries.navigation.internal.to.c
    public final void az(Bundle bundle) {
        com.google.android.libraries.navigation.internal.tp.a aVarA = ((com.google.android.libraries.navigation.internal.tp.a.C0115a) this.f36655b).a();
        com.google.android.libraries.navigation.internal.ti.k kVar = aVarA.f23976c;
        boolean z6 = aVarA.f36741k;
        bn bnVar = aVarA.f36740j;
        com.google.android.libraries.navigation.internal.ej.d dVar = aVarA.f23978e;
        com.google.android.libraries.navigation.internal.rl.h hVar = aVarA.f23979f;
        af afVar = aVarA.f36743m;
        boolean z7 = aVarA.f36744n;
        com.google.android.libraries.navigation.internal.se.a aVar = aVarA.f36746p;
        com.google.android.libraries.navigation.internal.ic.v vVar = new com.google.android.libraries.navigation.internal.ic.v(null, new com.google.android.libraries.navigation.internal.tp.b(kVar.f36630a, z6, bnVar, kVar.d(), kVar.c(), kVar.f36633d, kVar.f36634e, dVar, hVar, afVar, z7, aVar), true, true);
        com.google.android.libraries.navigation.internal.ic.h hVar2 = this.f36668o;
        hVar2.d(vVar);
        com.google.android.libraries.navigation.internal.ic.g gVar = new com.google.android.libraries.navigation.internal.ic.g(vVar, false);
        gVar.f26159c.c(hVar2);
        bundle.putSerializable("navigationUiState", gVar);
    }

    @Override // com.google.android.libraries.navigation.internal.to.d
    public final void b() {
        com.google.android.libraries.navigation.internal.ej.c cVar = this.f36655b;
        com.google.android.libraries.navigation.internal.ti.j jVar = new com.google.android.libraries.navigation.internal.ti.j(cVar.f23963c);
        jVar.f36625a = com.google.android.libraries.navigation.internal.ti.g.FREE_MOVEMENT;
        jVar.f36629e = null;
        ((com.google.android.libraries.navigation.internal.tp.a.C0115a) cVar).b(jVar.a());
        q();
    }

    @Override // com.google.android.libraries.navigation.internal.to.t
    public final void c(bn bnVar) {
        com.google.android.libraries.navigation.internal.ej.c cVar = this.f36655b;
        com.google.android.libraries.navigation.internal.ti.j jVar = new com.google.android.libraries.navigation.internal.ti.j(cVar.f23963c);
        jVar.f36625a = com.google.android.libraries.navigation.internal.ti.g.INSPECT_STEP;
        jVar.f36629e = null;
        ((com.google.android.libraries.navigation.internal.tp.a.C0115a) cVar).b(jVar.a());
        ((com.google.android.libraries.navigation.internal.tp.a.C0115a) this.f36655b).f36750k = bnVar;
        q();
    }

    @Override // com.google.android.libraries.navigation.internal.to.d
    public final void j() {
        com.google.android.libraries.navigation.internal.ej.c cVar = this.f36655b;
        com.google.android.libraries.navigation.internal.ti.j jVar = new com.google.android.libraries.navigation.internal.ti.j(cVar.f23963c);
        jVar.f36625a = com.google.android.libraries.navigation.internal.ti.g.OVERVIEW;
        jVar.f36629e = com.google.android.libraries.navigation.internal.tl.c.NORTH_UP;
        ((com.google.android.libraries.navigation.internal.tp.a.C0115a) cVar).b(jVar.a());
        q();
    }

    @Override // com.google.android.libraries.navigation.internal.to.d
    public final void k(com.google.android.libraries.navigation.internal.ej.g gVar) {
        this.f36655b.f23964d = gVar;
        q();
    }

    @Override // com.google.android.libraries.navigation.internal.to.d
    public final void l(Float f7) {
        com.google.android.libraries.navigation.internal.ej.c cVar = this.f36655b;
        com.google.android.libraries.navigation.internal.ti.j jVarA = cVar.f23963c.a();
        jVarA.f36627c = f7;
        ((com.google.android.libraries.navigation.internal.tp.a.C0115a) cVar).b(jVarA.a());
        this.f36656c = ((com.google.android.libraries.navigation.internal.tp.a.C0115a) this.f36655b).a();
    }

    @Override // com.google.android.libraries.navigation.internal.to.d
    public final void m(Float f7) {
        com.google.android.libraries.navigation.internal.ej.c cVar = this.f36655b;
        com.google.android.libraries.navigation.internal.ti.j jVarA = cVar.f23963c.a();
        jVarA.f36626b = f7;
        ((com.google.android.libraries.navigation.internal.tp.a.C0115a) cVar).b(jVarA.a());
        this.f36656c = ((com.google.android.libraries.navigation.internal.tp.a.C0115a) this.f36655b).a();
    }

    public final void n() {
        ar.k(this.f36657d);
        ar.l(this.f36663i, "receivedNavUiStateChangedEvent");
        if (q()) {
            this.f36669p.a((com.google.android.libraries.navigation.internal.tp.a) this.f36656c);
        }
        com.google.android.libraries.navigation.internal.ti.j jVarA = this.f36655b.f23963c.a();
        jVarA.f36628d = false;
        com.google.android.libraries.navigation.internal.ti.k kVarA = jVarA.a();
        r(kVarA);
        ((com.google.android.libraries.navigation.internal.tp.a.C0115a) this.f36655b).b(kVarA);
    }

    public final void o(Bundle bundle) {
        com.google.android.libraries.navigation.internal.tp.a.C0115a c0115a = (com.google.android.libraries.navigation.internal.tp.a.C0115a) this.f36655b;
        Serializable serializableA = null;
        c0115a.f36748i = null;
        c0115a.f36749j = false;
        c0115a.f36750k = null;
        c0115a.f36751l = true;
        c0115a.f36752m = null;
        c0115a.f36753n = false;
        c0115a.f36754o = null;
        c0115a.f36755p = null;
        c0115a.f36756q = 0;
        c0115a.f36757r = false;
        c0115a.f36758s = null;
        if (bundle == null) {
            return;
        }
        try {
            com.google.android.libraries.navigation.internal.ic.h hVar = this.f36668o;
            Serializable serializable = bundle.getSerializable("navigationUiState");
            if (serializable instanceof com.google.android.libraries.navigation.internal.ic.g) {
                com.google.android.libraries.navigation.internal.ic.g gVar = (com.google.android.libraries.navigation.internal.ic.g) serializable;
                com.google.android.libraries.navigation.internal.ic.v vVarA = gVar.f26159c;
                if (vVarA == null) {
                    vVarA = hVar.a(gVar.f26157a);
                    gVar.f26159c = vVarA;
                }
                serializableA = vVarA.a();
            }
            if (serializableA != null && !com.google.android.libraries.navigation.internal.tp.b.class.isInstance(serializableA)) {
                throw new IOException(new ClassCastException(String.valueOf(serializableA.getClass()) + " cannot be cast to " + com.google.android.libraries.navigation.internal.tp.b.class.toString()));
            }
            com.google.android.libraries.navigation.internal.tp.b bVar = (com.google.android.libraries.navigation.internal.tp.b) serializableA;
            if (bVar != null) {
                com.google.android.libraries.navigation.internal.ej.c cVar = this.f36655b;
                ((com.google.android.libraries.navigation.internal.tp.a.C0115a) cVar).f36755p = bVar;
                ((com.google.android.libraries.navigation.internal.tp.a.C0115a) cVar).f36751l = bVar.f36760b;
                ((com.google.android.libraries.navigation.internal.tp.a.C0115a) cVar).f23966f = bVar.f36767i;
                ((com.google.android.libraries.navigation.internal.tp.a.C0115a) cVar).f23967g = bVar.f36768j;
                ((com.google.android.libraries.navigation.internal.tp.a.C0115a) cVar).f36757r = bVar.f36770l;
                ((com.google.android.libraries.navigation.internal.tp.a.C0115a) cVar).f36758s = bVar.f36771m;
                com.google.android.libraries.navigation.internal.ti.j jVar = new com.google.android.libraries.navigation.internal.ti.j();
                jVar.f36625a = bVar.f36759a;
                jVar.f36626b = bVar.f36763e;
                jVar.f36627c = bVar.f36764f;
                jVar.f36628d = bVar.f36765g;
                jVar.f36629e = bVar.f36766h;
                ((com.google.android.libraries.navigation.internal.tp.a.C0115a) cVar).b(jVar.a());
            }
        } catch (IOException e7) {
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f36658m.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F((char) 1845)).p("Corrupt NAVIGATION_FRAGMENT_STATE_KEY data");
        }
    }

    public final void p() {
        com.google.android.libraries.navigation.internal.ti.j jVar = new com.google.android.libraries.navigation.internal.ti.j(this.f36655b.f23963c);
        jVar.f36625a = com.google.android.libraries.navigation.internal.ti.g.FOLLOWING;
        jVar.f36629e = null;
        com.google.android.libraries.navigation.internal.ti.k kVarA = jVar.a();
        r(kVarA);
        ((com.google.android.libraries.navigation.internal.tp.a.C0115a) this.f36655b).b(kVarA);
    }

    public final boolean q() {
        boolean zQ = false;
        if (!this.f36657d) {
            return false;
        }
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("NavigationUiStateTracker.dispatchStateChange");
        try {
            if (this.f36675v) {
                this.f36676w = true;
            } else {
                this.f36675v = true;
                com.google.android.libraries.navigation.internal.ej.e eVar = this.f36656c;
                com.google.android.libraries.navigation.internal.tp.a aVarA = ((com.google.android.libraries.navigation.internal.tp.a.C0115a) this.f36655b).a();
                this.f36656c = aVarA;
                this.f36669p.aE(aVarA, (com.google.android.libraries.navigation.internal.tp.a) eVar);
                this.f36675v = false;
                if (this.f36676w) {
                    this.f36676w = false;
                    zQ = q();
                } else {
                    zQ = true;
                }
            }
            if (dVarB != null) {
                Trace.endSection();
            }
            return zQ;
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

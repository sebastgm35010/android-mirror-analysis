package com.google.android.libraries.navigation.internal.sc;

import android.app.Application;
import android.content.Context;
import com.google.android.libraries.navigation.internal.aco.at;
import com.google.android.libraries.navigation.internal.aef.id;
import com.google.android.libraries.navigation.internal.aef.ij;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.bi;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class n implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long f35237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final long f35238b;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f35239n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f35240o = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.sc.n");
    private com.google.android.libraries.navigation.internal.gh.j B;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f35241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f35242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.jp.n f35243e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final an f35244f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.gs.b f35245g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.gs.b f35246h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.bl.j f35247i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ae f35248j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public y f35249k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public z f35250l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gc.d f35252p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.bl.o f35253q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.fb.b f35254r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final bl f35255s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Executor f35256t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kb.l f35257u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kb.l f35258v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.bl.m f35259w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.bl.j f35260x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f35261y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f35262z = true;
    private boolean A = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final bi f35251m = new bi(new Callable() { // from class: com.google.android.libraries.navigation.internal.sc.i
        @Override // java.util.concurrent.Callable
        public final Object call() throws y, z {
            n nVar = this.f35232a;
            y yVar = nVar.f35249k;
            if (yVar != null) {
                throw yVar;
            }
            z zVar = nVar.f35250l;
            if (zVar != null) {
                throw zVar;
            }
            ae aeVar = nVar.f35248j;
            Objects.requireNonNull(aeVar);
            return aeVar;
        }
    });
    private final AtomicBoolean C = new AtomicBoolean(false);
    private final com.google.android.libraries.navigation.internal.gs.e D = new k(this);
    private final com.google.android.libraries.navigation.internal.gs.e E = new l(this);

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f35237a = timeUnit.toMillis(2L);
        f35238b = timeUnit.toMillis(5L);
    }

    public n(Application application, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.gc.d dVar, com.google.android.libraries.navigation.internal.bl.o oVar, com.google.android.libraries.navigation.internal.fb.b bVar2, bl blVar, Executor executor, com.google.android.libraries.navigation.internal.jp.n nVar, com.google.android.libraries.navigation.internal.bl.m mVar, com.google.android.libraries.navigation.internal.kb.l lVar, com.google.android.libraries.navigation.internal.kb.l lVar2, an anVar) {
        this.f35241c = application;
        this.f35242d = bVar;
        this.f35252p = dVar;
        this.f35253q = oVar;
        this.f35254r = bVar2;
        this.f35255s = blVar;
        this.f35256t = executor;
        this.f35243e = nVar;
        this.f35259w = mVar;
        this.f35257u = lVar;
        this.f35258v = lVar2;
        this.f35244f = anVar;
    }

    public static void c(an anVar, ij ijVar) {
        if (anVar.g()) {
            ((com.google.android.libraries.navigation.internal.vl.a) anVar.c()).a();
        }
    }

    private final synchronized long h() {
        if (this.f35260x != null && this.B == null) {
            return Math.max(this.f35261y - this.f35242d.c(), 0L);
        }
        return 0L;
    }

    private final void i(id idVar, long j7) {
        o(d.a(this.f35241c, idVar, j7, false, this.D, this.f35259w));
        this.f35256t.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.sc.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f35228a.e(null, com.google.android.libraries.navigation.internal.gh.j.SINGLE_REQUEST_FATAL_ERROR);
            }
        });
    }

    private static void j(com.google.android.libraries.navigation.internal.kb.l lVar) {
        if (lVar != null) {
            lVar.a();
        }
    }

    private static void k(an anVar, id idVar) {
        if (anVar.g()) {
            ((com.google.android.libraries.navigation.internal.vl.a) anVar.c()).a();
        }
    }

    private final void l(ae aeVar, com.google.android.libraries.navigation.internal.gh.j jVar) {
        ar.q(this.f35260x);
        if (aeVar == null) {
            com.google.android.libraries.navigation.internal.bl.j jVar2 = this.f35260x;
            Context context = this.f35241c;
            Objects.requireNonNull(jVar);
            this.f35249k = new y(jVar2, context, jVar);
            this.f35251m.run();
        }
        if (f()) {
            if (aeVar != null) {
                b(aeVar);
            }
            com.google.android.libraries.navigation.internal.gs.b bVar = this.f35246h;
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    private static void m(com.google.android.libraries.navigation.internal.kb.l lVar) {
        if (lVar != null) {
            lVar.b();
        }
    }

    private final synchronized void n(com.google.android.libraries.navigation.internal.bl.j jVar, boolean z6) {
        try {
            this.f35247i = jVar;
            this.f35261y = this.f35242d.c() + (z6 ? f35238b : f35237a);
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized void o(com.google.android.libraries.navigation.internal.bl.j jVar) {
        this.f35260x = jVar;
    }

    @Override // com.google.android.libraries.navigation.internal.sc.e
    public final bh a() {
        if (this.C.compareAndSet(false, true)) {
            ax.m(this.f35251m, new m(this), com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
        }
        return this.f35251m;
    }

    public final void b(ae aeVar) {
        this.f35248j = aeVar;
        this.f35251m.run();
    }

    public final synchronized void d(final ae aeVar, final com.google.android.libraries.navigation.internal.gh.j jVar) {
        try {
            j(this.f35258v);
            if (this.f35262z) {
                if ((aeVar == null || aeVar.f35153a != at.SUCCESS) && this.f35260x != null) {
                    com.google.android.libraries.navigation.internal.gh.j jVar2 = this.B;
                    if (jVar2 != null) {
                        l(null, jVar2);
                    }
                } else {
                    this.f35255s.schedule(new Runnable() { // from class: com.google.android.libraries.navigation.internal.sc.h
                        @Override // java.lang.Runnable
                        public final void run() {
                            n nVar = this.f35229a;
                            com.google.android.libraries.navigation.internal.bl.j jVar3 = nVar.f35247i;
                            ar.q(jVar3);
                            if (nVar.f()) {
                                ae aeVar2 = aeVar;
                                if (aeVar2 == null) {
                                    com.google.android.libraries.navigation.internal.gh.j jVar4 = jVar;
                                    Context context = nVar.f35241c;
                                    Objects.requireNonNull(jVar4);
                                    nVar.f35249k = new y(jVar3, context, jVar4);
                                    nVar.f35251m.run();
                                }
                                if (aeVar2 != null) {
                                    nVar.b(aeVar2);
                                }
                                com.google.android.libraries.navigation.internal.gs.b bVar = nVar.f35245g;
                                if (bVar != null) {
                                    bVar.a();
                                }
                                com.google.android.libraries.navigation.internal.bs.ac acVar = aeVar2 == null ? null : aeVar2.f35155c;
                                if (acVar != null) {
                                    nVar.f35243e.e(new com.google.android.libraries.navigation.internal.ff.a(nVar.f35242d, ((com.google.android.libraries.navigation.internal.bl.b) jVar3).f20533a, acVar.f20879a));
                                }
                            }
                        }
                    }, h(), TimeUnit.MILLISECONDS);
                }
            }
            this.A = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void e(ae aeVar, com.google.android.libraries.navigation.internal.gh.j jVar) {
        if (aeVar != null) {
            try {
                j(this.f35257u);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (jVar == null || this.f35247i == null || this.A) {
            l(aeVar, jVar);
        } else {
            this.B = jVar;
        }
    }

    public final synchronized boolean f() {
        if (!this.f35262z) {
            return false;
        }
        this.f35262z = false;
        return true;
    }

    public final void g(id idVar, boolean z6, boolean z7, boolean z8) {
        long epochMilli = this.f35242d.g().toEpochMilli();
        if (!com.google.android.libraries.navigation.internal.bl.m.b(idVar)) {
            i(idVar, epochMilli);
            return;
        }
        boolean zD = this.f35252p.d();
        if (zD) {
            com.google.android.libraries.navigation.internal.bl.j jVarA = d.a(this.f35241c, idVar, epochMilli, z6, this.D, this.f35259w);
            o(jVarA);
            m(this.f35257u);
            k(this.f35244f, ((com.google.android.libraries.navigation.internal.bl.b) jVarA).f20533a);
            this.f35245g = this.f35253q.a(jVarA);
        }
        if (z7) {
            com.google.android.libraries.navigation.internal.bl.j jVarA2 = d.a(this.f35241c, idVar, epochMilli, z6, this.E, this.f35259w);
            n(jVarA2, z8);
            m(this.f35258v);
            com.google.android.libraries.navigation.internal.bl.b bVar = (com.google.android.libraries.navigation.internal.bl.b) jVarA2;
            k(this.f35244f, bVar.f20533a);
            this.f35246h = this.f35254r.a(bVar.f20533a, bVar.f20534b, bVar.f20535c, this.f35255s);
        }
        if (zD || z7) {
            return;
        }
        this.f35250l = new z(com.google.android.libraries.navigation.internal.gh.j.SINGLE_REQUEST_FATAL_ERROR);
        this.f35251m.run();
        i(idVar, epochMilli);
    }
}

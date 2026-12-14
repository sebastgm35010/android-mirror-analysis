package com.google.android.libraries.navigation.internal.dy;

import android.content.res.Resources;
import com.google.android.libraries.navigation.internal.aef.bs;
import com.google.android.libraries.navigation.internal.aef.di;
import com.google.android.libraries.navigation.internal.aef.dj;
import com.google.android.libraries.navigation.internal.aef.mf;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class m {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f23374w = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.dy.m");
    private final com.google.android.libraries.navigation.internal.gc.e A;
    private final com.google.android.libraries.navigation.internal.hi.d B;
    private final com.google.android.libraries.navigation.internal.bb.a C;
    private final com.google.android.libraries.navigation.internal.mb.b D;
    private final com.google.android.libraries.navigation.internal.dd.a E;
    private com.google.android.libraries.navigation.internal.ea.l F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bs f23375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f23376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f23377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final an f23378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f23379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f23380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.no.i f23381g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Resources f23382h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.ea.z f23383i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.ea.ab f23384j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    volatile com.google.android.libraries.navigation.internal.ea.ad f23385k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile com.google.android.libraries.navigation.internal.ea.i f23386l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    boolean f23388n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f23389o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f23390p;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.abd.m f23397x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.abd.i f23398y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.p003if.h f23399z;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile com.google.android.libraries.navigation.internal.ec.c f23387m = com.google.android.libraries.navigation.internal.ec.c.NONE;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f23391q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f23392r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile String f23393s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile boolean f23394t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f23395u = false;
    private int G = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.ba.c f23396v = com.google.android.libraries.navigation.internal.ba.c.f20448a;

    public m(bs bsVar, com.google.android.libraries.navigation.internal.abd.m mVar, com.google.android.libraries.navigation.internal.abd.i iVar, com.google.android.libraries.navigation.internal.p003if.h hVar, com.google.android.libraries.navigation.internal.p003if.h hVar2, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.gc.e eVar2, com.google.android.libraries.navigation.internal.hi.d dVar, an anVar, com.google.android.libraries.navigation.internal.bb.a aVar, Executor executor, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.aei.a aVar2, com.google.android.libraries.navigation.internal.dd.a aVar3) {
        this.f23375a = bsVar;
        this.f23397x = mVar;
        this.f23398y = iVar;
        this.f23376b = ((mf) hVar.b()).J;
        this.f23377c = eVar;
        this.A = eVar2;
        this.B = dVar;
        this.f23378d = anVar;
        this.C = aVar;
        this.f23379e = executor;
        this.D = bVar;
        this.f23380f = aVar2;
        this.E = aVar3;
        this.f23399z = hVar2;
    }

    public final com.google.android.libraries.navigation.internal.ea.p a() {
        com.google.android.libraries.navigation.internal.ea.p pVar;
        if (this.f23388n) {
            pVar = this.f23376b ? com.google.android.libraries.navigation.internal.ea.p.f23577d : com.google.android.libraries.navigation.internal.ea.p.f23576c;
        } else {
            pVar = this.f23376b ? com.google.android.libraries.navigation.internal.ea.p.f23575b : com.google.android.libraries.navigation.internal.ea.p.f23574a;
        }
        if (!this.f23381g.f29384u.i()) {
            return pVar;
        }
        com.google.android.libraries.navigation.internal.ea.p pVar2 = new com.google.android.libraries.navigation.internal.ea.p(pVar);
        pVar2.f23582i = com.google.android.libraries.navigation.internal.f.c.f24229e;
        return pVar2;
    }

    final com.google.android.libraries.navigation.internal.ea.ad b() {
        if (this.f23383i == null) {
            this.f23383i = new com.google.android.libraries.navigation.internal.ea.z(this.f23382h, this.f23381g.b().a(), this.f23399z);
        }
        com.google.android.libraries.navigation.internal.ea.o oVar = new com.google.android.libraries.navigation.internal.ea.o(a(), this.f23383i);
        if (this.f23387m == com.google.android.libraries.navigation.internal.ec.c.NAVIGATION_CUSTOM_3D_CHEVRON && !this.f23394t) {
            com.google.android.libraries.navigation.internal.hi.d dVar = this.B;
            com.google.android.libraries.navigation.internal.hi.u uVar = com.google.android.libraries.navigation.internal.hi.y.bQ;
            if (dVar.v(uVar)) {
                com.google.android.libraries.navigation.internal.hi.d dVar2 = this.B;
                com.google.android.libraries.navigation.internal.hi.r rVar = com.google.android.libraries.navigation.internal.hi.y.bP;
                if (dVar2.v(rVar)) {
                    int iA = this.B.a(rVar, 0);
                    this.B.i(uVar, "");
                    dj djVar = this.C.f20449a.b().f25036a.aA;
                    if (djVar == null) {
                        djVar = dj.f16659a;
                    }
                    Iterator it = djVar.f16661b.iterator();
                    while (it.hasNext() && ((di) it.next()).f16656b != iA) {
                    }
                    com.google.android.libraries.navigation.internal.ba.a aVar = (com.google.android.libraries.navigation.internal.ba.a) this.f23378d.f();
                    if (aVar != null) {
                        this.f23381g.b().S().p();
                        com.google.android.libraries.navigation.internal.xw.c.c(aVar.a().f42311a, new l(), this.f23379e);
                    }
                }
            }
        }
        return new com.google.android.libraries.navigation.internal.ea.ad(this.f23382h, oVar, this.f23390p, this.f23393s, this.f23391q, this.f23387m == com.google.android.libraries.navigation.internal.ec.c.NAVIGATION_CUSTOM_3D_CHEVRON ? this.f23396v : com.google.android.libraries.navigation.internal.ba.c.f20448a, this.f23381g.f29381r, this.f23377c, this.f23397x, this.f23379e);
    }

    public final void c(int i7) {
        com.google.android.libraries.navigation.internal.ea.ab abVar = this.f23384j;
        if (abVar != null) {
            abVar.f23482b.f23539c.f23536d = i7;
        }
        this.G = i7;
    }

    final boolean d(com.google.android.libraries.navigation.internal.ec.b bVar) {
        com.google.android.libraries.navigation.internal.ea.ab abVar = this.f23384j;
        if (abVar == null) {
            if (this.f23383i == null) {
                this.f23383i = new com.google.android.libraries.navigation.internal.ea.z(this.f23382h, this.f23381g.b().a(), this.f23399z);
            }
            if (this.F == null) {
                this.F = new com.google.android.libraries.navigation.internal.ea.l(this.f23383i);
            }
            bs bsVar = this.f23375a;
            com.google.android.libraries.navigation.internal.no.i iVar = this.f23381g;
            this.f23384j = new com.google.android.libraries.navigation.internal.ea.ab(bsVar, iVar.f29381r, this.f23377c, this.f23382h, this.F, iVar.B(com.google.android.libraries.navigation.internal.np.h.f29432d), this.G, this.A, this.B, bVar, this.f23376b, this.f23379e);
        } else if (bVar.f23653t != abVar.d()) {
            com.google.android.libraries.navigation.internal.ea.ab abVar2 = this.f23384j;
            abVar2.f23481a.f23561a.d(abVar2.f23485e, bVar.f23654u);
            abVar2.f23481a.f23561a.d(abVar2.f23487g, bVar.f23656w);
            abVar2.f23481a.f23561a.d(abVar2.f23486f, bVar.f23659z);
            abVar2.f23485e.f23558e = bVar.f23655v;
            abVar2.f23487g.f23558e = bVar.f23657x;
            abVar2.f23482b.f23539c.f23534b = bVar.f23658y;
            abVar2.f23488h = com.google.android.libraries.navigation.internal.ea.ab.e(bVar.f23653t);
            synchronized (abVar2) {
                abVar2.f23484d = bVar;
            }
        }
        this.f23384j.b(true);
        if (this.f23386l == this.f23384j) {
            return false;
        }
        if (this.f23386l != null) {
            this.f23386l.b(false);
        }
        this.f23386l = this.f23384j;
        return true;
    }

    public final boolean e() {
        boolean z6;
        boolean z7;
        com.google.android.libraries.navigation.internal.ec.c cVar = this.f23387m;
        com.google.android.libraries.navigation.internal.ec.c cVar2 = com.google.android.libraries.navigation.internal.ec.c.NAVIGATION_CUSTOM_3D_CHEVRON;
        boolean z8 = cVar == cVar2;
        if (this.f23388n != this.f23381g.C()) {
            this.f23388n = this.f23381g.C();
            z6 = true;
        } else {
            z6 = false;
        }
        boolean z9 = this.f23389o;
        if (z9 == z8 && z9 == this.f23394t) {
            z7 = false;
        } else {
            if (this.f23394t && cVar == cVar2) {
                this.f23389o = true;
            } else if (cVar != cVar2) {
                this.f23389o = false;
            }
            z7 = true;
        }
        if (this.f23385k == null) {
            this.f23385k = b();
        } else if (z7) {
            this.f23385k.d();
            this.f23385k = b();
            if (this.f23395u && this.f23389o) {
                com.google.android.libraries.navigation.internal.ea.ad adVar = this.f23385k;
                ar.q(adVar);
                adVar.e();
                this.f23395u = false;
            }
        } else if (z6) {
            this.f23385k.f(a());
        }
        boolean z10 = this.f23386l != this.f23385k;
        com.google.android.libraries.navigation.internal.ea.ad adVar2 = this.f23385k;
        ar.q(adVar2);
        this.f23386l = adVar2;
        this.f23386l.b(true);
        return z10;
    }
}

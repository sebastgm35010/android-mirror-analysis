package com.google.android.libraries.navigation.internal.pl;

import android.util.Log;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.acg.an;
import com.google.android.libraries.navigation.internal.aeg.da;
import com.google.android.libraries.navigation.internal.kd.ad;
import com.google.android.libraries.navigation.internal.kd.al;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.ez;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements com.google.android.libraries.navigation.internal.ov.k {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ke.a f31996o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kc.b f31997p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kd.ac f31998q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kd.ac f31999r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kd.ac f32000s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kf.a f32001t;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.vg.e f32005x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f31982a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f31983b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f31984c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f31985d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f31986e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f31987f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f31988g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f31989h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f31990i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f31991j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f31992k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f31993l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f31994m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f31995n = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f32002u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f32003v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f32004w = false;

    public k(com.google.android.libraries.navigation.internal.kc.b bVar, com.google.android.libraries.navigation.internal.ke.a aVar, com.google.android.libraries.navigation.internal.kf.a aVar2, com.google.android.libraries.navigation.internal.vg.e eVar) {
        this.f31997p = bVar;
        this.f32001t = aVar2;
        this.f31996o = aVar;
        ad adVar = (ad) com.google.android.libraries.navigation.internal.kd.r.f27581h.get(aVar);
        ar.q(adVar);
        this.f31998q = (com.google.android.libraries.navigation.internal.kd.ac) bVar.a(adVar);
        ad adVar2 = (ad) com.google.android.libraries.navigation.internal.kd.r.f27582i.get(aVar);
        ar.q(adVar2);
        this.f31999r = (com.google.android.libraries.navigation.internal.kd.ac) bVar.a(adVar2);
        this.f32000s = (com.google.android.libraries.navigation.internal.kd.ac) bVar.a(al.f27380a);
        this.f32005x = eVar;
    }

    private final void r(ez ezVar) {
        ar.q((com.google.android.libraries.navigation.internal.kd.z) ezVar.get(this.f31996o));
        com.google.android.libraries.navigation.internal.hn.a.f26018a.a();
    }

    private final void s(ez ezVar) {
        ar.q((com.google.android.libraries.navigation.internal.kd.z) ezVar.get(this.f31996o));
        com.google.android.libraries.navigation.internal.hn.a.f26018a.b();
    }

    private final void t(ez ezVar) {
        if (this.f32001t == null) {
            return;
        }
        com.google.android.libraries.navigation.internal.wo.b bVar = (com.google.android.libraries.navigation.internal.wo.b) ezVar.get(this.f31996o);
        ar.q(bVar);
        this.f32001t.c();
        com.google.android.libraries.navigation.internal.nk.e.e(bVar, 1);
    }

    private final void u() {
        com.google.android.libraries.navigation.internal.kd.w wVar = com.google.android.libraries.navigation.internal.kd.w.f27592a;
        this.f31997p.l();
        this.f31997p.l();
    }

    private final long v(int i7) {
        int i8 = da.f17987j;
        int i9 = i8 - 1;
        if (i8 == 0) {
            throw null;
        }
        int i10 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        if (i10 == 0) {
            return ((com.google.android.libraries.navigation.internal.kb.j) this.f31997p.a(com.google.android.libraries.navigation.internal.kd.q.ak)).a(i9);
        }
        if (i10 == 1) {
            return ((com.google.android.libraries.navigation.internal.kb.j) this.f31997p.a(com.google.android.libraries.navigation.internal.kd.q.aj)).a(i9);
        }
        if (i10 == 2) {
            return ((com.google.android.libraries.navigation.internal.kb.j) this.f31997p.a(com.google.android.libraries.navigation.internal.kd.q.al)).a(i9);
        }
        if (i10 == 3) {
            return ((com.google.android.libraries.navigation.internal.kb.j) this.f31997p.a(com.google.android.libraries.navigation.internal.kd.q.ai)).a(i9);
        }
        if (i10 == 4) {
            return ((com.google.android.libraries.navigation.internal.kb.j) this.f31997p.a(com.google.android.libraries.navigation.internal.kd.q.ah)).a(i9);
        }
        if (i10 != 5) {
            return 0L;
        }
        return ((com.google.android.libraries.navigation.internal.kb.j) this.f31997p.a(com.google.android.libraries.navigation.internal.kd.k.f27498c)).a(i9);
    }

    @Override // com.google.android.libraries.navigation.internal.ov.k
    public final synchronized void a() {
        this.f31989h = true;
    }

    public final synchronized void b() {
        try {
            if (this.f31993l) {
                return;
            }
            if (this.f31986e) {
                com.google.android.libraries.navigation.internal.nk.e.h("LastLabelTile");
                s(com.google.android.libraries.navigation.internal.kd.r.f27578e);
                int i7 = com.google.android.libraries.navigation.internal.ys.p.f40852b;
                com.google.android.libraries.navigation.internal.hn.a.a();
                ar.q((String) com.google.android.libraries.navigation.internal.hn.b.f26022d.get(this.f31996o));
                r(com.google.android.libraries.navigation.internal.kd.r.f27584k);
                for (int i8 : com.google.android.libraries.navigation.internal.kd.o.values$ar$edu$ddf4444b_0()) {
                    long jV = v(i8);
                    com.google.android.libraries.navigation.internal.kb.k kVar = (com.google.android.libraries.navigation.internal.kb.k) this.f31997p.a(com.google.android.libraries.navigation.internal.kd.q.ap);
                    int i9 = i8 - 1;
                    if (i8 == 0) {
                        throw null;
                    }
                    kVar.b(i9, jV);
                }
                t(com.google.android.libraries.navigation.internal.kg.a.f27651d);
                t(com.google.android.libraries.navigation.internal.kg.a.f27656i);
                com.google.android.libraries.navigation.internal.kf.a aVar = this.f32001t;
                if (aVar != null) {
                    ar.q((com.google.android.libraries.navigation.internal.wo.b) com.google.android.libraries.navigation.internal.kg.a.f27658k.get(this.f31996o));
                    aVar.b();
                    com.google.android.libraries.navigation.internal.kf.a aVar2 = this.f32001t;
                    ar.q((com.google.android.libraries.navigation.internal.wo.b) com.google.android.libraries.navigation.internal.kg.a.f27652e.get(this.f31996o));
                    aVar2.a();
                }
            }
            s(com.google.android.libraries.navigation.internal.kd.r.f27583j);
            this.f31993l = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c() {
        try {
            if (this.f31995n) {
                return;
            }
            if (this.f31986e) {
                s(com.google.android.libraries.navigation.internal.kd.r.f27577d);
                if (this.f32001t != null) {
                    t(com.google.android.libraries.navigation.internal.kg.a.f27649b);
                    t(com.google.android.libraries.navigation.internal.kg.a.f27648a);
                }
            }
            com.google.android.libraries.navigation.internal.nk.e.h("BasemapLabelLoad");
            this.f31995n = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void d() {
        try {
            if (this.f31994m) {
                return;
            }
            if (this.f31986e) {
                s(com.google.android.libraries.navigation.internal.kd.r.f27576c);
            }
            com.google.android.libraries.navigation.internal.nk.e.h("BasemapTilesLoad");
            this.f31994m = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void e() {
        try {
            if (this.f31991j) {
                return;
            }
            if (com.google.android.libraries.navigation.internal.nk.e.b("FirstMapTileRendered") != null) {
                Trace.endSection();
            }
            ar.q((String) com.google.android.libraries.navigation.internal.hn.b.f26019a.get(this.f31996o));
            if (this.f31986e) {
                u();
                s(com.google.android.libraries.navigation.internal.kd.r.f27574a);
                ((com.google.android.libraries.navigation.internal.kd.ac) this.f31997p.a(com.google.android.libraries.navigation.internal.kd.d.f27486a)).c();
                com.google.android.libraries.navigation.internal.nk.e.h("CarActivityCreationToFirstMapTileTime");
            }
            this.f31991j = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void f() {
        try {
            if (this.f31992k) {
                return;
            }
            if (this.f31986e) {
                u();
                s(com.google.android.libraries.navigation.internal.kd.r.f27575b);
                int i7 = com.google.android.libraries.navigation.internal.ys.p.f40852b;
                com.google.android.libraries.navigation.internal.hn.a.a();
            }
            com.google.android.libraries.navigation.internal.nk.e.h("LastMapTile");
            if (com.google.android.libraries.navigation.internal.nk.e.b("LastMapTileRendered") != null) {
                Trace.endSection();
            }
            ar.q((String) com.google.android.libraries.navigation.internal.hn.b.f26020b.get(this.f31996o));
            t(com.google.android.libraries.navigation.internal.kg.a.f27650c);
            t(com.google.android.libraries.navigation.internal.kg.a.f27655h);
            com.google.android.libraries.navigation.internal.kf.a aVar = this.f32001t;
            if (aVar != null) {
                ar.q((com.google.android.libraries.navigation.internal.wo.b) com.google.android.libraries.navigation.internal.kg.a.f27653f.get(this.f31996o));
                aVar.a();
            }
            this.f31992k = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void g() {
        try {
            if (!this.f32004w && !this.f31993l) {
                if (com.google.android.libraries.navigation.internal.nk.e.b("ViewportInterrupted") != null) {
                    Trace.endSection();
                }
                int i7 = com.google.android.libraries.navigation.internal.ys.p.f40852b;
                com.google.android.libraries.navigation.internal.hn.a.a();
                com.google.android.libraries.navigation.internal.kc.b bVar = this.f31997p;
                com.google.android.libraries.navigation.internal.kd.t tVar = (com.google.android.libraries.navigation.internal.kd.t) com.google.android.libraries.navigation.internal.kd.r.f27579f.get(this.f31996o);
                ar.q(tVar);
                ((com.google.android.libraries.navigation.internal.kb.i) bVar.a(tVar)).a();
                r(com.google.android.libraries.navigation.internal.kd.r.f27575b);
                r(com.google.android.libraries.navigation.internal.kd.r.f27578e);
                r(com.google.android.libraries.navigation.internal.kd.r.f27576c);
                s(com.google.android.libraries.navigation.internal.kd.r.f27584k);
                com.google.android.libraries.navigation.internal.kf.a aVar = this.f32001t;
                if (aVar != null) {
                    ar.q((com.google.android.libraries.navigation.internal.wo.b) com.google.android.libraries.navigation.internal.kg.a.f27648a.get(this.f31996o));
                    aVar.a();
                    com.google.android.libraries.navigation.internal.kf.a aVar2 = this.f32001t;
                    ar.q((com.google.android.libraries.navigation.internal.wo.b) com.google.android.libraries.navigation.internal.kg.a.f27649b.get(this.f31996o));
                    aVar2.a();
                    com.google.android.libraries.navigation.internal.kf.a aVar3 = this.f32001t;
                    ar.q((com.google.android.libraries.navigation.internal.wo.b) com.google.android.libraries.navigation.internal.kg.a.f27650c.get(this.f31996o));
                    aVar3.a();
                    com.google.android.libraries.navigation.internal.kf.a aVar4 = this.f32001t;
                    ar.q((com.google.android.libraries.navigation.internal.wo.b) com.google.android.libraries.navigation.internal.kg.a.f27651d.get(this.f31996o));
                    aVar4.a();
                    com.google.android.libraries.navigation.internal.kf.a aVar5 = this.f32001t;
                    ar.q((com.google.android.libraries.navigation.internal.wo.b) com.google.android.libraries.navigation.internal.kg.a.f27655h.get(this.f31996o));
                    aVar5.a();
                    com.google.android.libraries.navigation.internal.kf.a aVar6 = this.f32001t;
                    ar.q((com.google.android.libraries.navigation.internal.wo.b) com.google.android.libraries.navigation.internal.kg.a.f27656i.get(this.f31996o));
                    aVar6.a();
                    if (!this.f31992k) {
                        t(com.google.android.libraries.navigation.internal.kg.a.f27653f);
                    }
                    if (!this.f31993l) {
                        t(com.google.android.libraries.navigation.internal.kg.a.f27652e);
                    }
                }
                com.google.android.libraries.navigation.internal.vg.e eVar = this.f32005x;
                if (eVar != null) {
                    eVar.e(com.google.android.libraries.navigation.internal.aav.b.MAP_READY);
                }
            }
            this.f32004w = true;
            this.f31986e = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void h() {
        try {
            if (this.f31990i) {
                return;
            }
            if (this.f31986e) {
                s(com.google.android.libraries.navigation.internal.kd.r.f27580g);
                int i7 = com.google.android.libraries.navigation.internal.ys.p.f40852b;
                com.google.android.libraries.navigation.internal.hn.a.a();
                ar.q((String) com.google.android.libraries.navigation.internal.hn.b.f26021c.get(this.f31996o));
                for (int i8 : com.google.android.libraries.navigation.internal.kd.o.values$ar$edu$ddf4444b_0()) {
                    long jV = v(i8);
                    com.google.android.libraries.navigation.internal.kb.k kVar = (com.google.android.libraries.navigation.internal.kb.k) this.f31997p.a(com.google.android.libraries.navigation.internal.kd.q.an);
                    int i9 = i8 - 1;
                    if (i8 == 0) {
                        throw null;
                    }
                    kVar.b(i9, jV);
                }
                t(com.google.android.libraries.navigation.internal.kg.a.f27654g);
                t(com.google.android.libraries.navigation.internal.kg.a.f27657j);
                r(com.google.android.libraries.navigation.internal.kd.r.f27584k);
            } else {
                r(com.google.android.libraries.navigation.internal.kd.r.f27580g);
            }
            this.f31990i = true;
            Log.isLoggable("WaitForStableMap", 2);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void i() {
        this.f32003v = true;
        this.f32000s.c();
    }

    public final synchronized void j() {
        this.f32002u = true;
        this.f31998q.c();
        this.f31999r.c();
    }

    public final synchronized void k() {
        this.f31986e = false;
        com.google.android.libraries.navigation.internal.vg.e eVar = this.f32005x;
        if (eVar != null) {
            eVar.e(com.google.android.libraries.navigation.internal.aav.b.MAP_READY);
        }
    }

    public final synchronized void l() {
        if (this.f32002u) {
            this.f31998q.a();
        } else {
            this.f31998q.b();
        }
    }

    public final synchronized void m() {
        if (this.f32003v) {
            this.f32000s.a();
        } else {
            this.f32000s.b();
        }
    }

    public final synchronized void n() {
        try {
            if (com.google.android.libraries.navigation.internal.nk.e.b("onStartEarlyTileFetching") != null) {
                Trace.endSection();
            }
            if (this.f32002u) {
                this.f31999r.a();
            } else {
                this.f31999r.b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void o(an anVar) {
        try {
            if (anVar == an.GMM_VECTOR_BASE) {
                this.f31985d = true;
            }
            this.f31983b = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void p(an anVar) {
        try {
            if (anVar == an.GMM_VECTOR_BASE) {
                this.f31984c = true;
            }
            this.f31982a = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void q(long j7) {
        if (!this.f31990i && !this.f31987f) {
            long j8 = this.f31988g;
            if (j8 == 0) {
                this.f31988g = j7;
                return;
            }
            if (j8 != j7) {
                if (this.f31989h) {
                    com.google.android.libraries.navigation.internal.kc.b bVar = this.f31997p;
                    com.google.android.libraries.navigation.internal.kd.w wVar = com.google.android.libraries.navigation.internal.kd.w.f27592a;
                    bVar.l();
                } else {
                    com.google.android.libraries.navigation.internal.kc.b bVar2 = this.f31997p;
                    com.google.android.libraries.navigation.internal.kd.w wVar2 = com.google.android.libraries.navigation.internal.kd.w.f27592a;
                    bVar2.l();
                }
                this.f31988g = j7;
                this.f31987f = true;
            }
        }
    }
}

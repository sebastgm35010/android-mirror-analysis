package com.google.android.libraries.navigation.internal.pm;

import android.animation.TimeInterpolator;
import android.content.Context;
import com.google.android.libraries.navigation.internal.nh.p;
import com.google.android.libraries.navigation.internal.oj.m;
import com.google.android.libraries.navigation.internal.oj.q;
import com.google.android.libraries.navigation.internal.oj.t;
import com.google.android.libraries.navigation.internal.oj.y;
import com.google.android.libraries.navigation.internal.oq.ad;
import com.google.android.libraries.navigation.internal.oq.s;
import com.google.android.libraries.navigation.internal.ow.en;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.nj;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements com.google.android.libraries.navigation.internal.oj.a, com.google.android.libraries.navigation.internal.ok.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f32138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ol.d f32139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ol.a f32140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ol.a f32142e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f32143f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f32144g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ok.e f32145h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.my.a f32146i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final d f32147j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final q f32148k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final y f32149l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final c f32150m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.oj.i f32151n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f32152o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final s f32153p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p f32154q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private en f32155r;

    public e(Context context, t tVar, com.google.android.libraries.navigation.internal.oj.i iVar, com.google.android.libraries.navigation.internal.my.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, s sVar) {
        com.google.android.libraries.navigation.internal.ol.a aVar3 = new com.google.android.libraries.navigation.internal.ol.a();
        this.f32142e = aVar3;
        this.f32140c = new com.google.android.libraries.navigation.internal.ol.a();
        this.f32145h = null;
        this.f32155r = null;
        this.f32154q = new p(Boolean.FALSE);
        this.f32138a = tVar;
        this.f32146i = aVar;
        this.f32152o = aVar2;
        this.f32153p = sVar;
        com.google.android.libraries.navigation.internal.ol.d dVarU = tVar.u();
        this.f32139b = dVarU;
        aVar3.b(dVarU);
        this.f32147j = new d(context, tVar, aVar);
        this.f32148k = new q(aVar, tVar);
        this.f32149l = new y(aVar);
        this.f32150m = new c(aVar, tVar);
        this.f32151n = iVar;
    }

    @Override // com.google.android.libraries.navigation.internal.oj.a
    public final com.google.android.libraries.navigation.internal.ol.j a() {
        if (this.f32141d) {
            return new com.google.android.libraries.navigation.internal.ol.j(this.f32140c.a(), this.f32143f);
        }
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.oj.a
    public final synchronized int b() {
        fu fuVarN;
        this.f32151n.e();
        com.google.android.libraries.navigation.internal.my.a aVar = this.f32146i;
        int i7 = this.f32144g;
        int iA = this.f32151n.a(aVar.a(), this.f32142e);
        this.f32144g = iA;
        this.f32154q.c(Boolean.valueOf(iA != 0));
        com.google.android.libraries.navigation.internal.ol.d dVarA = this.f32142e.a();
        this.f32139b = dVarA;
        this.f32138a.z(dVarA);
        if (i7 != 0 && this.f32144g == 0) {
            en enVar = this.f32155r;
            if (enVar != null) {
                synchronized (enVar.f30703a) {
                    Set set = enVar.f30703a;
                    ar.q(set);
                    fuVarN = fu.n(set);
                }
                nj njVarListIterator = fuVarN.listIterator();
                while (njVarListIterator.hasNext()) {
                    ((com.google.android.libraries.navigation.internal.ok.c) njVarListIterator.next()).a();
                }
            }
            com.google.android.libraries.navigation.internal.ok.e eVar = this.f32145h;
            if (eVar != null) {
                eVar.b(this.f32139b);
            }
        }
        notifyAll();
        return this.f32144g;
    }

    @Override // com.google.android.libraries.navigation.internal.ok.f
    public final synchronized void c(com.google.android.libraries.navigation.internal.ol.d dVar, int i7, TimeInterpolator timeInterpolator) {
        try {
            com.google.android.libraries.navigation.internal.ol.d dVarE = this.f32138a.f30016c.e(dVar);
            this.f32144g = 6;
            this.f32154q.c(Boolean.TRUE);
            if (((com.google.android.libraries.navigation.internal.nv.j) this.f32152o.a()).b() && i7 != 0 && !this.f32139b.equals(dVarE)) {
                com.google.android.libraries.navigation.internal.ol.d dVar2 = this.f32139b;
                this.f32148k.m(dVar2, dVarE);
                if (i7 != -1) {
                    this.f32148k.p(i7);
                }
                if (timeInterpolator != null) {
                    this.f32148k.f(timeInterpolator);
                }
                e(this.f32148k);
                this.f32149l.m(dVar2, dVarE);
                if (i7 != -1) {
                    this.f32149l.p(i7);
                }
                if (timeInterpolator != null) {
                    this.f32149l.f(timeInterpolator);
                }
                e(this.f32149l);
                return;
            }
            p(dVarE);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ok.a
    public final synchronized boolean d() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.ok.f
    public final synchronized void e(com.google.android.libraries.navigation.internal.ok.b bVar) {
        com.google.android.libraries.navigation.internal.ok.e eVar;
        if (!(this.f32138a.f30017d instanceof e)) {
            this.f32144g = 0;
            this.f32154q.c(Boolean.FALSE);
            return;
        }
        if (this.f32151n.b(bVar) != 0) {
            this.f32138a.e();
            this.f32140c.b(this.f32139b);
            this.f32141d = this.f32151n.f(this.f32140c);
            this.f32143f = this.f32146i.a() + this.f32151n.c();
            notifyAll();
            q qVar = this.f32148k;
            if (bVar != qVar && !qVar.n() && (eVar = this.f32145h) != null) {
                eVar.a();
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ok.f
    public final synchronized void f(com.google.android.libraries.navigation.internal.ok.e eVar) {
        this.f32145h = eVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ok.f
    public final synchronized boolean g() {
        return this.f32144g != 0;
    }

    @Override // com.google.android.libraries.navigation.internal.ok.f
    public final synchronized boolean h(com.google.android.libraries.navigation.internal.ol.a aVar) {
        return this.f32151n.f(aVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ok.f
    public final synchronized void i(en enVar) {
        this.f32155r = enVar;
    }

    final synchronized float j(float f7) {
        float fW;
        this.f32147j.m(this.f32139b, null);
        d dVar = this.f32147j;
        fW = dVar.w(f7);
        e(dVar);
        return fW;
    }

    final synchronized float k() {
        d dVar = this.f32147j;
        if (!dVar.D()) {
            return 0.0f;
        }
        float fT = dVar.t();
        if (Float.isNaN(fT)) {
            return 0.0f;
        }
        return fT;
    }

    final synchronized float l(float f7, float f8, float f9) {
        float fX;
        this.f32147j.m(this.f32139b, null);
        d dVar = this.f32147j;
        fX = dVar.x(f7, f8, f9);
        e(dVar);
        return fX;
    }

    public final synchronized float m(float f7, int i7) {
        return n(this.f32139b.f30062k + f7, 330);
    }

    public final synchronized float n(float f7, int i7) {
        this.f32150m.m(this.f32139b, null);
        c cVar = this.f32150m;
        cVar.f32115a = false;
        cVar.f32116m = f7;
        cVar.f32119p = null;
        cVar.f32120q = 330L;
        e(cVar);
        return m.c(f7);
    }

    final synchronized void o() {
    }

    public final synchronized void p(com.google.android.libraries.navigation.internal.ol.d dVar) {
        com.google.android.libraries.navigation.internal.ol.d dVar2 = this.f32139b;
        this.f32142e.b(dVar);
        this.f32138a.f30016c.f(this.f32142e);
        com.google.android.libraries.navigation.internal.ol.d dVarA = this.f32142e.a();
        this.f32139b = dVarA;
        this.f32148k.m(dVar2, dVarA);
        this.f32148k.p(0L);
        e(this.f32148k);
        this.f32149l.m(dVar2, this.f32139b);
        this.f32149l.p(0L);
        e(this.f32149l);
    }

    public final synchronized void q(float f7, float f8) {
        this.f32147j.m(this.f32139b, null);
        this.f32147j.B(f7, f8);
        e(this.f32147j);
    }

    final synchronized void r(float[] fArr) {
        try {
            this.f32147j.m(this.f32139b, null);
            this.f32147j.z(fArr);
            float fT = this.f32147j.t();
            if (Float.isNaN(fT)) {
                this.f32153p.i(new ad(this.f32147j.n()));
            } else if (fT != 0.0f) {
                this.f32153p.i(new ad(this.f32147j.n() + fT));
            }
            e(this.f32147j);
        } catch (Throwable th) {
            throw th;
        }
    }

    final synchronized void s() {
        this.f32147j.y();
    }

    public final synchronized void t(float f7) {
        this.f32147j.m(this.f32139b, null);
        this.f32147j.C(f7);
        e(this.f32147j);
    }

    final synchronized void u(float f7) {
        this.f32147j.m(this.f32139b, null);
        d dVar = this.f32147j;
        dVar.u(f7);
        e(dVar);
    }

    final synchronized void v(float f7, float f8, float f9) {
        this.f32147j.m(this.f32139b, null);
        d dVar = this.f32147j;
        dVar.v(f9, f7, f8);
        e(dVar);
    }

    public final synchronized float w(float f7, float f8) {
        this.f32150m.m(this.f32139b, null);
        float f9 = this.f32139b.f30062k + 1.0f;
        c cVar = this.f32150m;
        cVar.f32115a = true;
        cVar.f32116m = f9;
        cVar.f32117n = f7;
        cVar.f32118o = f8;
        cVar.f32119p = null;
        cVar.f32120q = 330L;
        e(cVar);
        return m.c(this.f32139b.f30062k + 1.0f);
    }
}

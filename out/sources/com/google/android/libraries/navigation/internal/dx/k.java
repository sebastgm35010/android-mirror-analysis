package com.google.android.libraries.navigation.internal.dx;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.tracing.Trace;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.aef.bo;
import com.google.android.libraries.navigation.internal.ea.ae;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bw;
import com.google.android.libraries.navigation.internal.yc.ht;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long f23247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final long f23248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final long f23249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final TimeInterpolator f23250d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f23251h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final TimeInterpolator f23252i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final TypeEvaluator f23253j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final TimeInterpolator f23254k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final TimeInterpolator f23255l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final TimeInterpolator f23256m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final TimeInterpolator f23257n;
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private boolean E;
    private float F;
    private float G;
    private final ValueAnimator H;
    private final ValueAnimator I;
    private final ValueAnimator J;
    private final ValueAnimator K;
    private final List L;
    private int M;
    private int N;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final ValueAnimator f23258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final ValueAnimator f23259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ec.e f23260g;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f23261o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f23262p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ec.e f23263q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ec.e f23264r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final q f23265s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final br f23266t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f23267u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private double f23268v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f23269w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f23270x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f23271y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f23272z;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        long millis = timeUnit.toMillis(1L);
        f23247a = millis;
        f23248b = millis;
        f23249c = TimeUnit.MINUTES.toMillis(1L);
        f23251h = timeUnit.toMillis(3L);
        f23252i = PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f);
        f23253j = new c();
        f23254k = new LinearInterpolator();
        f23250d = new AccelerateDecelerateInterpolator();
        f23255l = new d();
        f23256m = new e();
        f23257n = new f();
    }

    public k(bo boVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f23258e = valueAnimator;
        ValueAnimator valueAnimator2 = new ValueAnimator();
        this.f23259f = valueAnimator2;
        this.f23261o = 0L;
        this.f23262p = 500L;
        this.f23263q = new com.google.android.libraries.navigation.internal.ec.e();
        this.f23264r = new com.google.android.libraries.navigation.internal.ec.e();
        this.f23260g = new com.google.android.libraries.navigation.internal.ec.e();
        this.f23265s = new q();
        this.f23267u = 1.0f;
        this.f23268v = 1.0d;
        this.f23269w = 1.0f;
        this.f23270x = 0.0f;
        this.f23271y = 0.0f;
        this.f23272z = 0.0f;
        this.A = false;
        this.B = false;
        this.C = true;
        this.D = false;
        this.E = false;
        this.F = -1.0f;
        this.G = -1.0f;
        this.M = 1;
        this.N = 1;
        ValueAnimator valueAnimator3 = new ValueAnimator();
        this.H = valueAnimator3;
        ValueAnimator valueAnimator4 = new ValueAnimator();
        this.I = valueAnimator4;
        ValueAnimator valueAnimator5 = new ValueAnimator();
        this.J = valueAnimator5;
        ValueAnimator valueAnimator6 = new ValueAnimator();
        this.K = valueAnimator6;
        this.L = ht.d(valueAnimator4, valueAnimator3, valueAnimator5, valueAnimator6);
        valueAnimator4.addUpdateListener(new g(this));
        valueAnimator5.addUpdateListener(new h(this));
        valueAnimator3.addUpdateListener(new i(this));
        valueAnimator6.addUpdateListener(new j(this));
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.setDuration(f23247a);
        valueAnimator.setInterpolator(f23254k);
        valueAnimator.setRepeatCount(5);
        valueAnimator.setRepeatMode(2);
        boolean z6 = boVar.f16492b;
        this.D = z6;
        if (z6) {
            valueAnimator2.setFloatValues(0.82f, 0.62f, 0.72f, 0.82f);
            valueAnimator2.setDuration(f23251h);
            valueAnimator2.setInterpolator(f23252i);
            valueAnimator2.setRepeatCount(boVar.f16493c);
            valueAnimator2.setRepeatMode(1);
        }
        this.f23266t = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.dx.b
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                TimeInterpolator timeInterpolator = k.f23250d;
                return new a();
            }
        });
    }

    private final float p(float f7) {
        return q((float) (((double) f7) * this.f23268v));
    }

    private final float q(float f7) {
        return (f7 / this.f23267u) / this.f23269w;
    }

    private final void r(com.google.android.libraries.navigation.internal.ec.e eVar) {
        if (p(eVar.f23683f) >= 17.0f || this.f23272z >= 12.0f) {
            return;
        }
        eVar.f23683f = 0;
    }

    private final void s(long j7) {
        int size = this.L.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((ValueAnimator) ((Animator) this.L.get(i7))).setDuration(j7);
        }
        this.f23262p = j7;
    }

    private final boolean t(long j7) {
        long j8 = this.f23261o;
        return j7 >= j8 && j7 <= this.f23262p + j8;
    }

    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final void a(boolean z6) {
        if (this.E == z6) {
            return;
        }
        this.E = z6;
        if (z6) {
        } else {
            ((a) this.f23266t.a()).b();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final void b(com.google.android.libraries.navigation.internal.ec.e eVar) {
        com.google.android.libraries.navigation.internal.ec.e eVar2 = this.f23260g;
        eVar.f23678a = eVar2.f23678a;
        eVar.f23684g = eVar2.a();
        eVar.f23683f = eVar2.f23683f;
        eVar.f23679b = this.f23265s.f23288a;
        eVar.f23680c = this.F != -1.0f;
        float f7 = this.G;
        eVar.f23685h = f7;
        eVar.f23686i = f7 != -1.0f;
        if (this.f23258e.isRunning()) {
            eVar.f23691n = ((Float) this.f23258e.getAnimatedValue()).floatValue();
        } else {
            eVar.f23691n = 1.0f;
        }
        eVar.f23690m = this.f23260g.f23690m * ae.a(this.f23272z);
        if (this.f23259f.isRunning()) {
            eVar.f23692o = ((Float) this.f23259f.getAnimatedValue()).floatValue();
        } else {
            eVar.f23692o = 0.82f;
        }
        r(eVar);
        if (this.E) {
            ((a) this.f23266t.a()).a(eVar, this.f23272z);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final void c() {
        this.A = false;
        this.B = false;
        e();
        if (this.E) {
        }
    }

    @Override // com.google.android.libraries.navigation.internal.dx.l, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        h();
        g();
        ((a) this.f23266t.a()).b();
    }

    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final void d(boolean z6) {
    }

    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final void e() {
        if (this.D) {
            ValueAnimator valueAnimator = this.f23259f;
            com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("MyLocationMapMarkerAnimation.startPulsatingImpl");
            try {
                if (!valueAnimator.isRunning()) {
                    valueAnimator.start();
                }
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
    }

    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final void f() {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("MyLocationMapMarkerAnimation.startThrobbing");
        try {
            if (this.C && !this.f23258e.isRunning()) {
                this.f23258e.start();
            }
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

    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final void g() {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("MyLocationMapMarkerAnimation.stopPulsating");
        try {
            if (this.f23259f.isRunning()) {
                this.f23259f.end();
            }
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

    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final void h() {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("MyLocationMapMarkerAnimation.stopThrobbing");
        try {
            this.f23258e.end();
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

    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final void i(com.google.android.libraries.navigation.internal.oj.t tVar) {
        this.f23267u = com.google.android.libraries.navigation.internal.oj.j.c(tVar);
        this.f23269w = tVar.l();
        this.f23270x = tVar.q() / this.f23269w;
        this.f23271y = tVar.p() / this.f23269w;
        this.f23268v = tVar.r().e();
        this.f23272z = tVar.u().f30062k;
    }

    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final void j(float f7) {
        this.G = f7;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d1  */
    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final boolean k(long j7) {
        boolean z6;
        if (this.B) {
            com.google.android.libraries.navigation.internal.ec.e eVar = this.f23264r;
            if (eVar.f()) {
                this.B = false;
                if (this.A) {
                    this.N = 1;
                    long j8 = j7 - this.f23261o;
                    if (j8 >= 250) {
                        com.google.android.libraries.navigation.internal.ec.e eVar2 = this.f23263q;
                        if (eVar2.f() && this.f23264r.f()) {
                            z zVar = eVar2.f23678a;
                            ar.q(zVar);
                            z zVar2 = this.f23264r.f23678a;
                            ar.q(zVar2);
                            float fQ = !zVar2.equals(zVar) ? q(zVar.h(zVar2)) : 0.0f;
                            float fP = p(Math.min(this.f23264r.f23683f, this.f23263q.f23683f));
                            long j9 = f23249c;
                            if (j8 > j9 || (fQ > 0.0f && fQ > fP * 0.0f)) {
                                zVar.U(zVar2);
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            r(this.f23264r);
                            com.google.android.libraries.navigation.internal.ec.e eVar3 = this.f23263q;
                            com.google.android.libraries.navigation.internal.ec.e eVar4 = this.f23264r;
                            int i7 = eVar3.f23683f;
                            int i8 = eVar4.f23683f;
                            if (i7 != i8) {
                                float fAbs = Math.abs(p(i8 - i7));
                                if (j8 > j9 || fAbs > 50.0f || (i7 != 0 && i8 == 0)) {
                                    eVar3.f23683f = i8;
                                } else if (z6) {
                                }
                                if (fQ < 100.0f) {
                                    this.N = 2;
                                } else if (fQ < Math.min(this.f23270x, this.f23271y)) {
                                    this.N = 3;
                                } else {
                                    this.N = 4;
                                }
                            } else if (z6) {
                                if (fQ < 100.0f) {
                                    this.N = 2;
                                } else if (fQ < Math.min(this.f23270x, this.f23271y)) {
                                    this.N = 3;
                                } else {
                                    this.N = 4;
                                }
                            }
                        }
                    }
                } else {
                    this.f23260g.c(eVar);
                    this.f23263q.c(this.f23264r);
                    this.A = true;
                }
            }
        }
        this.f23265s.b(j7);
        if (!t(j7)) {
            int i9 = this.N;
            this.M = i9;
            this.N = 1;
            if (i9 != 1) {
                z zVar3 = this.f23260g.f23678a;
                ar.q(zVar3);
                z zVar4 = this.f23263q.f23678a;
                ar.q(zVar4);
                this.I.setObjectValues(zVar3, zVar4);
                ValueAnimator valueAnimator = this.I;
                TypeEvaluator typeEvaluator = f23253j;
                valueAnimator.setEvaluator(typeEvaluator);
                this.J.setObjectValues(zVar3, zVar4);
                this.J.setEvaluator(typeEvaluator);
                this.H.setIntValues(this.f23260g.f23683f, this.f23263q.f23683f);
                this.K.setFloatValues(1.0f);
                int i10 = this.M;
                int i11 = i10 - 1;
                if (i10 == 0) {
                    throw null;
                }
                if (i11 == 1) {
                    ValueAnimator valueAnimator2 = this.I;
                    TimeInterpolator timeInterpolator = f23254k;
                    valueAnimator2.setInterpolator(timeInterpolator);
                    this.J.setInterpolator(timeInterpolator);
                    this.H.setInterpolator(timeInterpolator);
                    this.K.setInterpolator(f23255l);
                    s(500L);
                } else if (i11 == 2) {
                    ValueAnimator valueAnimator3 = this.I;
                    TimeInterpolator timeInterpolator2 = f23250d;
                    valueAnimator3.setInterpolator(timeInterpolator2);
                    this.J.setInterpolator(timeInterpolator2);
                    this.H.setInterpolator(timeInterpolator2);
                    this.K.setInterpolator(f23255l);
                    s(f23247a);
                } else if (i11 == 3) {
                    ValueAnimator valueAnimator4 = this.I;
                    TimeInterpolator timeInterpolator3 = f23256m;
                    valueAnimator4.setInterpolator(timeInterpolator3);
                    this.J.setInterpolator(timeInterpolator3);
                    this.H.setInterpolator(f23254k);
                    this.K.setFloatValues(0.5f, 1.0f);
                    this.K.setInterpolator(f23257n);
                    s(f23248b);
                }
                this.f23261o = j7;
            }
        }
        if (this.M != 1) {
            long j10 = this.f23261o;
            if (j7 >= j10) {
                long jMax = Math.max(0L, Math.min(j7 - j10, this.f23262p));
                int size = this.L.size();
                for (int i12 = 0; i12 < size; i12++) {
                    ((ValueAnimator) this.L.get(i12)).setCurrentPlayTime(jMax);
                }
            }
        }
        return t(j7) || this.f23258e.isRunning();
    }

    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final boolean l(float f7) {
        this.f23265s.a(f7);
        this.F = f7;
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final boolean m(com.google.android.libraries.navigation.internal.di.o oVar) {
        this.B = true;
        this.f23264r.d(oVar.q(), com.google.android.libraries.navigation.internal.di.o.j(oVar), oVar.s() ? (int) oVar.f22706d : 1, oVar.u());
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final void n(com.google.android.libraries.navigation.internal.qo.a aVar) {
        com.google.android.libraries.navigation.internal.qo.c cVarB = aVar.b();
        this.f23267u = com.google.android.libraries.navigation.internal.oj.j.d(((com.google.android.libraries.navigation.internal.nz.b) cVarB.g()).f29705e, cVarB.c(), cVarB.b(), com.google.android.libraries.navigation.internal.oj.j.b(cVarB.a()), cVarB.a());
        this.f23269w = cVarB.b();
        this.f23270x = cVarB.d() / this.f23269w;
        this.f23271y = cVarB.c() / this.f23269w;
        this.f23268v = new com.google.android.libraries.geo.mapcore.api.model.q(cVarB.f33801a.r()).a().e();
        this.f23272z = ((com.google.android.libraries.navigation.internal.nz.b) aVar.a()).f29705e;
    }

    @Override // com.google.android.libraries.navigation.internal.dx.l
    public final void o() {
        this.C = false;
    }
}

package com.google.android.libraries.navigation.internal.of;

import android.view.Choreographer;
import androidx.tracing.Trace;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.geo.mapcore.renderer.bg;
import com.google.android.libraries.navigation.internal.kb.k;
import com.google.android.libraries.navigation.internal.kd.q;
import com.google.android.libraries.navigation.internal.nk.e;
import com.google.android.libraries.navigation.internal.oj.t;
import com.google.android.libraries.navigation.internal.oq.aa;
import com.google.android.libraries.navigation.internal.pz.ai;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements Choreographer.FrameCallback, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile long f29871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile long f29872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile long f29873c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f29875e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f29877g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final k f29878h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile long f29880j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Choreographer f29882l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final t f29883m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private volatile t f29884n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ok.a f29885o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f29887q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f29888r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.my.a f29890t;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final ai f29896z;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f29874d = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f29876f = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f29879i = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f29881k = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final float[] f29886p = new float[8];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile boolean f29889s = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f29895y = 1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f29891u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f29892v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f29893w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final z f29894x = new z();

    public a(com.google.android.libraries.navigation.internal.my.a aVar, ai aiVar, t tVar, com.google.android.libraries.navigation.internal.ok.a aVar2, int i7, int i8, com.google.android.libraries.navigation.internal.kc.b bVar, Choreographer choreographer) {
        this.f29896z = aiVar;
        this.f29882l = choreographer;
        this.f29883m = tVar;
        this.f29885o = aVar2;
        this.f29884n = new t(tVar);
        this.f29890t = aVar;
        g(30L);
        this.f29877g = i8 == 0 ? 16 : 1000 / i8;
        this.f29878h = (k) bVar.a(q.f27550c);
        this.f29873c = TimeUnit.SECONDS.toMillis(1L) / ((long) i7);
    }

    private final long j() {
        long j7 = this.f29875e;
        m();
        return (j7 + this.f29872b) - 3;
    }

    private final synchronized void k(boolean z6) {
        ai aiVar = this.f29896z;
        aiVar.f33030a.f33043j.c(z6);
        aiVar.f33030a.f33041h.a(new aa(z6));
        if (this.f29881k != z6) {
            if (!z6) {
                this.f29881k = false;
                this.f29876f = 0L;
                f();
            } else {
                this.f29881k = true;
                if (!this.f29888r) {
                    this.f29882l.removeFrameCallback(this);
                    this.f29887q = false;
                }
            }
        }
    }

    private final void l() {
        if (this.f29887q) {
            return;
        }
        this.f29887q = true;
        this.f29882l.postFrameCallback(this);
        this.f29880j = this.f29890t.a();
    }

    private final boolean m() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.of.c
    public final synchronized void a() {
        this.f29888r = true;
        l();
    }

    @Override // com.google.android.libraries.navigation.internal.of.c
    public final synchronized void b() {
        this.f29895y = 1;
    }

    @Override // com.google.android.libraries.navigation.internal.of.c
    public final synchronized void c() {
        this.f29895y = 3;
    }

    @Override // com.google.android.libraries.navigation.internal.of.c
    public final void d() {
        k(false);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j7) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = e.b("ActiveFrameRateRegulator.doFrame()");
        try {
            long millis = TimeUnit.NANOSECONDS.toMillis(j7);
            boolean z6 = j() - millis > 0;
            long j8 = this.f29876f;
            if (j8 != 0 && this.f29879i) {
                this.f29878h.a(Math.max(0, ((int) (millis - j8)) - this.f29877g));
            }
            this.f29876f = millis;
            this.f29879i = this.f29885o.d();
            m();
            if (!z6) {
                bg bgVar = this.f29896z.f33030a.f33038e;
                ar.q(bgVar);
                z6 = !bgVar.h();
            }
            if (this.f29889s && z6) {
                this.f29893w++;
                this.f29882l.postFrameCallback(this);
            } else {
                this.f29892v++;
                synchronized (this) {
                    try {
                        this.f29887q = false;
                        this.f29888r = false;
                        int i7 = this.f29895y;
                        if (i7 == 3 || (i7 == 1 && this.f29880j < j())) {
                            this.f29891u = true;
                        } else if (this.f29895y == 1) {
                            this.f29891u = false;
                        }
                        this.f29895y = 2;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.f29875e = millis;
                this.f29884n = new t(this.f29883m);
                bg bgVar2 = this.f29896z.f33030a.f33038e;
                ar.q(bgVar2);
                bgVar2.f();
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

    @Override // com.google.android.libraries.navigation.internal.of.c
    public final void e() {
        k(true);
    }

    @Override // com.google.android.libraries.navigation.internal.of.c
    public final synchronized void f() {
        if (this.f29881k) {
            return;
        }
        l();
    }

    @Override // com.google.android.libraries.navigation.internal.of.c
    public final void g(long j7) {
        this.f29871a = j7;
        this.f29872b = TimeUnit.SECONDS.toMillis(1L) / j7;
    }

    @Override // com.google.android.libraries.navigation.internal.of.c
    public final synchronized boolean h() {
        return this.f29891u;
    }

    @Override // com.google.android.libraries.navigation.internal.of.c
    public final void i() {
    }
}

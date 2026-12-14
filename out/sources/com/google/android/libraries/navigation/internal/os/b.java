package com.google.android.libraries.navigation.internal.os;

import android.util.Log;
import com.google.android.libraries.navigation.internal.kd.q;
import com.google.android.libraries.navigation.internal.of.c;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements com.google.android.libraries.navigation.internal.jx.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f30174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f30175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f30176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f30177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kc.b f30178e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f30179f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f30181h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile boolean f30182i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f30183j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f30184k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f30185l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f30186m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f30187n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f30188o;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f30191r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f30192s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final er f30194u;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f30180g = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f30189p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f30190q = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f30193t = Long.MAX_VALUE;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f30174a = timeUnit.toNanos(1L);
        f30175b = TimeUnit.MILLISECONDS.toNanos(200L);
        f30176c = timeUnit.toNanos(10L);
        timeUnit.toNanos(1L);
    }

    public b(c cVar, com.google.android.libraries.navigation.internal.kc.b bVar, com.google.android.libraries.navigation.internal.mb.b bVar2) {
        int i7 = er.f39868d;
        this.f30194u = lr.f40142a;
        this.f30177d = cVar;
        this.f30178e = bVar;
        this.f30179f = bVar2;
    }

    private final void c() {
        this.f30189p = 0L;
        this.f30190q = 0L;
        this.f30180g = -1L;
        this.f30185l = 0;
        this.f30193t = Long.MAX_VALUE;
    }

    private final void d() {
        long j7 = this.f30189p;
        if (j7 > 0) {
            double d7 = this.f30190q;
            double dMin = Math.min(j7 / d7, 1.0d);
            this.f30183j = (int) (this.f30181h * dMin);
            this.f30184k = (int) Math.ceil((1.0d - dMin) * 100.0d);
            this.f30186m = (int) Math.ceil((((double) this.f30185l) / d7) * 100.0d);
            this.f30178e.e(q.at, this.f30183j);
            this.f30178e.e(q.au, this.f30184k);
            this.f30178e.e(q.av, this.f30186m);
            Log.isLoggable("FrameStats", 2);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.jx.a
    public final void a() {
    }

    @Override // com.google.android.libraries.navigation.internal.jx.a
    public final void b() {
        er erVar;
        boolean zH = this.f30177d.h();
        this.f30187n = zH;
        if (!zH) {
            d();
            c();
            this.f30188o = true;
            return;
        }
        long jD = this.f30179f.d();
        if (this.f30180g < 0) {
            this.f30180g = jD;
        }
        long j7 = jD - this.f30180g;
        long j8 = jD - this.f30191r;
        this.f30177d.i();
        if (((com.google.android.libraries.navigation.internal.of.a) this.f30177d).f29871a != this.f30181h) {
            if (j7 >= f30175b) {
                d();
            }
            c();
            this.f30177d.i();
            long j9 = ((com.google.android.libraries.navigation.internal.of.a) this.f30177d).f29871a;
            this.f30181h = j9;
            this.f30192s = f30174a / j9;
            this.f30191r = jD;
            this.f30188o = false;
            return;
        }
        long jRound = Math.round(j8 / this.f30192s);
        if (!this.f30188o) {
            this.f30178e.f(q.aw, jRound);
            if (jRound > 1) {
                synchronized (this) {
                    erVar = this.f30194u;
                }
                int i7 = ((lr) erVar).f40144c;
                for (int i8 = 0; i8 < i7; i8++) {
                    ((a) erVar.get(i8)).a();
                }
            }
        }
        if (j7 > 0 && j7 < f30176c) {
            this.f30189p++;
            this.f30190q += jRound;
            if (jRound > this.f30193t) {
                this.f30185l++;
            }
            this.f30193t = jRound;
        } else if (j7 >= f30176c) {
            d();
            c();
        }
        this.f30191r = jD;
        this.f30188o = false;
    }
}

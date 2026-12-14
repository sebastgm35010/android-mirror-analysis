package com.google.android.libraries.navigation.internal.aeu;

import io.grpc.internal.GrpcUtil;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class co extends com.google.android.libraries.navigation.internal.aer.bd implements com.google.android.libraries.navigation.internal.aer.ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Logger f18656a = Logger.getLogger(co.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final com.google.android.libraries.navigation.internal.aer.cl f18657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final com.google.android.libraries.navigation.internal.aer.cl f18658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final cz f18659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.aer.ah f18660e;
    public final cj A;
    public cz B;
    public final cz C;
    public boolean D;
    public final boolean E;
    final ax F;
    public final by G;
    public int H;
    public final ak I;
    private final String J;
    private final URI K;
    private final com.google.android.libraries.navigation.internal.aer.bz L;
    private final com.google.android.libraries.navigation.internal.aer.br M;
    private final h N;
    private final Executor O;
    private final ca P;
    private final ca Q;
    private final long R;
    private final com.google.android.libraries.navigation.internal.aer.e S;
    private volatile com.google.android.libraries.navigation.internal.aer.ax T;
    private final Set U;
    private volatile boolean V;
    private final CountDownLatch W;
    private final boolean X;
    private final da Y;
    private final dx Z;
    private final ep aa;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aer.aj f18661f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s f18662g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ck f18663h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final er f18664i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.aer.cp f18665j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.br f18666k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final v f18667l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List f18668m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aer.by f18669n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f18670o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public cf f18671p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f18672q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Set f18673r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Object f18674s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final aa f18675t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final AtomicBoolean f18676u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f18677v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final m f18678w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final p f18679x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aer.g f18680y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aer.ag f18681z;

    static {
        com.google.android.libraries.navigation.internal.aer.cl clVar = com.google.android.libraries.navigation.internal.aer.cl.f18433f;
        clVar.b("Channel shutdownNow invoked");
        f18657b = clVar.b("Channel shutdown invoked");
        f18658c = clVar.b("Subchannel shutdown invoked");
        f18659d = new cz(null, new HashMap(), new HashMap(), null, null, null);
        f18660e = new bu();
    }

    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object, java.util.concurrent.Executor] */
    public co(cu cuVar, s sVar, URI uri, com.google.android.libraries.navigation.internal.aer.bz bzVar, ak akVar, ep epVar, com.google.android.libraries.navigation.internal.ya.br brVar, List list, er erVar) {
        com.google.android.libraries.navigation.internal.aer.cp cpVar = new com.google.android.libraries.navigation.internal.aer.cp(new bx(this));
        this.f18665j = cpVar;
        this.f18667l = new v();
        this.f18673r = new HashSet(16, 0.75f);
        this.f18674s = new Object();
        this.U = new HashSet(1, 0.75f);
        new HashSet();
        this.f18676u = new AtomicBoolean(false);
        this.W = new CountDownLatch(1);
        this.H = 1;
        this.B = f18659d;
        this.D = false;
        new AtomicLong();
        int i7 = com.google.android.libraries.navigation.internal.aer.v.f18463a;
        bz bzVar2 = new bz(this);
        this.Y = bzVar2;
        this.F = new cb(this);
        this.G = new by();
        String str = cuVar.f18697i;
        com.google.android.libraries.navigation.internal.ya.ar.r(str, "target");
        this.J = str;
        com.google.android.libraries.navigation.internal.aer.aj ajVarB = com.google.android.libraries.navigation.internal.aer.aj.b("Channel", str);
        this.f18661f = ajVarB;
        this.f18664i = erVar;
        ep epVar2 = cuVar.C;
        com.google.android.libraries.navigation.internal.ya.ar.r(epVar2, "executorPool");
        this.aa = epVar2;
        ?? A = epVar2.a();
        com.google.android.libraries.navigation.internal.ya.ar.r(A, "executor");
        this.O = A;
        ep epVar3 = cuVar.D;
        com.google.android.libraries.navigation.internal.ya.ar.r(epVar3, "offloadExecutorPool");
        ca caVar = new ca(epVar3);
        this.Q = caVar;
        l lVar = new l(sVar, caVar);
        this.f18662g = lVar;
        new l(sVar, caVar);
        ck ckVar = new ck(lVar.c());
        this.f18663h = ckVar;
        p pVar = new p(ajVarB, erVar.a(), "Channel for '" + str + "'");
        this.f18679x = pVar;
        o oVar = new o(pVar, erVar);
        this.f18680y = oVar;
        com.google.android.libraries.navigation.internal.aer.cd cdVar = av.f18550a;
        boolean z6 = cuVar.f18708t;
        this.X = z6;
        h hVar = new h(com.google.android.libraries.navigation.internal.aer.bc.b(), cuVar.f18700l);
        this.N = hVar;
        com.google.android.libraries.navigation.internal.ya.ar.r(uri, "targetUri");
        this.K = uri;
        com.google.android.libraries.navigation.internal.ya.ar.r(bzVar, "nameResolverProvider");
        this.L = bzVar;
        eg egVar = new eg(z6, cuVar.f18704p, cuVar.f18705q, hVar);
        com.google.android.libraries.navigation.internal.aer.bq bqVar = new com.google.android.libraries.navigation.internal.aer.bq();
        bqVar.f18374a = Integer.valueOf(GrpcUtil.DEFAULT_PORT_SSL);
        com.google.android.libraries.navigation.internal.ya.ar.q(cdVar);
        bqVar.f18375b = cdVar;
        com.google.android.libraries.navigation.internal.ya.ar.q(cpVar);
        bqVar.f18376c = cpVar;
        com.google.android.libraries.navigation.internal.ya.ar.q(ckVar);
        bqVar.f18378e = ckVar;
        bqVar.f18377d = egVar;
        com.google.android.libraries.navigation.internal.ya.ar.q(oVar);
        bqVar.f18379f = oVar;
        bqVar.f18380g = caVar;
        com.google.android.libraries.navigation.internal.aer.br brVar2 = new com.google.android.libraries.navigation.internal.aer.br(bqVar.f18374a, bqVar.f18375b, bqVar.f18376c, bqVar.f18377d, bqVar.f18378e, oVar, caVar);
        this.M = brVar2;
        this.f18669n = i(uri, bzVar, brVar2);
        this.P = new ca(epVar);
        aa aaVar = new aa(A, cpVar);
        this.f18675t = aaVar;
        aaVar.f18495a = new w(bzVar2);
        aaVar.f18496b = new x(bzVar2);
        this.I = akVar;
        this.C = null;
        this.E = cuVar.f18710v;
        cj cjVar = new cj(this, this.f18669n.a());
        this.A = cjVar;
        com.google.android.libraries.navigation.internal.ya.ar.r(cjVar, "channel");
        Iterator it = list.iterator();
        com.google.android.libraries.navigation.internal.aer.e hVar2 = cjVar;
        while (it.hasNext()) {
            hVar2 = new com.google.android.libraries.navigation.internal.aer.h(hVar2, (cr) it.next());
        }
        this.S = hVar2;
        this.f18668m = new ArrayList(cuVar.f18696h);
        com.google.android.libraries.navigation.internal.ya.ar.r(brVar, "stopwatchSupplier");
        this.f18666k = brVar;
        long j7 = cuVar.f18703o;
        if (j7 == -1) {
            this.R = -1L;
        } else {
            com.google.android.libraries.navigation.internal.ya.ar.e(j7 >= cu.f18691c, "invalid idleTimeoutMillis %s", j7);
            this.R = cuVar.f18703o;
        }
        this.Z = new dx(new cc(this), this.f18665j, this.f18662g.c(), new com.google.android.libraries.navigation.internal.ya.bm());
        com.google.android.libraries.navigation.internal.ya.ar.r(cuVar.f18701m, "decompressorRegistry");
        com.google.android.libraries.navigation.internal.ya.ar.r(cuVar.f18702n, "compressorRegistry");
        bv bvVar = new bv(erVar);
        this.f18678w = bvVar;
        bvVar.a();
        com.google.android.libraries.navigation.internal.aer.ag agVar = cuVar.f18709u;
        com.google.android.libraries.navigation.internal.ya.ar.q(agVar);
        this.f18681z = agVar;
        com.google.android.libraries.navigation.internal.aer.ag.a(agVar.f18328b, this);
        if (!this.E) {
            this.D = true;
        }
        com.google.android.libraries.navigation.internal.aer.bp.a();
    }

    static com.google.android.libraries.navigation.internal.aer.by i(URI uri, com.google.android.libraries.navigation.internal.aer.bz bzVar, com.google.android.libraries.navigation.internal.aer.br brVar) {
        com.google.android.libraries.navigation.internal.aer.by byVarA = bzVar.a(uri, brVar);
        if (byVarA == null) {
            throw new IllegalArgumentException("cannot create a NameResolver for ".concat(String.valueOf(uri)));
        }
        ak akVar = new ak();
        ScheduledExecutorService scheduledExecutorService = brVar.f18385e;
        if (scheduledExecutorService != null) {
            return new ef(byVarA, new j(akVar, scheduledExecutorService, brVar.f18383c), brVar.f18383c);
        }
        throw new IllegalStateException("ScheduledExecutorService not set in Builder");
    }

    @Override // com.google.android.libraries.navigation.internal.aer.e
    public final String a() {
        return this.S.a();
    }

    @Override // com.google.android.libraries.navigation.internal.aer.al
    public final com.google.android.libraries.navigation.internal.aer.aj b() {
        return this.f18661f;
    }

    public final void c(boolean z6) {
        ScheduledFuture scheduledFuture;
        dx dxVar = this.Z;
        dxVar.f18794e = false;
        if (!z6 || (scheduledFuture = dxVar.f18795f) == null) {
            return;
        }
        scheduledFuture.cancel(false);
        dxVar.f18795f = null;
    }

    final void d() {
        this.f18665j.d();
        if (this.f18676u.get() || this.f18672q) {
            return;
        }
        if (this.F.f18558a.isEmpty()) {
            f();
        } else {
            c(false);
        }
        if (this.f18671p == null) {
            this.f18680y.a(2, "Exiting idle mode");
            cf cfVar = new cf(this);
            cfVar.f18630a = new c(this.N, cfVar);
            this.f18671p = cfVar;
            this.f18667l.a(com.google.android.libraries.navigation.internal.aer.r.CONNECTING);
            this.f18669n.d(new ci(this, cfVar, this.f18669n));
            this.f18670o = true;
        }
    }

    public final void e() {
        if (!this.V && this.f18676u.get() && this.f18673r.isEmpty() && this.U.isEmpty()) {
            this.f18680y.a(2, "Terminated");
            com.google.android.libraries.navigation.internal.aer.ag.b(this.f18681z.f18328b, this);
            this.aa.b(this.O);
            this.P.b();
            this.Q.b();
            this.f18662g.close();
            this.V = true;
            this.W.countDown();
        }
    }

    public final void f() {
        long j7 = this.R;
        if (j7 == -1) {
            return;
        }
        dx dxVar = this.Z;
        long nanos = TimeUnit.MILLISECONDS.toNanos(j7);
        long jA = dxVar.a() + nanos;
        dxVar.f18794e = true;
        if (jA - dxVar.f18793d < 0 || dxVar.f18795f == null) {
            ScheduledFuture scheduledFuture = dxVar.f18795f;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            dxVar.f18795f = dxVar.f18790a.schedule(new dw(dxVar), nanos, TimeUnit.NANOSECONDS);
        }
        dxVar.f18793d = jA;
    }

    public final void g(boolean z6) {
        this.f18665j.d();
        if (z6) {
            com.google.android.libraries.navigation.internal.ya.ar.l(this.f18670o, "nameResolver is not started");
            com.google.android.libraries.navigation.internal.ya.ar.l(this.f18671p != null, "lbHelper is null");
        }
        com.google.android.libraries.navigation.internal.aer.by byVar = this.f18669n;
        if (byVar != null) {
            byVar.c();
            this.f18670o = false;
            if (z6) {
                this.f18669n = i(this.K, this.L, this.M);
            } else {
                this.f18669n = null;
            }
        }
        cf cfVar = this.f18671p;
        if (cfVar != null) {
            c cVar = cfVar.f18630a;
            cVar.f18619b.e();
            cVar.f18619b = null;
            this.f18671p = null;
        }
        this.T = null;
    }

    public final void h(com.google.android.libraries.navigation.internal.aer.ax axVar) {
        this.T = axVar;
        this.f18675t.d(axVar);
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarD = com.google.android.libraries.navigation.internal.ya.al.b(this).d("logId", this.f18661f.f18333a);
        akVarD.g("target", this.J);
        return akVarD.toString();
    }
}

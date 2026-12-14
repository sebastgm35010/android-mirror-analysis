package com.google.android.libraries.navigation.internal.de;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.Intent;
import android.hardware.SensorManager;
import android.location.Location;
import android.os.Handler;
import android.os.Looper;
import androidx.tracing.Trace;
import com.google.android.apps.gmm.jni.util.NativeHelper;
import com.google.android.apps.gmm.location.navigation.ai;
import com.google.android.apps.gmm.location.navigation.aj;
import com.google.android.apps.gmm.location.navigation.ak;
import com.google.android.apps.gmm.location.navigation.ao;
import com.google.android.apps.gmm.location.navigation.ca;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.libraries.navigation.environment.cp;
import com.google.android.libraries.navigation.environment.cz;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.aef.bk;
import com.google.android.libraries.navigation.internal.aef.bs;
import com.google.android.libraries.navigation.internal.hi.y;
import com.google.android.libraries.navigation.internal.hl.u;
import com.google.android.libraries.navigation.internal.hl.v;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.nh.t;
import com.google.android.libraries.navigation.internal.p002do.ab;
import com.google.android.libraries.navigation.internal.p002do.ac;
import com.google.android.libraries.navigation.internal.p002do.af;
import com.google.android.libraries.navigation.internal.p002do.am;
import com.google.android.libraries.navigation.internal.p002do.aq;
import com.google.android.libraries.navigation.internal.p002do.r;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.yc.fv;
import com.google.android.libraries.navigation.internal.ze.bl;
import com.google.maps.android.BuildConfig;
import com.umeng.analytics.pro.bc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements com.google.android.libraries.navigation.internal.dd.a, ai, aj {
    public boolean B;
    public final com.google.android.libraries.navigation.internal.fl.a D;
    public final com.google.android.libraries.navigation.internal.ie.i E;
    private final com.google.android.libraries.navigation.internal.rc.f F;
    private final com.google.android.libraries.navigation.internal.ir.b G;
    private final com.google.android.libraries.navigation.internal.aei.a H;
    private final com.google.android.libraries.navigation.internal.aei.a I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22471a;
    private final cz aa;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bl f22472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bl f22473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f22474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.rc.n f22475e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f22476f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hi.d f22477g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aff.a f22478h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ak f22479i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ac f22482l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public am f22483m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public af f22484n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.p002do.k f22485o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.p002do.h f22486p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public p f22487q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f22488r;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public bk f22493w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public volatile com.google.android.libraries.navigation.internal.di.o f22495y;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nh.ac f22481k = new com.google.android.libraries.navigation.internal.nh.ac(new br() { // from class: com.google.android.libraries.navigation.internal.de.c
        @Override // com.google.android.libraries.navigation.internal.ya.br
        public final Object a() {
            return null;
        }
    });
    private volatile boolean J = false;
    private volatile boolean K = false;
    private volatile boolean L = false;
    private volatile boolean M = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f22489s = false;
    private boolean N = false;
    private boolean O = false;
    private boolean P = false;
    private boolean Q = false;
    private boolean R = false;
    private final boolean S = false;
    private boolean T = false;
    private boolean U = false;
    private boolean V = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f22490t = false;
    private volatile boolean W = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public al f22491u = al.WALK;
    private boolean X = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f22492v = false;
    private final AtomicInteger Y = new AtomicInteger(0);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ab f22494x = ab.GPS_AND_NETWORK;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public volatile com.google.android.libraries.navigation.internal.dd.c f22496z = new com.google.android.libraries.navigation.internal.dd.c();
    public boolean A = true;
    private final ConcurrentLinkedQueue Z = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f22480j = new ArrayList();
    public final j C = new j(this);

    public k(Context context, bl blVar, bl blVar2, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.rc.n nVar, com.google.android.libraries.navigation.internal.rc.f fVar, com.google.android.libraries.navigation.internal.ir.b bVar, com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.fl.a aVar2, com.google.android.libraries.navigation.internal.mb.b bVar2, com.google.android.libraries.navigation.internal.aei.a aVar3, com.google.android.libraries.navigation.internal.aei.a aVar4, cz czVar, com.google.android.libraries.navigation.internal.aff.a aVar5, final com.google.android.apps.gmm.location.navigation.al alVar, final com.google.android.libraries.navigation.internal.aff.a aVar6, v vVar, com.google.android.libraries.navigation.internal.ie.i iVar, an anVar) {
        com.google.android.libraries.navigation.internal.dc.a aVar7;
        this.f22488r = bVar2;
        this.f22471a = context;
        this.f22472b = blVar;
        this.f22478h = aVar5;
        this.f22473c = blVar2;
        this.f22474d = eVar;
        this.f22475e = nVar;
        this.F = fVar;
        this.G = bVar;
        this.f22476f = aVar;
        this.f22477g = dVar;
        this.D = aVar2;
        this.H = aVar3;
        this.I = aVar4;
        this.aa = czVar;
        this.E = iVar;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("GmmLocationControllerImpl.init");
        try {
            final Location location = null;
            if (!com.google.android.apps.gmm.location.navigation.l.a(context) && (aVar7 = (com.google.android.libraries.navigation.internal.dc.a) ((an) aVar5.a()).f()) != null) {
                try {
                    Location locationC = aVar7.c("gps");
                    Location locationC2 = aVar7.c("fused");
                    location = (locationC == null || (locationC2 != null && locationC.getTime() <= locationC2.getTime())) ? locationC2 : locationC;
                    if (location != null) {
                        this.f22495y = com.google.android.libraries.navigation.internal.di.q.c(location);
                        if (locationC != null || locationC2 != null) {
                            this.f22496z.f22428a = com.google.android.libraries.navigation.internal.dd.b.f22424c;
                        }
                    }
                } catch (SecurityException unused) {
                } catch (RuntimeException unused2) {
                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(155)).p("Exception getting last known location. Ignoring.");
                }
            }
            if (this.f22495y != null) {
                this.f22472b.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.de.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        k kVar = this.f22461a;
                        Location location2 = location;
                        if (location2 != null) {
                            kVar.f22474d.a(new com.google.android.libraries.navigation.internal.p002do.a(location2));
                        }
                        kVar.f22474d.a(new com.google.android.libraries.navigation.internal.di.p(kVar.f22495y));
                        kVar.f22481k.a();
                    }
                });
            }
            Runnable runnable = new Runnable() { // from class: com.google.android.libraries.navigation.internal.de.f
                @Override // java.lang.Runnable
                public final void run() {
                    final k kVar = this.f22463a;
                    com.google.android.apps.gmm.location.navigation.al alVar2 = alVar;
                    com.google.android.libraries.navigation.internal.aff.a aVar8 = aVar6;
                    com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("GmmLocationControllerImpl.setup");
                    try {
                        ap apVar = ap.LOCATION_SENSORS;
                        apVar.f();
                        com.google.android.libraries.navigation.internal.dc.a aVar9 = (com.google.android.libraries.navigation.internal.dc.a) ((an) kVar.f22478h.a()).f();
                        if (aVar9 != null) {
                            p pVarA = ((q) aVar8).a();
                            kVar.f22487q = pVarA;
                            pVarA.f22530e.a(aVar9);
                            pVarA.f22528c = pVarA.f22526a.getPackageManager().resolveActivity(new Intent("com.google.android.gsf.GOOGLE_APPS_LOCATION_SETTINGS"), 65536) != null;
                            kVar.f22480j.add(new com.google.android.libraries.navigation.internal.p002do.f(kVar.f22471a, kVar.f22474d, kVar.f22477g, aVar9, kVar.f22488r, kVar.f22473c, kVar.f22472b));
                            kVar.f22483m = new am(kVar.f22474d, aVar9, kVar.f22488r, kVar.f22473c);
                        }
                        SensorManager sensorManager = (SensorManager) kVar.f22471a.getSystemService(bc.ac);
                        if (sensorManager != null) {
                            kVar.f22484n = new af(kVar.f22474d, sensorManager, kVar.f22473c, kVar.f22488r);
                            kVar.f22486p = new com.google.android.libraries.navigation.internal.p002do.h(kVar.f22474d, sensorManager, kVar.f22488r);
                            if (kVar.f22471a.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le")) {
                                BluetoothManager bluetoothManager = (BluetoothManager) kVar.f22471a.getSystemService("bluetooth");
                                BluetoothAdapter adapter = bluetoothManager == null ? null : bluetoothManager.getAdapter();
                                if (adapter != null) {
                                    kVar.f22485o = new com.google.android.libraries.navigation.internal.p002do.k(kVar.f22474d, kVar.f22471a, kVar.D, adapter);
                                }
                            }
                        }
                        Context context2 = (Context) alVar2.f2486a.a();
                        context2.getClass();
                        com.google.android.libraries.navigation.internal.aff.a aVar10 = alVar2.f2487b;
                        com.google.android.libraries.navigation.internal.gk.d dVar2 = (com.google.android.libraries.navigation.internal.gk.d) alVar2.f2488c.a();
                        dVar2.getClass();
                        ((com.google.android.libraries.navigation.internal.ie.i) alVar2.f2489d.a()).getClass();
                        an anVar2 = (an) alVar2.f2490e.a();
                        anVar2.getClass();
                        com.google.android.libraries.navigation.internal.rc.n nVar2 = (com.google.android.libraries.navigation.internal.rc.n) alVar2.f2491f.a();
                        nVar2.getClass();
                        com.google.android.libraries.navigation.internal.rc.f fVar2 = (com.google.android.libraries.navigation.internal.rc.f) alVar2.f2492g.a();
                        fVar2.getClass();
                        cp cpVar = (cp) alVar2.f2493h.a();
                        cpVar.getClass();
                        com.google.android.libraries.navigation.internal.rh.b bVar3 = (com.google.android.libraries.navigation.internal.rh.b) alVar2.f2494i.a();
                        bVar3.getClass();
                        com.google.android.libraries.navigation.internal.rh.d dVar3 = (com.google.android.libraries.navigation.internal.rh.d) alVar2.f2495j.a();
                        dVar3.getClass();
                        com.google.android.libraries.navigation.internal.ir.e eVar2 = (com.google.android.libraries.navigation.internal.ir.e) alVar2.f2496k.a();
                        eVar2.getClass();
                        com.google.android.libraries.navigation.internal.ir.b bVar4 = (com.google.android.libraries.navigation.internal.ir.b) alVar2.f2497l.a();
                        bVar4.getClass();
                        com.google.android.libraries.navigation.internal.mb.b bVar5 = (com.google.android.libraries.navigation.internal.mb.b) alVar2.f2498m.a();
                        bVar5.getClass();
                        bl blVar3 = (bl) alVar2.f2499n.a();
                        blVar3.getClass();
                        Executor executor = (Executor) alVar2.f2500o.a();
                        executor.getClass();
                        Looper looper = (Looper) alVar2.f2501p.a();
                        looper.getClass();
                        Executor executor2 = (Executor) alVar2.f2502q.a();
                        executor2.getClass();
                        com.google.android.libraries.navigation.internal.kc.a aVar11 = (com.google.android.libraries.navigation.internal.kc.a) alVar2.f2503r.a();
                        aVar11.getClass();
                        an anVar3 = (an) alVar2.f2504s.a();
                        anVar3.getClass();
                        ((com.google.android.libraries.navigation.internal.jt.a) alVar2.f2505t.a()).getClass();
                        com.google.android.libraries.navigation.internal.hc.p pVar = (com.google.android.libraries.navigation.internal.hc.p) alVar2.f2506u.a();
                        com.google.android.libraries.navigation.internal.hi.d dVar4 = (com.google.android.libraries.navigation.internal.hi.d) alVar2.f2507v.a();
                        dVar4.getClass();
                        com.google.android.libraries.navigation.internal.gf.a aVar12 = (com.google.android.libraries.navigation.internal.gf.a) alVar2.f2508w.a();
                        aVar12.getClass();
                        cz czVar2 = (cz) alVar2.f2509x.a();
                        czVar2.getClass();
                        com.google.android.libraries.navigation.internal.dk.d dVar5 = (com.google.android.libraries.navigation.internal.dk.d) alVar2.f2510y.a();
                        dVar5.getClass();
                        kVar.f22479i = new ak(context2, aVar10, kVar, kVar, dVar2, anVar2, nVar2, fVar2, cpVar, bVar3, dVar3, eVar2, bVar4, bVar5, blVar3, executor, looper, executor2, aVar11, anVar3, pVar, dVar4, aVar12, czVar2, dVar5);
                        com.google.android.libraries.navigation.internal.ir.e eVar3 = kVar.f22474d;
                        fv fvVar = new fv();
                        fvVar.b(com.google.android.libraries.navigation.internal.dd.f.class, new m(0, com.google.android.libraries.navigation.internal.dd.f.class, kVar, apVar));
                        fvVar.b(com.google.android.libraries.navigation.internal.jf.a.class, new m(1, com.google.android.libraries.navigation.internal.jf.a.class, kVar, apVar));
                        fvVar.b(com.google.android.libraries.navigation.internal.au.i.class, new m(2, com.google.android.libraries.navigation.internal.au.i.class, kVar, apVar));
                        fvVar.b(com.google.android.libraries.navigation.internal.rv.a.class, new m(3, com.google.android.libraries.navigation.internal.rv.a.class, kVar, apVar));
                        fvVar.b(com.google.android.libraries.navigation.internal.o.c.class, new m(4, com.google.android.libraries.navigation.internal.o.c.class, kVar, apVar));
                        eVar3.c(kVar, fvVar.a());
                        kVar.f22475e.a(kVar.C, kVar.f22473c);
                        kVar.E.a().e(new t() { // from class: com.google.android.libraries.navigation.internal.de.a
                            @Override // com.google.android.libraries.navigation.internal.nh.t
                            public final void a(com.google.android.libraries.navigation.internal.nh.m mVar) {
                                com.google.android.libraries.navigation.internal.gk.d dVar6 = (com.google.android.libraries.navigation.internal.gk.d) mVar.c();
                                if (dVar6 != null) {
                                    k kVar2 = kVar;
                                    com.google.android.libraries.navigation.internal.gk.q qVarB = dVar6.b();
                                    bs bsVarB = dVar6.B();
                                    kVar2.f22492v = qVarB.f25036a.aN;
                                    kVar2.f22493w = qVarB.A();
                                    boolean z6 = qVarB.C().f17002b;
                                    com.google.android.libraries.navigation.internal.aef.br brVar = bsVarB.f16510e;
                                    if (brVar == null) {
                                        brVar = com.google.android.libraries.navigation.internal.aef.br.f16495a;
                                    }
                                    boolean z7 = brVar.f16501f;
                                    kVar2.f22490t = false;
                                    kVar2.i();
                                    if ((bsVarB.f16507b & 8192) != 0) {
                                        kVar2.f22477g.q(y.bi, bsVarB.f16514i);
                                    } else {
                                        kVar2.f22477g.m(y.bi);
                                    }
                                }
                            }
                        }, kVar.f22473c);
                        kVar.B = true;
                        kVar.i();
                        if (dVarB2 != null) {
                            Trace.endSection();
                        }
                    } catch (Throwable th) {
                        if (dVarB2 == null) {
                            throw th;
                        }
                        try {
                            Trace.endSection();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                }
            };
            if (this.f22495y != null) {
                vVar.d(runnable, this.f22473c, u.ON_STARTUP_FULLY_COMPLETE);
            } else {
                this.f22473c.execute(runnable);
            }
            this.f22481k.f29275a.n(new br() { // from class: com.google.android.libraries.navigation.internal.de.h
                @Override // com.google.android.libraries.navigation.internal.ya.br
                public final Object a() {
                    return this.f22468a.b();
                }
            });
            this.F.c(new i(this), this.f22473c);
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (dVarB == null) {
                throw th;
            }
            try {
                Trace.endSection();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.dd.a
    public final com.google.android.libraries.navigation.internal.dd.c a() {
        return this.f22496z;
    }

    @Override // com.google.android.libraries.navigation.internal.dd.a
    public final com.google.android.libraries.navigation.internal.di.o b() {
        int i7 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
        if (k()) {
            return this.f22495y;
        }
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.dd.a
    public final void c() {
        this.f22473c.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.de.b
            @Override // java.lang.Runnable
            public final void run() {
                k kVar = this.f22459a;
                kVar.i();
                ac acVar = kVar.f22482l;
                if (acVar != null) {
                    acVar.a();
                }
                am amVar = kVar.f22483m;
                if (amVar == null || !kVar.f22489s) {
                    return;
                }
                amVar.a();
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.dd.a
    public final void d() {
        this.L = true;
        j();
    }

    @Override // com.google.android.libraries.navigation.internal.dd.a
    public final void e() {
        this.L = false;
        j();
    }

    @Override // com.google.android.libraries.navigation.internal.dd.a
    public final int f() {
        if (this.D.a("android.permission.ACCESS_FINE_LOCATION")) {
            return 3;
        }
        return this.D.a("android.permission.ACCESS_COARSE_LOCATION") ? 2 : 1;
    }

    @Override // com.google.android.apps.gmm.location.navigation.ai
    public final void g(com.google.android.libraries.navigation.internal.di.o oVar) {
        ap.LOCATION_DISPATCHER.f();
        if (k()) {
            this.f22495y = oVar;
            if (this.G.e()) {
                this.G.c(new r(oVar));
                if (oVar.o().H != null) {
                    this.G.c(new aq(oVar));
                }
                this.f22488r.c();
                ca caVar = oVar.o().F;
            }
            this.f22474d.a(new com.google.android.libraries.navigation.internal.di.p(oVar));
            this.f22481k.a();
            if (this.M || !oVar.o().f22604h) {
                return;
            }
            this.M = true;
            j();
        }
    }

    @Override // com.google.android.apps.gmm.location.navigation.aj
    public final void h(final ab abVar) {
        ap.LOCATION_DISPATCHER.f();
        this.f22473c.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.de.g
            @Override // java.lang.Runnable
            public final void run() {
                k kVar = this.f22466a;
                ab abVar2 = abVar;
                kVar.f22494x = abVar2;
                ac acVar = kVar.f22482l;
                if (acVar != null) {
                    acVar.g(abVar2);
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:101:0x017a  */
    /* JADX WARN: Code duplicated, block: B:104:0x017f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x0198 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x019a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:113:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:116:0x01a9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:124:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:127:0x01c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:130:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:132:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:133:0x01da  */
    /* JADX WARN: Code duplicated, block: B:135:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:136:0x01f1 A[DONT_INVERT, PHI: r2
  0x01f1: PHI (r2v23 boolean) = (r2v22 boolean), (r2v32 boolean) binds: [B:126:0x01be, B:135:0x01f0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:137:0x01f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:140:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:144:0x0204 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:149:0x0210  */
    /* JADX WARN: Code duplicated, block: B:152:0x0215 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:153:0x0217  */
    /* JADX WARN: Code duplicated, block: B:154:0x021a  */
    /* JADX WARN: Code duplicated, block: B:155:0x021b A[DONT_INVERT, PHI: r2
  0x021b: PHI (r2v28 boolean) = (r2v27 boolean), (r2v29 boolean) binds: [B:151:0x0213, B:154:0x021a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:156:0x021d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:159:0x0223 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:165:0x0231  */
    /* JADX WARN: Code duplicated, block: B:168:0x0236 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x0238  */
    /* JADX WARN: Code duplicated, block: B:171:0x023e  */
    /* JADX WARN: Code duplicated, block: B:173:0x024c  */
    /* JADX WARN: Code duplicated, block: B:174:0x024d A[DONT_INVERT, PHI: r0
  0x024d: PHI (r0v9 boolean) = (r0v8 boolean), (r0v15 boolean) binds: [B:167:0x0234, B:173:0x024c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:175:0x024f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:178:0x0257  */
    /* JADX WARN: Code duplicated, block: B:182:0x0262  */
    /* JADX WARN: Code duplicated, block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0062 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x0069  */
    /* JADX WARN: Code duplicated, block: B:45:0x007f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0083 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:50:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ea A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:74:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:77:0x0100  */
    /* JADX WARN: Code duplicated, block: B:80:0x0114  */
    /* JADX WARN: Code duplicated, block: B:85:0x0145  */
    /* JADX WARN: Code duplicated, block: B:87:0x0149 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:90:0x0151  */
    /* JADX WARN: Code duplicated, block: B:93:0x0168  */
    /* JADX WARN: Code duplicated, block: B:95:0x016c A[ADDED_TO_REGION] */
    public final void i() {
        boolean z6;
        boolean z7;
        com.google.android.libraries.navigation.internal.aei.a aVar;
        final ak akVar;
        ac acVar;
        am amVar;
        boolean z8;
        boolean z9;
        af afVar;
        boolean z10;
        boolean z11;
        com.google.android.libraries.navigation.internal.p002do.h hVar;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        com.google.android.libraries.navigation.internal.p002do.k kVar;
        com.google.android.libraries.navigation.internal.p002do.k kVar2;
        al alVar;
        com.google.android.libraries.navigation.internal.p002do.h hVar2;
        com.google.android.libraries.navigation.internal.kc.a aVar2;
        al alVar2;
        al alVar3;
        ap.LOCATION_SENSORS.f();
        if (this.B) {
            while (true) {
                com.google.android.libraries.navigation.internal.dd.i iVar = (com.google.android.libraries.navigation.internal.dd.i) this.Z.poll();
                if (iVar == null) {
                    break;
                }
                ak akVar2 = this.f22479i;
                if (akVar2 != null) {
                    synchronized (akVar2.K) {
                        akVar2.K.add(iVar);
                    }
                }
            }
            com.google.android.libraries.navigation.internal.rc.f fVar = this.F;
            AtomicInteger atomicInteger = this.Y;
            boolean zE = fVar.e();
            int i7 = atomicInteger.get();
            k();
            boolean z16 = this.L || zE || i7 > 0;
            p pVar = this.f22487q;
            if (pVar == null) {
                if (z16) {
                    if (k()) {
                        z6 = true;
                    }
                }
                if (z6) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                if (!z7) {
                    if (this.N) {
                        int i8 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                        aVar = this.H;
                        if (aVar != null) {
                            ((com.google.android.libraries.navigation.internal.dd.k) aVar.a()).b();
                            this.N = false;
                        }
                    }
                } else if (this.N) {
                    int i9 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                    aVar = this.H;
                    if (aVar != null) {
                        ((com.google.android.libraries.navigation.internal.dd.k) aVar.a()).b();
                        this.N = false;
                    }
                }
                ac acVar2 = null;
                if (!z6) {
                    if (this.O) {
                        int i10 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                        akVar = this.f22479i;
                        if (akVar != null) {
                            akVar.f2475p.execute(new Runnable() { // from class: com.google.android.apps.gmm.location.navigation.ad
                                @Override // java.lang.Runnable
                                public final void run() {
                                    com.google.android.libraries.navigation.internal.io.ap apVar = com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER;
                                    apVar.f();
                                    ak akVar3 = akVar;
                                    if (akVar3.D) {
                                        return;
                                    }
                                    akVar3.D = true;
                                    com.google.android.libraries.navigation.internal.dk.d dVar = akVar3.M;
                                    apVar.f();
                                    if (dVar.f22768b != akVar3) {
                                        com.google.android.libraries.navigation.internal.ye.h hVar3 = (com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.dk.d.f22767a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(311);
                                        Object obj = dVar.f22768b;
                                        if (obj == null) {
                                            obj = BuildConfig.TRAVIS;
                                        }
                                        hVar3.x("Invalid unsubscription current:%s unsubscribed:%s", obj, akVar3);
                                    }
                                    dVar.f22768b = null;
                                    akVar3.f2470k.b(akVar3.N);
                                    akVar3.f2471l.d(akVar3.O);
                                    akVar3.F.cancel(false);
                                    m mVar = akVar3.f2464e;
                                    mVar.f2668a = -1L;
                                    mVar.f2669b = 0.0d;
                                    akVar3.f2463d.a();
                                    akVar3.f2465f.e(null);
                                    akVar3.f2480u.a(null);
                                    akVar3.f2472m.e(akVar3.f2480u);
                                    akVar3.f2481v.d(null);
                                    akVar3.f2472m.e(akVar3.f2481v);
                                    akVar3.f2482w.a(null);
                                    akVar3.f2472m.e(akVar3.f2482w);
                                    akVar3.f2483x.a(null);
                                    akVar3.f2472m.e(akVar3.f2483x);
                                    akVar3.f2484y.a(null);
                                    akVar3.f2472m.e(akVar3.f2484y);
                                    akVar3.f2485z.h(null);
                                    akVar3.f2472m.e(akVar3.f2461b);
                                    akVar3.f2472m.e(akVar3.f2463d);
                                    akVar3.f2472m.e(akVar3.f2465f);
                                    akVar3.f2465f.a();
                                    akVar3.f2472m.e(akVar3.f2485z);
                                    akVar3.f2485z.g();
                                    akVar3.f2472m.e(akVar3);
                                    bt btVar = akVar3.f2476q;
                                    if (btVar != null) {
                                        btVar.b();
                                        bt btVar2 = akVar3.f2476q;
                                        com.google.android.libraries.navigation.internal.ir.e eVar = akVar3.f2472m;
                                        apVar.f();
                                        if (btVar2.f2597i != null) {
                                            eVar.e(btVar2);
                                            btVar2.f2593e.d(btVar2.f2596h);
                                            btVar2.f2594f.b(btVar2.f2596h);
                                            btVar2.f2597i.a();
                                        }
                                    }
                                    akVar3.f2466g.j(akVar3.f2477r, false, false);
                                    akVar3.e(false, true, false);
                                    akVar3.f2478s = false;
                                }
                            });
                        }
                        acVar = this.f22482l;
                        if (acVar != null) {
                            acVar.e();
                            this.f22482l = null;
                        }
                        this.O = false;
                        ((com.google.android.libraries.navigation.internal.gc.e) this.f22476f.a()).b(false);
                    }
                } else if (this.O) {
                    int i11 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                    akVar = this.f22479i;
                    if (akVar != null) {
                        akVar.f2475p.execute(new Runnable() { // from class: com.google.android.apps.gmm.location.navigation.ad
                            @Override // java.lang.Runnable
                            public final void run() {
                                com.google.android.libraries.navigation.internal.io.ap apVar = com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER;
                                apVar.f();
                                ak akVar3 = akVar;
                                if (akVar3.D) {
                                    return;
                                }
                                akVar3.D = true;
                                com.google.android.libraries.navigation.internal.dk.d dVar = akVar3.M;
                                apVar.f();
                                if (dVar.f22768b != akVar3) {
                                    com.google.android.libraries.navigation.internal.ye.h hVar3 = (com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.dk.d.f22767a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(311);
                                    Object obj = dVar.f22768b;
                                    if (obj == null) {
                                        obj = BuildConfig.TRAVIS;
                                    }
                                    hVar3.x("Invalid unsubscription current:%s unsubscribed:%s", obj, akVar3);
                                }
                                dVar.f22768b = null;
                                akVar3.f2470k.b(akVar3.N);
                                akVar3.f2471l.d(akVar3.O);
                                akVar3.F.cancel(false);
                                m mVar = akVar3.f2464e;
                                mVar.f2668a = -1L;
                                mVar.f2669b = 0.0d;
                                akVar3.f2463d.a();
                                akVar3.f2465f.e(null);
                                akVar3.f2480u.a(null);
                                akVar3.f2472m.e(akVar3.f2480u);
                                akVar3.f2481v.d(null);
                                akVar3.f2472m.e(akVar3.f2481v);
                                akVar3.f2482w.a(null);
                                akVar3.f2472m.e(akVar3.f2482w);
                                akVar3.f2483x.a(null);
                                akVar3.f2472m.e(akVar3.f2483x);
                                akVar3.f2484y.a(null);
                                akVar3.f2472m.e(akVar3.f2484y);
                                akVar3.f2485z.h(null);
                                akVar3.f2472m.e(akVar3.f2461b);
                                akVar3.f2472m.e(akVar3.f2463d);
                                akVar3.f2472m.e(akVar3.f2465f);
                                akVar3.f2465f.a();
                                akVar3.f2472m.e(akVar3.f2485z);
                                akVar3.f2485z.g();
                                akVar3.f2472m.e(akVar3);
                                bt btVar = akVar3.f2476q;
                                if (btVar != null) {
                                    btVar.b();
                                    bt btVar2 = akVar3.f2476q;
                                    com.google.android.libraries.navigation.internal.ir.e eVar = akVar3.f2472m;
                                    apVar.f();
                                    if (btVar2.f2597i != null) {
                                        eVar.e(btVar2);
                                        btVar2.f2593e.d(btVar2.f2596h);
                                        btVar2.f2594f.b(btVar2.f2596h);
                                        btVar2.f2597i.a();
                                    }
                                }
                                akVar3.f2466g.j(akVar3.f2477r, false, false);
                                akVar3.e(false, true, false);
                                akVar3.f2478s = false;
                            }
                        });
                    }
                    acVar = this.f22482l;
                    if (acVar != null) {
                        acVar.e();
                        this.f22482l = null;
                    }
                    this.O = false;
                    ((com.google.android.libraries.navigation.internal.gc.e) this.f22476f.a()).b(false);
                }
                if (!z6) {
                    if (this.f22489s) {
                        int i12 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                        amVar = this.f22483m;
                        if (amVar != null) {
                            ap.LOCATION_SENSORS.f();
                            amVar.f23005e = false;
                            amVar.f23006f.cancel(false);
                            amVar.f23001a.c();
                            this.f22489s = false;
                        }
                    }
                } else if (this.f22489s) {
                    int i13 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                    amVar = this.f22483m;
                    if (amVar != null) {
                        ap.LOCATION_SENSORS.f();
                        amVar.f23005e = false;
                        amVar.f23006f.cancel(false);
                        amVar.f23001a.c();
                        this.f22489s = false;
                    }
                }
                if (this.P) {
                    this.P = false;
                }
                if (!z6) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                z9 = this.Q;
                if (!z9) {
                    if (z9) {
                        int i14 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                        afVar = this.f22484n;
                        if (afVar != null) {
                            afVar.a();
                        }
                        this.Q = false;
                    }
                } else if (z9) {
                    int i15 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                    afVar = this.f22484n;
                    if (afVar != null) {
                        afVar.a();
                    }
                    this.Q = false;
                }
                if (!z6) {
                    z10 = false;
                } else {
                    z10 = false;
                }
                z11 = this.U;
                if (z11) {
                    if (z11) {
                        hVar = this.f22486p;
                        if (hVar != null) {
                            hVar.f23064a.unregisterListener(hVar);
                        }
                        this.U = false;
                    }
                } else if (z10) {
                    hVar2 = this.f22486p;
                    if (hVar2 != null) {
                        aVar2 = (com.google.android.libraries.navigation.internal.kc.a) this.I.a();
                        hVar2.f23066c = aVar2;
                        if (hVar2.f23065b == null) {
                            ao.a(aVar2, 13, false);
                        } else {
                            ao.a(aVar2, 13, hVar2.f23064a.registerListener(hVar2, hVar2.f23065b, PlaybackException.CUSTOM_ERROR_CODE_BASE, new Handler()));
                        }
                    }
                    this.U = true;
                } else {
                    z10 = false;
                    if (z11) {
                        hVar = this.f22486p;
                        if (hVar != null) {
                            hVar.f23064a.unregisterListener(hVar);
                        }
                        this.U = false;
                    }
                }
                if (!this.f22492v) {
                    z12 = false;
                } else {
                    z12 = false;
                }
                z13 = this.X;
                if (z13) {
                    if (z13) {
                        this.X = false;
                    }
                } else if (z12) {
                    this.X = true;
                } else {
                    z12 = false;
                    if (z13) {
                        this.X = false;
                    }
                }
                if (!z6) {
                    z14 = false;
                } else {
                    z14 = false;
                }
                z15 = this.V;
                if (z15) {
                    if (z15) {
                        int i16 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                        kVar = this.f22485o;
                        if (kVar != null) {
                            kVar.c();
                        }
                        this.V = false;
                    }
                } else if (z14) {
                    int i17 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                    kVar2 = this.f22485o;
                    if (kVar2 != null) {
                        kVar2.b((com.google.android.libraries.navigation.internal.kc.a) this.I.a());
                    }
                    this.V = true;
                } else {
                    z14 = false;
                    if (z15) {
                        int i18 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                        kVar = this.f22485o;
                        if (kVar != null) {
                            kVar.c();
                        }
                        this.V = false;
                    }
                }
                if (k()) {
                }
                this.f22477g.m(y.bh);
                this.f22481k.a();
            }
            if (z16) {
                if (!pVar.f22529d) {
                    pVar.f22529d = true;
                    pVar.f22527b.execute(pVar);
                }
                if (k()) {
                    z6 = true;
                }
                if (z6 || zE) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                if (!z7 && !this.N) {
                    int i19 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                    com.google.android.libraries.navigation.internal.aei.a aVar3 = this.H;
                    if (aVar3 != null) {
                        ((com.google.android.libraries.navigation.internal.dd.k) aVar3.a()).a();
                        this.N = true;
                    }
                } else if (this.N && !z7) {
                    int i20 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                    aVar = this.H;
                    if (aVar != null) {
                        ((com.google.android.libraries.navigation.internal.dd.k) aVar.a()).b();
                        this.N = false;
                    }
                }
                ac acVar3 = null;
                if (!z6 && !this.O) {
                    int i21 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                    final ak akVar3 = this.f22479i;
                    if (akVar3 != null) {
                        akVar3.f2475p.execute(new Runnable() { // from class: com.google.android.apps.gmm.location.navigation.ab
                            @Override // java.lang.Runnable
                            public final void run() {
                                Location location;
                                com.google.android.libraries.navigation.internal.io.ap apVar = com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER;
                                apVar.f();
                                ak akVar4 = akVar3;
                                if (akVar4.C || !akVar4.D) {
                                    return;
                                }
                                akVar4.D = false;
                                if (!akVar4.L) {
                                    synchronized (akVar4.K) {
                                        akVar4.K.add(new bo(akVar4.f2474o));
                                        akVar4.K.add(new az(akVar4.f2474o, akVar4.f2472m, akVar4.f2468i, akVar4.f2469j));
                                    }
                                    akVar4.L = true;
                                }
                                akVar4.B = -4611686018427387904L;
                                akVar4.f2465f.e(akVar4);
                                akVar4.f2480u.a(akVar4);
                                akVar4.f2481v.d(akVar4);
                                akVar4.f2482w.a(akVar4);
                                akVar4.f2483x.a(akVar4);
                                akVar4.f2484y.a(akVar4);
                                akVar4.f2485z.h(akVar4);
                                akVar4.f2465f.a();
                                akVar4.f2485z.f(null);
                                akVar4.h();
                                bt btVar = akVar4.f2476q;
                                if (btVar != null) {
                                    com.google.android.libraries.navigation.internal.ir.e eVar = akVar4.f2472m;
                                    SnappingTracerJni snappingTracerJni = btVar.f2597i;
                                    if (snappingTracerJni != null && !snappingTracerJni.c()) {
                                        SnappingTracerJni snappingTracerJni2 = btVar.f2597i;
                                        float f7 = btVar.f2589a;
                                        float f8 = btVar.f2590b;
                                        long j7 = btVar.f2591c;
                                        if (snappingTracerJni2.c()) {
                                            ((com.google.android.libraries.navigation.internal.ye.h) SnappingTracerJni.f2433a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 293)).p("SnappingTracerJni called onStart() when already started");
                                        } else {
                                            NativeHelper.b(SnappingTracerJni.f2434b);
                                            snappingTracerJni2.f2435c = SnappingTracerJni.nativeCreateSnappingTracer(-1, f7, f8, j7);
                                        }
                                        fv fvVar = new fv();
                                        fvVar.b(com.google.android.libraries.navigation.internal.rv.a.class, new bv(0, com.google.android.libraries.navigation.internal.rv.a.class, btVar, apVar));
                                        fvVar.b(com.google.android.libraries.navigation.internal.rq.d.class, new bv(1, com.google.android.libraries.navigation.internal.rq.d.class, btVar, apVar));
                                        fvVar.b(com.google.android.libraries.navigation.internal.rq.e.class, new bv(2, com.google.android.libraries.navigation.internal.rq.e.class, btVar, apVar));
                                        fvVar.b(com.google.android.libraries.navigation.internal.rq.c.class, new bv(3, com.google.android.libraries.navigation.internal.rq.c.class, btVar, apVar));
                                        fvVar.b(com.google.android.libraries.navigation.internal.sp.b.class, new bv(4, com.google.android.libraries.navigation.internal.sp.b.class, btVar, apVar));
                                        fvVar.b(com.google.android.libraries.navigation.internal.au.i.class, new bv(5, com.google.android.libraries.navigation.internal.au.i.class, btVar, apVar));
                                        eVar.c(btVar, fvVar.a());
                                        btVar.f2593e.c(btVar.f2596h, btVar.f2595g);
                                        btVar.f2594f.a(btVar.f2596h, btVar.f2595g);
                                    }
                                }
                                com.google.android.libraries.navigation.internal.ir.e eVar2 = akVar4.f2472m;
                                n nVar = akVar4.f2481v;
                                fv fvVar2 = new fv();
                                fvVar2.b(com.google.android.libraries.navigation.internal.au.f.class, new o(0, com.google.android.libraries.navigation.internal.au.f.class, nVar, apVar));
                                fvVar2.b(com.google.android.libraries.navigation.internal.p002do.ai.class, new o(1, com.google.android.libraries.navigation.internal.p002do.ai.class, nVar, apVar));
                                eVar2.c(nVar, fvVar2.a());
                                com.google.android.libraries.navigation.internal.ir.e eVar3 = akVar4.f2472m;
                                aq aqVar = akVar4.f2461b;
                                fv fvVar3 = new fv();
                                fvVar3.b(com.google.android.libraries.navigation.internal.au.i.class, new ar(com.google.android.libraries.navigation.internal.au.i.class, aqVar, apVar));
                                eVar3.c(aqVar, fvVar3.a());
                                com.google.android.libraries.navigation.internal.ir.e eVar4 = akVar4.f2472m;
                                bm bmVar = akVar4.f2463d;
                                fv fvVar4 = new fv();
                                fvVar4.b(com.google.android.libraries.navigation.internal.p002do.ai.class, new bn(com.google.android.libraries.navigation.internal.p002do.ai.class, bmVar, apVar));
                                eVar4.c(bmVar, fvVar4.a());
                                com.google.android.libraries.navigation.internal.ir.e eVar5 = akVar4.f2472m;
                                b bVar = akVar4.f2480u;
                                fv fvVar5 = new fv();
                                fvVar5.b(com.google.android.libraries.navigation.internal.p002do.i.class, new c(com.google.android.libraries.navigation.internal.p002do.i.class, bVar, apVar));
                                eVar5.c(bVar, fvVar5.a());
                                com.google.android.libraries.navigation.internal.ir.e eVar6 = akVar4.f2472m;
                                g gVar = akVar4.f2465f;
                                fv fvVar6 = new fv();
                                fvVar6.b(com.google.android.libraries.navigation.internal.au.i.class, new h(0, com.google.android.libraries.navigation.internal.au.i.class, gVar, apVar));
                                fvVar6.b(com.google.android.libraries.navigation.internal.au.f.class, new h(1, com.google.android.libraries.navigation.internal.au.f.class, gVar, apVar));
                                eVar6.c(gVar, fvVar6.a());
                                com.google.android.libraries.navigation.internal.ir.e eVar7 = akVar4.f2472m;
                                cc ccVar = akVar4.f2482w;
                                fv fvVar7 = new fv();
                                fvVar7.b(com.google.android.libraries.navigation.internal.au.g.class, new cd(0, com.google.android.libraries.navigation.internal.au.g.class, ccVar, apVar));
                                fvVar7.b(com.google.android.libraries.navigation.internal.au.i.class, new cd(1, com.google.android.libraries.navigation.internal.au.i.class, ccVar, apVar));
                                eVar7.c(ccVar, fvVar7.a());
                                com.google.android.libraries.navigation.internal.ir.e eVar8 = akVar4.f2472m;
                                e eVar9 = akVar4.f2483x;
                                fv fvVar8 = new fv();
                                fvVar8.b(com.google.android.libraries.navigation.internal.au.c.class, new f(0, com.google.android.libraries.navigation.internal.au.c.class, eVar9, apVar));
                                fvVar8.b(com.google.android.libraries.navigation.internal.au.i.class, new f(1, com.google.android.libraries.navigation.internal.au.i.class, eVar9, apVar));
                                eVar8.c(eVar9, fvVar8.a());
                                com.google.android.libraries.navigation.internal.ir.e eVar10 = akVar4.f2472m;
                                i iVar2 = akVar4.f2484y;
                                fv fvVar9 = new fv();
                                fvVar9.b(com.google.android.libraries.navigation.internal.au.d.class, new j(0, com.google.android.libraries.navigation.internal.au.d.class, iVar2, apVar));
                                fvVar9.b(com.google.android.libraries.navigation.internal.au.i.class, new j(1, com.google.android.libraries.navigation.internal.au.i.class, iVar2, apVar));
                                eVar10.c(iVar2, fvVar9.a());
                                com.google.android.libraries.navigation.internal.ir.e eVar11 = akVar4.f2472m;
                                r rVar = akVar4.f2485z;
                                fv fvVar10 = new fv();
                                fvVar10.b(com.google.android.libraries.navigation.internal.p002do.ad.class, new t(0, com.google.android.libraries.navigation.internal.p002do.ad.class, rVar, apVar));
                                fvVar10.b(com.google.android.libraries.navigation.internal.p002do.p.class, new t(1, com.google.android.libraries.navigation.internal.p002do.p.class, rVar, apVar));
                                fvVar10.b(com.google.android.libraries.navigation.internal.p002do.v.class, new t(2, com.google.android.libraries.navigation.internal.p002do.v.class, rVar, apVar));
                                fvVar10.b(com.google.android.libraries.navigation.internal.di.p.class, new t(3, com.google.android.libraries.navigation.internal.di.p.class, rVar, apVar));
                                eVar11.c(rVar, fvVar10.a());
                                com.google.android.libraries.navigation.internal.ir.e eVar12 = akVar4.f2472m;
                                fv fvVar11 = new fv();
                                fvVar11.b(com.google.android.libraries.navigation.internal.p002do.q.class, new ap(0, com.google.android.libraries.navigation.internal.p002do.q.class, akVar4, apVar));
                                fvVar11.b(com.google.android.libraries.navigation.internal.p002do.a.class, new ap(1, com.google.android.libraries.navigation.internal.p002do.a.class, akVar4, apVar));
                                fvVar11.b(com.google.android.libraries.navigation.internal.p002do.t.class, new ap(2, com.google.android.libraries.navigation.internal.p002do.t.class, akVar4, apVar));
                                fvVar11.b(com.google.android.libraries.navigation.internal.p002do.aw.class, new ap(3, com.google.android.libraries.navigation.internal.p002do.aw.class, akVar4, apVar));
                                fvVar11.b(com.google.android.libraries.navigation.internal.p002do.o.class, new ap(4, com.google.android.libraries.navigation.internal.p002do.o.class, akVar4, apVar));
                                fvVar11.b(com.google.android.libraries.navigation.internal.p002do.s.class, new ap(5, com.google.android.libraries.navigation.internal.p002do.s.class, akVar4, apVar));
                                fvVar11.b(com.google.android.libraries.navigation.internal.p002do.y.class, new ap(6, com.google.android.libraries.navigation.internal.p002do.y.class, akVar4, apVar));
                                fvVar11.b(com.google.android.libraries.navigation.internal.p002do.ai.class, new ap(7, com.google.android.libraries.navigation.internal.p002do.ai.class, akVar4, apVar));
                                fvVar11.b(com.google.android.libraries.navigation.internal.p002do.at.class, new ap(8, com.google.android.libraries.navigation.internal.p002do.at.class, akVar4, apVar));
                                fvVar11.b(com.google.android.libraries.navigation.internal.p002do.au.class, new ap(9, com.google.android.libraries.navigation.internal.p002do.au.class, akVar4, apVar));
                                fvVar11.b(com.google.android.libraries.navigation.internal.p002do.av.class, new ap(10, com.google.android.libraries.navigation.internal.p002do.av.class, akVar4, apVar));
                                fvVar11.b(com.google.android.libraries.navigation.internal.p002do.as.class, new ap(11, com.google.android.libraries.navigation.internal.p002do.as.class, akVar4, apVar));
                                fvVar11.b(com.google.android.libraries.navigation.internal.p002do.g.class, new ap(12, com.google.android.libraries.navigation.internal.p002do.g.class, akVar4, apVar));
                                fvVar11.b(com.google.android.libraries.navigation.internal.df.a.class, new ap(13, com.google.android.libraries.navigation.internal.df.a.class, akVar4, apVar));
                                fvVar11.b(com.google.android.libraries.navigation.internal.p002do.w.class, new ap(14, com.google.android.libraries.navigation.internal.p002do.w.class, akVar4, apVar));
                                fvVar11.b(com.google.android.libraries.navigation.internal.p002do.aa.class, new ap(15, com.google.android.libraries.navigation.internal.p002do.aa.class, akVar4, apVar));
                                fvVar11.b(com.google.android.libraries.navigation.internal.rv.a.class, new ap(16, com.google.android.libraries.navigation.internal.rv.a.class, akVar4, apVar));
                                fvVar11.b(com.google.android.libraries.navigation.internal.jf.a.class, new ap(17, com.google.android.libraries.navigation.internal.jf.a.class, akVar4, apVar));
                                fvVar11.b(com.google.android.libraries.navigation.internal.au.e.class, new ap(18, com.google.android.libraries.navigation.internal.au.e.class, akVar4, apVar));
                                fvVar11.b(com.google.android.libraries.navigation.internal.bn.a.class, new ap(19, com.google.android.libraries.navigation.internal.bn.a.class, akVar4, apVar));
                                eVar12.c(akVar4, fvVar11.a());
                                if (akVar4.H == null) {
                                    com.google.android.libraries.navigation.internal.dc.a aVar4 = (com.google.android.libraries.navigation.internal.dc.a) ((com.google.android.libraries.navigation.internal.ya.an) akVar4.P.a()).f();
                                    if (aVar4 == null) {
                                        location = null;
                                    } else {
                                        try {
                                            Location locationC = aVar4.c("gps");
                                            Location locationC2 = aVar4.c("network");
                                            location = (locationC == null || (locationC2 != null && locationC.getTime() <= locationC2.getTime())) ? locationC2 : locationC;
                                        } catch (SecurityException unused) {
                                            location = null;
                                        } catch (RuntimeException unused2) {
                                            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 231)).p("Exception getting last known location. Ignoring.");
                                            location = null;
                                        }
                                    }
                                    if (location != null) {
                                        akVar4.f2472m.a(new com.google.android.libraries.navigation.internal.p002do.a(location));
                                    }
                                }
                                akVar4.f2471l.c(akVar4.O, akVar4.f2475p);
                                akVar4.O.a(akVar4.f2471l.a());
                                akVar4.f2470k.a(akVar4.N, akVar4.f2475p);
                                com.google.android.libraries.navigation.internal.dk.d dVar = akVar4.M;
                                com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER.f();
                                if (dVar.f22768b != null) {
                                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.dk.d.f22767a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(310)).x("Duplicate subscription current:%s subscribed:%s", dVar.f22768b, akVar4);
                                }
                                dVar.f22768b = akVar4;
                            }
                        });
                    }
                    ap.LOCATION_SENSORS.f();
                    Iterator it = this.f22480j.iterator();
                    if (it.hasNext()) {
                        acVar3 = (ac) it.next();
                        acVar3.h();
                    }
                    if (acVar3 != null && acVar3 != this.f22482l) {
                        acVar3.c(this.f22494x, (com.google.android.libraries.navigation.internal.kc.a) this.I.a());
                        ac acVar4 = this.f22482l;
                        if (acVar4 != null) {
                            acVar4.e();
                        }
                        this.f22482l = acVar3;
                    }
                    this.O = true;
                } else if (this.O && !z6) {
                    int i110 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                    akVar = this.f22479i;
                    if (akVar != null) {
                        akVar.f2475p.execute(new Runnable() { // from class: com.google.android.apps.gmm.location.navigation.ad
                            @Override // java.lang.Runnable
                            public final void run() {
                                com.google.android.libraries.navigation.internal.io.ap apVar = com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER;
                                apVar.f();
                                ak akVar4 = akVar;
                                if (akVar4.D) {
                                    return;
                                }
                                akVar4.D = true;
                                com.google.android.libraries.navigation.internal.dk.d dVar = akVar4.M;
                                apVar.f();
                                if (dVar.f22768b != akVar4) {
                                    com.google.android.libraries.navigation.internal.ye.h hVar3 = (com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.dk.d.f22767a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(311);
                                    Object obj = dVar.f22768b;
                                    if (obj == null) {
                                        obj = BuildConfig.TRAVIS;
                                    }
                                    hVar3.x("Invalid unsubscription current:%s unsubscribed:%s", obj, akVar4);
                                }
                                dVar.f22768b = null;
                                akVar4.f2470k.b(akVar4.N);
                                akVar4.f2471l.d(akVar4.O);
                                akVar4.F.cancel(false);
                                m mVar = akVar4.f2464e;
                                mVar.f2668a = -1L;
                                mVar.f2669b = 0.0d;
                                akVar4.f2463d.a();
                                akVar4.f2465f.e(null);
                                akVar4.f2480u.a(null);
                                akVar4.f2472m.e(akVar4.f2480u);
                                akVar4.f2481v.d(null);
                                akVar4.f2472m.e(akVar4.f2481v);
                                akVar4.f2482w.a(null);
                                akVar4.f2472m.e(akVar4.f2482w);
                                akVar4.f2483x.a(null);
                                akVar4.f2472m.e(akVar4.f2483x);
                                akVar4.f2484y.a(null);
                                akVar4.f2472m.e(akVar4.f2484y);
                                akVar4.f2485z.h(null);
                                akVar4.f2472m.e(akVar4.f2461b);
                                akVar4.f2472m.e(akVar4.f2463d);
                                akVar4.f2472m.e(akVar4.f2465f);
                                akVar4.f2465f.a();
                                akVar4.f2472m.e(akVar4.f2485z);
                                akVar4.f2485z.g();
                                akVar4.f2472m.e(akVar4);
                                bt btVar = akVar4.f2476q;
                                if (btVar != null) {
                                    btVar.b();
                                    bt btVar2 = akVar4.f2476q;
                                    com.google.android.libraries.navigation.internal.ir.e eVar = akVar4.f2472m;
                                    apVar.f();
                                    if (btVar2.f2597i != null) {
                                        eVar.e(btVar2);
                                        btVar2.f2593e.d(btVar2.f2596h);
                                        btVar2.f2594f.b(btVar2.f2596h);
                                        btVar2.f2597i.a();
                                    }
                                }
                                akVar4.f2466g.j(akVar4.f2477r, false, false);
                                akVar4.e(false, true, false);
                                akVar4.f2478s = false;
                            }
                        });
                    }
                    acVar = this.f22482l;
                    if (acVar != null) {
                        acVar.e();
                        this.f22482l = null;
                    }
                    this.O = false;
                    ((com.google.android.libraries.navigation.internal.gc.e) this.f22476f.a()).b(false);
                }
                if (!z6 && !this.f22489s) {
                    int i22 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                    am amVar2 = this.f22483m;
                    if (amVar2 != null) {
                        com.google.android.libraries.navigation.internal.kc.a aVar4 = (com.google.android.libraries.navigation.internal.kc.a) this.I.a();
                        ap.LOCATION_SENSORS.f();
                        amVar2.f23005e = true;
                        amVar2.f23003c = aVar4;
                        amVar2.f23002b.a(new com.google.android.libraries.navigation.internal.eb.c(amVar2.f23001a.e(aVar4)));
                        amVar2.b();
                        this.f22489s = true;
                    }
                } else if (this.f22489s && !z6) {
                    int i111 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                    amVar = this.f22483m;
                    if (amVar != null) {
                        ap.LOCATION_SENSORS.f();
                        amVar.f23005e = false;
                        amVar.f23006f.cancel(false);
                        amVar.f23001a.c();
                        this.f22489s = false;
                    }
                }
                if (this.P) {
                    this.P = false;
                }
                if (!z6 && zE && ((alVar3 = this.f22491u) == al.DRIVE || alVar3 == al.TWO_WHEELER)) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = this.Q;
                if (!z9 && z8) {
                    int i23 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                    af afVar2 = this.f22484n;
                    if (afVar2 != null) {
                        this.R = afVar2.b((com.google.android.libraries.navigation.internal.kc.a) this.I.a());
                    }
                    this.Q = true;
                } else if (z9 && !z8) {
                    int i112 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                    afVar = this.f22484n;
                    if (afVar != null) {
                        afVar.a();
                    }
                    this.Q = false;
                }
                if (!z6 && zE && this.M && ((alVar2 = this.f22491u) == al.DRIVE || alVar2 == al.TWO_WHEELER)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = this.U;
                if (z11) {
                    if (z11 && !z10) {
                        hVar = this.f22486p;
                        if (hVar != null) {
                            hVar.f23064a.unregisterListener(hVar);
                        }
                        this.U = false;
                    }
                } else if (z10) {
                    hVar2 = this.f22486p;
                    if (hVar2 != null) {
                        aVar2 = (com.google.android.libraries.navigation.internal.kc.a) this.I.a();
                        hVar2.f23066c = aVar2;
                        if (hVar2.f23065b == null) {
                            ao.a(aVar2, 13, false);
                        } else {
                            ao.a(aVar2, 13, hVar2.f23064a.registerListener(hVar2, hVar2.f23065b, PlaybackException.CUSTOM_ERROR_CODE_BASE, new Handler()));
                        }
                    }
                    this.U = true;
                } else {
                    z10 = false;
                    if (z11) {
                        hVar = this.f22486p;
                        if (hVar != null) {
                            hVar.f23064a.unregisterListener(hVar);
                        }
                        this.U = false;
                    }
                }
                if (!this.f22492v && z6 && zE && this.f22491u == al.DRIVE) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z13 = this.X;
                if (z13) {
                    if (z13 && !z12) {
                        this.X = false;
                    }
                } else if (z12) {
                    this.X = true;
                } else {
                    z12 = false;
                    if (z13) {
                        this.X = false;
                    }
                }
                if (!z6 && zE && ((alVar = this.f22491u) == al.DRIVE || alVar == al.TWO_WHEELER)) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = this.V;
                if (z15) {
                    if (z15 && !z14) {
                        int i113 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                        kVar = this.f22485o;
                        if (kVar != null) {
                            kVar.c();
                        }
                        this.V = false;
                    }
                } else if (z14) {
                    int i114 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                    kVar2 = this.f22485o;
                    if (kVar2 != null) {
                        kVar2.b((com.google.android.libraries.navigation.internal.kc.a) this.I.a());
                    }
                    this.V = true;
                } else {
                    z14 = false;
                    if (z15) {
                        int i115 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                        kVar = this.f22485o;
                        if (kVar != null) {
                            kVar.c();
                        }
                        this.V = false;
                    }
                }
                if (k()) {
                    this.f22477g.m(y.bh);
                    this.f22481k.a();
                }
            }
            pVar.f22529d = false;
            z6 = false;
            if (z6) {
                z7 = false;
            } else {
                z7 = false;
            }
            if (!z7) {
                if (this.N) {
                    int i24 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                    aVar = this.H;
                    if (aVar != null) {
                        ((com.google.android.libraries.navigation.internal.dd.k) aVar.a()).b();
                        this.N = false;
                    }
                }
            } else if (this.N) {
                int i25 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                aVar = this.H;
                if (aVar != null) {
                    ((com.google.android.libraries.navigation.internal.dd.k) aVar.a()).b();
                    this.N = false;
                }
            }
            ac acVar5 = null;
            if (!z6) {
                if (this.O) {
                    int i116 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                    akVar = this.f22479i;
                    if (akVar != null) {
                        akVar.f2475p.execute(new Runnable() { // from class: com.google.android.apps.gmm.location.navigation.ad
                            @Override // java.lang.Runnable
                            public final void run() {
                                com.google.android.libraries.navigation.internal.io.ap apVar = com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER;
                                apVar.f();
                                ak akVar4 = akVar;
                                if (akVar4.D) {
                                    return;
                                }
                                akVar4.D = true;
                                com.google.android.libraries.navigation.internal.dk.d dVar = akVar4.M;
                                apVar.f();
                                if (dVar.f22768b != akVar4) {
                                    com.google.android.libraries.navigation.internal.ye.h hVar3 = (com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.dk.d.f22767a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(311);
                                    Object obj = dVar.f22768b;
                                    if (obj == null) {
                                        obj = BuildConfig.TRAVIS;
                                    }
                                    hVar3.x("Invalid unsubscription current:%s unsubscribed:%s", obj, akVar4);
                                }
                                dVar.f22768b = null;
                                akVar4.f2470k.b(akVar4.N);
                                akVar4.f2471l.d(akVar4.O);
                                akVar4.F.cancel(false);
                                m mVar = akVar4.f2464e;
                                mVar.f2668a = -1L;
                                mVar.f2669b = 0.0d;
                                akVar4.f2463d.a();
                                akVar4.f2465f.e(null);
                                akVar4.f2480u.a(null);
                                akVar4.f2472m.e(akVar4.f2480u);
                                akVar4.f2481v.d(null);
                                akVar4.f2472m.e(akVar4.f2481v);
                                akVar4.f2482w.a(null);
                                akVar4.f2472m.e(akVar4.f2482w);
                                akVar4.f2483x.a(null);
                                akVar4.f2472m.e(akVar4.f2483x);
                                akVar4.f2484y.a(null);
                                akVar4.f2472m.e(akVar4.f2484y);
                                akVar4.f2485z.h(null);
                                akVar4.f2472m.e(akVar4.f2461b);
                                akVar4.f2472m.e(akVar4.f2463d);
                                akVar4.f2472m.e(akVar4.f2465f);
                                akVar4.f2465f.a();
                                akVar4.f2472m.e(akVar4.f2485z);
                                akVar4.f2485z.g();
                                akVar4.f2472m.e(akVar4);
                                bt btVar = akVar4.f2476q;
                                if (btVar != null) {
                                    btVar.b();
                                    bt btVar2 = akVar4.f2476q;
                                    com.google.android.libraries.navigation.internal.ir.e eVar = akVar4.f2472m;
                                    apVar.f();
                                    if (btVar2.f2597i != null) {
                                        eVar.e(btVar2);
                                        btVar2.f2593e.d(btVar2.f2596h);
                                        btVar2.f2594f.b(btVar2.f2596h);
                                        btVar2.f2597i.a();
                                    }
                                }
                                akVar4.f2466g.j(akVar4.f2477r, false, false);
                                akVar4.e(false, true, false);
                                akVar4.f2478s = false;
                            }
                        });
                    }
                    acVar = this.f22482l;
                    if (acVar != null) {
                        acVar.e();
                        this.f22482l = null;
                    }
                    this.O = false;
                    ((com.google.android.libraries.navigation.internal.gc.e) this.f22476f.a()).b(false);
                }
            } else if (this.O) {
                int i117 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                akVar = this.f22479i;
                if (akVar != null) {
                    akVar.f2475p.execute(new Runnable() { // from class: com.google.android.apps.gmm.location.navigation.ad
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.google.android.libraries.navigation.internal.io.ap apVar = com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER;
                            apVar.f();
                            ak akVar4 = akVar;
                            if (akVar4.D) {
                                return;
                            }
                            akVar4.D = true;
                            com.google.android.libraries.navigation.internal.dk.d dVar = akVar4.M;
                            apVar.f();
                            if (dVar.f22768b != akVar4) {
                                com.google.android.libraries.navigation.internal.ye.h hVar3 = (com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.dk.d.f22767a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(311);
                                Object obj = dVar.f22768b;
                                if (obj == null) {
                                    obj = BuildConfig.TRAVIS;
                                }
                                hVar3.x("Invalid unsubscription current:%s unsubscribed:%s", obj, akVar4);
                            }
                            dVar.f22768b = null;
                            akVar4.f2470k.b(akVar4.N);
                            akVar4.f2471l.d(akVar4.O);
                            akVar4.F.cancel(false);
                            m mVar = akVar4.f2464e;
                            mVar.f2668a = -1L;
                            mVar.f2669b = 0.0d;
                            akVar4.f2463d.a();
                            akVar4.f2465f.e(null);
                            akVar4.f2480u.a(null);
                            akVar4.f2472m.e(akVar4.f2480u);
                            akVar4.f2481v.d(null);
                            akVar4.f2472m.e(akVar4.f2481v);
                            akVar4.f2482w.a(null);
                            akVar4.f2472m.e(akVar4.f2482w);
                            akVar4.f2483x.a(null);
                            akVar4.f2472m.e(akVar4.f2483x);
                            akVar4.f2484y.a(null);
                            akVar4.f2472m.e(akVar4.f2484y);
                            akVar4.f2485z.h(null);
                            akVar4.f2472m.e(akVar4.f2461b);
                            akVar4.f2472m.e(akVar4.f2463d);
                            akVar4.f2472m.e(akVar4.f2465f);
                            akVar4.f2465f.a();
                            akVar4.f2472m.e(akVar4.f2485z);
                            akVar4.f2485z.g();
                            akVar4.f2472m.e(akVar4);
                            bt btVar = akVar4.f2476q;
                            if (btVar != null) {
                                btVar.b();
                                bt btVar2 = akVar4.f2476q;
                                com.google.android.libraries.navigation.internal.ir.e eVar = akVar4.f2472m;
                                apVar.f();
                                if (btVar2.f2597i != null) {
                                    eVar.e(btVar2);
                                    btVar2.f2593e.d(btVar2.f2596h);
                                    btVar2.f2594f.b(btVar2.f2596h);
                                    btVar2.f2597i.a();
                                }
                            }
                            akVar4.f2466g.j(akVar4.f2477r, false, false);
                            akVar4.e(false, true, false);
                            akVar4.f2478s = false;
                        }
                    });
                }
                acVar = this.f22482l;
                if (acVar != null) {
                    acVar.e();
                    this.f22482l = null;
                }
                this.O = false;
                ((com.google.android.libraries.navigation.internal.gc.e) this.f22476f.a()).b(false);
            }
            if (!z6) {
                if (this.f22489s) {
                    int i118 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                    amVar = this.f22483m;
                    if (amVar != null) {
                        ap.LOCATION_SENSORS.f();
                        amVar.f23005e = false;
                        amVar.f23006f.cancel(false);
                        amVar.f23001a.c();
                        this.f22489s = false;
                    }
                }
            } else if (this.f22489s) {
                int i119 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                amVar = this.f22483m;
                if (amVar != null) {
                    ap.LOCATION_SENSORS.f();
                    amVar.f23005e = false;
                    amVar.f23006f.cancel(false);
                    amVar.f23001a.c();
                    this.f22489s = false;
                }
            }
            if (this.P) {
                this.P = false;
            }
            if (!z6) {
                z8 = false;
            } else {
                z8 = false;
            }
            z9 = this.Q;
            if (!z9) {
                if (z9) {
                    int i1110 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                    afVar = this.f22484n;
                    if (afVar != null) {
                        afVar.a();
                    }
                    this.Q = false;
                }
            } else if (z9) {
                int i1111 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                afVar = this.f22484n;
                if (afVar != null) {
                    afVar.a();
                }
                this.Q = false;
            }
            if (!z6) {
                z10 = false;
            } else {
                z10 = false;
            }
            z11 = this.U;
            if (z11) {
                if (z11) {
                    hVar = this.f22486p;
                    if (hVar != null) {
                        hVar.f23064a.unregisterListener(hVar);
                    }
                    this.U = false;
                }
            } else if (z10) {
                hVar2 = this.f22486p;
                if (hVar2 != null) {
                    aVar2 = (com.google.android.libraries.navigation.internal.kc.a) this.I.a();
                    hVar2.f23066c = aVar2;
                    if (hVar2.f23065b == null) {
                        ao.a(aVar2, 13, false);
                    } else {
                        ao.a(aVar2, 13, hVar2.f23064a.registerListener(hVar2, hVar2.f23065b, PlaybackException.CUSTOM_ERROR_CODE_BASE, new Handler()));
                    }
                }
                this.U = true;
            } else {
                z10 = false;
                if (z11) {
                    hVar = this.f22486p;
                    if (hVar != null) {
                        hVar.f23064a.unregisterListener(hVar);
                    }
                    this.U = false;
                }
            }
            if (!this.f22492v) {
                z12 = false;
            } else {
                z12 = false;
            }
            z13 = this.X;
            if (z13) {
                if (z13) {
                    this.X = false;
                }
            } else if (z12) {
                this.X = true;
            } else {
                z12 = false;
                if (z13) {
                    this.X = false;
                }
            }
            if (!z6) {
                z14 = false;
            } else {
                z14 = false;
            }
            z15 = this.V;
            if (z15) {
                if (z15) {
                    int i1112 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                    kVar = this.f22485o;
                    if (kVar != null) {
                        kVar.c();
                    }
                    this.V = false;
                }
            } else if (z14) {
                int i1113 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                kVar2 = this.f22485o;
                if (kVar2 != null) {
                    kVar2.b((com.google.android.libraries.navigation.internal.kc.a) this.I.a());
                }
                this.V = true;
            } else {
                z14 = false;
                if (z15) {
                    int i1114 = com.google.android.libraries.navigation.internal.kd.l.f27522a;
                    kVar = this.f22485o;
                    if (kVar != null) {
                        kVar.c();
                    }
                    this.V = false;
                }
            }
            if (k()) {
                this.f22477g.m(y.bh);
                this.f22481k.a();
            }
        }
    }

    public final void j() {
        this.f22473c.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.de.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f22460a.i();
            }
        });
    }

    public final boolean k() {
        return this.f22496z.b();
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarE = com.google.android.libraries.navigation.internal.ya.al.b(this).e("isActivityAttached", this.L).e("isEnabled()", k());
        akVarE.g("currentTravelMode", this.f22491u);
        com.google.android.libraries.navigation.internal.ya.ak akVarE2 = akVarE.e("isTransitGuiding", false).e("isCarConnected", false).e("isSemanticLocationScanningStarted", false);
        akVarE2.g("genericClientCount", this.Y);
        com.google.android.libraries.navigation.internal.ya.ak akVarE3 = akVarE2.e("areLocationSensorsStarted", this.O).e("areInertialSensorsStarted", this.Q).e("inertialSensorsWorking", this.R).e("isCarBearingEventPosterStarted", false).e("areBleBeaconSensorsStarted", this.V).e("isPressureSensorStarted", this.U);
        akVarE3.g("lastLocation", this.f22495y);
        return akVarE3.toString();
    }
}

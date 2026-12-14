package com.google.android.apps.gmm.location.navigation;

import android.app.ActivityManager;
import android.content.Context;
import android.location.Location;
import android.os.Handler;
import android.os.Looper;
import androidx.tracing.Trace;
import androidx.work.WorkRequest;
import com.google.android.libraries.navigation.environment.cp;
import com.google.android.libraries.navigation.environment.cz;
import com.google.android.libraries.navigation.internal.afa.er;
import java.math.RoundingMode;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes3.dex */
public class ak implements bf, com.google.android.libraries.navigation.internal.dk.c {
    private static final com.google.android.libraries.navigation.internal.ye.j S = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.apps.gmm.location.navigation.ak");
    private static final com.google.android.libraries.navigation.internal.acv.al T = com.google.android.libraries.navigation.internal.acv.al.WALK;
    an A;
    public volatile boolean C;
    long E;
    public Location G;
    public com.google.android.libraries.navigation.internal.di.o H;
    public com.google.android.libraries.navigation.internal.di.o I;
    public final com.google.android.libraries.navigation.internal.dk.d M;
    public final ah N;
    public final ag O;
    public final com.google.android.libraries.navigation.internal.aff.a P;
    public com.google.android.libraries.navigation.internal.abt.ax Q;
    public final cz R;
    private long U;
    private er V;
    private long W;
    private final be X;
    private final bq Y;
    private final ai Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2460a;
    private final aj aa;
    private final com.google.android.libraries.navigation.internal.rh.b ab;
    private final k ac;
    private com.google.android.libraries.navigation.internal.p002do.ab ad;
    private boolean ae;
    private com.google.android.libraries.navigation.internal.dd.d af;
    private int ag;
    private long ah;
    private com.google.android.libraries.navigation.internal.di.o aj;
    private boolean ak;
    private final SecureRandom al;
    private long am;
    private com.google.android.libraries.navigation.internal.yu.d an;
    private final cp ao;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final aq f2461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final cb f2462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final bm f2463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f2464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f2465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final x f2466g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final bh f2467h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kc.a f2468i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f2469j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.rc.n f2470k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.rc.f f2471l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f2472m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.b f2473n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gk.d f2474o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ze.bl f2475p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final bt f2476q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.bs.be f2479t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final b f2480u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final n f2481v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final cc f2482w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final e f2483x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final i f2484y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final r f2485z;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acv.al f2477r = T;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2478s = false;
    public long B = -4611686018427387904L;
    public boolean D = true;
    public Future F = com.google.android.libraries.navigation.internal.ze.ax.e();
    private long ai = -3000;
    public final boolean J = false;
    public final List K = new ArrayList();
    public boolean L = false;

    public ak(Context context, com.google.android.libraries.navigation.internal.aff.a aVar, ai aiVar, aj ajVar, com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.ya.an anVar, com.google.android.libraries.navigation.internal.rc.n nVar, com.google.android.libraries.navigation.internal.rc.f fVar, cp cpVar, com.google.android.libraries.navigation.internal.rh.b bVar, com.google.android.libraries.navigation.internal.rh.d dVar2, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.ir.b bVar2, com.google.android.libraries.navigation.internal.mb.b bVar3, com.google.android.libraries.navigation.internal.ze.bl blVar, Executor executor, Looper looper, Executor executor2, com.google.android.libraries.navigation.internal.kc.a aVar2, com.google.android.libraries.navigation.internal.ya.an anVar2, com.google.android.libraries.navigation.internal.hc.p pVar, com.google.android.libraries.navigation.internal.hi.d dVar3, com.google.android.libraries.navigation.internal.gf.a aVar3, cz czVar, com.google.android.libraries.navigation.internal.dk.d dVar4) {
        this.C = true;
        SecureRandom secureRandom = new SecureRandom();
        this.al = secureRandom;
        this.am = 0L;
        this.Q = (com.google.android.libraries.navigation.internal.abt.ax) com.google.android.libraries.navigation.internal.abt.ay.f10952a.q();
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("LocationPipeline - constructor");
        try {
            this.Z = aiVar;
            this.f2460a = context;
            this.P = aVar;
            this.aa = ajVar;
            this.f2470k = nVar;
            this.f2471l = fVar;
            this.ao = cpVar;
            this.ab = bVar;
            this.f2472m = eVar;
            this.f2473n = bVar2;
            this.f2474o = dVar;
            this.f2475p = blVar;
            this.f2468i = aVar2;
            this.f2469j = bVar3;
            this.f2480u = new b();
            this.R = czVar;
            this.M = dVar4;
            k kVar = new k(dVar.b().f25036a.aM ? secureRandom.nextLong() : 0L);
            this.ac = kVar;
            bt btVar = (bt) anVar2.f();
            this.f2476q = btVar;
            this.N = new ah(this);
            this.O = new ag(this);
            if (pVar != null) {
                this.f2462c = new cb(context, dVar3, pVar, executor2);
            } else {
                this.f2462c = null;
            }
            this.f2463d = new bm(bVar3, aVar2, kVar);
            this.f2464e = new m(bVar3);
            this.f2465f = new g(bVar3, aVar2, kVar);
            this.f2461b = new aq(bVar3);
            this.X = new be(aVar2);
            this.Y = new bq(bVar3);
            this.f2467h = new bh();
            this.C = l.a(context);
            this.f2466g = new u(bVar3, aVar2, eVar, btVar, dVar, new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.apps.gmm.location.navigation.ae
                @Override // com.google.android.libraries.navigation.internal.ya.br
                public final Object a() {
                    return com.google.android.libraries.navigation.internal.abt.p.f11092a;
                }
            }, nVar, Locale.getDefault().toLanguageTag(), aVar3.a(), bVar2, blVar, cpVar, dVar2, executor, kVar, anVar);
            this.U = com.google.android.libraries.navigation.internal.yy.b.c(kVar.a("location_pipeline_gps_timeout_ms", 1300.0d, 50.0d), RoundingMode.HALF_EVEN);
            this.f2481v = new n(bVar3);
            this.f2482w = new cc(bVar3, eVar, aVar2);
            this.f2483x = new e(bVar3);
            this.f2484y = new i(bVar3);
            this.f2485z = new r(bVar3, eVar, bVar2, aVar2, dVar);
            try {
                context.getContentResolver().registerContentObserver(l.f2667a, true, new af(this, new Handler(looper), context));
            } catch (RuntimeException unused) {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(200)).p("Failed to register a content observer for 'Use My Location' setting");
            }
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

    /* JADX WARN: Code duplicated, block: B:100:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:103:0x0205 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:107:0x0210  */
    /* JADX WARN: Code duplicated, block: B:110:0x0218  */
    /* JADX WARN: Code duplicated, block: B:125:0x0249  */
    /* JADX WARN: Code duplicated, block: B:129:0x0262  */
    /* JADX WARN: Code duplicated, block: B:130:0x0269  */
    /* JADX WARN: Code duplicated, block: B:133:0x026e  */
    /* JADX WARN: Code duplicated, block: B:136:0x0278  */
    /* JADX WARN: Code duplicated, block: B:142:0x0292  */
    /* JADX WARN: Code duplicated, block: B:143:0x0294  */
    /* JADX WARN: Code duplicated, block: B:145:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:151:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:53:0x0115  */
    /* JADX WARN: Code duplicated, block: B:60:0x0143  */
    /* JADX WARN: Code duplicated, block: B:62:0x0164  */
    /* JADX WARN: Code duplicated, block: B:63:0x0167  */
    /* JADX WARN: Code duplicated, block: B:66:0x0178  */
    /* JADX WARN: Code duplicated, block: B:67:0x0186  */
    /* JADX WARN: Code duplicated, block: B:70:0x018d A[PHI: r0
  0x018d: PHI (r0v12 com.google.android.libraries.navigation.internal.di.n) = 
  (r0v11 com.google.android.libraries.navigation.internal.di.n)
  (r0v14 com.google.android.libraries.navigation.internal.di.n)
 binds: [B:69:0x018c, B:126:0x0251] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:71:0x0190  */
    /* JADX WARN: Code duplicated, block: B:73:0x0198  */
    /* JADX WARN: Code duplicated, block: B:76:0x019f  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:94:0x01de  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:99:0x01f4 A[DONT_INVERT] */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00fa, code lost:
    
        r4 = false;
        r0 = null;
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void n(com.google.android.libraries.navigation.internal.di.n r23, android.location.Location r24) {
        /*
            Method dump skipped, instruction units count: 1068
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.apps.gmm.location.navigation.ak.n(com.google.android.libraries.navigation.internal.di.n, android.location.Location):void");
    }

    private final boolean o(com.google.android.libraries.navigation.internal.di.n nVar) {
        if (!nVar.e().f22728b && !nVar.e().f22730d) {
            if (k()) {
                return false;
            }
            if (this.f2477r == com.google.android.libraries.navigation.internal.acv.al.TRANSIT) {
                return this.f2474o.S().f17477b;
            }
        }
        return true;
    }

    public final com.google.android.libraries.navigation.internal.di.n a(long j7) {
        if (((com.google.android.libraries.navigation.internal.abt.ay) this.Q.f15117b).f10954b.size() > 0) {
            this.f2466g.b((com.google.android.libraries.navigation.internal.abt.ay) this.Q.v());
            this.Q = (com.google.android.libraries.navigation.internal.abt.ax) com.google.android.libraries.navigation.internal.abt.ay.f10952a.q();
        }
        long jMax = Math.max(this.am, j7);
        com.google.android.libraries.navigation.internal.di.n nVarA = this.f2466g.a(jMax);
        this.am = jMax;
        if (nVarA == null) {
            return null;
        }
        return nVarA;
    }

    @Override // com.google.android.apps.gmm.location.navigation.bf
    public final void b(com.google.android.libraries.navigation.internal.abt.aw awVar) {
        com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER.f();
        this.Q.d(awVar);
    }

    public final void c() {
        aq aqVar = this.f2461b;
        com.google.android.libraries.navigation.internal.p002do.ab abVar = (aqVar.b("Car-GPS") && aqVar.b("Any GPS")) ? com.google.android.libraries.navigation.internal.p002do.ab.GPS_AND_NETWORK : com.google.android.libraries.navigation.internal.p002do.ab.GPS;
        if (this.ad != abVar) {
            this.ad = abVar;
            this.aa.h(abVar);
        }
    }

    public final void d(com.google.android.libraries.navigation.internal.di.n nVar) {
        if (this.f2469j.c() < this.ai + 3000) {
            nVar.f22697t = true;
        }
        com.google.android.libraries.navigation.internal.di.o oVarC = nVar.c();
        if (oVarC.f22717o) {
            com.google.android.libraries.navigation.internal.kb.j jVar = (com.google.android.libraries.navigation.internal.kb.j) this.f2468i.a(com.google.android.libraries.navigation.internal.kd.ag.f27342l);
            int i7 = com.google.android.libraries.navigation.internal.abt.ak.f10910s;
            int i8 = i7 - 1;
            if (i7 == 0) {
                throw null;
            }
            jVar.b(i8);
        }
        if (oVarC.o().b()) {
            this.an = oVarC.o().f22620x;
        }
        bt btVar = this.f2476q;
        if (btVar != null) {
            btVar.c();
        }
        com.google.android.libraries.navigation.internal.di.o oVar = this.aj;
        if (oVar == null) {
            this.aj = oVarC;
        } else if (oVar.q().l(oVarC.q()) > 500.0f) {
            this.ak = true;
        }
        if (oVarC.C() && oVarC.s() && oVarC.f22706d < 50.0f) {
            this.B = this.f2469j.f().toMillis();
        }
        this.Z.g(oVarC);
        this.f2466g.d(oVarC.k());
    }

    public final void e(boolean z6, boolean z7, boolean z8) {
        com.google.android.libraries.navigation.internal.dd.d dVar = this.af;
        com.google.android.libraries.navigation.internal.dd.d dVar2 = (dVar != null && dVar.f22431a == z6 && dVar.f22432b == z7 && dVar.f22433c == z8) ? dVar : new com.google.android.libraries.navigation.internal.dd.d(z6, z7, z8);
        if (dVar2 != dVar) {
            this.af = dVar2;
            this.f2472m.a(dVar2);
        }
    }

    public final void f(Location location) {
        n(com.google.android.libraries.navigation.internal.di.q.b(location), location);
    }

    public final void g(com.google.android.libraries.navigation.internal.di.n nVar) {
        be beVar = this.X;
        com.google.android.libraries.navigation.internal.di.o oVar = beVar.f2569b;
        beVar.f2569b = nVar.c();
        if (oVar != null && !nVar.n() && oVar.s() && oVar.f22706d > 0.0f && nVar.i() && nVar.f22681d > 0.0f) {
            float fL = oVar.q().l(nVar.h());
            float fA = (nVar.a() - oVar.k()) / 1000.0f;
            if (fA > 0.0f && fA < 2.0f) {
                com.google.android.libraries.navigation.internal.di.m mVar = new com.google.android.libraries.navigation.internal.di.m(fL / fA, (oVar.f22706d + nVar.f22681d) / fA);
                if (oVar.y()) {
                    com.google.android.libraries.navigation.internal.di.m mVar2 = new com.google.android.libraries.navigation.internal.di.m(oVar.f22708f, (com.google.android.libraries.navigation.internal.dj.a.f22760d.f22677b * ((double) fA)) + 1.0d);
                    double d7 = mVar2.f22677b;
                    double d8 = mVar.f22677b;
                    double d9 = mVar2.f22676a;
                    double d10 = d8 * d8;
                    double d11 = d7 * d7;
                    mVar = new com.google.android.libraries.navigation.internal.di.m(d9 + (((mVar.f22676a - d9) * d11) / (d11 + d10)), Math.sqrt(1.0d / ((1.0d / d11) + (1.0d / d10))));
                }
                double d12 = mVar.f22676a;
                double d13 = mVar.f22677b;
                if (d13 < 3.0d * d12 && d13 < 5.0d) {
                    nVar.f22686i = (float) d12;
                    ((com.google.android.libraries.navigation.internal.kb.j) beVar.f2568a.a(com.google.android.libraries.navigation.internal.kd.ag.f27341k)).b(16);
                }
            }
        }
        synchronized (this.K) {
            try {
                Iterator it = this.K.iterator();
                while (it.hasNext()) {
                    ((com.google.android.libraries.navigation.internal.dd.i) it.next()).a(nVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final void h() {
        com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER.f();
        this.F.cancel(false);
        this.F = this.f2475p.schedule(new Runnable() { // from class: com.google.android.apps.gmm.location.navigation.ac
            @Override // java.lang.Runnable
            public final void run() {
                boolean z6;
                ak akVar = this.f2454a;
                if (akVar.C) {
                    return;
                }
                com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("LocationPipeline lackOfGps");
                try {
                    bt btVar = akVar.f2476q;
                    if (btVar != null) {
                        btVar.e();
                    }
                    try {
                        Context context = akVar.f2460a;
                        z6 = !com.google.android.libraries.navigation.internal.hp.q.c(context, (ActivityManager) context.getSystemService(EasyDriveProp.ACTIVITY));
                    } catch (com.google.android.libraries.navigation.internal.hp.p unused) {
                        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(235)).p("Can't check for foreground process status.");
                        z6 = false;
                    }
                    akVar.f2473n.c(new com.google.android.libraries.navigation.internal.p002do.y(z6));
                    if (akVar.f2466g.h()) {
                        long jC = akVar.f2469j.c();
                        n nVar = akVar.f2481v;
                        com.google.android.libraries.navigation.internal.io.ap apVar = com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER;
                        apVar.f();
                        long jC2 = nVar.f2672a.c();
                        apVar.f();
                        if (n.e(jC2, nVar.f2675d) && n.e(jC2, nVar.f2676e) && n.e(jC2, -5000L)) {
                            apVar.f();
                            nVar.a(jC2, 0, Double.NaN);
                        }
                        com.google.android.libraries.navigation.internal.kc.a aVar = akVar.f2468i;
                        com.google.android.libraries.navigation.internal.kd.y yVar = com.google.android.libraries.navigation.internal.kd.ag.f27342l;
                        com.google.android.libraries.navigation.internal.kb.j jVar = (com.google.android.libraries.navigation.internal.kb.j) aVar.a(yVar);
                        int i7 = com.google.android.libraries.navigation.internal.abt.ak.f10900i;
                        int i8 = i7 - 1;
                        if (i7 == 0) {
                            throw null;
                        }
                        jVar.b(i8);
                        if (z6) {
                            com.google.android.libraries.navigation.internal.kb.j jVar2 = (com.google.android.libraries.navigation.internal.kb.j) akVar.f2468i.a(yVar);
                            int i9 = com.google.android.libraries.navigation.internal.abt.ak.f10901j;
                            int i10 = i9 - 1;
                            if (i9 == 0) {
                                throw null;
                            }
                            jVar2.b(i10);
                        }
                        com.google.android.libraries.navigation.internal.di.n nVarA = akVar.a(jC);
                        if (nVarA != null) {
                            akVar.I = nVarA.c();
                            nVarA.y(null);
                            akVar.d(nVarA);
                            akVar.G = null;
                        } else {
                            com.google.android.libraries.navigation.internal.di.o oVar = akVar.I;
                            if (oVar != null && !com.google.android.libraries.navigation.internal.di.ap.c(oVar, akVar.f2469j)) {
                                akVar.d(com.google.android.libraries.navigation.internal.di.o.m(akVar.I));
                                akVar.G = null;
                            }
                        }
                    }
                    Location location = akVar.G;
                    if (location != null) {
                        com.google.android.libraries.navigation.internal.di.n nVarB = com.google.android.libraries.navigation.internal.di.q.b(location);
                        cb cbVar = akVar.f2462c;
                        if (cbVar != null) {
                            cbVar.a(nVarB);
                        }
                        if (akVar.f2466g.h()) {
                            bh bhVar = akVar.f2467h;
                            if (!nVarB.g().f22598b && !nVarB.j() && bhVar.f2571b) {
                                nVarB.f22684g = bhVar.f2570a;
                            }
                            if (nVarB.j()) {
                                bhVar.f2570a = nVarB.f22684g;
                                bhVar.f2571b = true;
                            }
                            if (akVar.k() && nVarB.j() && (!nVarB.n() || !com.google.android.libraries.navigation.internal.di.o.D(nVarB.j(), nVarB.f22686i, nVarB.g().f22598b))) {
                                nVarB.p();
                            }
                        } else {
                            akVar.g(nVarB);
                        }
                        Location location2 = akVar.G;
                        nVarB.y(location2 != null ? com.google.android.libraries.navigation.internal.di.q.c(location2) : null);
                        akVar.d(nVarB);
                        akVar.G = null;
                    }
                    akVar.h();
                    akVar.i();
                    akVar.c();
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
        }, this.U, TimeUnit.MILLISECONDS);
    }

    public final void i() {
        long millis = this.f2469j.f().toMillis() - this.B;
        boolean z6 = this.ae;
        boolean z7 = millis >= WorkRequest.MIN_BACKOFF_MILLIS;
        if (!z6) {
            z7 = this.ak;
        }
        com.google.android.libraries.navigation.internal.di.o oVar = this.I;
        e(millis < 60000, z7, oVar != null && oVar.o().d());
    }

    public final void j() {
        com.google.android.libraries.navigation.internal.bs.be beVar;
        com.google.android.libraries.navigation.internal.di.o oVar;
        com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER.f();
        if (this.D) {
            return;
        }
        if (!this.f2478s) {
            if (this.f2466g.h()) {
                this.f2466g.j(this.f2477r, false, false);
                this.V = null;
                this.W = -1L;
                bt btVar = this.f2476q;
                if (btVar != null) {
                    btVar.b();
                    return;
                }
                return;
            }
            return;
        }
        com.google.android.libraries.navigation.internal.mb.b bVar = this.f2469j;
        x xVar = this.f2466g;
        long jC = bVar.c();
        if (!xVar.h()) {
            this.ae = false;
            this.ak = false;
            this.aj = null;
        }
        if (this.f2466g.j(this.f2477r, true, false) && (oVar = this.H) != null) {
            com.google.android.libraries.navigation.internal.di.n nVarM = com.google.android.libraries.navigation.internal.di.o.m(oVar);
            bg.a(nVarM, o(nVarM), this.f2477r, this.Q);
        }
        if (!this.f2466g.h() || (beVar = this.f2479t) == null) {
            return;
        }
        this.f2466g.g(jC, beVar);
        this.f2479t = null;
    }

    public final boolean k() {
        return u.i(this.f2477r);
    }

    @Override // com.google.android.libraries.navigation.internal.dk.c
    public final void l() {
        com.google.android.libraries.navigation.internal.io.ap apVar = com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER;
        apVar.f();
        apVar.f();
        cc ccVar = this.f2482w;
        ccVar.f2636h = new an(ccVar.f2630b, 24);
        this.A = new an(this.f2468i, 26);
    }

    @Override // com.google.android.libraries.navigation.internal.dk.c
    public final void m() {
        com.google.android.libraries.navigation.internal.io.ap apVar = com.google.android.libraries.navigation.internal.io.ap.LOCATION_DISPATCHER;
        apVar.f();
        apVar.f();
        cc ccVar = this.f2482w;
        an anVar = ccVar.f2636h;
        if (anVar != null) {
            anVar.a();
            ccVar.f2636h = null;
        }
        an anVar2 = this.A;
        if (anVar2 != null) {
            anVar2.a();
            this.A = null;
        }
        com.google.android.libraries.navigation.internal.yu.d dVar = this.an;
        if (dVar != null) {
            com.google.android.libraries.navigation.internal.kb.k kVar = (com.google.android.libraries.navigation.internal.kb.k) this.f2468i.a(com.google.android.libraries.navigation.internal.kd.ag.f27344n);
            Iterator it = dVar.f41231b.iterator();
            while (it.hasNext()) {
                kVar.a(((Long) it.next()).longValue());
            }
            com.google.android.libraries.navigation.internal.kb.k kVar2 = (com.google.android.libraries.navigation.internal.kb.k) this.f2468i.a(com.google.android.libraries.navigation.internal.kd.ag.f27345o);
            Iterator it2 = dVar.f41232c.iterator();
            while (it2.hasNext()) {
                kVar2.a(((Long) it2.next()).longValue());
            }
            this.an = null;
        }
    }
}

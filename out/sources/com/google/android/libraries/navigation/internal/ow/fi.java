package com.google.android.libraries.navigation.internal.ow;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ConfigurationInfo;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.yc.nj;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes4.dex */
public class fi implements SharedPreferences.OnSharedPreferenceChangeListener, com.google.android.libraries.navigation.internal.ps.u, com.google.android.libraries.navigation.internal.no.e, com.google.android.libraries.navigation.internal.ps.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f30730a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ow.fi");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.yc.fu f30731t = com.google.android.libraries.navigation.internal.yc.fu.r(com.google.android.libraries.navigation.internal.np.h.f29429a, com.google.android.libraries.navigation.internal.np.h.f29431c, com.google.android.libraries.navigation.internal.np.h.f29430b, com.google.android.libraries.navigation.internal.np.h.f29436h);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.acg.an f30732u = com.google.android.libraries.navigation.internal.acg.an.GMM_VECTOR_BASE;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ya.as f30733v = new com.google.android.libraries.navigation.internal.ya.as() { // from class: com.google.android.libraries.navigation.internal.ow.ed
        @Override // com.google.android.libraries.navigation.internal.ya.as
        public final boolean a(Object obj) {
            return fi.af((com.google.android.libraries.navigation.internal.ace.ed) obj);
        }
    };
    private final boolean G;
    private final com.google.android.libraries.navigation.internal.pz.al H;
    private com.google.android.libraries.navigation.internal.og.a K;
    private com.google.android.libraries.navigation.internal.oj.b L;
    private final com.google.android.libraries.navigation.internal.pl.y M;
    private final com.google.android.libraries.geo.mapcore.api.model.ax N;
    private final Resources O;
    private final com.google.android.libraries.navigation.internal.ir.e P;
    private final com.google.android.libraries.navigation.internal.oq.s Q;
    private final com.google.android.libraries.navigation.internal.hi.d R;
    private final com.google.android.libraries.navigation.internal.qh.h S;
    private final Executor T;
    private final com.google.android.libraries.navigation.internal.qd.ce U;
    private final com.google.android.libraries.geo.mapcore.renderer.ax V;
    private final gn W;
    private com.google.android.libraries.navigation.internal.fz.h X;
    private final com.google.android.libraries.navigation.internal.qw.i Y;
    private final e Z;
    private final com.google.android.libraries.navigation.internal.pa.b aA;
    private final bt aB;
    private final com.google.android.libraries.navigation.internal.ps.cm aC;
    private final com.google.android.libraries.geo.mapcore.api.model.m aD;
    private final com.google.android.libraries.navigation.internal.dq.c aE;
    private final com.google.android.libraries.navigation.internal.nh.t aF;
    private final com.google.android.libraries.navigation.internal.nh.t aG;
    private volatile com.google.android.libraries.navigation.internal.no.d aH;
    private volatile com.google.android.libraries.navigation.internal.kb.d aI;
    private final en aJ;
    private final dp aa;
    private final di ab;
    private final he ac;
    private final bx ad;
    private final com.google.android.libraries.navigation.internal.pt.m ae;
    private final dq af;
    private com.google.android.libraries.navigation.internal.pl.x ai;
    private final Object aj;
    private ep ak;
    private ep al;
    private com.google.android.libraries.navigation.internal.pl.x am;
    private final Object an;
    private com.google.android.libraries.navigation.internal.pl.x ao;
    private final Object ap;
    private com.google.android.libraries.navigation.internal.pl.x aq;
    private boolean ar;
    private boolean as;
    private final AtomicBoolean at;
    private final AtomicBoolean au;
    private final Context av;
    private final com.google.android.libraries.navigation.internal.qj.a aw;
    private final com.google.android.libraries.navigation.internal.aff.a ax;
    private final com.google.android.libraries.navigation.internal.aff.a ay;
    private final com.google.android.libraries.navigation.internal.pa.h az;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kc.b f30734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.oj.t f30735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f30736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ok.f f30737e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pf.bk f30738f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.geo.mapcore.renderer.bg f30739g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ps.x f30740h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ze.bl f30741i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.np.r f30742j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dt f30744l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pa.y f30745m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f30746n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.kb.l f30747o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final fg f30748p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pl.k f30749q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final eq f30750r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.pu.a f30751s;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f30752w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f30754y;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f30753x = true;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f30755z = false;
    private boolean A = false;
    private boolean B = false;
    private boolean C = false;
    private com.google.android.libraries.navigation.internal.pz.e D = null;
    private final AtomicBoolean E = new AtomicBoolean(false);
    private final AtomicBoolean F = new AtomicBoolean(false);
    private final Set I = new HashSet();
    private final List J = new ArrayList();
    private final Map ag = new HashMap();
    private final Map ah = new EnumMap(com.google.android.libraries.navigation.internal.np.h.class);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Map f30743k = new EnumMap(com.google.android.libraries.navigation.internal.acg.an.class);

    public fi(String str, bx bxVar, gn gnVar, com.google.android.libraries.geo.mapcore.renderer.ax axVar, com.google.android.libraries.navigation.internal.pa.y yVar, com.google.android.libraries.navigation.internal.oj.t tVar, com.google.android.libraries.navigation.internal.pz.al alVar, Context context, com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.geo.mapcore.api.model.m mVar, com.google.android.libraries.navigation.internal.pl.k kVar, com.google.android.libraries.navigation.internal.ok.f fVar, bt btVar, dt dtVar, com.google.android.libraries.navigation.internal.pf.bk bkVar, com.google.android.libraries.navigation.internal.pl.y yVar2, com.google.android.libraries.geo.mapcore.api.model.ax axVar2, he heVar, di diVar, dp dpVar, e eVar, com.google.android.libraries.navigation.internal.pf.cb cbVar, com.google.android.libraries.navigation.internal.gb.f fVar2, com.google.android.libraries.navigation.internal.kc.b bVar, com.google.android.libraries.navigation.internal.ir.e eVar2, com.google.android.libraries.navigation.internal.oq.s sVar, com.google.android.libraries.navigation.internal.ps.x xVar, com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.qh.h hVar, com.google.android.libraries.navigation.internal.qj.a aVar3, Executor executor, com.google.android.libraries.navigation.internal.ze.bl blVar, com.google.android.libraries.navigation.internal.qd.ce ceVar, com.google.android.libraries.navigation.internal.ps.cm cmVar, com.google.android.libraries.navigation.internal.pt.m mVar2, dq dqVar, com.google.android.libraries.navigation.internal.np.r rVar, com.google.android.libraries.navigation.internal.dq.c cVar, com.google.android.libraries.navigation.internal.pl.x xVar2, com.google.android.libraries.navigation.internal.pl.x xVar3, boolean z6, boolean z7, fg fgVar) {
        Object obj = new Object();
        this.aj = obj;
        this.an = new Object();
        this.ap = new Object();
        this.ar = false;
        this.at = new AtomicBoolean(false);
        new AtomicBoolean(false);
        this.au = new AtomicBoolean(false);
        this.aF = new com.google.android.libraries.navigation.internal.nh.t() { // from class: com.google.android.libraries.navigation.internal.ow.ee
            /* JADX WARN: Code duplicated, block: B:10:0x0029 A[Catch: all -> 0x0027, TryCatch #0 {all -> 0x0027, blocks: (B:5:0x0007, B:7:0x0016, B:11:0x002c, B:10:0x0029), top: B:15:0x0007 }] */
            @Override // com.google.android.libraries.navigation.internal.nh.t
            public final void a(com.google.android.libraries.navigation.internal.nh.m mVar3) {
                fi fiVar = this.f30687a;
                synchronized (fiVar.f30746n) {
                    if (mVar3 != null) {
                        try {
                            Boolean bool = (Boolean) mVar3.c();
                            com.google.android.libraries.navigation.internal.ya.ar.q(bool);
                            if (bool.booleanValue()) {
                                fiVar.f30747o = ((com.google.android.libraries.navigation.internal.kb.m) fiVar.f30734b.a(com.google.android.libraries.navigation.internal.kd.aq.f27469a)).a();
                            } else {
                                fiVar.f30747o = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    } else {
                        fiVar.f30747o = null;
                    }
                }
            }
        };
        this.aG = new com.google.android.libraries.navigation.internal.nh.t() { // from class: com.google.android.libraries.navigation.internal.ow.ef
            @Override // com.google.android.libraries.navigation.internal.nh.t
            public final void a(com.google.android.libraries.navigation.internal.nh.m mVar3) {
                com.google.android.libraries.navigation.internal.kb.l lVar;
                fi fiVar = this.f30688a;
                synchronized (fiVar.f30746n) {
                    if (mVar3 != null) {
                        try {
                            Boolean bool = (Boolean) mVar3.c();
                            com.google.android.libraries.navigation.internal.ya.ar.q(bool);
                            if (bool.booleanValue() && (lVar = fiVar.f30747o) != null) {
                                lVar.a();
                                com.google.android.libraries.navigation.internal.kb.l lVar2 = fiVar.f30747o;
                                com.google.android.libraries.navigation.internal.ya.ar.q(lVar2);
                                com.google.android.libraries.navigation.internal.kq.aj ajVar = lVar2.f27315a;
                                if (ajVar != null) {
                                    ajVar.a();
                                }
                                fiVar.f30747o = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        };
        this.f30746n = new Object();
        this.f30750r = new eq(this);
        this.f30752w = str;
        this.f30734b = bVar;
        this.P = eVar2;
        this.Q = sVar;
        this.f30740h = xVar;
        this.R = dVar;
        this.S = hVar;
        this.T = executor;
        this.f30741i = blVar;
        this.U = ceVar;
        this.aC = cmVar;
        this.W = gnVar;
        this.V = axVar;
        this.f30745m = yVar;
        this.f30735c = tVar;
        this.H = alVar;
        this.av = context;
        this.aw = aVar3;
        this.O = context.getResources();
        this.aI = bVar.c();
        this.ax = aVar;
        this.ay = aVar2;
        this.ad = bxVar;
        this.ac = heVar;
        this.ab = diVar;
        this.aa = dpVar;
        this.Z = eVar;
        this.f30749q = kVar;
        this.aD = mVar;
        this.f30737e = fVar;
        this.aB = btVar;
        this.M = yVar2;
        this.N = axVar2;
        this.f30738f = bkVar;
        this.f30744l = dtVar;
        this.Y = com.google.android.libraries.navigation.internal.qw.i.f33918a;
        this.f30742j = rVar;
        this.aE = cVar;
        this.G = z6;
        this.f30754y = false;
        this.f30748p = fgVar;
        synchronized (obj) {
            g gVar = new g();
            gVar.c(-1);
            gVar.b(aj().a(z7));
            ep epVarA = gVar.a();
            this.ak = epVarA;
            this.al = new g(epVarA).a();
            em emVar = em.LEGACY_AMBIENT;
        }
        this.ae = mVar2;
        this.af = dqVar;
        this.ao = xVar2;
        dtVar.g(xVar2);
        this.aq = null;
        com.google.android.libraries.navigation.internal.pa.h hVar2 = new com.google.android.libraries.navigation.internal.pa.h(fVar2, blVar, ceVar);
        this.az = hVar2;
        this.aA = new com.google.android.libraries.navigation.internal.pa.b(hVar2);
        nj njVarListIterator = fgVar.a().listIterator();
        while (njVarListIterator.hasNext()) {
            com.google.android.libraries.navigation.internal.acg.an anVar = (com.google.android.libraries.navigation.internal.acg.an) njVarListIterator.next();
            if (ag(anVar)) {
                synchronized (this.f30743k) {
                    try {
                        com.google.android.libraries.navigation.internal.pl.x xVarY = Y(anVar);
                        if (xVarY != null) {
                            this.f30743k.put(anVar, xVarY);
                            dtVar.g(xVarY);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        cbVar.f31596e = bkVar;
        this.ab.f30587f = cbVar;
        dtVar.j();
        this.aJ = new en(this.I);
        aq(false);
        xVar.a(this);
        xVar.b();
    }

    static /* synthetic */ boolean af(com.google.android.libraries.navigation.internal.ace.ed edVar) {
        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.bh.W);
        edVar.h(bhVarS);
        return edVar.A.n(bhVarS.f15126d);
    }

    private final com.google.android.libraries.navigation.internal.pz.e aj() {
        if (this.G || this.f30755z) {
            return this.f30754y ? com.google.android.libraries.navigation.internal.pz.e.f33105h : com.google.android.libraries.navigation.internal.pz.e.f33100c;
        }
        if (this.ah.containsKey(com.google.android.libraries.navigation.internal.np.h.f29439k)) {
            return com.google.android.libraries.navigation.internal.pz.e.f33119v;
        }
        if (this.ah.containsKey(com.google.android.libraries.navigation.internal.np.h.f29430b)) {
            return this.f30754y ? com.google.android.libraries.navigation.internal.pz.e.f33109l : com.google.android.libraries.navigation.internal.pz.e.f33099b;
        }
        if (this.f30754y) {
            return com.google.android.libraries.navigation.internal.pz.e.f33110m;
        }
        if (this.ah.containsKey(com.google.android.libraries.navigation.internal.np.h.f29431c) || this.B) {
            return com.google.android.libraries.navigation.internal.pz.e.f33114q;
        }
        if (this.ah.containsKey(com.google.android.libraries.navigation.internal.np.h.f29436h)) {
            return com.google.android.libraries.navigation.internal.pz.e.f33099b;
        }
        return this.A ? com.google.android.libraries.navigation.internal.pz.e.f33116s : com.google.android.libraries.navigation.internal.pz.e.f33099b;
    }

    private final com.google.android.libraries.navigation.internal.acg.bo ak() {
        com.google.android.libraries.navigation.internal.acg.bo boVar;
        synchronized (this.aj) {
            boVar = this.ak.c().B;
        }
        return boVar;
    }

    private final void al() {
        Map map = this.ah;
        com.google.android.libraries.navigation.internal.np.h hVar = com.google.android.libraries.navigation.internal.np.h.f29432d;
        if (map.containsKey(hVar)) {
            this.f30744l.n((com.google.android.libraries.navigation.internal.pl.d) this.ah.get(hVar));
            this.ah.remove(hVar);
        }
        Map map2 = this.ah;
        com.google.android.libraries.navigation.internal.np.h hVar2 = com.google.android.libraries.navigation.internal.np.h.f29433e;
        if (map2.containsKey(hVar2)) {
            this.f30744l.n((com.google.android.libraries.navigation.internal.pl.d) this.ah.get(hVar2));
            this.ah.remove(hVar2);
        }
    }

    private final void am() {
        com.google.android.libraries.navigation.internal.qw.i iVar = this.Y;
        if (iVar != null) {
            com.google.android.libraries.navigation.internal.ya.ar.l(Thread.currentThread() == iVar.f33919b, iVar.f33920c);
        }
    }

    private final void an(boolean z6) {
        this.f30738f.t(z6);
    }

    private final void ao() {
        if (this.as) {
            if (this.f30744l.v(((com.google.android.libraries.navigation.internal.nv.t) this.ay.a()).d(this.f30752w), ((com.google.android.libraries.navigation.internal.nv.t) this.ay.a()).b(this.f30752w, ak()))) {
                this.T.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.dz
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f30669a.ac();
                    }
                });
            }
        }
    }

    private final void ap(ep epVar) {
        com.google.android.libraries.navigation.internal.ps.aq aqVarC = epVar.c();
        synchronized (this.aj) {
            try {
                this.al = epVar;
                int i7 = ((h) epVar).f30848b;
                ep epVar2 = this.ak;
                if (((h) epVar2).f30848b == -1 || !epVar.equals(epVar2)) {
                    if (this.f30753x) {
                        this.f30740h.i(i7, aqVarC, this.f30752w, this);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void aq(boolean z6) {
        this.f30744l.r(z6);
        if (this.F.compareAndSet(z6, !z6)) {
            if (z6) {
            } else {
                this.aI = this.f30734b.c();
            }
        }
    }

    private final void ar(ep epVar, com.google.android.libraries.navigation.internal.ps.v vVar) {
        com.google.android.libraries.navigation.internal.yc.er erVarO;
        com.google.android.libraries.navigation.internal.yc.er erVarO2;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("PhoenixGoogleMap.updateDrawingConfig");
        try {
            com.google.android.libraries.navigation.internal.ps.v vVarR = this.ac.r();
            boolean z6 = (vVarR != null && vVarR.f32777b == epVar.c() && vVarR.f32776a == ((h) epVar).f30848b) ? false : true;
            if (!epVar.equals(this.ak) || z6) {
                boolean z7 = !((h) epVar).f30847a.g(((h) this.ak).f30847a);
                this.ak = epVar;
                com.google.android.libraries.navigation.internal.ps.ca caVarZ = Z();
                Object objA = this.ay.a();
                String str = this.f30752w;
                com.google.android.libraries.navigation.internal.acg.an anVar = f30732u;
                com.google.android.libraries.navigation.internal.ps.ca caVarZ2 = caVarZ.z(((com.google.android.libraries.navigation.internal.nv.t) objA).a(str, anVar), ((com.google.android.libraries.navigation.internal.nv.t) this.ay.a()).b(this.f30752w, this.ak.c().B), ((h) this.ak).f30847a.e());
                boolean z8 = !caVarZ2.equals(this.ao.f32050e);
                if (z7 || z8) {
                    com.google.android.libraries.navigation.internal.pl.x xVarA = this.M.a(anVar, caVarZ2, this.O, ((h) this.ak).f30847a, false);
                    synchronized (this.an) {
                        this.f30744l.o(this.ao, xVarA);
                        this.ao = xVarA;
                    }
                }
                this.f30744l.q(((h) this.ak).f30847a);
                this.f30744l.t(this.ak.c());
                synchronized (this.ap) {
                    try {
                        com.google.android.libraries.navigation.internal.pl.x xVar = this.aq;
                        if (xVar != null && xVar.C.f32034b != this.ak.c()) {
                            com.google.android.libraries.navigation.internal.pl.x xVar2 = this.aq;
                            com.google.android.libraries.navigation.internal.ya.ar.q(xVar2);
                            xVar2.G(this.ak.c());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                he heVar = this.ac;
                heVar.f30865h.set(new com.google.android.libraries.navigation.internal.ps.v(vVar));
                synchronized (heVar.f30866i) {
                    erVarO = com.google.android.libraries.navigation.internal.yc.er.o(heVar.f30866i);
                }
                int size = erVarO.size();
                for (int i7 = 0; i7 < size; i7++) {
                    ((com.google.android.libraries.navigation.internal.nu.at) erVarO.get(i7)).j(vVar.f32777b.B);
                }
                this.U.g(((h) this.ak).f30848b);
                bx bxVar = this.ad;
                synchronized (bxVar) {
                    bxVar.f30464b = true;
                    erVarO2 = com.google.android.libraries.navigation.internal.yc.er.o(bxVar.f30465c);
                    bxVar.f30465c.clear();
                }
                if (erVarO2 != null) {
                    int size2 = erVarO2.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        ((Runnable) erVarO2.get(i8)).run();
                    }
                }
                this.f30738f.h();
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

    private final boolean as() {
        boolean z6;
        synchronized (this.aj) {
            try {
                z6 = false;
                if (!J(com.google.android.libraries.navigation.internal.np.h.f29432d) && !J(com.google.android.libraries.navigation.internal.np.h.f29433e) && ((h) this.ak).f30847a.b() != com.google.android.libraries.navigation.internal.pz.e.f33098a) {
                    z6 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z6;
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void A(boolean z6) {
        am();
        if (z6 == this.f30754y) {
            return;
        }
        this.f30754y = z6;
        if (as()) {
            C();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void B() {
        am();
        al();
        ai();
        synchronized (this.aj) {
            try {
                ep epVar = this.al;
                if (epVar == null) {
                    epVar = this.ak;
                }
                g gVar = new g(epVar);
                gVar.b(com.google.android.libraries.navigation.internal.pz.e.f33098a.a(((h) epVar).f30847a.d()));
                ap(gVar.a());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void C() {
        am();
        al();
        ai();
        synchronized (this.aj) {
            try {
                ep epVar = this.al;
                if (epVar == null) {
                    epVar = this.ak;
                }
                g gVar = new g(epVar);
                gVar.b(aj().a(((h) epVar).f30847a.d()));
                ap(gVar.a());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void D() {
        y(com.google.android.libraries.navigation.internal.np.h.f29432d, true);
        ai();
        synchronized (this.aj) {
            try {
                ep epVar = this.al;
                if (epVar == null) {
                    epVar = this.ak;
                }
                g gVar = new g(epVar);
                gVar.b((((this.G || this.f30755z) && ((com.google.android.libraries.navigation.internal.nv.v) this.ax.a()).n()) ? com.google.android.libraries.navigation.internal.pz.e.f33101d : com.google.android.libraries.navigation.internal.pz.e.f33111n).a(((h) epVar).f30847a.d()));
                ap(gVar.a());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void E() {
        y(com.google.android.libraries.navigation.internal.np.h.f29432d, true);
        ai();
        synchronized (this.aj) {
            try {
                ep epVar = this.al;
                if (epVar == null) {
                    epVar = this.ak;
                }
                g gVar = new g(epVar);
                gVar.b(com.google.android.libraries.navigation.internal.pz.e.f33112o.a(((h) epVar).f30847a.d()));
                ap(gVar.a());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void F(boolean z6) {
        if (this.as) {
            am();
            if (this.B != z6) {
                this.B = z6;
                if (as()) {
                    C();
                }
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void G(boolean z6) {
        if (this.as) {
            am();
            if (this.A != z6) {
                this.A = z6;
                if (as()) {
                    C();
                }
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void H() {
        y(com.google.android.libraries.navigation.internal.np.h.f29433e, true);
        ai();
        synchronized (this.aj) {
            try {
                ep epVar = this.al;
                if (epVar == null) {
                    epVar = this.ak;
                }
                g gVar = new g(epVar);
                gVar.b(com.google.android.libraries.navigation.internal.pz.e.f33113p.a(((h) epVar).f30847a.d()));
                ap(gVar.a());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final synchronized void I(boolean z6) {
        com.google.android.libraries.navigation.internal.xt.ah ahVarA = com.google.android.libraries.navigation.internal.xw.f.a();
        try {
            com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("PhoenixGoogleMap.startEarlyTileFetching");
            try {
                if (this.at.compareAndSet(false, true)) {
                    this.f30749q.n();
                    this.f30744l.s();
                } else if (z6) {
                    this.f30744l.s();
                }
                if (dVarB != null) {
                    Trace.endSection();
                }
                ahVarA.close();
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
        } catch (Throwable th3) {
            try {
                ahVarA.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final boolean J(com.google.android.libraries.navigation.internal.np.h hVar) {
        am();
        return this.ah.containsKey(hVar);
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final boolean K() {
        return this.as && !this.f30737e.g() && this.f30744l.u() && !this.V.y() && this.f30738f.w();
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final boolean L() {
        am();
        return this.f30754y;
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final int M() {
        if (!this.as) {
            return 2;
        }
        if (this.f30737e.g()) {
            return 3;
        }
        if (!this.f30744l.u()) {
            return 4;
        }
        if (this.f30738f.w()) {
            return this.V.y() ? 6 : 1;
        }
        return 5;
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final gn N() {
        return this.W;
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final dq O() {
        return this.af;
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void P(final com.google.android.libraries.navigation.internal.oj.c cVar) {
        ConfigurationInfo deviceConfigurationInfo;
        if (!this.as || this.f30736d == null) {
            return;
        }
        if (!this.H.f33040g || ((deviceConfigurationInfo = ((ActivityManager) this.av.getSystemService(EasyDriveProp.ACTIVITY)).getDeviceConfigurationInfo()) != null && deviceConfigurationInfo.reqGlEsVersion < 131072)) {
            com.google.android.libraries.navigation.internal.oj.b bVar = this.L;
            if (bVar != null) {
                cVar.a(bVar);
                return;
            }
            return;
        }
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            this.T.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.ej
                @Override // java.lang.Runnable
                public final void run() {
                    m mVar = this.f30694a.f30736d;
                    if (mVar != null) {
                        mVar.d(cVar);
                    }
                }
            });
        } else {
            this.f30736d.d(cVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void Q() {
        if (this.as) {
            this.H.h(false);
            an(false);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.np.g
    public final com.google.android.libraries.navigation.internal.nu.a R() {
        return this.Z;
    }

    @Override // com.google.android.libraries.navigation.internal.np.g
    public final com.google.android.libraries.navigation.internal.nu.y S() {
        return this.ad;
    }

    @Override // com.google.android.libraries.navigation.internal.np.g
    public final com.google.android.libraries.navigation.internal.nu.ag T() {
        return this.ab;
    }

    @Override // com.google.android.libraries.navigation.internal.np.g
    public final com.google.android.libraries.navigation.internal.nu.ai U() {
        return this.aa;
    }

    @Override // com.google.android.libraries.navigation.internal.np.g
    public final com.google.android.libraries.navigation.internal.nu.au V() {
        return this.ac;
    }

    @Override // com.google.android.libraries.navigation.internal.np.g
    public final void W(com.google.android.libraries.navigation.internal.ok.d dVar) {
        m mVar;
        boolean zAdd;
        if (!this.as || (mVar = this.f30736d) == null) {
            return;
        }
        synchronized (mVar) {
            try {
                if (mVar.f30903d == null) {
                    mVar.f30903d = new HashSet();
                }
                zAdd = mVar.f30903d.add(dVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zAdd) {
            mVar.c();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.np.g
    public final void X(com.google.android.libraries.navigation.internal.ok.d dVar) {
        m mVar;
        if (!this.as || (mVar = this.f30736d) == null) {
            return;
        }
        synchronized (mVar) {
            try {
                Set set = mVar.f30903d;
                if (set == null) {
                    return;
                }
                set.remove(dVar);
                if (mVar.f30903d.isEmpty()) {
                    mVar.f30903d = null;
                }
                mVar.c();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final com.google.android.libraries.navigation.internal.pl.x Y(com.google.android.libraries.navigation.internal.acg.an anVar) throws Throwable {
        com.google.android.libraries.geo.mapcore.api.model.aw awVarB;
        if (this.f30748p.f30725b.containsKey(anVar)) {
            if (this.X == null) {
                this.X = this.aE.c();
            }
            if (ah(anVar)) {
                awVarB = this.N.c(anVar, this.X.f24613f);
            } else {
                if (!this.f30748p.b(anVar)) {
                    return null;
                }
                awVarB = this.N.b(anVar);
            }
        } else {
            awVarB = this.N.b(anVar);
        }
        dt dtVar = this.f30744l;
        Object obj = this.aj;
        com.google.android.libraries.navigation.internal.ps.ca caVarE = dtVar.e();
        synchronized (obj) {
            try {
                try {
                    if (anVar != com.google.android.libraries.navigation.internal.acg.an.EVCS) {
                        return this.M.d(awVarB, caVarE, this.O, ((h) this.ak).f30847a.d(), null);
                    }
                    com.google.android.libraries.navigation.internal.pl.y yVar = this.M;
                    boolean zD = ((h) this.ak).f30847a.d();
                    com.google.android.libraries.geo.mapcore.renderer.ax axVar = yVar.f32073a;
                    com.google.android.libraries.navigation.internal.aei.a aVar = yVar.f32074b;
                    com.google.android.libraries.navigation.internal.ps.x xVar = yVar.f32075c;
                    com.google.android.libraries.navigation.internal.oj.t tVar = yVar.f32085m;
                    com.google.android.libraries.navigation.internal.qe.k kVarB = yVar.f32078f.b(awVarB, caVarE);
                    com.google.android.libraries.navigation.internal.pl.k kVar = yVar.f32076d;
                    com.google.android.libraries.navigation.internal.pn.d dVar = yVar.f32077e;
                    com.google.android.libraries.navigation.internal.mb.b bVar = yVar.f32079g;
                    com.google.android.libraries.navigation.internal.ih.e eVar = yVar.f32080h;
                    ScheduledExecutorService scheduledExecutorService = yVar.f32081i;
                    Executor executor = yVar.f32082j;
                    com.google.android.libraries.navigation.internal.oo.e eVar2 = yVar.f32083k;
                    com.google.android.libraries.navigation.internal.qb.a aVar2 = yVar.f32095w;
                    com.google.android.libraries.geo.mapcore.api.model.ba baVar = yVar.f32089q;
                    return new com.google.android.libraries.navigation.internal.pl.c(axVar, tVar, awVarB, caVarE, kVarB, new com.google.android.libraries.navigation.internal.po.j(axVar, aVar, xVar, awVarB, caVarE, kVarB, false, 8, null, dVar, bVar, executor, baVar, com.google.android.libraries.navigation.internal.pz.g.f33123a.a(zD)), kVar, dVar, bVar, scheduledExecutorService, eVar2, new com.google.android.libraries.navigation.internal.ql.f(eVar, bVar), 8, true, aVar2, baVar, ((Boolean) yVar.f32092t.a()).booleanValue(), yVar.f32093u, false);
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    public final com.google.android.libraries.navigation.internal.ps.ca Z() {
        return this.f30744l.e();
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final com.google.android.libraries.navigation.internal.nw.h a() {
        bx bxVar = this.ad;
        if (bxVar.f30463a == null) {
            bxVar.f30463a = new com.google.android.libraries.navigation.internal.nw.h(bxVar);
        }
        com.google.android.libraries.navigation.internal.nw.h hVar = bxVar.f30463a;
        com.google.android.libraries.navigation.internal.ya.ar.q(hVar);
        return hVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.u
    public final void aa(int i7) {
        synchronized (this.aj) {
            try {
                ep epVar = this.al;
                if (epVar == null) {
                    epVar = this.ak;
                }
                g gVar = new g(epVar);
                gVar.c(i7);
                ap(gVar.a());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ps.w
    public final void ab(com.google.android.libraries.navigation.internal.ps.v vVar) {
        aq(true);
        if (vVar == null) {
            return;
        }
        Object obj = this.aj;
        int i7 = vVar.f32776a;
        com.google.android.libraries.navigation.internal.ps.aq aqVar = vVar.f32777b;
        synchronized (obj) {
            try {
                ep epVar = this.al;
                if (epVar != null && aqVar == epVar.c()) {
                    g gVar = new g(this.al);
                    gVar.c(i7);
                    ar(gVar.a(), vVar);
                    this.al = null;
                } else if (aqVar == this.ak.c()) {
                    g gVar2 = new g(this.ak);
                    gVar2.c(i7);
                    ar(gVar2.a(), vVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void ac() {
        com.google.android.libraries.navigation.internal.pl.x xVar;
        com.google.android.libraries.navigation.internal.acg.an anVar;
        am();
        synchronized (this.an) {
            this.ao = this.f30744l.d(this.ao);
        }
        for (com.google.android.libraries.navigation.internal.np.h hVar : com.google.android.libraries.navigation.internal.np.h.values()) {
            if (!hVar.equals(com.google.android.libraries.navigation.internal.np.h.f29441m) && !hVar.equals(com.google.android.libraries.navigation.internal.np.h.f29435g) && this.ah.containsKey(hVar)) {
                Map map = this.ah;
                map.put(hVar, this.f30744l.d((com.google.android.libraries.navigation.internal.pl.x) map.get(hVar)));
            }
        }
        com.google.android.libraries.navigation.internal.pl.x xVar2 = this.ai;
        if (xVar2 != null) {
            this.ai = this.f30744l.d(xVar2);
        }
        synchronized (this.f30743k) {
            try {
                nj njVarListIterator = this.f30748p.a().listIterator();
                while (njVarListIterator.hasNext()) {
                    com.google.android.libraries.navigation.internal.acg.an anVar2 = (com.google.android.libraries.navigation.internal.acg.an) njVarListIterator.next();
                    if (this.f30743k.containsKey(anVar2)) {
                        Map map2 = this.f30743k;
                        map2.put(anVar2, this.f30744l.d((com.google.android.libraries.navigation.internal.pl.x) map2.get(anVar2)));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.am == null || !this.f30745m.j()) {
            com.google.android.libraries.navigation.internal.pl.x xVar3 = this.am;
            if (xVar3 != null) {
                com.google.android.libraries.navigation.internal.pl.i iVar = (com.google.android.libraries.navigation.internal.pl.i) xVar3;
                com.google.android.libraries.navigation.internal.ps.ca caVarY = iVar.f32050e.y(Z());
                if (!caVarY.equals(iVar.f32050e)) {
                    this.am = iVar.g(caVarY, this.U.b(iVar.f32049d, caVarY));
                }
            }
        } else {
            this.f30745m.p();
            dt dtVar = this.f30744l;
            com.google.android.libraries.navigation.internal.pl.x xVar4 = this.am;
            com.google.android.libraries.navigation.internal.ya.ar.q(xVar4);
            com.google.android.libraries.navigation.internal.pl.x xVarD = dtVar.d(xVar4);
            this.am = xVarD;
            this.f30745m.r((com.google.android.libraries.navigation.internal.pl.i) xVarD, this.V, this.W, this.f30735c, new er(this.f30738f));
        }
        synchronized (this.ap) {
            try {
                com.google.android.libraries.navigation.internal.pl.x xVar5 = this.aq;
                if (xVar5 != null) {
                    com.google.android.libraries.navigation.internal.ya.ar.q(xVar5);
                    com.google.android.libraries.navigation.internal.ps.ca caVarY2 = xVar5.f32050e.y(Z());
                    if (!caVarY2.equals(xVar5.f32050e)) {
                        this.aq = xVar5.g(caVarY2, this.U.b(xVar5.f32049d, caVarY2));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (Map.Entry entry : this.ag.entrySet()) {
            if ((entry.getValue() instanceof com.google.android.libraries.navigation.internal.pl.x) && (anVar = (xVar = (com.google.android.libraries.navigation.internal.pl.x) entry.getValue()).f32048c) != com.google.android.libraries.navigation.internal.acg.an.GMM_MY_MAPS && anVar != com.google.android.libraries.navigation.internal.acg.an.MAPS_API_DDS_1P) {
                entry.setValue(this.f30744l.d(xVar));
            }
        }
    }

    public final void ad(com.google.android.libraries.navigation.internal.pl.d dVar) {
        if (this.as) {
            this.f30744l.n(dVar);
        }
    }

    public final boolean ae() {
        boolean zD;
        am();
        synchronized (this.aj) {
            zD = ((h) this.ak).f30847a.d();
        }
        return zD;
    }

    public final boolean ag(com.google.android.libraries.navigation.internal.acg.an anVar) {
        if ((anVar == com.google.android.libraries.navigation.internal.acg.an.GMM_BASEMAP_PHOTOS && this.f30748p.d(this.au.get())) || !this.f30748p.c(anVar)) {
            return false;
        }
        ff ffVar = (ff) this.f30748p.f30724a.get(anVar);
        if (ffVar != null) {
            return ffVar.ordinal() == 0;
        }
        ((com.google.android.libraries.navigation.internal.ye.h) f30730a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(847)).s("Asking if a pipe that is not configured with pipes properties is enabled: %s", anVar);
        return false;
    }

    final boolean ah(com.google.android.libraries.navigation.internal.acg.an anVar) {
        return com.google.android.libraries.navigation.internal.fz.f.f24607b && this.f30748p.b(anVar);
    }

    public final void ai() {
        if (this.as) {
            this.f30738f.y();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final com.google.android.libraries.navigation.internal.pt.h b() {
        return this.ae;
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final com.google.android.libraries.geo.mapcore.renderer.bw c() {
        return this.H.f33043j;
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void d() {
        com.google.android.libraries.navigation.internal.fz.h hVarC = this.aE.c();
        if (com.google.android.libraries.navigation.internal.ya.am.a(this.X, hVarC)) {
            return;
        }
        this.X = hVarC;
        nj njVarListIterator = this.f30748p.f30725b.keySet().listIterator();
        while (njVarListIterator.hasNext()) {
            com.google.android.libraries.navigation.internal.acg.an anVar = (com.google.android.libraries.navigation.internal.acg.an) njVarListIterator.next();
            if (anVar != com.google.android.libraries.navigation.internal.acg.an.GMM_BASEMAP_PHOTOS || !this.f30748p.d(this.au.get())) {
                if (this.f30748p.c(anVar)) {
                    if (this.X == null) {
                        this.X = this.aE.c();
                    }
                    synchronized (this.f30743k) {
                        try {
                            com.google.android.libraries.navigation.internal.pl.x xVarD = null;
                            com.google.android.libraries.geo.mapcore.api.model.aw awVarC = ah(anVar) ? this.N.c(anVar, this.X.f24613f) : null;
                            if (this.f30748p.b(anVar)) {
                                awVarC = this.N.b(anVar);
                            }
                            com.google.android.libraries.geo.mapcore.api.model.aw awVar = awVarC;
                            if ((this.f30743k.containsKey(anVar) || awVar != null) && (!this.f30743k.containsKey(anVar) || !com.google.android.libraries.navigation.internal.ya.am.a(((com.google.android.libraries.navigation.internal.pl.x) this.f30743k.get(anVar)).f32049d, awVar))) {
                                if (awVar != null) {
                                    com.google.android.libraries.navigation.internal.ps.ca caVarZ = Z();
                                    synchronized (this.aj) {
                                        try {
                                            xVarD = this.M.d(awVar, caVarZ, this.O, ((h) this.ak).f30847a.d(), null);
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                                if (xVarD != null) {
                                    if (this.f30743k.containsKey(anVar)) {
                                        this.f30744l.o((com.google.android.libraries.navigation.internal.pl.d) this.f30743k.get(anVar), xVarD);
                                    } else {
                                        this.f30744l.g(xVarD);
                                    }
                                    this.f30743k.put(anVar, xVarD);
                                } else if (this.f30743k.containsKey(anVar)) {
                                    this.f30744l.n((com.google.android.libraries.navigation.internal.pl.d) this.f30743k.get(anVar));
                                    this.f30743k.remove(anVar);
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } else {
                    continue;
                }
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void e() {
        this.aw.f33748a.b();
        com.google.android.libraries.navigation.internal.pa.b bVar = this.aA;
        synchronized (bVar) {
            bVar.f30960e = true;
        }
        this.f30744l.h();
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void f() {
        com.google.android.libraries.navigation.internal.ph.d dVarC;
        if (this.as && (dVarC = this.f30738f.c()) != null) {
            x(dVarC.f31894b);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void g(com.google.android.libraries.navigation.internal.og.a aVar, com.google.android.libraries.geo.mapcore.renderer.bg bgVar) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("PhoenixGoogleMap onCreate");
        try {
            synchronized (this.aj) {
                this.f30744l.q(((h) this.ak).f30847a);
            }
            this.f30737e.i(this.aJ);
            com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.n.f4176a = this.O.getDisplayMetrics().density;
            this.f30745m.n(this.P, this.az, this.aA);
            com.google.android.libraries.geo.mapcore.renderer.ax axVar = this.V;
            axVar.f4561q = this.aB;
            com.google.android.libraries.navigation.internal.pz.al alVar = this.H;
            com.google.android.libraries.navigation.internal.ya.ar.k(axVar.f4555k == null);
            axVar.f4555k = alVar;
            com.google.android.libraries.geo.mapcore.renderer.ax axVar2 = this.V;
            com.google.android.libraries.navigation.internal.oj.t tVar = this.f30735c;
            com.google.android.libraries.navigation.internal.ya.ar.k(axVar2.f4556l == null);
            axVar2.f4556l = tVar;
            com.google.android.libraries.navigation.internal.pz.al alVar2 = this.H;
            alVar2.f33035b = this.f30744l;
            alVar2.g(this.ac);
            this.H.g(this.aa);
            this.H.g(this.Z);
            Iterator it = this.J.iterator();
            while (it.hasNext()) {
                this.f30738f.g((com.google.android.libraries.navigation.internal.pf.cs) it.next());
            }
            this.J.clear();
            this.f30738f.g(this.ab.f30583b);
            com.google.android.libraries.navigation.internal.ok.f fVar = this.f30737e;
            this.K = aVar;
            this.f30739g = bgVar;
            this.L = new ek(this, bgVar, (com.google.android.libraries.navigation.internal.pm.e) fVar);
            m mVar = new m(bgVar.a(), this.f30735c, fVar, new el(new Handler(Looper.getMainLooper())));
            com.google.android.libraries.navigation.internal.ov.u uVarA = this.K.a();
            float f7 = this.av.getResources().getDisplayMetrics().density;
            bgVar.a().setOnKeyListener(new cd(uVarA));
            this.f30736d = mVar;
            this.as = true;
            com.google.android.libraries.navigation.internal.ir.e eVar = this.P;
            eq eqVar = this.f30750r;
            com.google.android.libraries.navigation.internal.yc.fv fvVar = new com.google.android.libraries.navigation.internal.yc.fv();
            fvVar.b(com.google.android.libraries.navigation.internal.oq.aa.class, new gm(com.google.android.libraries.navigation.internal.oq.aa.class, eqVar, com.google.android.libraries.navigation.internal.io.ap.DANGEROUS_PUBLISHER_THREAD));
            eVar.c(eqVar, fvVar.a());
            this.Q.a(this.Z, this.T);
            this.Q.a(this.aa, this.T);
            synchronized (this.aj) {
                com.google.android.libraries.navigation.internal.ps.x xVar = this.f30740h;
                ep epVar = this.ak;
                xVar.i(((h) epVar).f30848b, epVar.c(), this.f30752w, this);
                aq(true);
            }
            this.R.l(this);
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

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void h() {
        com.google.android.libraries.navigation.internal.yc.fu fuVarN;
        this.P.e(this.f30750r);
        this.Q.k(this.Z);
        this.Q.k(this.aa);
        com.google.android.libraries.navigation.internal.pt.m mVar = this.ae;
        com.google.android.libraries.navigation.internal.nu.ag agVar = mVar.f32892b;
        com.google.android.libraries.navigation.internal.nu.ac acVar = mVar.f32896f.f32880e;
        de deVar = ((di) agVar).f30583b;
        synchronized (deVar) {
            try {
                if (deVar.f30565h.contains(acVar)) {
                    deVar.f30565h.remove(acVar);
                } else if (deVar.f30562e != null && deVar.f30564g.contains(acVar)) {
                    deVar.f30562e.o(acVar);
                    deVar.f30564g.remove(acVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        mVar.f32897g = true;
        this.f30745m.p();
        this.f30740h.g(this);
        this.f30740h.c();
        this.R.u(this);
        com.google.android.libraries.geo.mapcore.renderer.bg bgVar = this.f30739g;
        if (bgVar != null) {
            bgVar.c();
        }
        this.f30744l.k();
        this.W.f();
        di diVar = this.ab;
        diVar.f30582a.m(diVar.f30590i);
        de deVar2 = diVar.f30583b;
        synchronized (deVar2) {
            fuVarN = com.google.android.libraries.navigation.internal.yc.fu.n(deVar2.f30561d);
            deVar2.f30561d.clear();
        }
        nj njVarListIterator = fuVarN.listIterator();
        while (njVarListIterator.hasNext()) {
            ((com.google.android.libraries.navigation.internal.pf.ag) njVarListIterator.next()).a();
        }
        this.f30738f.j();
        bt btVar = this.aB;
        com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
        Runnable runnable = btVar.f30441g;
        if (runnable != null) {
            btVar.f30446l.n(runnable);
            btVar.f30441g = null;
        }
        btVar.f30445k.f30452a = true;
        com.google.android.libraries.geo.mapcore.renderer.ax axVar = this.V;
        ThreadLocal threadLocal = com.google.android.libraries.geo.mapcore.renderer.dx.f4935i;
        if (threadLocal.get() != com.google.android.libraries.geo.mapcore.renderer.dx.IDLE) {
            threadLocal.get();
        }
        threadLocal.set(com.google.android.libraries.geo.mapcore.renderer.dx.INVALID);
        com.google.android.libraries.geo.mapcore.renderer.em emVar = axVar.f4557m;
        synchronized (axVar) {
            int i7 = com.google.android.libraries.navigation.internal.yc.er.f39868d;
            axVar.f4551g = lr.f40142a;
        }
        axVar.f4549e.c();
        this.H.i(this.ac);
        this.H.i(this.aa);
        this.H.i(this.Z);
        this.H.h(true);
        an(true);
        this.as = false;
        synchronized (this.aj) {
            this.ac.x();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void i() {
        this.f30740h.e();
        ao();
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void j() {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("PhoenixGoogleMap.onParametersChanged");
        try {
            this.f30741i.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.eg
                @Override // java.lang.Runnable
                public final void run() {
                    fi fiVar = this.f30689a;
                    try {
                        fiVar.f30744l.i();
                    } catch (RuntimeException e7) {
                        ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) fi.f30730a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F((char) 840)).p("Failure in overlayManager.onParametersChanged");
                    }
                    nj njVarListIterator = fiVar.f30748p.a().listIterator();
                    while (njVarListIterator.hasNext()) {
                        com.google.android.libraries.navigation.internal.acg.an anVar = (com.google.android.libraries.navigation.internal.acg.an) njVarListIterator.next();
                        boolean z6 = false;
                        if (fiVar.ag(anVar) && fiVar.f30748p.c(anVar)) {
                            z6 = true;
                        }
                        synchronized (fiVar.f30743k) {
                            try {
                                if (!fiVar.f30743k.containsKey(anVar) && z6) {
                                    com.google.android.libraries.navigation.internal.pl.x xVarY = fiVar.Y(anVar);
                                    if (xVarY != null) {
                                        fiVar.f30744l.g(xVarY);
                                        fiVar.f30743k.put(anVar, xVarY);
                                    }
                                } else if (fiVar.f30743k.containsKey(anVar) && !z6) {
                                    fiVar.f30744l.n((com.google.android.libraries.navigation.internal.pl.d) fiVar.f30743k.get(anVar));
                                    fiVar.f30743k.remove(anVar);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }
            });
            try {
                this.aC.c();
            } catch (RuntimeException e7) {
                ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f30730a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F(843)).p("Failure in zoomTableManager.onParametersChanged");
            }
            try {
                this.f30740h.f();
            } catch (RuntimeException e8) {
                ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f30730a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e8)).F(842)).p("Failure in globalStyleTables.onParametersChanged");
            }
            try {
                this.S.f();
            } catch (RuntimeException e9) {
                ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f30730a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e9)).F(841)).p("Failure in resourceManager.onParametersChanged");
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

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void k() {
        com.google.android.libraries.navigation.internal.jx.c cVar;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("PhoenixGoogleMap.onStart()");
        try {
            this.f30753x = true;
            com.google.android.libraries.navigation.internal.pz.al alVar = this.H;
            com.google.android.libraries.navigation.internal.of.c cVar2 = alVar.f33042i;
            com.google.android.libraries.navigation.internal.ya.ar.q(cVar2);
            cVar2.d();
            com.google.android.libraries.geo.mapcore.renderer.bg bgVar = alVar.f33038e;
            com.google.android.libraries.navigation.internal.ya.ar.q(bgVar);
            bgVar.d();
            com.google.android.libraries.navigation.internal.os.b bVar = alVar.f33048o;
            if (bVar != null && (cVar = alVar.f33039f) != null) {
                cVar.a(bVar);
            }
            an(false);
            synchronized (this.aj) {
                try {
                    ep epVar = this.al;
                    if (epVar != null) {
                        ap(epVar);
                    } else {
                        ap(this.ak);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (dVarB != null) {
                Trace.endSection();
            }
            com.google.android.libraries.navigation.internal.ya.ar.q(this.K);
            com.google.android.libraries.navigation.internal.pm.j jVar = (com.google.android.libraries.navigation.internal.pm.j) this.K;
            jVar.f32167f = false;
            jVar.m();
            this.f30744l.l();
            this.f30738f.v(this.V, this.f30735c);
            this.f30738f.r();
            bt btVar = this.aB;
            com.google.android.libraries.navigation.internal.io.ap.UI_THREAD.f();
            btVar.f30445k.b(btVar);
            if (this.as) {
                this.f30744l.v(((com.google.android.libraries.navigation.internal.nv.t) this.ay.a()).d(this.f30752w), ((com.google.android.libraries.navigation.internal.nv.t) this.ay.a()).b(this.f30752w, ak()));
                ac();
            }
            final com.google.android.libraries.navigation.internal.nh.m mVarC = this.f30744l.c();
            final fh fhVar = new fh();
            final Runnable runnable = new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.ea
                @Override // java.lang.Runnable
                public final void run() {
                    fi fiVar = this.f30681a;
                    fiVar.f30749q.b();
                    com.google.android.libraries.navigation.internal.ya.ar.q(fiVar.f30739g);
                    fiVar.f30739g.setGlThreadPriority$ar$ds();
                    com.google.android.libraries.navigation.internal.np.r rVar = fiVar.f30742j;
                    if (rVar != null) {
                        rVar.a();
                        fiVar.f30742j = null;
                    }
                    fiVar.f30740h.h();
                }
            };
            fhVar.b(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.eb
                @Override // java.lang.Runnable
                public final void run() {
                    fi fiVar = this.f30682a;
                    fiVar.f30749q.f();
                    fiVar.f30738f.m(runnable, com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
                    final com.google.android.libraries.navigation.internal.nh.m mVar = mVarC;
                    final fh fhVar2 = fhVar;
                    fiVar.f30741i.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.eh
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.google.android.libraries.navigation.internal.ye.j jVar2 = fi.f30730a;
                            mVar.h(fhVar2);
                        }
                    });
                }
            });
            com.google.android.libraries.navigation.internal.ze.ac acVar = com.google.android.libraries.navigation.internal.ze.ac.INSTANCE;
            mVarC.e(fhVar, acVar);
            com.google.android.libraries.navigation.internal.ze.bl blVar = this.f30741i;
            final com.google.android.libraries.navigation.internal.ps.x xVar = this.f30740h;
            Objects.requireNonNull(xVar);
            blVar.schedule(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.ec
                @Override // java.lang.Runnable
                public final void run() {
                    xVar.h();
                }
            }, 10L, TimeUnit.SECONDS);
            dt dtVar = this.f30744l;
            com.google.android.libraries.navigation.internal.nh.t tVar = this.aF;
            com.google.android.libraries.navigation.internal.nh.m mVarC2 = dtVar.c();
            com.google.android.libraries.navigation.internal.ya.ar.q(tVar);
            mVarC2.g(tVar, acVar);
            com.google.android.libraries.navigation.internal.pf.bk bkVar = this.f30738f;
            com.google.android.libraries.navigation.internal.nh.t tVar2 = this.aG;
            com.google.android.libraries.navigation.internal.nh.m mVarB = bkVar.b();
            com.google.android.libraries.navigation.internal.ya.ar.q(tVar2);
            mVarB.g(tVar2, acVar);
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

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void l() {
        com.google.android.libraries.navigation.internal.jx.c cVar;
        com.google.android.libraries.navigation.internal.ya.ar.q(this.K);
        com.google.android.libraries.navigation.internal.nh.m mVarC = this.f30744l.c();
        com.google.android.libraries.navigation.internal.nh.t tVar = this.aF;
        com.google.android.libraries.navigation.internal.ya.ar.q(tVar);
        mVarC.h(tVar);
        com.google.android.libraries.navigation.internal.nh.m mVarB = this.f30738f.b();
        com.google.android.libraries.navigation.internal.nh.t tVar2 = this.aG;
        com.google.android.libraries.navigation.internal.ya.ar.q(tVar2);
        mVarB.h(tVar2);
        ((com.google.android.libraries.navigation.internal.pm.j) this.K).f32167f = true;
        this.f30740h.d();
        this.f30744l.m();
        com.google.android.libraries.navigation.internal.pz.al alVar = this.H;
        com.google.android.libraries.geo.mapcore.renderer.bg bgVar = alVar.f33038e;
        com.google.android.libraries.navigation.internal.ya.ar.q(bgVar);
        bgVar.e();
        com.google.android.libraries.navigation.internal.of.c cVar2 = alVar.f33042i;
        com.google.android.libraries.navigation.internal.ya.ar.q(cVar2);
        cVar2.e();
        com.google.android.libraries.navigation.internal.os.b bVar = alVar.f33048o;
        if (bVar != null && (cVar = alVar.f33039f) != null) {
            cVar.f27214k.remove(bVar);
        }
        alVar.f33041h.a(new com.google.android.libraries.navigation.internal.oq.aa(true));
        this.f30753x = false;
        an(true);
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void m(String str) {
        com.google.android.libraries.navigation.internal.pl.d dVar = (com.google.android.libraries.navigation.internal.pl.d) this.ag.remove(str);
        if (dVar != null) {
            ad(dVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final synchronized void n(String str) {
        if (com.google.android.libraries.navigation.internal.ya.am.a(this.f30752w, str)) {
            return;
        }
        this.f30752w = str;
        ao();
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void o(com.google.android.libraries.navigation.internal.pu.a aVar) {
        this.f30751s = aVar;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        am();
        this.E.get();
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void p(boolean z6) {
        if (this.as) {
            com.google.android.libraries.geo.mapcore.renderer.ax axVar = this.V;
            axVar.f4560p = z6;
            axVar.o();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void q(boolean z6) {
        if (this.as) {
            am();
            if (this.f30755z != z6) {
                this.f30755z = z6;
                if (as()) {
                    C();
                } else if (J(com.google.android.libraries.navigation.internal.np.h.f29432d)) {
                    D();
                }
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void r(TextView textView) {
        if (this.as) {
            this.f30744l.p(textView);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void s(String str) {
        if (this.as && this.f30744l.w(str)) {
            ac();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void t(boolean z6) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("PhoenixGoogleMap.setDarkModeEnabled");
        try {
            am();
            synchronized (this.aj) {
                try {
                    ep epVar = this.al;
                    if (epVar == null) {
                        epVar = this.ak;
                    }
                    if (z6 != ((h) epVar).f30847a.d()) {
                        g gVar = new g(epVar);
                        gVar.b(((h) epVar).f30847a.f(z6));
                        ap(gVar.a());
                        if (!as()) {
                            com.google.android.libraries.navigation.internal.np.h hVar = com.google.android.libraries.navigation.internal.np.h.f29433e;
                            if (J(hVar)) {
                                com.google.android.libraries.navigation.internal.pl.x xVarE = this.M.e(z6 ? com.google.android.libraries.navigation.internal.acg.an.GMM_TERRAIN_DARK : com.google.android.libraries.navigation.internal.acg.an.GMM_TERRAIN, Z(), this.O);
                                dt dtVar = this.f30744l;
                                com.google.android.libraries.navigation.internal.pl.x xVar = (com.google.android.libraries.navigation.internal.pl.x) this.ah.get(hVar);
                                com.google.android.libraries.navigation.internal.ya.ar.q(xVar);
                                dtVar.o(xVar, xVarE);
                                this.ah.put(hVar, xVarE);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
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

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        synchronized (this.aj) {
            akVarB.g("baseMapType", f30732u);
            akVarB.g("drawingConfig", this.ak);
        }
        return akVarB.toString();
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void u(long j7) {
        com.google.android.libraries.navigation.internal.of.c cVar = this.H.f33042i;
        if (cVar != null) {
            cVar.g(j7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void v() {
        com.google.android.libraries.navigation.internal.pl.x xVar;
        if (!this.as || (xVar = this.am) == null) {
            return;
        }
        this.f30744l.n(xVar);
        this.f30745m.p();
        this.ab.e(f30733v);
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void w() {
        if (this.as) {
            if (this.am == null) {
                com.google.android.libraries.navigation.internal.pl.y yVar = this.M;
                com.google.android.libraries.geo.mapcore.renderer.ax axVar = this.V;
                com.google.android.libraries.navigation.internal.oj.t tVar = this.f30735c;
                com.google.android.libraries.navigation.internal.ps.ca caVarZ = Z();
                boolean zAe = ae();
                com.google.android.libraries.navigation.internal.nu.ag agVar = yVar.f32088p;
                com.google.android.libraries.geo.mapcore.api.model.aw awVarA = yVar.f32090r.a(com.google.android.libraries.navigation.internal.acg.an.GMM_INDOOR);
                com.google.android.libraries.navigation.internal.qe.k kVarB = yVar.f32078f.b(awVarA, caVarZ);
                boolean zBooleanValue = ((Boolean) yVar.f32092t.a()).booleanValue();
                com.google.android.libraries.navigation.internal.pz.f fVarA = com.google.android.libraries.navigation.internal.pz.g.f33123a.a(zAe);
                com.google.android.libraries.navigation.internal.oy.b bVar = yVar.f32086n;
                com.google.android.libraries.navigation.internal.pn.d dVar = yVar.f32077e;
                com.google.android.libraries.navigation.internal.mb.b bVar2 = yVar.f32079g;
                com.google.android.libraries.navigation.internal.aei.a aVar = yVar.f32074b;
                Executor executor = yVar.f32082j;
                com.google.android.libraries.navigation.internal.ps.x xVar = yVar.f32075c;
                com.google.android.libraries.geo.mapcore.api.model.ba baVar = yVar.f32089q;
                com.google.android.libraries.navigation.internal.po.j jVar = new com.google.android.libraries.navigation.internal.po.j(axVar, aVar, xVar, awVarA, caVarZ, kVarB, true, 4, bVar, dVar, bVar2, executor, baVar, fVarA);
                final com.google.android.libraries.navigation.internal.aff.a aVar2 = yVar.f32091s;
                com.google.android.libraries.navigation.internal.ya.br brVarA = com.google.android.libraries.navigation.internal.ya.bw.a(new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.pl.q
                    @Override // com.google.android.libraries.navigation.internal.ya.br
                    public final Object a() {
                        com.google.android.libraries.navigation.internal.aff.a aVar3 = aVar2;
                        ar.q(aVar3);
                        return Boolean.valueOf(((com.google.android.libraries.navigation.internal.nv.v) aVar3.a()).j());
                    }
                });
                this.am = new com.google.android.libraries.navigation.internal.pl.i(axVar, tVar, awVarA, caVarZ, kVarB, jVar, yVar.f32076d, dVar, bVar2, yVar.f32081i, new com.google.android.libraries.navigation.internal.ql.f(yVar.f32080h, bVar2), yVar.f32083k, yVar.f32084l, 4, yVar.f32088p, yVar.f32095w, baVar, zBooleanValue, yVar.f32093u, false, brVarA);
            }
            this.f30744l.g(this.am);
            this.f30745m.r((com.google.android.libraries.navigation.internal.pl.i) this.am, this.V, this.W, this.f30735c, new er(this.f30738f));
            this.ab.i(f30733v);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void x(com.google.android.libraries.navigation.internal.ph.c cVar) {
        com.google.android.libraries.navigation.internal.ph.d dVarA;
        if (this.as) {
            com.google.android.libraries.navigation.internal.qj.c.f33751b.f();
            com.google.android.libraries.navigation.internal.pf.bk bkVar = this.f30738f;
            Resources resources = this.O;
            com.google.android.libraries.navigation.internal.ph.d dVarC = bkVar.c();
            float f7 = resources.getConfiguration().fontScale;
            if (dVarC != null && dVarC.f31894b == cVar && dVarC.f31897e == f7) {
                return;
            }
            int iOrdinal = cVar.ordinal();
            if (iOrdinal == 0) {
                dVarA = com.google.android.libraries.navigation.internal.ph.d.a(f7);
            } else {
                if (iOrdinal != 1) {
                    throw new IllegalArgumentException("Unknown type: ".concat(String.valueOf(cVar)));
                }
                dVarA = new com.google.android.libraries.navigation.internal.ph.d(com.google.android.libraries.navigation.internal.ph.c.CAR_HEAD_UNIT, 12, Math.max(f7, 1.0f), true);
            }
            di diVar = this.ab;
            diVar.f30592k = dVarA;
            diVar.f30589h.b(dVarA);
            diVar.f30591j.f30543f.set(true);
            this.f30738f.s(dVarA);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void y(com.google.android.libraries.navigation.internal.np.h hVar, boolean z6) {
        com.google.android.libraries.navigation.internal.pl.x aaVar;
        am();
        com.google.android.libraries.navigation.internal.ya.ar.q(hVar);
        if (z6) {
            if (!J(hVar)) {
                com.google.android.libraries.navigation.internal.np.h hVar2 = com.google.android.libraries.navigation.internal.np.h.f29429a;
                switch (hVar.ordinal()) {
                    case 0:
                        com.google.android.libraries.navigation.internal.pl.y yVar = this.M;
                        com.google.android.libraries.navigation.internal.ps.ca caVarZ = Z();
                        long millis = TimeUnit.SECONDS.toMillis(((com.google.android.libraries.navigation.internal.nv.v) this.ax.a()).e());
                        boolean zAe = ae();
                        com.google.android.libraries.geo.mapcore.api.model.aw awVar = yVar.f32087o;
                        if (awVar == null) {
                            throw new IllegalArgumentException("TrafficTileLayerId cannot be null when we create a traffic overlay.");
                        }
                        com.google.android.libraries.geo.mapcore.renderer.ax axVar = yVar.f32073a;
                        com.google.android.libraries.navigation.internal.aei.a aVar = yVar.f32074b;
                        com.google.android.libraries.navigation.internal.ps.x xVar = yVar.f32075c;
                        com.google.android.libraries.navigation.internal.oj.t tVar = yVar.f32085m;
                        com.google.android.libraries.navigation.internal.qe.k kVarB = yVar.f32078f.b(awVar, caVarZ);
                        com.google.android.libraries.navigation.internal.pl.k kVar = yVar.f32076d;
                        com.google.android.libraries.navigation.internal.pn.d dVar = yVar.f32077e;
                        com.google.android.libraries.navigation.internal.mb.b bVar = yVar.f32079g;
                        com.google.android.libraries.navigation.internal.ih.e eVar = yVar.f32080h;
                        ScheduledExecutorService scheduledExecutorService = yVar.f32081i;
                        Executor executor = yVar.f32082j;
                        com.google.android.libraries.navigation.internal.oo.e eVar2 = yVar.f32083k;
                        com.google.android.libraries.navigation.internal.qb.a aVar2 = yVar.f32095w;
                        com.google.android.libraries.geo.mapcore.api.model.ba baVar = yVar.f32089q;
                        aaVar = new com.google.android.libraries.navigation.internal.pl.aa(axVar, tVar, awVar, caVarZ, kVarB, new com.google.android.libraries.navigation.internal.po.j(axVar, aVar, xVar, awVar, caVarZ, kVarB, true, 2, null, dVar, bVar, executor, baVar, com.google.android.libraries.navigation.internal.pz.g.f33123a.a(zAe)), kVar, dVar, bVar, scheduledExecutorService, eVar2, new com.google.android.libraries.navigation.internal.ql.f(eVar, bVar), 2, true, millis, aVar2, baVar, ((Boolean) yVar.f32092t.a()).booleanValue(), yVar.f32093u, false);
                        break;
                        break;
                    case 1:
                    case 2:
                    case 5:
                        aaVar = this.M.a(hVar.a(ae()), Z(), this.O, com.google.android.libraries.navigation.internal.pz.g.f33123a.a(ae()), false);
                        break;
                    case 3:
                    case 4:
                        al();
                        aaVar = this.M.e(hVar.a(ae()), Z(), this.O);
                        break;
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 11:
                        synchronized (this.aj) {
                            aaVar = this.M.a(hVar.a(ae()), Z(), this.O, ((h) this.ak).f30847a, false);
                            break;
                        }
                        break;
                    case 10:
                        synchronized (this.aj) {
                            aaVar = this.M.a(hVar.a(ae()), Z(), this.O, ((h) this.ak).f30847a, true);
                            break;
                        }
                        break;
                    default:
                        throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.e(hVar, "Layer ", " is not a layer we can enable."));
                }
                this.f30744l.g(aaVar);
                this.ah.put(hVar, aaVar);
            }
        } else if (J(hVar) && this.ah.containsKey(hVar)) {
            this.f30744l.n((com.google.android.libraries.navigation.internal.pl.x) this.ah.get(hVar));
            this.ah.remove(hVar);
        }
        hVar.equals(com.google.android.libraries.navigation.internal.np.h.f29436h);
        if (f30731t.contains(hVar) && as()) {
            C();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.no.e
    public final void z(final com.google.android.libraries.navigation.internal.ns.a aVar) {
        com.google.android.libraries.geo.mapcore.api.model.z zVarA;
        if (aVar != null && this.f30751s != com.google.android.libraries.navigation.internal.pu.a.OFF) {
            this.T.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.ei
                @Override // java.lang.Runnable
                public final void run() {
                    com.google.android.libraries.navigation.internal.pb.d dVar;
                    fi fiVar = this.f30692a;
                    com.google.android.libraries.navigation.internal.pa.y yVar = fiVar.f30745m;
                    com.google.android.libraries.navigation.internal.pu.a aVar2 = fiVar.f30751s;
                    if (yVar.j()) {
                        com.google.android.libraries.navigation.internal.ns.a aVar3 = aVar;
                        if (aVar2 == com.google.android.libraries.navigation.internal.pu.a.OFF || (dVar = ((com.google.android.libraries.navigation.internal.di.o) aVar3).f22715m) == null) {
                            return;
                        }
                        yVar.h(dVar.f31051b);
                    }
                }
            });
        }
        com.google.android.libraries.navigation.internal.pt.m mVar = this.ae;
        if (mVar.f32897g) {
            return;
        }
        com.google.android.libraries.navigation.internal.pt.n nVar = mVar.f32895e;
        if (aVar != null) {
            com.google.android.libraries.navigation.internal.di.o oVar = (com.google.android.libraries.navigation.internal.di.o) aVar;
            zVarA = com.google.android.libraries.geo.mapcore.api.model.z.A(oVar.f22704b, oVar.f22705c);
        } else {
            zVarA = null;
        }
        nVar.f32902e = zVarA;
    }
}
